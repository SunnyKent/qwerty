import java.util.Scanner;
public class MyProgram
{
    static Scanner input  = new Scanner(System.in);
    public static void main(String[] args)
    {
        /*/programmer: sunny lin
        *updated date:/12/2025
        *Topic:making riddle
        /*/
        //make the title an ask for a number
        System.out.println("Riddle Producer");
        
        start();
        
    }
    public static void firstRiddle(){
        System.out.println("Do you know? According to research, 100% people like CS! Why?");
        //question
        String answer = input.nextLine();
        //get answer
        if(answer.contains("all people that like CS")||answer.contains("all people who like CS")){
            //decide if it is correct
            System.out.println("Yes, you got it correct! You are a genious!");
        }else{
            //then it wll be wrong if not correct
            System.out.println("Sorry, you got it wrong. The answer is all people in the reasearch are choosen on purpose to only people who like CS. Restart the code to try again!");
        }
    }
    public static void secondRiddle(){
        System.out.println("Do you know? Lehman like to eat! Why?");
        //question
        String answer = input.nextLine();
        //get answer
        if(answer.contains("he likes to eat")||answer.contains("because so")){
            System.out.println("Yes, you got it correct! You are a genious!");
        }else{
            System.out.println("Sorry, you got it wrong. The answer is because he likes to eat, so he likes to eat.");
        }
    }
    public static void thirdRiddle(){
        System.out.println("It has keys, but no locks. It has space, but no room. You can enter, but can't go inside. What is it?");
        //question
        String answer = input.nextLine();
        //get answer
        if(answer.contains("keyboard")){
            System.out.println("Yes, you got it correct! You are a genious!");
        }else{
            System.out.println("Sorry, you got it wrong. The answer is a keyboard.");
        }
    }
    //What word is always spelled incorrectly?
    public static void forthRiddle(){
        //question got from internet
        System.out.println("What word is always spelled incorrectly?");
        String answer = input.nextLine();
        //get answer
        if(answer.contains("itself")||answer.contains("incorrect")){
            System.out.println("Yes, you got it correct! You are a genious!");
        }else{
            System.out.println("Sorry, you got it wrong. The answer is keyboard.");
        }
    }
    public static void fifthRiddle(){
        //question got from internet
        System.out.println("What has legs but cannot walk?");
        String answer = input.nextLine();
        //get answer
        if(answer.contains("table")||answer.contains("chair")){
            System.out.println("Yes, you got it correct! You are a genious!");
        }else{
            System.out.println("Sorry, you got it wrong.The answer is a table.");
        }
    }
    public static void start(){
        System.out.print("\nChoose a number:");
        int number = input.nextInt();
        input.nextLine();
        //if the number is 1, then triggers the first method
        if(number==1){
            firstRiddle();
        }
        else if(number == 2){
            secondRiddle();
        }
        else if(number == 3){
            thirdRiddle();
        }
        else if(number == 4){
            forthRiddle();
        }
        else if(number == 5){
            fifthRiddle();
        }
        
        System.out.print("\nWould you like to try again?");
        String respond=input.nextLine();
        if(YesOrNo(respond)){
            start();
        }
        
    }
    public static boolean YesOrNo(String respond){
        if(respond.contains("Yes")||respond.contains("yes")||respond.contains("Yeah")||respond.contains("yeah")){
            return true;
        }
        return false;
    }
}