import java.io.*;
import java.net.*;
public class  exam1server{

public static void main(String args[]) throws Exception{

   ServerSocket ss=new ServerSocket(9200);
   System.out.println("The server is waiting for the client");

   Socket s=ss.accept();
   System.out.println("Client Connected");

   ObjectInputStream  in=new ObjectInputStream(s.getInputStream());
   int n=in.readInt();
   int a[][]=(int[][]) in.readObject();

   Boolean upper=true,lower=true,diagonal=true;
   System.out.println("The received Matrix:");
   for(int i=0;i<n;i++)
   {
    for(int j=0;j<n;j++)
    {
     System.out.println(a[i][j]+ " ");

     if(i>j &&  a[i][j]!=0)
     {
      upper=false;
     }
     if(i<j && a[i][j]!=0)
     {
      lower=false;
     }
     if(i!=j && a[i][j]!=0)
     {
      diagonal=false;
       }
   }
   System.out.println();
}

String result;

if(diagonal==false)
{
 result="Diagonal Matrix";
}
else if(upper==false)
{
 result="Upper Triangle Matrix";
}
else if(lower=false)
{
 result="Lower Triangle";
}
else
{
 result="Normal Triangle";
}

System.out.println("The given matrix is:"+result);

DataOutputStream out=new DataOutputStream(s.getOutputStream());
out.writeUTF(result);

s.close();
ss.close();

}
}
     }
