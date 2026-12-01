public class StudentTest03 {
    public static void main(String[] args) {
        Student03 s1 = new Student03();
        s1.name = "小明";
        s1.age = 18;
        Student03.teacherName = "小王老师";

        Student03 s2 = new Student03();
        s2.name = "小张";
        s2.age = 20;
        System.out.println(s1.name + " " + s1.age + Student03.teacherName + " " + s2.name + " " + s2.age);
    }
}
