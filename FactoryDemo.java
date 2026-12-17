interface Notification {
  void notifyUser();
}

class emailNotification implements Notification {
  @Override
  public void notifyUser() {
    System.out.println("Sending email...");
  }
}

class smsNotification implements Notification {
  @Override
  public void notifyUser() {
    System.out.println("Sending SMS...");
  }
}

abstract class NotificationFactory {
  public abstract Notification createNotification();

  public void alert() {
    Notification notification = createNotification();
    notification.notifyUser();
  }

}

class emailNotificationFactory extends NotificationFactory {
  @Override
  public Notification createNotification() {
    return new emailNotification();
  }
}
class smsNotificationFactory extends NotificationFactory{
  @Override 
  public Notification createNotification(){

    return new smsNotification();
  }
}
public class FactoryDemo {
  public static void main(String[] args) {
    NotificationFactory factory = new emailNotificationFactory();
    factory.alert();
    NotificationFactory factory2=new smsNotificationFactory();
    factory2.alert();
  }
}