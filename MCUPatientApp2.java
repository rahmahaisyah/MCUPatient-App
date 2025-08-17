import java.util.Scanner;

public class MCUPatientApp {

    static final int MAX_PATIENTS = 100;
    static String[] names = new String[MAX_PATIENTS];
    static int[] ages = new int[MAX_PATIENTS];
    static int[] bloodPressures = new int[MAX_PATIENTS];
    static String[] statuses = new String[MAX_PATIENTS];
    static int patientCount = 5; // Dummy data count

    public static void main(String[] args) {
        // Dummy Data
        names[0] = "Alice"; ages[0] = 30; bloodPressures[0] = 110; statuses[0] = calculateStatus(bloodPressures[0]);
        names[1] = "Bob"; ages[1] = 40; bloodPressures[1] = 95; statuses[1] = calculateStatus(bloodPressures[1]);
        names[2] = "Charlie"; ages[2] = 50; bloodPressures[2] = 120; statuses[2] = calculateStatus(bloodPressures[2]);
        names[3] = "Daisy"; ages[3] = 35; bloodPressures[3] = 85; statuses[3] = calculateStatus(bloodPressures[3]);
        names[4] = "Eve"; ages[4] = 28; bloodPressures[4] = 135; statuses[4] = calculateStatus(bloodPressures[4]);

        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== MCU Patient Management ===");
            System.out.println("1. Add Patient Data");
            System.out.println("2. Delete Patient Data");
            System.out.println("3. Edit Blood Pressure");
            System.out.println("4. Display All Patients");
            System.out.println("5. Find Patient with Highest Blood Pressure");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> addPatient(scanner);
                case 2 -> deletePatient(scanner);
                case 3 -> editBloodPressure(scanner);
                case 4 -> displayPatients();
                case 5 -> findMaxBloodPressure();
                case 6 -> System.out.println("Exiting application...");
                default -> System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 6);

        scanner.close();
    }

    // Function to calculate patient status
    public static String calculateStatus(int bloodPressure) {
        if (bloodPressure <= 90) return "Tidak Normal";
        else if (bloodPressure <= 100) return "Hati-hati";
        else if (bloodPressure <= 120) return "Normal";
        else if (bloodPressure <= 130) return "Hati-hati";
        else return "Tidak Normal";
    }

    // Procedure to add patient data
	public static void addPatient(Scanner scanner) {
		if (patientCount >= MAX_PATIENTS) {
			System.out.println("Cannot add more patients. Maximum limit reached.");
			return;
		}
		System.out.print("Enter name: ");
		names[patientCount] = scanner.nextLine();
		System.out.print("Enter age: ");
		ages[patientCount] = scanner.nextInt();
		System.out.print("Enter blood pressure (40-200): ");
		int bp = scanner.nextInt();
		while (bp < 40 || bp > 200) { // Validasi input
			System.out.print("Invalid input! Enter blood pressure (40-200): ");
			bp = scanner.nextInt();
		}
		bloodPressures[patientCount] = bp;
		scanner.nextLine();
		statuses[patientCount] = calculateStatus(bloodPressures[patientCount]);

		// Display the data of the newly added patient
		System.out.println("\n--- Newly Added Patient ---");
		System.out.println("Name\t\tAge\tBlood Pressure\tStatus");
		System.out.println(names[patientCount] + "\t\t" + ages[patientCount] + "\t" + bloodPressures[patientCount] + "\t\t" + statuses[patientCount]);

		patientCount++;
		System.out.println("Patient added successfully.");
	}
	
	// Procedure to delete patient data using binary search
	public static void deletePatient(Scanner scanner) {
		displayPatients(); // Tampilkan daftar pasien
		if (patientCount == 0) {
			System.out.println("No patient data available to delete.");
			return;
		}
		System.out.print("Enter name of the patient to delete: ");
		String nameToDelete = scanner.nextLine();

		// Perform binary search
		int index = binarySearch(names, nameToDelete);
		if (index == -1) {
			System.out.println("Patient not found.");
			return;
		}

		// Shift elements to delete the patient
		for (int i = index; i < patientCount - 1; i++) {
			names[i] = names[i + 1];
			ages[i] = ages[i + 1];
			bloodPressures[i] = bloodPressures[i + 1];
			statuses[i] = statuses[i + 1];
		}
		patientCount--;
		System.out.println("Patient deleted successfully.");
	}


    // Procedure to edit blood pressure
    public static void editBloodPressure(Scanner scanner) {
		displayPatients();
		System.out.print("Enter name of the patient to edit: ");
		String nameToEdit = scanner.nextLine();
		int index = sequentialSearch(names, nameToEdit);
		if (index == -1) {
			System.out.println("Patient not found.");
			return;
		}
		System.out.print("Enter new blood pressure (40-200): ");
		int bp = scanner.nextInt();
		while (bp < 40 || bp > 200) { // Validasi input
			System.out.print("Invalid input! Enter new blood pressure (40-200): ");
			bp = scanner.nextInt();
		}
		bloodPressures[index] = bp;
		scanner.nextLine();
		statuses[index] = calculateStatus(bloodPressures[index]);
		System.out.println("Blood pressure updated successfully.");
	}

    // Procedure to display all patients
    public static void displayPatients() {
        System.out.println("\n--- Patient Data ---");
        System.out.println("Name\t\tAge\tBlood Pressure\tStatus");
        for (int i = 0; i < patientCount; i++) {
            System.out.println(names[i] + "\t\t" + ages[i] + "\t" + bloodPressures[i] + "\t\t" + statuses[i]);
        }
    }

    // Function to find patient with highest blood pressure
    public static void findMaxBloodPressure() {
        if (patientCount == 0) {
            System.out.println("No patient data available.");
            return;
        }
        int maxIndex = 0;
        for (int i = 1; i < patientCount; i++) {
            if (bloodPressures[i] > bloodPressures[maxIndex]) {
                maxIndex = i;
            }
        }
        System.out.println("Patient with highest blood pressure:");
        System.out.println("Name: " + names[maxIndex] + ", Blood Pressure: " + bloodPressures[maxIndex]);
    }

    // Sequential search function
    public static int sequentialSearch(String[] array, String target) {
        for (int i = 0; i < patientCount; i++) {
            if (array[i].equalsIgnoreCase(target)) {
                return i;
            }
        }
        return -1;
    }
	
	// Binary search function
    public static int binarySearch(String[] array, String target) {
        int low = 0, high = patientCount - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            int comparison = target.compareToIgnoreCase(array[mid]);
            if (comparison == 0) {
                return mid;
            } else if (comparison < 0) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return -1;
    }
}
