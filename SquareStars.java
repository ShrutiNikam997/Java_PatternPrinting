import java.util.*;

class StarsSquare {
    void Logics(int number) {
        int rows;
        int columns;
        for (rows = 0; rows < number; rows++) {
            for (columns = 0; columns < number; columns++) {
                System.out.print("*");
            }
            System.out.println("");
        }

    }
}

public class SquareStars {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number :");
        int num = sc.nextInt();

        StarsSquare obj = new StarsSquare();
        obj.Logics(num);
        sc.close();
    }
}