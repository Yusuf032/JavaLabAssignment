class Student {
    int id;
    String name;
    String course;

    Student() {
        id = 0;
        name = "Unknown";
        course = "None";
    }

    Student(int id, String name, String course) {
        this.id = id;
        this.name = name;
        this.course = course;
    }

    void display() {
        System.out.println(id + " " + name + " " + course);
    }
}

class GraduateStudent extends Student {
    String degree;

    GraduateStudent(int id, String name, String course, String degree) {
        super(id, name, course);
        this.degree = degree;
    }

    void display() {
        System.out.println(id + " " + name + " " + course + " " + degree);
    }

    public static void main(String[] args) {
        Student s = new Student(1, "Parth", "B.Tech AI");
        GraduateStudent g = new GraduateStudent(2, "Yusuf", "B.Tech AI", "M.Tech");
        s.display();
        g.display();
    }
}
