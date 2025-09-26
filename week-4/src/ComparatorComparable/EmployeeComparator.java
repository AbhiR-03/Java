package ComparatorComparable;

public class EmployeeComparator implements Comparable<EmployeeComparator>{

    int exp;
    float salary;
    String name;

    @Override
    public int compareTo(EmployeeComparator o) {
        return 0;
    }
}

// Integer class have 'compareTo' method, if we want to use 'compareTo' method to get reverse order we can't.
//If we want to we can by @Overriding the method.But the 'Integer' class is 'final class' we can't extend,hence we can't override.

//that's why comparator.
//comparator use case 1: To change the order of default class (Integer).
//use case 2: in multiple different forms if we want to sort data. eg: Height,Marks,Name.