class my_employee
{
    private int id;//this is constructor file
    private String name;

    public String getname()
    {
        return name;
    }
    public void setname(String n)
    {
        this.name=n;
    }
    public void setid(int i)
    {
        this.id=i;
    }
    public int getid()
    {
        return id;
    }
}
public class hello
{
public static void main(String args[])
{
    my_employee harsh=new my_employee();
    harsh.setname("hi my name is harsh");
    System.out.println(harsh.getname());
    harsh.setid(234);
    System.out.println(harsh.getid());
}
} 