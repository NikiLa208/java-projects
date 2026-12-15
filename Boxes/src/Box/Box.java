package Box;

public class Box {
   private double width;
   private double height;
   private double length;

   public Box(){
       width = 5;
       length = 5;
       height = 5;
   }
   public Box(double width, double height, double length) {
        this.width = width;
        this.height = height;
        this.length = length;
    }
   public Box(Box box){
        this.width = box.width;
        this.length = box.length;
        this.height = box.height;
    }
    public Box(Box box1,  Box box2){
        this.width = box1.width + box2.width + 2;
        this.height = box1.height + box2.height + 2;
        this.length = box1.length + box2.length + 2;
    }




   public double volume() {
        return width * height * length;
    }
   public Box  misteryBox(Box box1){
        double length= box1.length + 5;
        double height = box1.height + 5;
        double width = box1.width + 5;
       System.out.println(new Box(width, height, length));
        return new Box(width, height, length);
   }
    public void showVolume(){
        System.out.println(volume());
    }
    public int compare(Box box) {
        double thisVolume = volume();
        double boxVolume = box.volume();
        if (thisVolume > boxVolume) {
            return 1;
        } else if (thisVolume < boxVolume) {
            return -1;
        } else {
            return 0;
        }
    }
    public Box increase(int i){
        return new Box(width * i, height * i, length * i);
    }

}