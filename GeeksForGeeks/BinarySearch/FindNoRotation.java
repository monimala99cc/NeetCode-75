
public class FindNoRotation {
    public int findKRotation(int arr[]) {
        // code here
        int start= 0;
        int end= arr.length-1;
        int mid=0;
        int n= arr.length;
        
        if(n<=0){
            return 0;
        }
        while(start<=end){
            
            if (arr[start] <= arr[end]) {
                
                return start;
                
                }
            
            mid= start +((end-start)/2);
            int prev_idx = (mid - 1 + n) % n;
            int next_idx = (mid + 1) % n;
            
            if(arr[mid] <= arr[prev_idx] && arr[mid] <= arr[next_idx]){
                return mid;
            }
            
            else if(arr[start] <= arr[mid] ){
                start=mid+1;
            }
            
            else{
                end= mid-1;
            }
            
        }
        
        return mid;
    }
}
