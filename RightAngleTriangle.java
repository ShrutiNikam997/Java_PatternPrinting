import java.util.*;

class rightAngleTri {
    void Logics(int number) {
        int rows;
        int columns;
        for (rows = 0; rows < number; rows++) {
            for (columns = 0; columns < number; columns++) {

                if (rows >= columns) {
                    System.out.print("*");
                }
            }
            System.out.println(" ");

        }
    }
}

public class RightAngleTriangle {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number :");
        int num = sc.nextInt();

        rightAngleTri obj = new rightAngleTri();
        obj.Logics(num);
        sc.close();
    }
}