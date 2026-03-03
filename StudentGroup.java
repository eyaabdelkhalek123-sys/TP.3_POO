import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;

public class StudentGroup {
    HashSet<Student> set ;
    String id;

    public StudentGroup(String id) {
        this.id=id;
        set =new HashSet<Student>();
    }

    public HashSet<Student> getSet() { 
        return set; 
    } 

    public String getId() { 
        return id; 
    } 

    public void addStudent(Student st) {
        set.add(st);
    }

    public void sort() {
        ArrayList<Student> classe=new ArrayList<>(set);
        Collections.sort(classe);

        for (Student s:classe) 
            System.out.println(s.getId()+ ":" +s.average());
        
    }

}
