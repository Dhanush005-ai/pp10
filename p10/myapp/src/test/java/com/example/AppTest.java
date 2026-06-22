package com.example;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Unit test for simple App.
 */
public class AppTest{
    @Test


    public void add() {
    double n1 = 10;
    double n2 = 15;
    double as = n1 + n2;
    double es = n1 + n2;
    assertEquals(es, as, 0.01);
}
}
