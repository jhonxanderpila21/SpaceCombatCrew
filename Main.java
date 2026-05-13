import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        
        ArrayList<CrewMember> crew = new ArrayList<>();
        crew.add(new Pilot("Nova", 100, 80));
        crew.add(new Gunner("Blaze", 120, "Laser Cannon", 5));
        crew.add(new Engineer("Flux", 110, 15));

        
        System.out.println("=== Crew Roster ===");
        for (CrewMember member : crew) {
            member.describeRole();
            member.useAbility();
            member.recharge();
            System.out.println();
        }

        
        System.out.println("=== Boost-capable Crew ===");
        for (CrewMember member : crew) {
            if (member instanceof Boostable) {
                Boostable boostable = (Boostable) member;
                boostable.activateBoost();
                System.out.println("Boost activated for: " + member.getName());
                System.out.println();
            }
        }

        System.out.println("=== Repair-capable Crew ===");
        for (CrewMember member : crew) {
            if (member instanceof Repairable) {
                Repairable repairable = (Repairable) member;
                repairable.repairShip(20);
                System.out.println("Repair performed by: " + member.getName());
                System.out.println();
            }
        }

        
        System.out.println("\nTotal crew members: " + crew.size());
    }
}