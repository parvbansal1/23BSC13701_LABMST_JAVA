// Examples of Runtime and Compile Time Exceptions

import java.io.*;

public class Excep {
  public static void main(String[] args) {

    try {
      int a = 10;
      int b = 0;

      System.out.println("Runtime Exception Example:");
      int result = a / b; // Causes ArithmeticException at runtime
      System.out.println("Result: " + result);

    } catch (ArithmeticException e) {
      System.out.println("Runtime Exception Caught: " + e);
    }

    try {
      System.out.println("Compile-Time Exception Example:");
      FileReader fr = new FileReader("abc.txt"); // Checked Exception FileNotFoundException
      int data = fr.read();
      System.out.println("File Data: " + data);

    } catch (IOException e) {
      System.out.println("Compile-Time Exception Caught: " + e);
    }
  }
}
