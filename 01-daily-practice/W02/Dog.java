public class Dog {
    private String name;
    private int age;

    public void eat() {
        System.out.println("小狗在吃骨头");
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setAge(int age) {
        if (age >= 0 && age <= 15) {
            this.age = age;
        } else {
            System.out.println("不在合理的年龄范围");
        }

    }

    public int getAge() {
        return age;
    }
}
