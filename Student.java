import java.util.ArrayList;
import java.util.HashMap;

public class Student implements Comparable<Student>{
    private String id;
    private Curriculum myCurriculum;
    private HashMap<String,ArrayList<Double>> resultats;

    public Student(String i , Curriculum c) {
        id=i;
        myCurriculum=c;
        resultats=new HashMap<>();
    }

    public String toString() { 
        return "Student [id=" + id + ", myCurriculum=" + myCurriculum 
            + ", resultats=" + resultats + "]"; 
    } 

    public String getId() { 
        return id; 
    } 

    public Curriculum getMyCurriculum() { 
        return myCurriculum; 
    } 

    public boolean addNote(String s, Double d) { 
        if(!myCurriculum.getModSet().contains(s))
            return false;

        
        if(!resultats.containsKey(s))
            resultats.put(s, new ArrayList<Double>());

        resultats.get(s).add(d);
        return true;
    } 

    public double average(String s) {
        double sum=0;

        if (!resultats.containsKey(s))
                return 0;
        ArrayList<Double> notes=resultats.get(s);

        for(Double d:notes) {
            sum+=d;
        }
        return sum/notes.size();
    }

    public Double average() {
        double sum=0;
        int total=0;

        for(String module: myCurriculum.getModSet()) {
            double moyenne =average(module);
            int coef=myCurriculum.getCoefMod(module);
            total+=coef;
            sum+=moyenne*coef;
        }
        return total==0 ? 0.0 : sum/total;
    }

    @Override
    public int compareTo(Student st) {
        return this.average().compareTo(st.average());
    }
    
}
