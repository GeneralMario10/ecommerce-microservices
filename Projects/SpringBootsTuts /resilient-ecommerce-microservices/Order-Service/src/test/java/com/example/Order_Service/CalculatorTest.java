package com.example.Order_Service;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class CalculatorTest {
    @Test
void show(){
        Calculator c=new Calculator();
        String res=c.checkAge(100);
        assertEquals("Adult",res);
    }
@Test
    void show2(){
        Calculator c=new Calculator();
        String res=c.checkAge(15);
        assertEquals("minor",res);
    }
    @Test
    void show3(){
        Calculator c=new Calculator();

        assertThrows(IllegalArgumentException.class,()->{
            c.validate(-1);
        });
    }
    @Test
    void show4(){
        Calculator c=new Calculator();

        assertThrows(ArithmeticException.class,()->{
            c.divide(5,0);
        });
    }
}
