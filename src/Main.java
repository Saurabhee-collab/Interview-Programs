abstract class A
{
    protected abstract void firstMethod();
    public void secondMethod()
    {
        System.out.println("SECOND");
        firstMethod();
    }
}
abstract class B extends A
{
    @Override
    public void firstMethod()
    {
        System.out.println("FIRST");
        thirdMethod();
    }
     abstract void thirdMethod();
}
class C extends B
{
    @Override
    void thirdMethod()
    {
        System.out.println("THIRD");
    }
}
public class Main
{
    public static void main(String[] args)
    {
        C c = new C();
        c.firstMethod();
        c.secondMethod();
        c.thirdMethod();
    }
}