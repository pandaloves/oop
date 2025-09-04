package se.jensen.meiying.oop;

// Person-klass

public class Person {
    private String name;
    private int age;
    private String city;


    public void introduce(String name, int age, String city) {
        // System.out.println("Hej, jag heter Anna, är 25 år gammal och bor i Stockholm");
        this.name = name;
        this.age = age;
        this.city = city;
        System.out.println("Hej,jag heter " + name + "," + "är " + age + " år gammal och bor i " + city);
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public static void main(String[] args) {
        Person person = new Person();
        //person.introduce("Mary", 20, "Stockholm");

        person.setName("John");
        person.setAge(30);
        person.setCity("Malmö");

        String name = person.getName();
        int age = person.getAge();
        String city = person.getCity();

        person.introduce(name, age, city);

    }
}
