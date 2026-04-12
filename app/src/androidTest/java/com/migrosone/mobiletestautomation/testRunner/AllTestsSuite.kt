package com.migrosone.mobiletestautomation.testRunner

import com.migrosone.mobiletestautomation.tests.TC001_SignUpTest
import com.migrosone.mobiletestautomation.tests.TC002_SignInTest
import com.migrosone.mobiletestautomation.tests.TC003_ValidationTest
import org.junit.runner.RunWith
import org.junit.runners.Suite

@RunWith(Suite::class)
@Suite.SuiteClasses(
    TC001_SignUpTest::class,
    TC002_SignInTest::class,
    TC003_ValidationTest::class
)
class AllTestsSuite