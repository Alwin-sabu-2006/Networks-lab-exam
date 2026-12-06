import java.net.*;
class UDPserver{
  public static void main (String args[]) throws Exception{

    DatagramSocket s=new DatagramSocket(9876);
    byte data[]=new byte[1024];
    DatagramPacket p=new DatagramPacket(data,data.length);
    s.receive(p);
    String str=new String(p.getData(),0,p.getLength());
    str=str.replace("idk","I dont know");
    str=str.replace("Tbh","To be Honest");
    byte send[]=str.getBytes();
    DatagramPacket reply=new DatagramPacket(send,send.length,p.getAddress(),p.getPort());
    s.send(reply);
    s.close();
}
