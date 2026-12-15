
class DuplicateDetection{
    public static void main(String[] args) {

        String[] students = {
            "Sachin", "Aditya", "Venkat", "Aditiya", "Rahul"
        };

        boolean duplicateFound = false;

        for (int i = 0; i < students.length - 1; i++) {

            for (int j = i + 1; j < students.length; j++) {

                if (students[i].equalsIgnoreCase(students[j])) {

                    System.out.println("Duplicate Learner !");
                    System.out.println("Name: " + students[i]);

                    duplicateFound = true;
                }
            }
        }

        if (duplicateFound == false) {
            System.out.println("No Duplicate Learners here!");
        }
    }
}
