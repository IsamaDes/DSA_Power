package dev.Desmond.Do_Hard_Things.Functions_And_Methods;

public class OverLoading {
    //Overloading is defining multiple methods with the same name in a class but with different arguments
    public static void main(String[] args){
        fun("Desmond");

        int result = sum(5,6);
        int result2 = sum(6,7,9);
        System.out.println(result);
        System.out.println(result2);
    }
        static int sum(int a, int b){
             return a + b;
        }

        static int sum(int a, int b, int c){
        return a + b + c;
        }

        static void fun(int a){
        System.out.println(a);
        }

        static void fun(String name){
       System.out.println(name);
        }
}
