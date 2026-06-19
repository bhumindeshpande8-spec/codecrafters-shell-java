import java.io.File;
import java.util.Arrays;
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
            if (cmd.isEmpty()) {
                continue;
            }

            if (cmd.equals("exit")) {
                break;
            }

            if (cmd.equals("pwd")) {
                System.out.println(System.getProperty("user.dir"));
            } else if (cmd.startsWith("cd ")) {
                String target = cmd.substring(3);
                File targetDir;
                if (target.equals("~")) {
                    String home = System.getenv("HOME");
                    targetDir = home != null ? new File(home) : new File("~");
                } else if (target.startsWith("/")) {
                    targetDir = new File(target);
                } else {
                    targetDir = new File(System.getProperty("user.dir"), target);
                }
                try {
                    File canonical = targetDir.getCanonicalFile();
                    if (canonical.isDirectory()) {
                        System.setProperty("user.dir", canonical.getAbsolutePath());
                    } else {
                        System.out.println("cd: " + target + ": No such file or directory");
                    }
                } catch (Exception e) {
                    System.out.println("cd: " + target + ": No such file or directory");
                }
            } else if (cmd.equals("echo")) {
                System.out.println();
            } else if (cmd.startsWith("echo ")) {
                System.out.println(cmd.substring(5));
            } else if (cmd.equals("type")) {
                System.out.println("type is a shell builtin");
            } else if (cmd.startsWith("type ")) {
                String[] parts = cmd.split("\\s+", 2);
                String target = parts.length > 1 ? parts[1] : "";
                if (isBuiltin(target)) {
                    System.out.println(target + " is a shell builtin");
                } else {
                    String pathResult = findExecutableInPath(target);
                    if (pathResult != null) {
                        System.out.println(target + " is " + pathResult);
                    } else {
                        System.out.println(target + ": not found");
                    }
                }
            } else {
                String[] argv = cmd.split("\\s+");
                String commandName = argv[0];
                String pathResult = findExecutableInPath(commandName);
                if (pathResult != null) {
                    String[] argsForProcess = Arrays.copyOfRange(argv, 1, argv.length);
                    runExternalCommand(pathResult, commandName, argsForProcess);
                } else {
                    System.out.println(commandName + ": command not found");
                }
            }
        }
    }

    private static void runExternalCommand(String executablePath, String commandName, String[] args) throws Exception {
        String quotedName = shellSingleQuote(commandName);
        String quotedPath = shellSingleQuote(executablePath);

        String shellCmd = "exec -a " + quotedName + " " + quotedPath + " \"$@\"";

        String[] command = new String[4 + args.length];
        command[0] = "/bin/bash";
        command[1] = "-c";
        command[2] = shellCmd;
        command[3] = "sh"; // $0 for the shell command
        System.arraycopy(args, 0, command, 4, args.length);

        ProcessBuilder processBuilder = new ProcessBuilder(command);
        processBuilder.inheritIO();
        Process process = processBuilder.start();
        process.waitFor();
    }

    private static String shellSingleQuote(String s) {
        if (s == null) return "''";
        return "'" + s.replace("'", "'\"'\"'") + "'";
    }

    private static boolean isBuiltin(String command) {
        return "echo".equals(command) || "exit".equals(command) || "type".equals(command) || "pwd".equals(command) || "cd".equals(command);
    }

    private static String findExecutableInPath(String command) {
        if (command.isEmpty()) {
            return null;
        }

        String pathEnv = System.getenv("PATH");
        if (pathEnv == null || pathEnv.isEmpty()) {
            return null;
        }

        String[] paths = pathEnv.split(File.pathSeparator);
        for (String pathDir : paths) {
            if (pathDir == null || pathDir.isEmpty()) {
                continue;
            }
            File dir = new File(pathDir);
            if (!dir.isDirectory()) {
                continue;
            }
            File candidate = new File(dir, command);
            if (candidate.exists() && candidate.canExecute()) {
                return candidate.getPath();
            }
        }
        return null;
    }
}
