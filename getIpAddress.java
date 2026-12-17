import java.net.InetAddress;
import java.net.UnknownHostException;
public class getIpAddress{
  public static void main(String[] args){
    try{
      InetAddress localhost=InetAddress.getLocalHost();
      System.out.println("name of IP:"+localhost.getHostName());
      System.out.println("name of IPAddress:"+localhost.getHostAddress());
      InetAddress[] allIP=InetAddress.getAllByName(localhost.getCanonicalHostName());
      for(InetAddress address:allIP){
        System.out.println(address.getHostAddress());
      }
    }catch(UnknownHostException e){
      System.out.print(e.getMessage());
    }
  }
}