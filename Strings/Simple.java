//simple string object making and displaying 
class Simple {
    public static void main(String[] args) {
        String s1 = new String();
        String s2 = new String("Hello");
        String s3 = new String(s2);
        // String s4;
        String s5 = "Hello, World";
        String s6;
        s6 = s2;
        char[] ch = { 'a', 'b', 'c', 'd' };
        String s7 = new String(ch);
        String s8 = new String(ch, 1, 2);
        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
        // System.out.println(s4);
        System.out.println(s5);
        System.out.println(s6);
        System.out.println(s7);
        System.out.println(s8);
    }
}

// output->
//   javac Simple.java

//   java Simple

// Hello
// Hello
// Hello, World
// Hello
// abcd
// bc
