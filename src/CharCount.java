 import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
public class CharCount {
    public static void main(String[] args) {
        //1
        String inputString;
        //2
        Scanner scanner = new Scanner(System.in);
        //3
        int count;
        //4
        System.out.println("Enter a string : ");
        //5
        inputString = scanner.nextLine();
        //6
        HashMap<Character, Integer> map = new HashMap<>();
        //7
        for (char character : inputString.toCharArray()) {
            //8
            if (map.containsKey(character)) {
                count = map.get(character);
              
                map.put(character, count + 1);
            } else {
                map.put(character, 1);
             }
        }
        //9
        //System.out.println(map.containsKey(key) + " : " + map.values());

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
   }
}
/*Enter a string : 
RanchiHazaribagh
a : 4
R : 1
r : 1
b : 1
c : 1
g : 1
h : 2
H : 1
i : 2
z : 1
n : 1
 * */