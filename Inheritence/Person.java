package Inheritence;

public class Person {
    private String firstName;
    private String lastName;
    private String gender;

    public Person(){}

    public Person(String firstName, String lastName, String gender){
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
    }

    public String getFirstName(){
        return this.firstName;
    }

    public String getLastName(){
        return this.lastName;
    }

    public String getGender(){
        return this.gender;
    }

    public void setFirstName(String newFirstName){
        this.firstName = newFirstName;
    }

    public void setLastName(String newLatsName){
        this.lastName = newLatsName;
    }

    public void setGender(String newGender){
        this.gender = newGender;
    }

    public String toString(){
        String repr = "First name: " + this.firstName + "\n" +
                "Last name: " + this.lastName + "\n" +
                "Gender: " + this.gender;
        return repr;
    }

    public boolean equals(Person otherP){
        return (this.firstName.equals(otherP.getFirstName()) &&
                this.lastName.equals(otherP.getLastName()) &&
                this.gender.equals(otherP.getGender()));
    }

    public static void main(String[] args) {
        Person example = new Person("ABC", "XYZ", "male");
        System.out.println(example.getFirstName());
        System.out.println(example.getLastName());
        System.out.println(example.getGender());
        System.out.println(example);

        example.setFirstName("DEFG");
        example.setLastName("TUVW");
        example.setGender("female");
        System.out.println(example);
    }
}
