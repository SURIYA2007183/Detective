
public class Suspect {

    int suspectId;
    String name;
    String location;
    String alibi;

    // New attributes
    boolean alibiVerified;
    int credibilityScore;
    String investigationStatus;

    public Suspect(int suspectId, String name, String location,
                   String alibi) {

        this.suspectId = suspectId;
        this.name = name;
        this.location = location;
        this.alibi = alibi;

        // Default investigation values
        this.alibiVerified = false;
        this.credibilityScore = 50;
        this.investigationStatus = "Under Investigation";
    }

    public void verifyAlibi(boolean verified) {
        this.alibiVerified = verified;

        if (verified) {
            credibilityScore += 30;
        } else {
            credibilityScore -= 30;
        }

        credibilityScore = Math.max(0,
                Math.min(100, credibilityScore));
    }

    public void updateInvestigationStatus(String status) {
        this.investigationStatus = status;
    }

    public void displayDetails() {
        System.out.println("ID                 : " + suspectId);
        System.out.println("Name               : " + name);
        System.out.println("Location           : " + location);
        System.out.println("Alibi              : " + alibi);
        System.out.println("Alibi Verified     : " + alibiVerified);
        System.out.println("Credibility Score  : " + credibilityScore);
        System.out.println("Investigation      : " + investigationStatus);
        System.out.println("-----------------------------");
    }

    public static Suspect[] createSuspects() {

        Suspect[] suspects = new Suspect[5];

        suspects[0] = new Suspect(1, "Apeksha",
                "Computer Lab", "Working on a project");

        suspects[1] = new Suspect(2, "Greeshma",
                "Library", "Studying");

        suspects[2] = new Suspect(3, "Suprith",
                "Staff Room", "Meeting a faculty member");

        suspects[3] = new Suspect(4, "Suriya",
                "Canteen", "Having lunch");

        suspects[4] = new Suspect(5, "Brad Pitt",
                "Department Office", "Collecting documents");

        return suspects;
    }

    public static void displayAllSuspects(Suspect[] suspects) {

        System.out.println("\n===== ALL SUSPECTS =====");

        for (Suspect suspect : suspects) {
            suspect.displayDetails();
        }
    }
}
