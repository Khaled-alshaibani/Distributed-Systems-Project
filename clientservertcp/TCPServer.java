
package clientservertcp;
import java.io.*;
import java.net.*;
import java.util.Scanner;


public class TCPServer{
 public static void main(String ar[]) {
 
     try{
 ServerSocket serverSocket = new ServerSocket(8080);
 System.out.println ("Waiting ...");
 Socket socket = serverSocket.accept();
 String clientName = socket.getInetAddress().getHostName();
 System.out.println("Connected To: " + clientName + "\n");
 
 InputStream in = socket.getInputStream();
 byte buf[] = new byte[1024];
 in.read(buf);
 System.out.println (clientName + ": " + new String(buf).trim());
 
 Scanner scanner = new Scanner(System.in);
 String message = scanner.nextLine();
 OutputStream out = socket.getOutputStream();
 out.write( message.getBytes() );
 
 out.close(); 
 in.close();
 socket.close();
 serverSocket.close();
 }
     
     catch(IOException ioe){
 System.out.println ("IOException: " + ioe.getMessage());
 }
 } 
}