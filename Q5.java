package LW1;

public class Q5 {
    public static void main(String[] args) {
          Circle outer=new Circle(21);
          Circle inner=new Circle(7);
          double outerArea =outer.computeArea();

          double innerArea=inner.computeArea();
          double sheadArea=outerArea-innerArea;
          System.out.println(sheadArea);
    }
}
