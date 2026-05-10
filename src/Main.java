import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

            Scanner scanner = new Scanner(System.in);

            // Nhập mật khẩu
            System.out.print("Nhập mật khẩu: ");
            String password = scanner.nextLine();

            /*
             * Điều kiện:
             * - Ít nhất 8 ký tự
             * - Có ít nhất 1 chữ hoa
             * - Có ít nhất 1 chữ thường
             * - Có ít nhất 1 số
             * - Có ít nhất 1 ký tự đặc biệt
             */

            String regex =
                    "^(?=.*[a-z])" +      // ít nhất 1 chữ thường
                            "(?=.*[A-Z])" +       // ít nhất 1 chữ hoa
                            "(?=.*\\d)" +         // ít nhất 1 chữ số
                            "(?=.*[@#$!%])" +     // ít nhất 1 ký tự đặc biệt
                            ".{8,}$";             // tối thiểu 8 ký tự

            // Kiểm tra mật khẩu
            if (password.matches(regex)) {
                System.out.println("Mật khẩu hợp lệ");
            } else {
                System.out.println("Mật khẩu không hợp lệ");
            }

            scanner.close();
        }
}