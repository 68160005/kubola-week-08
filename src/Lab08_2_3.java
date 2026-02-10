public class Lab08_2_3 {
    public void main(String[] args) {
        Student s1;
        Student s2;

        s1 = new Student();
        s2= new Student();

        s1.readData();
        s2.readData();

        s1.findTotal();
        s2.findTotal();

        s1.computerGrade();
        s2.computerGrade();

        s1.showReport();
        s2.showReport();
    }
}

