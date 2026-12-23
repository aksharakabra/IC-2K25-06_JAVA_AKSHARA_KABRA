// calculating volume
class Box{
int height;
int width;
int depth;
void volume(){
int v= height*width*depth ;
System.out.println("VOLUME = " +v);
} 
}
class Demo{
public static void main(String args[]){
Box b1= new Box();
b1.height =10;
b1.depth = 15;
b1.width = 20;
b1.volume();
}
}


// output->
//  javac Demo.java

// java Demo
// VOLUME = 3000
