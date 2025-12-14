package udp;

import java.net.*;
class UdpServer
{
 @SuppressWarnings("resource")
public static void main(String args[]) throws Exception
 {
  
  // create the server socket
  DatagramSocket ss = new DatagramSocket(1234);
  
  // array to store the data to get from client 
  byte indata[]=new byte[1024];
  
  System.out.println("Server is Running...");
  
  while(true)
  {
	  //create the datagram encapsulated packet 
	  DatagramPacket p2 = new DatagramPacket(indata,indata.length);
	  
	  // server receive  the packet from client 
	  ss.receive(p2);
	  
	  System.out.println("Datagram packet received from client...");
	  // packet data convert in sting
	  String s2 = new String (p2.getData());
	  
	  
	  // print the received data on screen(console)
	  System.out.println(s2);
	  System.exit(0);
	  
  }
 }
}