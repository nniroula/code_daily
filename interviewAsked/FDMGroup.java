// Q 01
/*
What will be the output of the following code snippet?
 */

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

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

//Q 3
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

//Q 4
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

//Q 5
/*
You are given a list of prices. First price does not change. For subsequent prices
discount is minimum of the previous prices.
Return sum of all those prices after discount. If the price is less than the discount, then the price will be 0.
 */
class PriceAfterDiscount {
    public int getSum(int[] arr){  // [3, 5, 2, 8] // ans = 3 + (5-3) + (2-2) + (8-0) = 3 + 2 + 0 + 8 = 13
        int sum = arr[0];
        int lowestPrice = arr[0];
        int discountedPrice = arr[0];

        for(int i = 1; i < arr.length; i++){
            //update the lowest lowestPrice
            if(arr[i] < lowestPrice){
                lowestPrice = arr[i];
            }
            //calculated discounted price
            discountedPrice = arr[i] - lowestPrice;

            //update the lowestPrice
            if(discountedPrice < 0){
                lowestPrice = 0;
            }
            else if(discountedPrice < lowestPrice){
                lowestPrice = discountedPrice;
            }
            else{
                lowestPrice = discountedPrice;
            }
            //calculate the sum
            sum += lowestPrice;
        }
        return sum;
    }
}

// Given a list of prices.Find the sum.
// Example [4, 9,2, 3] -> ans is 10(4+5+0+1)
// given input was 4 4 9 2 3 where first 4 us n from 1 upto n.
class SumAfterDiscount{
    public static int getSumAfterDiscount(List<Integer> prices){
        int sum = 0;
        //discount
        //lowestPrice
        //update lowestPrice using discount: 
        //      If currentValue < discount, lowest = currentValue
        //      If currentValue > discount, lowest = discount
        int discountedPrice = prices.get(0); //Lowest price becomes discount
        int lowestPrice = prices.get(0);
        sum = prices.get(0);
        if(prices.size() == 0){
            sum = 0;
        }
        for(int i = 1; i < prices.size(); i++){ // OR start at 2 if first is n value
            int currentPrice = prices.get(i);
            //if current value is less than the lowest, update the lowest price
            if(currentPrice < lowestPrice){
                lowestPrice = currentPrice;
            }

            discountedPrice = currentPrice - lowestPrice;
            sum += discountedPrice;
        }
        return sum;
    }

    //get sum when first value is n value
    public static int getSumIfFirstValueIsSize(List<Integer> prices){
        int sum = prices.get(1);
        int n = prices.get(0);
        int lowestPrice = Integer.MAX_VALUE;
        int discountedPrice = Integer.MIN_VALUE;

        for(int i = 1; i <= n; i++){ // [4, 4, 9, 2, 3]
            //if currentPrice < lowest price, update lowestPrice
            //calculted discounted price
            //calc sum
            int currentPrice = prices.get(i);
            if(currentPrice < lowestPrice){
                lowestPrice = currentPrice;
            }
            discountedPrice = currentPrice - lowestPrice;
            sum += discountedPrice;
        }

        return sum;
    }
}

//Best time to buy and sell stock [7, 1, 5, 3, 6, 4] maxProfit = 5(6 - 1)
class BuyAndSellStock{
    public static int getMaxProfit(int[] arr){
        int maxProfit = 0;
        int buyPrice = arr[0]; //left pointer
        //start for loop at index 1
        for(int i = 1; i < arr.length; i++){
            int currentPrice = arr[i]; //right pointer
            int currentProfit = currentPrice - buyPrice;
            //update the max profit
            if(currentProfit > maxProfit){
                maxProfit = currentProfit;
            }

            //update the buy price
            if(currentPrice < buyPrice){
                buyPrice = currentPrice;
            }
        }

        return maxProfit;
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

        System.out.println("-----Price After Discount-----");
        PriceAfterDiscount pad = new PriceAfterDiscount();
        int[] prices1 = {3, 5, 2, 8}; 
        int[] prices2 = {3, 5, 1}; // 1 is less than the discount 2. So, 1 is converted to 0

        System.out.println("Sum of prices after discount: " + pad.getSum(prices1));
        System.out.println("Sum of prices after discount: " + pad.getSum(prices2));


        System.out.println("-----Sum after discount ----");
        List<Integer> list1 = new ArrayList<>();
        list1.add(4);
        list1.add(9);
        list1.add(2);
        list1.add(3);
        int sum1 = SumAfterDiscount.getSumAfterDiscount(list1);
        System.out.println(sum1);

        List<Integer> list2 = Arrays.asList(4,4,9,2,3);

        int sum2 = SumAfterDiscount.getSumIfFirstValueIsSize(list2);
        System.out.println(sum2);

        System.out.println("-------Buy and Sell Stock-----------");
        //[7, 1, 5, 3, 6, 4]
        int[] stockArr1 = {7, 1, 5, 3, 6, 4};
        int maxProfit = BuyAndSellStock.getMaxProfit(stockArr1);
        System.out.println("Max Profit: " + maxProfit);

    }
}
 

