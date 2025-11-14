package edu.pnu.badcalc;

import java.util.*;

public class App {

    public static void main(String[] args) {
        Calculator calc = new Calculator();
    Scanner scan = new Scanner(System.in);

        System.out.println("welcome tp simple calculator ");
        
        boolean running = true;
        while (running) {
            System.out.println("Enter expression  or quit to exite ");
            String line = scan.nextLine();
            
            if (line.equalsIgnoreCase("quit")){
                running = false;
                continue;
            }
            try {
                System.out.println("= " + calc.parseAndCompute(line));
            } catch (Exception e) {
                System.out.println("Error :"+e.getMessage());
            }
        }
        scan.close();
        System.out.println("Calculator closed \n Goodbye :)");
    }
}