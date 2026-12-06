  GNU nano 7.2                                                          exam1client.java
import java.util.*;
import java.net.*;
import java.io.*;
class exam1client{
   public  static void main (String args[]) throws Exception{
       Socket s=new Socket("localhost",9200);
       Scanner  sc=new Scanner(System.in);
       Random r=new Random();

       System.out.println("Enter the order:");
       int n=sc.nextInt();

       int a[][]= new int[n][n];

       for(int i=0;i<n;i++)
       {
        for(int j=0;j<n;j++)
        {
         a[i][j]=r.nextInt(50)+1;
        }
       }
       int  type=r.nextInt(4);
       for(int i=0;i<n;i++)
       {
        for(int j=0;j<n;j++)
        {
         if(type==0 && i>j || type==1 && i<j || type==2 && i!=j)
         {
          a[i][j]=0;
         }
        }
       }
       System.out.println("Generated Matrix:");
       for(int i=0;i<n;i++)
       {
        for(int j=0;j<n;j++)
                   System.out.println(a[i][j]+" ");
        }
       System.out.println();
       }

       ObjectOutputStream out=new ObjectOutputStream(s.getOutputStream());
       out.writeInt(n);
       out.writeObject(a);
       out.flush();

       DataInputStream in=new DataInputStream(s.getInputStream());
       System.out.println("Matrix type:"+in.readUTF());

  s.close();
 }
}

