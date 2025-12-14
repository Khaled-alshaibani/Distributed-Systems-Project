package udp;
import java.io.*;
import java.net.*;
class udpClient
{
 public static void main(String args[]) throws Exception
 {
  
  
  // create the client socket
  DatagramSocket cs = new DatagramSocket();
  
  // get the ip address of Host machine
  InetAddress ia = InetAddress.getLocalHost();
  
  // create the Buffer for sending the data
  byte outdata[]=new byte[1024];
  
  // Read the input through keyboard
  BufferedReader kb =new BufferedReader(new InputStreamReader(System.in));
  System.out.println("Enter some Text...");
  String s1 = kb.readLine();
  
  // convert string  into packet data
  outdata=s1.getBytes();
  
  // create the datagram encapsulated packet 
  DatagramPacket p1 = new DatagramPacket(outdata,outdata.length,ia,1234);
  
  // sending the packet to Server
  cs.send(p1); 
  
  System.out.println("Datagram packet sent to server...");
  
  // closing the client connection
  cs.close();
 }
}


