// Method overloading
class DemoOverload{
void test(){
System.out.println("NO PARAMETERS!");
}
void test(int a){
System.out.println("a= "+a);
}
void test(int a, int b){
System.out.println("a and b = "+a+ " "+b);
}
double test(double a){
System.out.println("double a = "+a);
return(a*a);
}
}
class Overload{
public static void main(String args[]){
DemoOverload o1 = new DemoOverload();
double result;
o1.test();
o1.test(20);
o1.test(10, 20);
result  = o1.test(10.88);
System.out.println("result = "+result);
}
}


// output->
// javac Overload.java

// java Overload
// NO PARAMETERS!
// a= 20
// a and b = 10 20
// double a = 10.88
// result = 118.37440000000002
