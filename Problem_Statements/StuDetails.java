//Writa programme to  create students class and it should have 5 instance variables (roll_no, name, and 3 subject markers) & one method to calculate the sum of all 3 
//marks then calculate its percentage and display it. Initialize student details by paameterize constructor. create 3 students.
class Students {
    int roll;
    String name;
    double mark1, mark2, mark3;

    Students(int r, String n, double a, double b, double c) {
        roll = r;
        name = n;
        mark1 = a;
        mark2 = b;
        mark3 = c;
    }

    void calculate() {
        double sum, result;
        sum = mark1 + mark2 + mark3;
        result = sum / 3;
        System.out.println("the sum of three subject marks are " + sum);
        System.out.println("the result of three subjects are " + result);
    }
}

class StuDetails {
    public static void main(String args[]) {
        Students s1 = new Students(10, "AMAN", 44.76, 67.09, 89.33);
        Students s2 = new Students(19, "ARMAN", 47.76, 97.09, 43.33);
        Students s3 = new Students(17, "RAMA", 94.76, 55.09, 99.13);
        s1.calculate();
        s2.calculate();
        s3.calculate();
    }


//   output->
//   javac StuDetails.java

//   java StuDetails
// the sum of three subject marks are 201.18
// the result of three subjects are 67.06
// the sum of three subject marks are 188.18
// the result of three subjects are 62.72666666666667
// the sum of three subject marks are 248.98000000000002
// the result of three subjects are 82.99333333333334
// }
