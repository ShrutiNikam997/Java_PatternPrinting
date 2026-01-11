import java.util.*;

class InrightAngleTri {
    void Logics(int number) {
        int rows;
        int columns;
        for (rows = 0; rows < number; rows++) {
            for (columns = 0; columns < number; columns++) {

                if (rows <= columns) {
                    System.out.print("*");
                }
            }
            System.out.println(" ");

        }
    }
}

public class InvertedRightAngleTriangle {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number :");
        int num = sc.nextInt();

        InrightAngleTri obj = new InrightAngleTri();
        obj.Logics(num);
        sc.close();
    }
}