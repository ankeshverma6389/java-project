import java.net.*;
import java.io.*;
public class serverSocket {
  public static void main(String[] args) throws IOException {
    try {
      ServerSocket server=new ServerSocket(200);
      System.out.println("Socket is connecting...");
      Socket socket=server.accept();
      BufferedReader in=new BufferedReader(new InputStreamReader(socket.getInputStream()));
      PrintWriter out=new PrintWriter(socket.getOutputStream(),true);
      String msg=in.readLine();
      System.out.println(msg);
      socket.close();
      socket.close();
    } catch (Exception e) {
      System.out.println(e.getMessage());
    }
  }
}
