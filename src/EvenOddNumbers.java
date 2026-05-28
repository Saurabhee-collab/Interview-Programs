import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class EvenOddNumbers {
    public static void main(String[] args) {
        List<Integer> list= Arrays.asList(5,10,15,25,30,35,40);
        Map<Boolean,List<Integer>> map=list.stream().
                collect(Collectors.partitioningBy(i->i%2==0));
        System.out.println("map is:" +map);

        Set<Map.Entry<Boolean, List<Integer>>> entrySet = map.entrySet();
        
        for(Map.Entry <Boolean, List<Integer>> entry:entrySet){
            List<Integer> list1 = entry.getValue();
            if(entry.getKey()){
                System.out.println("even Numbers");
            }else{
                System.out.println("odd numbers");
            }
            for (int i:list1){
                System.out.println(i);

            }
        }
       
    }
}
