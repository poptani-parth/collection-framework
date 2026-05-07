import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Student implements Comparable<Student>{

    int id;
    String name;
    double mark;

    Student(int id, String name,  double mark) {
        this.id = id;
        this.name = name;
        this.mark = mark;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getMark() {
        return mark;
    }

    public void setMark(double mark) {
        this.mark = mark;
    }

    @Override
    public int compareTo(Student s1) {
        return s1.id-this.id;
    }
}
public class ComparatorPractice {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        students.add(new Student(1, "Parth",580));
        students.add(new Student(4, "Lisa",460));
        students.add(new Student(3, "Vaibhav",544));
        students.add(new Student(2, "Karan",460));

        //sorting the arrayList uisng the id - Comparable

        // Collections.sort(students);
        // students.forEach(s ->  System.out.println(s.id + " " + s.name + " " + s.mark));


        // external sort using comparator
//        Collections.sort(students, new Comparator<Student>() {
//            @Override
//            public int compare(Student s1, Student s2) {
//                return s1.name.compareTo(s2.name);
//            }
//        });

        //  sorting using lambda funcation
//        Collections.sort(students, (s1,s2)-> s2.id - s1.id);

        //shorter sorting
        //students.sort(Comparator.comparing(s->s.mark));

        //multiple Comparing
        //students.sort(Comparator.comparing(Student::getName).thenComparing(Student::getMark).reversed());

        //reference
        Comparator<Student> comparator = Comparator.comparing(Student::getMark).thenComparing(Student::getId);
        Collections.sort(students, comparator);
        students.forEach(s ->  System.out.println(s.id + " " + s.name + " " + s.mark));
    }
}
