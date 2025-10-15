import java.util.*;

// Class to represent a Disease with its associated symptoms
class Disease {
    String name;
    List<String> symptoms;

    public Disease(String name, List<String> symptoms) {
        this.name = name;
        this.symptoms = symptoms;
    }

    // Check how many symptoms match the user's input
    public int matchSymptoms(List<String> userSymptoms) {
        int count = 0;
        for (String symptom : userSymptoms) {
            if (symptoms.contains(symptom.toLowerCase())) {
                count++;
            }
        }
        return count;
    }
}

// Expert System Class
class ExpertSystem {
    List<Disease> diseases;

    public ExpertSystem() {
        diseases = new ArrayList<>();
    }

    // Add a disease to the system
    public void addDisease(Disease disease) {
        diseases.add(disease);
    }

    // Diagnose based on user symptoms
    public void diagnose(List<String> userSymptoms) {
        Disease bestMatch = null;
        int maxMatches = 0;

        for (Disease d : diseases) {
            int matches = d.matchSymptoms(userSymptoms);
            if (matches > maxMatches) {
                maxMatches = matches;
                bestMatch = d;
            }
        }

        if (bestMatch != null && maxMatches > 0) {
            System.out.println("Based on your symptoms, the most likely diagnosis is: " + bestMatch.name);
            System.out.println("Matching symptoms: " + maxMatches + "/" + bestMatch.symptoms.size());
        } else {
            System.out.println("No matching diagnosis found. Please consult a doctor.");
        }
    }
}

// Main class
public class SimpleDiagnosisDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Initialize the expert system
        ExpertSystem system = new ExpertSystem();

        // Add diseases and their symptoms
        system.addDisease(new Disease("Common Cold", Arrays.asList("cough", "sneezing", "runny nose", "sore throat")));
        system.addDisease(new Disease("Flu", Arrays.asList("fever", "headache", "fatigue", "cough", "chills")));
        system.addDisease(new Disease("Migraine", Arrays.asList("headache", "nausea", "sensitivity to light", "vomiting")));

        // Ask user for symptoms
        System.out.println("Enter your symptoms separated by commas (e.g., cough, fever, headache): ");
        String input = sc.nextLine();
        List<String> userSymptoms = new ArrayList<>();
        for (String s : input.split(",")) {
            userSymptoms.add(s.trim().toLowerCase());
        }

        // Diagnose
        system.diagnose(userSymptoms);

        sc.close();
    }
}
