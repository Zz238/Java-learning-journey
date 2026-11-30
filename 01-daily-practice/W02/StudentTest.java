public class StudentTest {
    public static void main(String[] args) {
        Student s = new Student();
        s.setName("张三");
        s.setAge(18);
        s.setHeight(183);
        s.setWeight(60.0);

//        大二期间张三体重增加了10kg
        double  newWight  = s.getWeight() + 10;
        s.setWeight(newWight);
    }
}
