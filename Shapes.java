abstract class Objects {
    abstract void showShape();

    public void shape () {
        System.out.println("Im from Abstract class");
    }
}
class Sphere extends Objects {
    void showShape() {
        System.out.println("Object Type is Sphere.");
    }
}
class Cuboid extends Objects {
    void showShape() {
        System.out.println("Object Type is Cuboid.");
    }
}
class Prism extends Objects {
    void showShape() {
        System.out.println("Object Type is Prism.");
    }
}
public class Shapes {
    public static void main(String[] args) {
        Objects obj = new Sphere();
        obj.showShape();
        obj = new Cuboid();
        obj.showShape();
        obj = new Prism();
        obj.showShape();

    }
    
}
