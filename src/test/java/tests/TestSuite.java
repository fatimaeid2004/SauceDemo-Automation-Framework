package tests;

import org.junit.platform.suite.api.Suite;
import org.junit.platform.suite.api.SelectClasses;

@Suite
@SelectClasses({
        LoginTest.class,
        CartTest.class,
        CheckoutTest.class,
        CheckoutOverviewTest.class,
        CheckoutCompleteTest.class,
        BrowserTest.class
})
public class TestSuite {
}