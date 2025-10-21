import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scan= new Scanner(System.in);
        int i=0;

//      1-  Write a Java program that accept three numbers from the user and print the largest number .
        System.out.println("enter number 1: ");
        int num1=scan.nextInt();

        System.out.println("enter number 2: ");
        int num2=scan.nextInt();

        System.out.println("enter number 3: ");
        int num3=scan.nextInt();

        if(num1 > num2 && num1 > num3){
            System.out.println("the largest number is: "+ num1);

        }else if(num2 > num1 && num2> num3){
            System.out.println("the largest number is: "+ num2);
        }else {
            System.out.println("the largest number is: "+ num3);
        }


//
//       2-  Write a Java program that accept a String and a number from the user,then print the character in the given index .

        System.out.println("Enter a String: ");
        String word= scan.nextLine();

        System.out.println("Enter index number: ");
        int indexNum=scan.nextInt();
        scan.nextLine();
        System.out.println(word.charAt(indexNum));





//      3-  Write a program to enter the numbers till the user wants and at the end it should display the sum entered .


        System.out.println("how many numbers you want to enter? ");
        int size=scan.nextInt();
        int sum=0;

        for (i=0;i<size;i++){
            System.out.println("enter number: ");
            if(scan.hasNextLine()){
                scan.nextInt();
            }
            sum++;
        }
        System.out.println(" "+sum);

//
//      4-  Write a Java program to find positive and negative numbers of a given array:
//
//        -  Original Array:
//      [10, -21 , 30, 31, -25]
//        -  Expected Output:
//        10  is a positive number
//        -21 is a negative number
//        30 is a positive number
//        31 is a positive number
//        -25 is a negative number

        int[] numbers={10,-21,30,31,-25};

        for (i=0;i<numbers.length;i++){
            if(numbers[i]>0){
                System.out.println(numbers[i]+ " is a positive number");

            }else if(numbers[i]<0){
                System.out.println(numbers[i]+ " is a negative number");

            }else {
                System.out.println("invalid");
            }

        }


//
//        5-Write a Java program to find a shortest word of a given array:
//        - Original Array:
//    [“Tuwaiq”, “Bootcamp” , “Student”,”JAVA”]
//        - Expected Output:
//        JAVA

        String[] names={"Tuwaiq", "Bootcamp" , "Student","JAVA"};

        int word1= names[0].length();
        int word2= names[1].length();
        int word3= names[2].length();
        int word4= names[3].length();

        if(word1< word2 && word1< word3 && word1 < word4){
            System.out.println(names[0]);
        } else if (word2< word1 && word2< word3 && word2 < word4) {
            System.out.println(names[1]);

        }else if (word3< word1 && word3< word2 && word3 < word4){
            System.out.println(names[2]);

        }else if (word4< word1 && word4< word2 && word4 < word3) {
            System.out.println(names[3]);
        }


    }
}