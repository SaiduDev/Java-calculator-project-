import java.util.*;

public class Mycalculator {
    public static void main(String[ ] args){
        Scanner myObj = new Scanner(System.in);
        LinkedList<Integer> answers = new LinkedList<>();
     try{
         System.out.println("       Basic Calculator".toUpperCase()); 
         System.out.println("-_-_-_-_-_-_-_-_-_-_-_-_-_-_");
         while(true){
         System.out.print("enter num1: ");
         int num1 = myObj.nextInt();
         System.out.print("enter operator: ");
         char operator = myObj.next().charAt(0);
         System.out.print("enter num2: ");
         int num2 = myObj.nextInt();
         
         System.out.println();
         
         switch(operator){
             case '+':
             System.out.println(num1+num2);
             int sum = num1+ num2;
             answers.add(sum);
             break;
             case '-':
             System.out.println(num1-num2);
             break;
             case '*':
             System.out.println(num1*num2);
             break;
             case '÷':
             System.out.println(num1/num2);
             break;
             case '%':
             System.out.println(num1%num2);
             break;
             
             default:
             System.out.println("invalid operator !!!!!");
         }
             System.out.println("-_-_-_-_-_-_-_-_-_-_-_-_-_-_");
             
         }
     }catch(Exception e){
         System.out.println("\n Error!!!!!!\nSomething went wrong");
         
     }finally{
         System.out.println("refresh and try again");
     }
           
    }
}