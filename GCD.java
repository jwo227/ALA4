import java.util.Random;
public class GCD {
    /**
     * Variables for the 2 numbers 
     */
    private int m;
    private int n;

    /**
     * Default constructor
     */
    public GCD() {
        this.m = 0;
        this.n = 0;
    }

    /**
     * Constructor with param
     * @param m
     * @param n
     */
    public GCD(int m, int n) {
        this.m = m;
        this.n = n;
    }
    
    /**
     * 
     * @param m
     * @param n
     * @return divisor
     * Big O notation:
     * Time(n) = (n-2) * constant time ~ O(n)
     * ~ O(n) helps find the upper bound and ignores the constant because it has no significance to the upper bound
     * This function is linear because both the constant time and iteration statement are ignored, and only the O(n) notation is recognized
     * Like with regular math functions, the variable with the highest power or most influence takes over the equation
     * Time(n): time complexity
     * (n-2): number of iterations
     * constant time: other operations occuring within the for loop that are not dependent of the conditional
     *
     */

    public static int gcd_1(int m, int n){
   	    int divisor = 1;
   	    for(int i=2; i<m && i<n; i++){ //n-2 iterations
            //the number of iterations come from the fact that the initial value is 2 and the conditional value that stops the loop is n
    	    if(m%i == 0 && n%i == 0)
        	    divisor = i;
    	    }
        return divisor; //does not depend on the value of n
    }
   
    
    /**
     * @param m
     * @param n
     * @return divisor
     * worst case: goes from n to 1 because that means more work is required to complete a task
     * best case: breaks at first iteration; less work
     * Time(n) = n * constant time ~ O(n)
     * n is not expressed thhe same way as the first Big O notation because there is no way to know the concrete number of iterations due to the break statement
     */
    long startTime2 = System.nanoTime();
    public static int gcd_2(int m, int n){
        int divisor = 1;//dividing number that returns an int of a quotient
        for(int i=n; i>=1; i--){ //iteration from n to 1
    	   if(m%i == 0 && n%i == 0){ //checks if each integer divided by i returns an int rather than another value
        	    divisor = i; 
        	    break; //can break before the iterations are complete
     	   }
        }
        return divisor;
    }
  

    /**
     * Big-O notation: Time(n) = (n/2) * constant time ~ O(n)
     * This program is faster 
     * worst case: n/2 times 
     * subtraction gives the difference from the intial iteration value and final (conditional) iteration value
     * @param m
     * @param n
     * @return divisor
     */
    long startTime3 = System.nanoTime();
    public static int gcd_3(int m, int n) {
  	    int divisor = 1;
  	    if(m%n == 0) 
    		return n;
  	    for(int i = n/2; i >= 1; i--){ //
     		if(m%i == 0 && n%i == 0){
        		divisor=i; 
        		break;
      	    }
  	    }
  	    return divisor;
    }
  

    /**
     * Recursive algorithm; this algorithm iterates by itself
     * by returning its own function, it repeats the operations
     * and keeps going until the base case is met
     * Big O notation: Time(n) = logn * constant time ~ O(logn)
     * the growth rate is a logn because the algorithm repeatedly decreases by the modulus of the two int
     * input size is the amount of data an algorith receives to perform its operations
     * we only know that it will iterate until the base case is true
     * constant time is the if statement because it is the base case and
     * does not rely on the iterations
     * most efficient: grow function is always smaller than linear functions
     * @param m
     * @param n
     * @return n(divisor)
     */
    
    public static int gcd_4(int m, int n){ //n is the divisor
        if(m%n == 0) 
    	    return n;
        else
    	    return gcd_4(n, m%n); //if n is 28 and m is 8, n would be changed to the divisor, and m would be the value of the modulus operation from the if statement
    } //the task for this method is perfect for recursive since it will always have a value to return
    

     /**
     * with the static method, we wouldn't have to make an object based on GCD class to call this method in another class
     * calls method directly
     * @return randomInt
     */
    public static int generateRandNum() {
        Random rand = new Random();
        int randomInt = rand.nextInt(1000001);
        return randomInt;
    }


    public static void main(String[] args) {
        System.out.printf("%-10s\t%-10s\t%-10s\t%-10s\t%-10s\t%-10s\n", "Number 1", "Number 2", "gcd_1", "gcd_2", "gcd_3", "gcd_4"); //FIXME: runtime error due to format specifier
        //FIXED: mixing headers with format specifiers is prone for errors
        for(int i = 0; i < 20; i++) { //uses 20 pairs of numbers with each method to compare the execution time of each
            int number1 = generateRandNum(); //random numbers
            int number2 = generateRandNum();
            //check if number 2 is greater than number1
            if(number2 > number1) {
                int temp = number1;
                number1 = number2;
                number2 = temp;
            }

            long start = System.nanoTime(); //returns the actual time it took to execute
            gcd_1(number1, number2);
            long end = System.nanoTime(); //returns finished time
            long estimatedTime1 = end - start;

            start = System.nanoTime();
            gcd_2(number1, number2);
            end = System.nanoTime();
            long estimatedTime2 = end - start;

            start = System.nanoTime();
            gcd_3(number1, number2);
            end = System.nanoTime();
            long estimatedTime3 = end - start;

            start = System.nanoTime();
            gcd_4(number1, number2);
            end = System.nanoTime();
            long estimatedTime4 = end - start;

            
            System.out.printf("%-10d\t%-10d\t%-10d\t%-10d\t%-10d\t%-10d\n", 
                              number1, number2, estimatedTime1, estimatedTime2, estimatedTime3, estimatedTime4);
        }
    }

}