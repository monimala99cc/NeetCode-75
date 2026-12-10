import java.util.HashMap;
import java.util.Map;

public class ValidAnagram {

   
    public boolean isAnagram(String s, String t) {

        char[] character1=s.toCharArray();
        char [] character2=t.toCharArray();

        Map<Character,Integer> map1= new HashMap<>();
        Map<Character,Integer> map2= new HashMap<>();

        for(Character c :character1){
            int count=0;
            for(int z=0;z<character1.length;z++){
                if(c==character1[z]){
                    count++;
                }

            }
            
            map1.put(c,count);
        }

         for(Character c :character2){
            int count=0;
            for(int z=0;z<character2.length;z++){
                if(c==character2[z]){
                    count++;
                }

            }
            
            map2.put(c,count);
        }
                
        if(map1.equals(map2)){
            return true;
        }

        return false;

    }
    
}
