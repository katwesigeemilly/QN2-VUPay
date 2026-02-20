import java.util.Scanner;

public class VUCourses {

    public static void main(String[] args) {
        displayCourseDetails();
    }

    public static void displayCourseDetails() {

        // Declare arrays locally (no more field warning)
        String[] moduleCodes = {"BSF", "BIT", "BCS", "BCE"};
        String[] moduleNames = {
            "BSc. Software Engineering",
            "BSc. Information Technology",
            "BSc. Computer Science",
            "BSc. Computer Engineering"
        };
        double[] tuitionFees = {900000, 750000, 800000, 950000};

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter Module Code (BSF, BIT, BCS, BCE): ");
            String inputCode = scanner.nextLine().toUpperCase().trim();
            
            boolean found = false;
            
            for (int i = 0; i < moduleCodes.length; i++) {
                if (moduleCodes[i].equals(inputCode)) {
                    
                    System.out.println("\n=== COURSE DETAILS ===");
                    System.out.println("Module Code: " + moduleCodes[i]);
                    System.out.println("Module Name: " + moduleNames[i]);
                    System.out.println("Tuition Fee: UGX " + tuitionFees[i]);
                    
                    found = true;
                    break;
                }
            }
            
            if (!found) {
                System.out.println("Wrong Module Code details");
            }
        }
    }
}
