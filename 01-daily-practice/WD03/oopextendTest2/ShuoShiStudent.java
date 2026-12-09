package oopextendTest2;

public class ShuoShiStudent extends Student{
    public ShuoShiStudent() {
    }

    public ShuoShiStudent(String name, int age, String grade) {
        super(name, age, grade);
    }

    @Override
    public void study() {
        System.out.println("硕士研究生正在攻读硕士学位");
    }
}
