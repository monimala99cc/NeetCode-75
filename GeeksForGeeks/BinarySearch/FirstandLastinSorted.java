
import java.util.ArrayList;

public class FirstandLastinSorted {
    
    ArrayList<Integer> find(int arr[], int x) {
        // code here
        int start= 0;
        int end= arr.length-1;
        
        int resf=-1;
        int resl=-1;
        
        ArrayList<Integer> list= new ArrayList<>();
        
        while(start<=end){
            
            int middle = start + ((end-start)/2);
            
            if(arr[middle]==x){
                
                resf=middle;
                //first occurence
                end=middle-1;
            }
            
            //last occurence

            else if (arr[middle]<x){
                start=middle+1;
            }
            
            else{
                end=middle-1;
            }
            }
            
            list.add(resf);
            
            start=0;
            end= arr.length-1;
            
            while(start<=end){
            
            int middle = start + ((end-start)/2);
            
            if(arr[middle]==x){
                
                resl=middle;
                //first occurence
                start=middle+1;;
            }
            
            //last occurence

            else if (arr[middle]<x){
                start=middle+1;
            }
            
            else{
                end=middle-1;
            }
            }
            
            list.add(resl);
            
            return list;
        }
}
