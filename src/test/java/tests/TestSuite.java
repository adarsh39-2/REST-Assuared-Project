package tests;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectClasses({
        BookingTest.class,
        AuthenticationTest.class,
        ApiHealthTest.class
})
public class TestSuite {
}