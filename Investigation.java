
public class Investigation {

    private Suspect[] suspects;

    private final int actualCulpritId = 5;
    private final int MAX_ATTEMPTS = 3;

    private int attempts = 0;

    private boolean caseSolved = false;
    private boolean investigationFailed = false;

    public Investigation(Suspect[] suspects) {
        this.suspects = suspects;
    }

    // Search for a suspect using ID
    public Suspect searchSuspect(int suspectId) {

        for (Suspect suspect : suspects) {

            if (suspect.suspectId == suspectId) {
                return suspect;
            }
        }

        return null;
    }

    // Investigate a particular suspect
    public void investigateSuspect(int suspectId) {

        Suspect suspect = searchSuspect(suspectId);

        if (suspect == null) {
            System.out.println("Suspect ID not found.");
            return;
        }

        System.out.println("\n===== SUSPECT INVESTIGATION =====");
        suspect.displayDetails();
    }

    // Accuse a suspect
    public void accuseSuspect(int suspectId) {

        if (caseSolved) {
            System.out.println("The case has already been solved.");
            return;
        }

        if (investigationFailed) {
            System.out.println("Investigation is already over.");
            return;
        }

        // Validate before consuming an attempt
        Suspect accused = searchSuspect(suspectId);

        if (accused == null) {
            System.out.println("Invalid suspect ID.");
            return;
        }

        attempts++;

        System.out.println("\nYou accused: " + accused.name);

        if (suspectId == actualCulpritId) {

            caseSolved = true;

            System.out.println("\nCASE SOLVED!");
            System.out.println("You identified the culprit.");
            System.out.println("The missing question paper has been recovered.");

        } else {

            System.out.println("Incorrect accusation.");

            int remaining = MAX_ATTEMPTS - attempts;

            System.out.println("Attempts remaining: " + remaining);

            if (attempts == MAX_ATTEMPTS) {

                investigationFailed = true;

                System.out.println("\nINVESTIGATION FAILED!");
                System.out.println("You have used all three attempts.");
                System.out.println("The culprit escaped.");
            }
        }
    }

    // Display investigation summary
    public void displayInvestigationSummary() {

        System.out.println("\n===== INVESTIGATION SUMMARY =====");

        System.out.println("Attempts used: " + attempts);
        System.out.println("Attempts remaining: "
                + (MAX_ATTEMPTS - attempts));

        if (caseSolved) {
            System.out.println("Case Status: SOLVED");
        }
        else if (investigationFailed) {
            System.out.println("Case Status: FAILED");
        }
        else {
            System.out.println("Case Status: IN PROGRESS");
        }
    }

    // Check whether investigation is completed
    public boolean isInvestigationOver() {
        return caseSolved || investigationFailed;
    }
}
