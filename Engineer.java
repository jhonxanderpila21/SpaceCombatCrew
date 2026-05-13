public class Engineer extends CrewMember implements Repairable {
    private int repairSkill;

    public Engineer(String name, int hp, int repairSkill) {
        super(name, hp, "Engineer");
        this.repairSkill = repairSkill;
    }

    @Override
    public void useAbility() {
        System.out.println(getName() + " repairs internal systems!");
    }

    @Override
    public void describeRole() {
        System.out.println(getName() + " is an Engineer with repair skill " + repairSkill);
    }

    @Override
    public void repairShip(int amount) {
        int totalRepair = amount + repairSkill;
        System.out.println(getName() + " repairs ship for " + totalRepair + " HP!");
    }

    public int getRepairSkill() { return repairSkill; }
    public void setRepairSkill(int repairSkill) { this.repairSkill = repairSkill; }
}