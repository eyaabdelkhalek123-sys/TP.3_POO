import java.util.HashMap;
import java.util.HashSet;

public class Curriculum {
    private String id ;
    private HashMap<String,Integer> mod_coef;

    public Curriculum(String id) {
        this.id=id;
        mod_coef = new HashMap<String , Integer>();
    }
    
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public HashMap<String, Integer> getModules() {
        return mod_coef;
    }

    public void setModules(HashMap<String, Integer> modules) {
        mod_coef = modules;
    }

    public void addModCoef(String s , int i) {
        mod_coef.put(s,i);
    }

    public int getCoefMod(String s) {
        return mod_coef.get(s);
    }

    public HashSet<String> getModSet() {
        return new HashSet<String>(mod_coef.keySet());
    }

    @Override
    public String toString() {
        return "Curriculum [id=" + id + ", Modules=" + mod_coef + "]";
    }
}
