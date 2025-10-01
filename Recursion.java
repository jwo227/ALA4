import java.util.Scanner;

/**
 * @author Jure Okene
 * Part 1 of ALA4; Questions 1 and 2
 */
public class Recursion {

    /**
     * Recursive method
     * @param str
     * @param c
     * @return 0 if str.length() == 0
     * @return 1 + count(str.substring(1), c) if str.charAt(0) == 0
     * @return count(str.substring(1), c) if the string exist and the first character is c
     */

    public static int count(String str, char c) {
        //loop to look at each index
        //return should continue function
        //base case: str runs out of char, returns 0
        //must update SOMETHING whenever recursive method is called
        //int i = 0;
        if(str.length() == 0) {
            return 0;
        } 
        if(str.charAt(0) == c) {
            return 1 + count(str.substring(1) ,c); 
        } else {
            return count(str.substring(1), c); //don't add 1
        }
        
    }

    /**
     * Main method
     * @param args
     */
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter a String: ");
        String str = scan.nextLine();
        System.out.println("Enter a char: ");
        char c = scan.nextLine().charAt(0);
        System.out.println(c + " appears " + count(str, c) + " times in \"" + str + "\"");
        scan.close();
    }

    /**
     * Another Recursive Method
     * @param s
     */
    public static void permutations(String s) {
        permutations(" ",s);
    }

    /**
     * Void Helper Method
     * @param s1
     * @param s2
     */
    public static void permutations(String s1, String s2) {
        if(s2.length() == 0) {
            System.out.print(s1);
        } else {
            for(int i = 0; i < s2.length(); i++) {
                permutations(s1 + s2.charAt(i), s2.substring(0,1) + s2.substring((i + 2), s2.length()));
                
            }
        }
      
    }

}