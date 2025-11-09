class ekclass
{
   int a;
   public int getA()
   {
    return a;
   }
   ekclass(int v)
   {
    this.a=v;
   }
   public int return_one()
   {
    return 1;
   } 
}
class doclass extends ekclass
{
    doclass(int c)
    {
        super(c);
        System.out.println("mai ek constructor hoon");
    }
}
public class cwh_lect46_thisandsuper
{
    public static void main(String args[])
    {
    ekclass e=new ekclass(65);
    doclass d=new doclass(5);
    System.out.println(e.getA());
    }
}