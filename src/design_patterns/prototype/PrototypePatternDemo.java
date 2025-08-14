package design_patterns.prototype;

public class PrototypePatternDemo {
   public static void main(String[] args) {
      ShapeCache.loadCache();
 
      Shape clonedShape = (Shape) ShapeCache.getShape("1");
      System.out.println("Shape : " + clonedShape.getType()+clonedShape);
 
      Shape clonedShape2 = (Shape) ShapeCache.getShape("2");
      System.out.println("Shape : " + clonedShape2.getType()+clonedShape2);
 
      Shape clonedShape3 = (Shape) ShapeCache.getShape("3");
      System.out.println("Shape : " + clonedShape3.getType()+clonedShape3);
      System.out.println("===============================");
      Shape clonedShape_ = (Shape) ShapeCache.getShape("1");
      System.out.println("Shape : " + clonedShape_.getType()+clonedShape_);

      Shape clonedShape2_ = (Shape) ShapeCache.getShape("2");
      System.out.println("Shape : " + clonedShape2_.getType()+clonedShape2_);

      Shape clonedShape3_ = (Shape) ShapeCache.getShape("3");
      System.out.println("Shape : " + clonedShape3_.getType()+clonedShape3_);
   }
}