package com.example.Order_Service;

public class Calculator {
public int add(int x, int y){
    return x+y;
}
public int multiply(int x,int y){
    return x*y;
}
public double discount(int price){
    return price*0.5;
}
public String checkAge(int age ){
    if (age<18) return "minor";

    return "Adult";
}
public void validate(int age){
    if (age<0)
      throw new IllegalArgumentException();
}
public int divide(int x,int y){
    return x/y;
}

}


