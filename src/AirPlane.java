abstract class AirPlane {
    abstract void fly();
    void land() {
        System.out.print("Landing..");
    }
}
class AirJet extends AirPlane {
    AirJet() {
        super();
    }
    void fly() {
        System.out.print("Flying..");
}
}
