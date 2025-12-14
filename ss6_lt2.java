package ss6;

import javax.xml.transform.sax.SAXSource;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ss6_lt2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = "" ;
        String email = "";
        String phone = "";
        String password = "";
        do {
            System.out.println("***********QUẢN LÝ NGƯỜI DÙNG**********");
            System.out.println("1. Nhập thông tin người dùng");
            System.out.println("2. Chuẩn hóa họ tên");
            System.out.println("3. Kiểm tra email hợp lệ");
            System.out.println("4. Kiểm tra số điện thoại hợp lệ");
            System.out.println("5. Kiểm tra mật khẩu hợp lệ");
            System.out.println("6. Thoát");
            System.out.println("Lựa chọn của bạn: ");
            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    System.out.println("Nhập tên nguười dùng: ");
                    name = sc.nextLine();
                    System.out.println("Nhập email nguười dùng: ");
                    email = sc.nextLine();
                    System.out.println("Nhập số điện thoại: ");
                    phone = sc.nextLine();
                    System.out.println("Nhập mật khẩu: ");
                    password = sc.nextLine();
                    break;
                case 2:
                    System.out.println("Chuẩn hóa họ tên");
                    //xóa khoảng trắng
                    String result = checkName(name);
                    name = result;
                    System.out.println("Họ và tên sau khi chuẩn hóa: " + result);
                    break;
                case 3:
                    System.out.println("Kiểm tra email");
                    String email_result = checkEmail(email);
                    System.out.println(email_result);
                    break;
                case 4:
                    System.out.println("Kiểm tra số điện thoại");
                    String phone_Regex = "(090|091|098|035)\\d{9}";
                    if(Pattern.matches(phone_Regex, phone)){
                        System.out.println("Sdt hợp lệ");
                    } else {
                        System.out.println("Sdt ko hợp lệ");
                    }
                    break;
                case 5:
                    String passRegex = "(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9])(?=.*[~!@#$%^&*()])[a-zA-Z0-9!@~#$%^&*()]{8,}";
                    if(Pattern.matches(passRegex, password)){
                        System.out.println("Pass hợp lệ");
                    } else {
                        System.out.println("Pass không hợp lệ");
                    }
                    break;
                case 6:
                    System.exit(0);
            }
        } while (true);
    }
    public static String checkName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return "Tên không hợp lệ";
        }
        //Thay thế các khoảng trắng thành 1 khoảng trắng
        String trimmedName = name.trim().replaceAll("\\s+", " ");
        String[] words = trimmedName.split(" ");
        StringBuilder standardizedName = new StringBuilder();

        for (String word : words) {
            if (!word.isEmpty()) {
                // Viết hoa chữ cái đầu và viết thường phần còn lại
                standardizedName.append(Character.toUpperCase(word.charAt(0)))
                        .append(word.substring(1).toLowerCase())
                        .append(" ");
            }
        }
        return standardizedName.toString().trim();
    }

    private static final String EMAIL_REGEX = "^[a-zA-Z0-9._]+@[a-zA-Z0-9]+\\.[a-zA-Z]{2,6}$";
    private static final Pattern EMAIL_PATTERN = Pattern.compile(EMAIL_REGEX);
    public static String checkEmail (String emailInput) {
        String emailDaXuLy = emailInput.trim();

        Matcher matcher = EMAIL_PATTERN.matcher(emailDaXuLy);
        if (matcher.matches()) {
            return "Email hợp lệ";
        } else {
            return "Email không hợp lệ";
        }
    }
}
