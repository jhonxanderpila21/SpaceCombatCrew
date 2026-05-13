public class Gunner extends CrewMember {
    private String weaponType;
    private int ammo;

    public Gunner(String name, int hp, String weaponType, int ammo) {
        super(name, hp, "Gunner");
        this.weaponType = weaponType;
        this.ammo = ammo;
    }

    @Override
    public void useAbility() {
        if (ammo > 0) {
            ammo--;
            System.out.println(getName() + " fires " + weaponType + "! Ammo left: " + ammo);
        } else {
            System.out.println(getName() + " has no ammo!");
        }
    }

    @Override
    public void describeRole() {
        System.out.println(getName() + " is a Gunner using " + weaponType);
    }

    public String getWeaponType() { return weaponType; }
    public int getAmmo() { return ammo; }

    public void setWeaponType(String weaponType) { this.weaponType = weaponType; }
    public void setAmmo(int ammo) { this.ammo = ammo; }
}