
public class CountOccurrencesSorted {

    int countFreq(int[] arr, int x) {
        // code here
        
        int count=0;
        
        int start=0;
        int end = arr.length-1;
        
        int resf=-1;
        int resl=-1;
        
      
        while(start<=end){

                   int middle = start + ((end-start)/2);

                   if(arr[middle]==x){

                       resf=middle;
                       //first occurence
                       end=middle-1;
                   }

                   else if (arr[middle]<x){
                       start=middle+1;
                   }

                   else{
                       end=middle-1;
                   }
                   
                   }

               

                   start=0;
                   end= arr.length-1;

                   while(start<=end){

                   int middle = start + ((end-start)/2);

                   if(arr[middle]==x){

                       resl=middle;
                       
                   //last occurence
                       start=middle+1;;
                   }


                   else if (arr[middle]<x){
                       start=middle+1;
                   }

                   else{
                       end=middle-1;
                   }
                   }
        if(resl!=-1 || resf!=-1)  count= resl-resf +1;
        return count;
    }
    
}
