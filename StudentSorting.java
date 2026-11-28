import java.util.Arrays;

class Student {
    private final String name;
    private final int grade;

    Student(String name, int grade) {
        this.name = name;
        this.grade = grade;
    }

    public String getName() {
        return name;
    }

    public int getGrade() {
        return grade;
    }

    @Override
    public String toString() {
        return name + " (" + grade + ")";
    }
}

public class StudentSorting {
    public static void main(String[] args) {
        Student[] students = {
            new Student("Marta", 82),
            new Student("Jonas", 95),
            new Student("Ieva", 71),
            new Student("Tomas", 88)
        };

        Arrays.sort(students, (first, second) -> first.getName().compareTo(second.getName()));
        System.out.println("By name: " + Arrays.toString(students));

        Arrays.sort(students, (first, second) -> Integer.compare(second.getGrade(), first.getGrade()));
        System.out.println("By grade: " + Arrays.toString(students));
    }
}
