package ui;

import java.util.Scanner;

// Input helper reprompts on a bad input instead of crashing.
// This way of using input also gets rid of the nextLine bug etc.
public class InputHelper {
    private final Scanner scan = new Scanner(System.in);

    public int readInt(String prompt, int min, int max){
        while(true){
            System.out.print(prompt);
            String line = scan.nextLine().trim();
            try{
                int value = Integer.parseInt(line);
                if(value >= min && value <= max){
                    return value;
                }else{
                    System.out.println("Enter a number between " + min + " and " + max + ".");
                }
            }catch(NumberFormatException e){
                System.out.println("Please enter a whole number. ");
            }
        }
    }

    public String readName(String prompt){
        while(true){
            System.out.print(prompt);
            String line = scan.nextLine().trim();
            if(line.isEmpty()){
                System.out.println("Name cannot be blank");
            }else{
                return line;
            }
        }

    }

}
