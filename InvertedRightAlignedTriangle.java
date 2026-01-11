import java.util.*;

class InRightAlignTri {
    void Logics(int Rows, int Columns) {

        for (int i = 0; i < Rows; i++) {
            for (int j = 0; j < Columns; j++) {

                if (i >= j) {
                    System.out.print(" ");
                } else {
                    System.out.print("*");
                }
            }

            System.out.println();
        }
    }
}

public class InvertedRightAlignedTriangle {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the no.of rows :");
        int rows = sc.nextInt();

        System.out.println("Enter the no.of column");
        int col = sc.nextInt();

        InRightAlignTri obj = new InRightAlignTri();
        obj.Logics(rows, col);
        sc.close();
    }
}