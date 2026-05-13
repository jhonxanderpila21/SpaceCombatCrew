/**
 * Abstract base class representing a crew member in space combat.
 */
public abstract class CrewMember {
    private String name;
    private int hp;
    private String role;

    public CrewMember(String name, int hp, String role) {
        this.name = name;
        this.hp = hp;
        this.role = role;
    }

    // Concrete method
    public void recharge() {
        hp += 10;
        System.out.println(name + " recharged! HP is now " + hp);
    }

    // Abstract methods
    public abstract void useAbility();
    public abstract void describeRole();

    // Getters and Setters
    public String getName() { return name; }
    public int getHp() { return hp; }
    public String getRole() { return role; }

    public void setName(String name) { this.name = name; }
    public void setHp(int hp) { this.hp = hp; }
    public void setRole(String role) { this.role = role; }
}