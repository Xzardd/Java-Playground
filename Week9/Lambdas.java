package Week9;


import java.util.*;

public class Lambdas {
    public static void main(String[] args) {
        List<Student1> list = new ArrayList<>();
        list.add(new Student1("Aditya", 101, 85));
        list.add(new Student1("Rohit", 102, 89));
        list.add(new Student1("Rohan", 103, 93));
        list.add(new Student1("Sonu", 104, 98));

        // Comparator<Student> c1 = new SortByName();
        // Comparator<Student> c2 = new SortByMarks();
        // Comparator<Student> c3 = new SortByRollNo();

        // Collections.sort(list, new Comparator<Student>() {
        //     @Override 
        //     public int compare(Student s1, Student s2) {
        //         return s1.name.compareTo(s2.name);
        //     }
        // });

        Collections.sort(list, (s1,s2) -> s1.marks - s2.marks);

        for(Student1 s : list) {
            System.out.println(s.name + " , " + s.rollNo + " , " + s.marks);
        }
    }
}

// class SortByName implements Comparator<Student> {
//     @Override
//     public int compare(Student s1, Student s2) {
//         return s1.name.compareTo(s2.name);
//     }
// }

// class SortByRollNo implements Comparator<Student> {
//     @Override
//     public int compare(Student s1, Student s2) {
//         return s1.rollNo - s2.rollNo;
//     }
// }

// class SortByMarks implements Comparator<Student> {
//     @Override
//     public int compare(Student s1, Student s2) {
//         return s1.marks - s2.marks;
//     }
// }


class Student1 {
    String name;
    int rollNo;
    int marks;

    public Student1(String name, int rollNo, int marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    
    }
}