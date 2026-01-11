import java.util.*;

class RightAlignTri {
    void Logics(int Rows, int Columns) {

        for (int i = 0; i < Rows; i++) {

            // print spaces
            for (int j = 0; j < Columns - i - 1; j++) {
                System.out.print(" ");
            }

            // print stars
            for (int k = 0; k <= i; k++) {
                System.out.print("*");
            }

            System.out.println();
        }
    }
}

public class RightAlignedTriangle {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the no.of rows :");
        int rows = sc.nextInt();

        System.out.println("Enter the no.of column");
        int col = sc.nextInt();

        RightAlignTri obj = new RightAlignTri();
        obj.Logics(rows, col);
        sc.close();
    }
}