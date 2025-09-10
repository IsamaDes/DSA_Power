package dev.Desmond.Do_Hard_Things.Functions_And_Methods;
//find the prime number in a range of 0<n<100
//prime numbers are numbers greater than 1 that cannot be divided by any other number aside 1 and itself without a remainder
//example 2,3,5,11 etc
public class PrimeNumber {
    public static void main(String[] arg){
        for(int i = 2; i<20; i++){
           if(isPrimeNumber(i)){
               System.out.println(i + " is a prime number");
           };
        }

    }

   public static boolean isPrimeNumber(int n){
       if (n <= 1) return false;
       int c = 2;
       while (c * c <= n) {
           if (n % c == 0) return false;
           c++;
       }
       return true;
   }
}
