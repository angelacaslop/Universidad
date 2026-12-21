package org.kata.tddintroworkshop.fizzbuzz;

public class FizzBuzz {
    public String calculate(int input_number) {
        String res = "";
        if(input_number % 3 == 0){
            res+=("Fizz");
        }
        if(input_number % 5 == 0){
            res+=("Buzz");
        }
        if(input_number % 7 == 0){
            res+=("Jazz");
        }
        if(input_number % 11 == 0){
            res+=("Mozz");
        }
        if(input_number % 9 == 0){
            res+=res.replace("Fizz", "Pezz");
        }
        if(res.isEmpty()){
            res+=(Integer.toString(input_number));
        }
        return res;
    }
    public static void main(String args[]){
        FizzBuzz a = new FizzBuzz();

        System.out.println(a.calculate(81));
    }
}