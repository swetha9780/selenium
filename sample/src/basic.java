class testclass{
    int n;
    void print()
    {
        System.out.println("test data");
    }
    void display(int i){
        n=i;
        System.out.println(n);
    }
}
public class basic {
    public static void main(String[] args){
        testclass s1=new testclass();
        testclass s2=new testclass();
        s1.display(50);
        s1.print();
        s2.print();
    }
}
