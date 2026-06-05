
public class Statickeyboard {
    public static void main(String args[]){

    Student s = new Student();
    s.schoolName ="AAS"; // ek ber he memry create hoga phir nhe 
    //System.out.println(s.schoolName);

    Student s1 = new Student();
    System.out.println(s1.schoolName); 

}
}


class Student{
     static int percentage(int Physics, int Chemistry, int Biology){
        return (Physics + Chemistry + Biology) / 3;
     }

    String name;
    int roll;
    //static
    static String schoolName;
 
    void setName(String name){
        this.name=name;
    }

       String getName(){
        return this.name;
    }

}
