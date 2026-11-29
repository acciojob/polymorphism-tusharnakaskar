
package com.driver;

public class Main {

    // Product class inside Main class
    static class Product {

        // Method 1: Two integer parameters
        public int product(int x, int y) {
            return x * y;
        }

        // Method 2: Three integer parameters
        public int product(int x, int y, int z) {
            return x * y * z;
        }

        // Method 3: Two double parameters
        public double product(double x, double y) {
            return x * y;
        }
    }

    public static void main(String[] args) {

        // Creating Product object
        Product p = new Product();

        // Calling first method
        System.out.println(p.product(2, 3));

        // Calling second method
        System.out.println(p.product(2, 3, 4));

        // Calling third method
        System.out.println(p.product(2.5, 3.5));
    }
}
