package ComparatorComparable;

public class StudentComparable implements Comparable<StudentComparable>{

    int rollNo;
    String name;
    float marks;

    public StudentComparable(int rollNo, String name, float marks){
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return rollNo +" "+name+" "+marks;
    }

    @Override
    public int compareTo(StudentComparable anotherStudentComparable) {
//        int x = this.rollNo;
//        int y = anotherStudentComparable.rollNo;
//        return (x < y) ? -1 : ( (x==y) ? 0 : 1); //-1 x<y don't swap, 0 x==y don't swap, 1 x>y swap.
//        return Integer.compare(this.rollNo,anotherStudentComparable.rollNo); //--> Integer.compare(x,y) calls 24line check (ctrl+click).
//        return x-y; all three return for checking int values.

//        for checking strings
//        return this.name.compareTo(anotherStudentComparable.name); //ascending

//       All these methods compares(first and second) and gives ascending order, to get descending compare (second and first) instead of first and second.
        return anotherStudentComparable.name.compareTo(this.name); //descending
    }
}
