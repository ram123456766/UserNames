
public class UserNames

{
    void meth1()
    {
        int a = 10;
        int b = 20;
    int sum = a + b;
        System.out.printf("Sum: %d\n", sum);
    }

    void meth2()
    {
        System.out.println("This is meth2");
        String name = "Rama";
        System.out.println("Name: " + name);

    }


    public static void main(String[] args)
    {
        String[] userNames = {"alice", "bob", "charlie", "dave", "eve"};

        for (String name : userNames)
        {
            System.out.println("User Name: " + name);
        }

        UserNames obj = new UserNames();
        obj.meth1();
    }
}
