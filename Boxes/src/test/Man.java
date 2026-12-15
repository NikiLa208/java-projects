package test;

public class Man {
    private String name;
    private int age;

    public Man(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void ShowInfo(){
        System.out.println("Name " + name);
        System.out.println("Age " + age);
    }
    public void setAge(int age){
        if (age > 0 ){
        this.age= age;}
        else{
            System.out.println("age has to be larger then 0");
        }
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}
