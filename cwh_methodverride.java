class a{
    public int a;

    public int harsh()
    {
        return 4;
    }
    public void meth2()
    {
        System.out.println("i am a method 2 of class A");
    }
}
class b extends a{/*method overidding means to over ride a method in the parent class in chils class which is same to same written in the parent
     class l=ike the example in meth2 in bth the classes so the child class will implement its own method meth2 written in its block*/
    public void meth3()
    {
        System.out.println("i am a method 3 of class B ");
    }
    @Override
    public void meth2()//this is method overidding(naam sam par kkaam dono ke alag)
    {
        System.out.println("t am a method 2 of class B");
    }
}
public class cwh_methodverride
{
public static void main(String args[])
{
a A=new a();
A.meth2();

b B=new b();
B.meth2();

}
}