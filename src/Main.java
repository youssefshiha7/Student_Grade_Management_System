
void main() {

    Scanner sc = new Scanner(System.in);
    String[] students = new String[5];
    String[] subjects = new String[3];
    double[][] grades = new double[students.length][subjects.length];

    System.out.println("Please Enter the names of the Students");
    for (int i = 0; i < students.length; i++) {
        students[i] = sc.nextLine();
    }

    System.out.println("Please Enter the subjects of the Subjects");
    for (int i = 0; i < subjects.length; i++) {
        subjects[i] = sc.nextLine();
    }

    System.out.println("Please Enter the grades of the Subjects");
    for (int i = 0; i < students.length; i++) {
        System.out.println("Student : " + students[i]);
        for (int j = 0; j < subjects.length; j++) {
            System.out.println("Current Subject: " + subjects[j]);
            double value = sc.nextDouble();
            if (value >= 0 && value <= 100) {
                grades[i][j] = value;
            } else {
                System.out.println("Invalid Input");
                j--;
            }
        }
    }


    int choice;
    do {
        System.out.println("""
                    1. Show All Students names.
                    2. Show all Students grades in each subject.
                    3. Search Student by name.
                    4. Count Passed Students
                    0. Exit
                """);
        choice = sc.nextInt();

        switch (choice) {
            case 1 -> {
                for (int i = 0; i < students.length; i++) {
                    System.out.println("Student " + (i + 1) + ": " + students[i]);
                }
            }
            case 2 -> {
                for (int i = 0; i < students.length; i++) {
                    System.out.println("Student : " + students[i]);
                    for (int j = 0; j < subjects.length; j++) {
                        char mark = checkGrade(grades[i][j]);
                        System.out.println("Current Subject: " + subjects[j] + " grade is " + grades[i][j] + " (" + mark + ")");
                    }
                    double average=checkAverage(grades, subjects, i);
                    System.out.println("Average grade is " + average);
                    checkHighestGrade(grades, subjects, i);
                    System.out.println("-----------------------");
                }
            }
            case 3 -> {
                String search = sc.next();
                search = search.toLowerCase();
                boolean result = false;
                for (int i = 0; i < students.length; i++) {
                    if (students[i].toLowerCase().equals(search)) {
                        System.out.println("Student " + (i + 1) + ": " + students[i]);
                        result = true;
                        break;
                    }
                }
                if (!result) {
                    System.out.println("Invalid Student Name");
                }
            }
            case 4 -> {
                checkPassedStudents(students, subjects, grades);
            }
            case 0 -> {
                System.out.println("Thank You!");
            }
            default -> System.out.println("Invalid Choice");
        }
    } while (choice != 0);


}


char checkGrade(double grade) {

    char mark;
    if (grade >= 85) {
        return mark = 'A';
    } else if (grade >= 75) {
        return mark = 'B';
    } else if (grade >= 65) {
        return mark = 'C';
    } else if (grade >= 50) {
        return mark = 'D';
    } else {
        return mark = 'F';
    }
}


double checkAverage(double[][] grades, String[] subjects, int studentNum) {

    double maxTotalGrade = subjects.length * 100;
    double total = 0;
    double average = 0;
    String highestGrade = "";
    for (int i = 0; i < subjects.length; i++) {
        total += grades[studentNum][i];
    }


    average = (total / maxTotalGrade)*100;
    return average;
}


void checkHighestGrade(double[][] grades, String[] subjects, int studentNum) {
    double max = -9999;
    int markIndex = 0;
    for (int i = 0; i < subjects.length; i++) {
        if (grades[studentNum][i] >= max) {
            max = grades[studentNum][i];
            markIndex = i;
        }
    }

    System.out.println("Student Highest Grade: " + subjects[markIndex] + "-> " + max);
}


void checkPassedStudents(String[] students, String[] subjects, double[][] grades) {
    int countFailedStudents = 0;
    for (int i = 0; i < students.length; i++) {
        if (checkAverage(grades, subjects, i) < 50){
            countFailedStudents++;
            continue;
        }
        else {
            for (int j = 0; j < subjects.length; j++) {
                if (checkGrade(grades[i][j]) == 'F'){
                    countFailedStudents++;
                    continue;
                }
            }
        }
    }
    int  countPassedStudents = students.length-countFailedStudents;
    System.out.println("Student Passed Students: " + countPassedStudents);
}