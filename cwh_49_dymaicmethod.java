class phone
{
    public void greet()
    {
        System.out.println("good morning");
    }
 public void on()
 {
    System.out.println("turning on the phone");
 }   
}
class smartphone extends phone
{
    public void swagat()
    {
        System.out.println("apka swagat hai");
    }
    public void on()
    {
        System.out.println("turning on the smartphone");
    }
}
public class cwh_49_dymaicmethod
{
    public static void main(String args[])
    {
    //phone obj=new phone();//allowed
    //smartphone smobj=new smartphone();//allowed
    //obj.name();
    phone obj=new smartphone();//it is allowed
    //smartphone smobj=new phone();//it is not allowed
    obj.greet();
    obj.on();//dynamic method dispatch//isse phone ka on() nahi run hoga balki smartphone ka on() run hoga
    //obj.swagat();//ye allowed nahi hoga kyuki reference phone ka hai aur phone class me swagat() method nahi hai //ham log ismeswagat ke alawa kuch bhi use kar sakte haiiii
    
    }
}