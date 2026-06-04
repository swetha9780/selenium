import java.util.*;
public class stringtoarray {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        ArrayList<String>arr=new ArrayList<>(Arrays.asList(s.split(" ")));
        System.out.println(arr);
        String b=sc.nextLine();
        for(String x:arr)
        {
            if (x==b){

            }
        }


    }
}
