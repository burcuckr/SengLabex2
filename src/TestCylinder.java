public class TestCylinder {
    public static void main(String[] args){
        Cylinder c1 = new Cylinder();
        System.out.println(c1.getNoOfCylinder());
        Cylinder c2 = new Cylinder(10,20);


        System.out.println(c1.r + c1.h);
        System.out.println(c1.getNoOfCylinder());
        System.out.println(c2.calculateSurfaceArea());
        System.out.println(c2.calculateBaseArea());
        System.out.println(c2.calculateVolume());
        System.out.println(c2.calculateMass(5.12));
    }
}
