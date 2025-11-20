public class Cylinder {
    public double r;
    public double h;
    public static int noOfCylinder;

    public Cylinder(){
        r=3;
        h=4;
        noOfCylinder++;
    }
    public Cylinder(double r, double h){
        this.r = r;
        this.h = h;
        noOfCylinder++;
    }
    public static int getNoOfCylinder(){
        return noOfCylinder;
    }
    public double calculateBaseArea(){
        return 3.14*r*r;
    }
    public double calculateSurfaceArea(){
        return 2*3.14*r*(r+h);
    }
    public double calculateVolume(){
        return 3.14*r*r*h;
    }
    public double calculateMass(double density){
        return calculateVolume()*density;
    }
}
