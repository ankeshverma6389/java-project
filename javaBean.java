import java.io.Serializable;
class StudentBeans implements Serializable{
  private int id;
  private String name;
  private boolean active;
  public StudentBeans(){

  };
  public void setId(int id){
    this.id=id;
  }
  public void setName(String name){
    this.name=name;
  }
  public void setActive(boolean active){
    this.active=active;
  }
  public int getId(){
    return id;
  }
  public String getName(){
    return name;
  }
  public boolean isActive(){
    return active;
  }

}
public class javaBean {
  public static void main(String[] args) {
    StudentBeans student=new StudentBeans();
    student.setId(5);
    student.setName("Ankesh");
    student.setActive(true);
    System.err.println(student.getId());
    System.err.println(student.getName());
    System.err.println(student.isActive());
  }
}
