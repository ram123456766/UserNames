
public class UserNames

{
    void meth1()
    {
        int a = 10;
        int b = 20;
    int sum = a + b;
        System.out.printf("Sum: %d\n", sum);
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
