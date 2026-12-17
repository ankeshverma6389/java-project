class animal{
  void name(){
    System.out.println("this is animal class");
  }
}
class birds extends animal{
  void bird(){
    System.out.println("tthis is bird class");
  }
  public static void main(String[] args) {
    birds obj=new birds();
    obj.name();
  }
}