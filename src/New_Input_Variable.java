import java.util.Scanner;

public class New_Input_Variable {
    public static void main(String[] args) {
        System.out.println("New_Input_Variable");

        Scanner new_Scanner = new Scanner(System.in);
        System.out.print("Enter First Nymber");

        int a = new_Scanner .nextInt();
        System.out.print("Enter Second Nymber");
        int b = new_Scanner .nextInt();
        System.out.print(a +b);
    }
}
