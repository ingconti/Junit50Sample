package it.polimi;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;


class CalculatorTest {

    // I ns casi di test


    @Test

    public void negativetest()
    {
        Calculator c = new Calculator();
        assertTrue( c.Factorial(-1) >  0 );
    }


    @Test
    public void testOf10()
    {
        Calculator c = new Calculator();
        assertTrue( c.Factorial(10) ==  3628800 );
    }


    @Test
    public void TestOf18()
    {
        Calculator c = new Calculator();
        assertTrue( c.Factorial(18) >  0 );
    }

}