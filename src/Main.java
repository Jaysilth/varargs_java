
public class Main {

    public static void main(String[] args){

        // varargs (variable arguments) allow a method to accept
        // any number of arguments of the same type.
        // Java stores these arguments in an array automatically.

        // Example usage of the average method
        System.out.println(average(1, 2, 3));
    }

    /*
     * This method adds any number of integers together.
     * It is commented out for now because it is not being used.
     */
    /*
    static int add(int... numbers){
        int sum = 0;

        // Loop through each number and add it to sum
        for (int number : numbers) {
            sum += number;
        }

        return sum;
    }
    */

    // This method calculates the average of numbers passed to it
    static double average(double... numbers){

        double sum = 0;

        // If no numbers are provided, return 0 to avoid division by zero
        if (numbers.length == 0){
            return 0;
        }

        // Add all numbers together
        for (double number : numbers){
            sum += number;
        }

        // Return the average value
        return sum / numbers.length;
    }
}
