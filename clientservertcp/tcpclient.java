package clientservertcp;
import java.io.*;
import java.net.*;
import java.util.Scanner;

public class tcpclient{
 public static void main(String ar[]) {
 try{
     
 Socket socket = new Socket("localhost", 8080);
 
System.out.println("Enter something to send to server: ");
 Scanner scanner = new Scanner(System.in);
 String message = scanner.nextLine();
 OutputStream out = socket.getOutputStream();
 out.write( message.getBytes() );
 
 InputStream in = socket.getInputStream();
 byte buf[] = new byte[1024];
 in.read(buf);
 System.out.println ("Server: " + new String(buf).trim());
 
 in.close();
 out.close(); 
 socket.close();
 scanner.close();
 System.exit(0);
 }
 catch(IOException ioe){
 System.out.println ("IOException: "+ioe.getMessage());
 }
 } 
}