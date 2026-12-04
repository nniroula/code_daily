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

public class FDMGroup {
    public static void main(String[] args) {
        Animal a = new Dog();
        a.sound();


        StringCamparison sc = new StringCamparison();
        sc.compareString();
    }
}


