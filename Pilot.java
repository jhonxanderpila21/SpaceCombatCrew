public class Pilot extends CrewMember implements Boostable {
    private int shipSpeed;

    public Pilot(String name, int hp, int shipSpeed) {
        super(name, hp, "Pilot");
        this.shipSpeed = shipSpeed;
    }

    @Override
    public void useAbility() {
        System.out.println(getName() + " performs evasive maneuver!");
    }

    @Override
    public void describeRole() {
        System.out.println(getName() + " is a Pilot controlling ship speed.");
    }

    @Override
    public void activateBoost() {
        shipSpeed += 20;
        System.out.println(getName() + " activated boost! Speed: " + shipSpeed);
    }

    public int getShipSpeed() { return shipSpeed; }
    public void setShipSpeed(int shipSpeed) { this.shipSpeed = shipSpeed; }
}