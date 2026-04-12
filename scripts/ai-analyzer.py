import os
import sys
import xml.etree.ElementTree as ET
import anthropic

def parse_test_results(xml_path: str) -> dict:
    """JUnit XML'den test sonuçlarını parse eder."""
    if not os.path.exists(xml_path):
        print(f"XML bulunamadı: {xml_path}")
        sys.exit(1)

    tree = ET.parse(xml_path)
    root = tree.getroot()

    results = {
        "total": 0,
        "passed": 0,
        "failed": 0,
        "skipped": 0,
        "failures": []
    }

    for testsuite in root.iter("testsuite"):
        results["total"] += int(testsuite.get("tests", 0))
        results["failed"] += int(testsuite.get("failures", 0))
        results["skipped"] += int(testsuite.get("skipped", 0))

    for testcase in root.iter("testcase"):
        failure = testcase.find("failure")
        if failure is not None:
            results["failures"].append({
                "name": testcase.get("name"),
                "classname": testcase.get("classname"),
                "message": failure.get("message", ""),
                "detail": failure.text or ""
            })

    results["passed"] = results["total"] - results["failed"] - results["skipped"]
    return results


def analyze_with_claude(results: dict) -> str:
    """Test sonuçlarını Claude API ile analiz eder."""
    api_key = os.environ.get("ANTHROPIC_API_KEY")
    if not api_key:
        print("ANTHROPIC_API_KEY bulunamadı!")
        sys.exit(1)

    client = anthropic.Anthropic(api_key=api_key)

    if results["failed"] == 0:
        prompt = f"""
Android UI test koşumu tamamlandı. Tüm testler başarılı!

Özet:
- Toplam test: {results["total"]}
- Geçen: {results["passed"]}
- Atlanan (known bugs): {results["skipped"]}

Kısa bir başarı mesajı yaz ve atlanan testlerin neden önemli olduğunu açıkla.
Türkçe yaz, 3-4 cümle yeterli.
"""
    else:
        failures_text = "\n".join([
            f"Test: {f['name']}\nSınıf: {f['classname']}\nHata: {f['message']}\nDetay: {f['detail'][:300]}"
            for f in results["failures"]
        ])

        prompt = f"""
Android UI test koşumu tamamlandı. Bazı testler fail etti.

Test Özeti:
- Toplam: {results["total"]}
- Geçen: {results["passed"]}
- Fail: {results["failed"]}
- Atlanan: {results["skipped"]}

Fail olan testler:
{failures_text}

Lütfen şunları yap:
1. Her fail için kök neden analizi yap
2. Olası çözüm önerileri sun
3. En kritik sorunu belirt
Türkçe yaz, net ve özlü ol.
"""

    message = client.messages.create(
        model="claude-sonnet-4-5",
        max_tokens=1024,
        messages=[{"role": "user", "content": prompt}]
    )

    return message.content[0].text


def main():
    xml_path = "app/build/outputs/androidTest-results/connected/debug/TEST-*.xml"

    import glob
    xml_files = glob.glob(xml_path)

    if not xml_files:
        print("Test sonuç dosyası bulunamadı!")
        sys.exit(1)

    xml_file = xml_files[0]
    print(f"Analiz ediliyor: {xml_file}\n")

    results = parse_test_results(xml_file)

    print("=" * 50)
    print("TEST SONUÇLARI")
    print("=" * 50)
    print(f"Toplam : {results['total']}")
    print(f"Geçen  : {results['passed']}")
    print(f"Fail   : {results['failed']}")
    print(f"Atlanan: {results['skipped']}")
    print("=" * 50)

    print("\nClaude AI Analizi yapılıyor...\n")
    analysis = analyze_with_claude(results)

    print("=" * 50)
    print("AI ANALİZİ")
    print("=" * 50)
    print(analysis)
    print("=" * 50)

    if results["failed"] > 0:
        sys.exit(1)


if __name__ == "__main__":
    main()