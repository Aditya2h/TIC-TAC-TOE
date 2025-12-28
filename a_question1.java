import java.util.Scanner;

public class a_question1{
  public static void main(String[] args) {
    readNum();
    multiTable();
  }
  public static int readNum(){
    Scanner input = new Scanner(System.in);
    System.out.println("Enter a Number to get its multipicatible ....");
    System.out.print("Enter the number : ");
    int num = input.nextInt();
    return num;
  }

  public static void multiTable(){
    int i=1;
    while(i<=10){
      int oper=readNum()*i;
      System.out.print(readNum());
      System.out.print("*");
      System.out.print(i);
      System.out.print( "=" +oper);
      ++i;
    } 
  }
}