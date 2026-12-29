import java.util.*;

class LongestSubArray {
    public int totalElements(int[] arr) {
        // code here
        int i=0;
        int j=0;
        int l=0;
        Map<Integer,Integer>map= new HashMap<>();
        
        while(j<arr.length){
                
            map.put(arr[j], map.getOrDefault(arr[j], 0) + 1);
            
            while(map.size()>2){
                
                int f= map.get(arr[i]);
                f=f-1;
                if(f==0)
                map.remove(arr[i]);
                else{
                    map.put(arr[i],f);
                }
                i++;
            }
            
                
            l=Math.max(l,j-i+1); 
            
            j++;
            
        }
        return l;
    }
}