public class Students {
    int id;
    String name;
    Students(int i, String n)
    {
        id=i;
        name=n;
    }
    void display()
    {
        System.out.println(id + " "+ name);
    }
    public static void main(String[] args)
    {
        Students S1 = new Students(101,"nirmala");
        Students S2 = new Students(102,"shanta");
        S1.display();
        S2.display();
    }
}
