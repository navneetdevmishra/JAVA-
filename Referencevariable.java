class Student {///1 class
    int id;
    String name;

    
    Student(int id, String name) {///function
        this.id = id;
        this.name = name;
    }
}

class Referencevariable {///class 2
    public static void main(String[] args) {

        Student a1 = new Student(12, "navneet");//object 1
        Student a2 = new Student(78, "rahul");///object 2

        System.out.println("student 1: " + a1.name + ", id " + a1.id);///outube 1students 
        System.out.println("student 2: " + a2.name + ", id " + a2.id);//outpu 2 students
    }
}
