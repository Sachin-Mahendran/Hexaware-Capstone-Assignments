
class LearnerSearch {
    public static void main(String[] args) {

        String[] students = {
            "Ajay", "Sachin", "Bharathi", "Rahul", "Varun"
        };

        String searchName = "Sachin";

        boolean found = false;

        for (int i = 0; i < students.length; i++) {

            if (students[i].equalsIgnoreCase(searchName)) {

                System.out.println("Learner Found!");
                System.out.println("Name: " + students[i]);
                System.out.println("Position: " + i);

                found = true;
                break;
            }
        }

        if (found == false) {
            System.out.println("Learner Not Found!");
        }
    }
}
