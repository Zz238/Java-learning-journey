package oopextendTest2;

public class Test2 {
    public static void main(String[] args) {
        BenkeStudent bs = new BenkeStudent("张三",18,"大二");
        System.out.println(bs.getName() + bs.getAge() + bs.getGrade());
        bs.eat();
        bs.sleep();
    }
}
