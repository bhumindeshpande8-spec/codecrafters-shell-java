import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("$ ");
            if (!scanner.hasNextLine()) {
                break;
            }
            String cmd = scanner.nextLine().trim();

            if (cmd.equals("exit")) {
                break;
            }

            if (cmd.equals("echo")) {
                System.out.println();
            } else if (cmd.startsWith("echo ")) {
                System.out.println(cmd.substring(5));
            } else if (cmd.equals("type")) {
                System.out.println("type is a shell builtin");
            } else if (cmd.startsWith("type ")) {
                String[] parts = cmd.split("\\s+", 2);
                String target = parts.length > 1 ? parts[1] : "";
                if (target.equals("echo") || target.equals("exit") || target.equals("type")) {
                    System.out.println(target + " is a shell builtin");
                } else {
                    System.out.println(target + ": not found");
                }
            } else {
                System.out.println(cmd + ": command not found");
            }
        }
    }
}
