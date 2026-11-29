package basics;
import java.util.*;
// creating user defined array example Student

class Check {
    public String Checker(String q) throws Exception {
        if (q == null || q.trim().isEmpty() || !q.trim().matches("[a-zA-Z ]+")) {
        //if (q.getClass() == String.class  && q.trim().isEmpty()) {  ye wali line isliye nhi chalegi kyuki niche jo nextLine araha hai wo hameha string hi return karta hai
            throw new Exception("please enter valid name");
        }
        return q;
    }
}

class Student {
    String a;
    String b;

    public Student(String a, String b) // Constructor hai ye same class name wala
    {
        this.a = a;
        this.b = b;
    }

    @Override
    public String toString() {
        return "Name: " + b + ", Roll No: " + a;
    }
}

public class Array {
    static String abc; // static kiya taaki main method mein directly use ho sake

    public static void main(String[] args) {
        Check obj = new Check();

        Scanner o = new Scanner(System.in);

        System.out.println("enter the total number of student details that you are going to enter : ");

        int size = o.nextInt();
        o.nextLine();

        Student[] arr = new Student[size]; // this is called creating our own user defined data type like using student instead of string or int

        for (int i = 0; i < arr.length; i++) // ye loop input le raha hai
        {
            // ye input loop ke through user defined data type wali array me input lene ka logic hai
            try {
                System.out.print("enter name : ");
                String tempName = o.nextLine();
                abc = obj.Checker(tempName); // Checker method call kiya
            } catch (Exception e) {
                System.out.println(e.getMessage()); // error message print kiya
                abc = "";
            }

            System.out.print("enter roll no : ");
            String abcd = o.nextLine();
            // o.nextLine();
            arr[i] = new Student(abcd, abc);
        }
        for (int i = 0; i < arr.length; i++) // ye output
        {
            // ye print ka logic hai
            System.out.println(arr[i]);
        }
        o.close();
    }
}
