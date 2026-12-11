class Student {
    private String name;

    public String getName() {
        return name;
    }
    public void SetName(String name) {
        this.name = name;
    }
}

 class getsaid {
    public static void main(String[] args) {
        Student s = new Student();
        s.SetName("Jack Peter");
        System.out.println(s.getName());
    }
}
