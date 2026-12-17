import java.io.*;
import java.net.*;
public class clientSocket {
  public static void main(String[] args)throws IOException {
    try {
      Socket socket=new Socket("localhost",6000);
    PrintWriter out=new PrintWriter(socket.getOutputStream(),true);
    BufferedReader in=new BufferedReader(new InputStreamReader(socket.getInputStream()));
    System.out.print(in);
    } catch (Exception e) {
       System.out.print(e.getMessage());
    }
    
  }
}
