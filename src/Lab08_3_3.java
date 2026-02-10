public class Lab08_3_3 {
    public void main(String[] args) {
        Student s[];

        s = new Student[10];

        for (int i = 0; i < 10; i++) {
            s[i] = new Student();
            s[i].readData();
            s[i].findTotal();
            s[i].computerGrade();
        }

        for (int i = 0; i < 10; i++)
            s[i].showReport();
    }
}
