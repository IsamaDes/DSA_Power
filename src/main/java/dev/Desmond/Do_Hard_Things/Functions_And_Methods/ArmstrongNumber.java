package dev.Desmond.Do_Hard_Things.Functions_And_Methods;
//find the armstrong numbers in a number imagine that the number can range from 0<n<1000.
//an armstrong number is a number that when you sum the cube of its individual numbers, its equal to the number.
// Example: 153 → (1^3 + 5^3 + 3^3 = 153).
public class ArmstrongNumber {
    public static void main(String[] arg){
        System.out.println("Printing out armstrong numbers between 0 and 1000");
        for(int i = 0; i<1000; i++){
            if(armstrong(i)){
                System.out.println(i + " is an armstrong number");
            }
        }
    }

    public static boolean armstrong(int n){
        int original = n;
        int sum = 0;

        while(n>0){
            //remove the last digit
            int rem = n % 10;
            //decrement n by dropping the last number
            n = n / 10;
            //sum remainder
            sum += rem*rem*rem;
        }
        return sum == original;
    }
}
