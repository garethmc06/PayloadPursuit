// Assigned Variant: A (student ID B01023520 ends in 0)
package app;

import ui.InputHelper;
import engine.Match;


public class PayloadPursuit {
    public static void main(String[] args){

        //Set up rules and input
        RuleConfig config = RuleConfig.variantA();
        InputHelper input = new InputHelper();

        //Welcome UI
        System.out.println("Welcome to Payload pursuit! (" + config.getVariantName() + ")");
        System.out.println("---Enter the 2 Competitor Names---");

        //Read Player names
        String p1 = input.readName("Player 1 name: ");
        String p2 = input.readName("Player 2 name: ");

        //While loop to ensure names are different
        while(p2.equalsIgnoreCase(p1)) {
            System.out.println("Names must be different");
            p2 = input.readName("Player 2 name: ");
        }

        new Match(p1,p2,config,input).play();
    }
}