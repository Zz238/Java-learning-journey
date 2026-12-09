package oopextendTest2;

public class BenkeStudent extends Student {
    public BenkeStudent() {
    }

    public BenkeStudent(String name, int age, String grade) {
        super(name, age, grade);
    }

    @Override
    public void study() {
        System.out.println("本科的同学正在学习本科内容");
    }

}
