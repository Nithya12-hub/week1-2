package level2;

import java.util.Scanner;

public class SquareSide {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        float perimeter;

        System.out.print("Enter the perimeter of the square: ");
        perimeter = sc.nextFloat();

        float side = perimeter / 4;

        System.out.println("The length of the side is " + side +
                " whose perimeter is " + perimeter);
                sc.close();
    }
}