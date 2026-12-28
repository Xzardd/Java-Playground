package Week9;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Compa_Inter {
    public static void main(String[] args) {

        List<Student> list = new ArrayList<>();

        list.add(new Student("Aditya", 95));
        list.add(new Student("Rohit", 85));
        list.add(new Student("Rohan", 56));
        list.add(new Student("Raj", 85));

        Collections.sort(list);

        for (Student s : list) {
            System.out.println(s.name + " , " + s.marks);

        }
    }
}

class Student implements Comparable<Student> {
    String name;
    int marks;

    public Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    @Override
    public int compareTo(Student other) {
        if (this.marks != other.marks) {
            return this.marks - other.marks;

        }
        return this.name.compareTo(other.name);
    }
}
