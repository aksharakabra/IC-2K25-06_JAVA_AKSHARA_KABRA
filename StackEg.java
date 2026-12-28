//stack implementation
class Stack{
private int stck[]= new int[10];
private int top;
Stack(){
top = -1;
}
void push(int item){
if(top==9)
System.out.println("Stack is full");
else
stck[++top]= item;
}
int pop(){
if(top==-1){
System.out.println("Stack underflow");
return 0;
}
else
return(stck[top--]);
}
}
class StackEg{
public static void main(String args[]){
Stack s1 =new Stack();
Stack s2 =new Stack();
for(int i=0; i<10; i++){
s1.push(i);
s2.push(i+1);
}
for(int i=0; i<10; i++){
System.out.println(s1.pop());
System.out.println(s2.pop());
}
}
}


// output->
// javac StackEg.java
  
// java StackEg
// 9
// 10
// 8
// 9
// 7
// 8
// 6
// 7
// 5
// 6
// 4
// 5
// 3
// 4
// 2
// 3
// 1
// 2
// 0
// 1
