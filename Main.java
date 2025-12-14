import java.util.Scanner;

public class Main {

    

    @SuppressWarnings("CallToPrintStackTrace")
    public static void main(String[] args) {
        @SuppressWarnings("all")
        Scanner sc = new Scanner(System.in);
        

        while (true) {

            

            System.out.println("\nChoose a program to run:");
            System.out.println("1) TCP Server + TCP Client");
            System.out.println("2) UDP Server + UDP Client");
            System.out.println("3) RMI Server + RMI Client");
            System.out.println("4) Server + Client");
            System.out.println("5) Run URL program");
            System.out.println("6) Create Threads");
            System.out.println("0) Exit");
            System.out.print("Enter your choice (0-6): ");

            int choice = sc.nextInt();

            if (choice == 0) {
                System.out.println("Exiting program...");
                break;
            }

            try {
                
                switch (choice) {
                    case 1 -> {
                        
                        runTerminal("java -cp . clientservertcp.TCPServer");
                        Thread.sleep(2000);
                        runTerminal("java -cp . clientservertcp.tcpclient");
                    }

                    case 2 -> {
                        runTerminal("java -cp . udp.UdpServer");
                        Thread.sleep(2000);
                        runTerminal("java -cp . udp.udpClient");
                    }

                    case 3 -> {
                        runTerminal("java -cp . serverrmi.ServerRMI");
                        Thread.sleep(2000);
                        runTerminal("java -cp . clientrmi.ClientRMI");
                    }

                    case 4 -> {
                        runTerminal("java -cp . server.Server");
                        Thread.sleep(2000);
                        runTerminal("java -cp . server.Client");
                    }

                    case 5 -> runTerminal("java -cp . url.url");

                    case 6 -> runTerminal("java -cp . threads.mythread");

                    default -> System.out.println("Wrong choice.");
                }
                
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        sc.close();
        
    }

    // * Making terminals according to the current os of the user
    public static void runTerminal(String command) throws Exception {
        String os = System.getProperty("os.name").toLowerCase();

        if (os.contains("win")) {
            
            new ProcessBuilder("cmd", "/c", "start", "cmd", "/k", command).start();
        } else if (os.contains("linux")) {
            
            new ProcessBuilder("gnome-terminal", "--", "zsh", "-c", command + "; exec zsh").start();
        }
    }
}
