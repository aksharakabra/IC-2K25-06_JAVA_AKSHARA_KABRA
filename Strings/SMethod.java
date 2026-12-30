//simple methods of strings
class SMethod {
    public static void main(String args[]) {
        String s1 = "Hello";
        String s2 = "World";
        int len = s1.length() + s2.length();
        System.out.println("Length of the string is: " + len);
        System.out.println("Character at index 2 is: " + s1.charAt(2));
        String s3 = "four = " + 2 + 2;
        String s4 = "four = " + (2 + 2);
        System.out.println(s3);
        System.out.println(s4);
        char[] target = new char[3];
        s1.getChars(1, 4, target, 0);
        System.out.println("Characters from index 1 to 3: " + new String(target));
        String s5 = s1.concat(s2);
        System.out.println("Concatenated string: " + s5);
    }
}


// output->
//   javac SMethod.java

// java SMethod
// Length of the string is: 10
// Character at index 2 is: l
// four = 22
// four = 4
// Characters from index 1 to 3: ell
// Concatenated string: HelloWorld
  
