package POJO;
//pojo class

public class Employee {

    public Employee(){
        System.out.println("No Arg constructor is called!!!!");
    }

    private int id; //making all private is mandatory but a good practice
    public String name;
    protected double salary;

    public void setId(int id){
        this.id = id;
    }

    public int getId(){
        return id;
    }



}
