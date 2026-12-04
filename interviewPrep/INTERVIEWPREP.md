# &nbsp; &emsp; Java Interview Preparation series 


## 1. Strings in Java 

### 1.a. String Literal vs String Object vs String Immutability
<pre>
Double equals(==) checks if two variables point to the same object in memory. <br>
equals() checks if two obejcts have the same content. <br>
</pre>

#### ```String literal``` <br>
String s1 = "Java"; <br>
String s2 = "Java"; <br>
System.out.println(s1 == s2); // true because both variables point/refer to the same string literal in the string pool <br>
System.out.println(s1.equals(s2)); // true because both strings have the same content <br>

#### ```String objects```
String s3 = new String("Java"); <br>
String s4 = new String("Java"); <br>
System.out.println(s3 == s4);   // false because both are different objects in memory <br>
System.out.println(s3.equals(s4));  // true because both strings have the same content <br>

#### ```String immutability```
// When we change the value of s5, it creates a new string object <br>
// in memory and assigns it to s5. So, s5 points to that new String object in memory <br>
String s5 = "Java"; <br>
s5 = "Python"; <br>
System.out.println(s5); // Python <br>


<hr>