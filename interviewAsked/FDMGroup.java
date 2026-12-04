// Q 01
/*
What will be the output of the following code snippet?
 */
class Animal{
    void sound(){
        System.out.println("Animal sound"); 
    }
}

class Dog extends Animal{
    void sound(){
        System.out.println("Barks");
    }
}


//Q 02
/* What will be the output of the following code snippet? */
class StringCamparison{
    public void compareString() {
        //String literal
        String s1 = "Java";
        String s2 = "Java";
        System.out.println(s1 == s2); // true because both point/refer to the same string literal in the string pool
        System.out.println(s1.equals(s2)); // true because both strings have the same content

        //String objects
        String s3 = new String("Java");
        String s4 = new String("Java");
        System.out.println(s3 == s4); // false because both are different objects in memory
        System.out.println(s3.equals(s4)); // true because both strings have the same content

        //String immutability
        // When we change the value of s5, it creates a new string object 
        // in memory and assigns it to s5.
        String s5 = "Java";
        s5 = "Python";
        System.out.println(s5); // Python

    }
}

//Exception handling
class ExceptionHandling{
    public void handleException() {
        try {
            int a = 30, b = 0;
            int c = a / b; // This will throw ArithmeticException
            System.out.println("Result: " + c); // This line will not be executed due to exception
        } catch (ArithmeticException e) {
            System.out.println("Error");
        } finally {
            System.out.println("Finished");
        }
    }
} 

// find a second largest number in an array
class SecondLargestNumber {
    public void findSecondLargest(int[] arr) {
        int firstLargest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE; 
        for(int i =0; i < arr.length; i++){
            if(arr[i] > firstLargest){
                //make first largest as second largest and update the first largest value
                // if an array element value is greater than the first largest value, then put first largest value 
                // into second largest and update the first largest value with the current array element value
                secondLargest = firstLargest;
                firstLargest = arr[i]; 
            }
            else if(arr[i] > secondLargest && arr[i] != firstLargest){
                //if an array element value is greater than the second largest value and not equal to the first largest value, 
                //then update the second largest value with the current array element value
                secondLargest = arr[i];  
            }  
        }
        //if length of an array is 1, then NO second largest number exists in the array.
        if(arr.length < 2 || secondLargest == Integer.MIN_VALUE){
            System.out.println("No second largest number in the array.");
            return;
        }
        System.out.println("The second largest number is: " + secondLargest);
    }
} 


public class FDMGroup {
    public static void main(String[] args) {
        Animal a = new Dog();
        a.sound();

        System.out.println("-----String Comparison-----");
        StringCamparison sc = new StringCamparison();
        sc.compareString();

        System.out.println("-----Exception Handling-----");
        ExceptionHandling eh = new ExceptionHandling();
        eh.handleException();

        System.out.println("-----Second Largest Number-----");
        SecondLargestNumber sln = new SecondLargestNumber();
        int[] arr1 = {10, 5, 20, 8, 20, 15};
        int[] arr2 = {2};
        int[] arr3 = {};
        sln.findSecondLargest(arr1);
        sln.findSecondLargest(arr2);
        sln.findSecondLargest(arr3);
    }
}
 

