import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        // TODO: Uncomment the code below to pass the first stage
        System.out.print("$ ");

        //S2: Read the command and print the error message
        Scanner scanner = new Scanner(System.in);
        String command = scanner.nextLine();

        System.out.println(command + ": command not found");

        //S3: REPL Loop to read commands until "exit" is entered
        while (true) {
            // Display the prompt
            System.out.print("$ ");
            // Read the command
            String cmd = scanner.nextLine();

            // S4: Exit the shell when "exit" is entered
            if (cmd.equals("exit")) {
                break;
            }

            //S5: Implement the "echo" command to print the text following "echo "
            else if (input.startsWith("echo ")) {
                System.out.println(input.substring(5));
            } else {
                System.out.println(input + ": command not found");
            }


            // Print the error message
            System.out.println(cmd + ": command not found");
        }

    }
}
