import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("$ ");
            if (!scanner.hasNextLine()) {
                break;
            }
            String cmd = scanner.nextLine();

            if (cmd.equals("exit")) {
                break;
            }

            if (cmd.startsWith("echo ")) {
                System.out.println(cmd.substring(5));
            } else {
                System.out.println(cmd + ": command not found");
            }
        }
    }
}
