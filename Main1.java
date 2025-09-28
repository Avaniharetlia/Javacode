import java.util.Scanner;
import java.lang.String;
import java.io.*;

class Main1{
    public static void main(String...args){
      Scanner sc=new Scanner(System.in);
      System.out.println("Enter sentence:");
      String str=sc.nextLine();
      System.out.println(str.toUpperCase());
      String[] count= str.trim().split("\\s");
      System.out.println(count.length);
      String orString = str;
      StringBuilder sb = new StringBuilder(orString);
      System.out.println(sb.reverse());
    }
}
