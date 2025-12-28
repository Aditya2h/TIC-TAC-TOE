import java.util.Scanner;

public class ticTactoe {
    //defining matrix for tic tac toe
    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    char[][] arr = new char[3][3];
    
    System.out.println("WELCOME TO GAME TIC TAC TOE !!");
    //displaying initial tic tac toe(matrix)
    System.out.println("Initial 3x3 Matrix:");
          for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                System.out.print(arr[r][c]+" ");
               }
                System.out.println();
               }


        //selection player
        System.out.println("Choose X or O !! ");
        System.out.print("PLAYER 1 : ");
        char choose1 = input.next().charAt(0);
        System.out.print("PLAYER 2 : ");
        char choose2 = input.next().charAt(0);

        int move=1;
        while(move<=9){
      
      //ab printing ki kon chlega
        int player = move%2;
        if(player==0){
          System.out.println("Player 2 Your Turn ...put "+choose2);
        }else{
          System.out.println("Player 1 Your Turn...put "+choose1);
        }
    
        //ab taking input
        System.out.print("Enter the row index (0-2) : ");
        int r = input.nextInt();
        System.out.print("Enter The column index(0-2) : ");
        int c = input.nextInt();
        
        //taking uss i,j postion par value
        if(player==0){
          System.out.print("Enter  "+ choose2 );
          System.out.print(" : ");
        }else{
          System.out.print("Enter  "+ choose1);
          System.out.print(" : ");
        }
         char value= input.next().charAt(0);
       
        
        //array ko value dena condition check krna imp hai
         if(r>=0 && r<=2 && c>=0 && c<=2){
          arr[r][c]=value;
        }else{
          System.out.println("Invalid position ");
        }

        // displaying the updated array
        for(int i=0;i<3;i++){
          for(int j=0;j<3;j++){
           System.out.print(arr[i][j]+" ");
          }
          System.out.println();
        }
        // checking who won , CHECK WITH 
        int check=1;
        
        for(int i=0;i<3;i++){
          if((arr[i][0]=='X' ||arr[i][0]=='O') && arr[i][0]==arr[i][1] && arr[i][1]==arr[i][2] ){
            check=check+1;           
            System.out.println("WINNER IS PLAYER WHO CHOOSE "+arr[i][0]);          
          }          
          }

          //CHECK FOR COULUMS
          for(int j=0;j<3;j++){
          if((arr[0][j]=='X' ||arr[0][j]=='O') && arr[0][j]==arr[1][j] && arr[1][j]==arr[2][j] ){
            check=check+1;           
            System.out.println("WINNER IS PLAYER WHO CHOOSE "+arr[0][j]);          
          }          
        }
        //CHECK FOR DIAGONALS
        if((arr[0][0]=='X' || arr[0][0]=='O') && arr[0][0]==arr[1][1] && arr[1][1]==arr[2][2]){
          check=check+1;           
            System.out.println("WINNER IS PLAYER WHO CHOOSE "+arr[0][0]);
        }

        //check reverse daigonal 
        if((arr[0][2]=='X' || arr[0][2]=='O') && arr[0][2]==arr[1][1] && arr[1][1]==arr[2][0]){
          check=check+1;           
            System.out.println("WINNER IS PLAYER WHO CHOOSE "+arr[0][2]);
        }
          move = move +1;
          if(check==2){
            return;
          }

          
          }
          System.out.println("GAME IS DRAW");
        }
       
      }

  
 

