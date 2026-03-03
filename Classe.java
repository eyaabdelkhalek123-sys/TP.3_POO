public class Classe {
    public static void main(String[] args) {

        Curriculum c=new Curriculum("IT");

        c.addModCoef("POOA", 3);
        c.addModCoef("DevWeb", 2);

        Student s1=new Student("E1",c);
        Student s2=new Student("E2",c);

        s1.addNote("POOA",20.0);
        s1.addNote("POOA",17.0);
        s1.addNote("DevWeb", 17.0);
        s1.addNote("DevWeb", 19.0);

        s2.addNote("POOA", 10.0);
        s2.addNote("POOA", 12.0);
        s2.addNote("DevWeb", 14.0);
        s2.addNote("DevWeb", 13.0);

        StudentGroup groupe=new StudentGroup("DSI23");

        groupe.addStudent(s1);
        groupe.addStudent(s2);

        System.out.println("Moyenne E1: " + s1.average());
        System.out.println("Moyenne E2: " + s2.average());

        System.out.println("---------------");
        System.out.println("Classement :");
        groupe.sort();
    }
}
