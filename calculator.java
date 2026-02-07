public class Calculator {

    // Method to add two integers
    public int add(int a, int b) {
        return a + b;
    }

    // Method to multiply two integers
    public int multiply(int a, int b) {
        return a * b;
    }

    // Method to square an integer
    public int square(int n) {
        return n * n;
    }

    public static void main(String[] args) {
        Calculator calc = new Calculator();

        // Expression 1: (3 * 4 + 5 * 7)^2
        int part1 = calc.multiply(3, 4);             
		int part2 = calc.multiply(5, 7);      
        int sum1 = calc.add(part1, part2);    
        int result1 = calc.square(sum1);      

        // Expression 2: (4 + 7)^2 + (8 + 3)^2
        int sq1 = calc.square(calc.add(4, 7)); 
        int sq2 = calc.square(calc.add(8, 3)); 
        int result2 = calc.add(sq1, sq2);      

        // Output results
        System.out.println("Result of (3 * 4 + 5 * 7)^2: " + result1);
        System.out.println("Result of (4 + 7)^2 + (8 + 3)^2: " + result2);
    }
}
