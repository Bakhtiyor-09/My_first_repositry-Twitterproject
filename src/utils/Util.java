package utils;

import java.util.Scanner;

public class Util {
    public  static int userId=10;
    public  static int currentUserId;
    public  static int postId=100;


   static Scanner scannerNum=new Scanner(System.in);
  static   Scanner scannerStr=new Scanner(System.in);

    public static String  getStr(String text){
        System.out.print(text + ": ");
        return scannerStr.nextLine();
    }

    public static int getNum(String text){
        System.out.print(text + ": ");
       return scannerNum.nextInt();
    }

}
