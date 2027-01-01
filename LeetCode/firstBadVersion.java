public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int left = 1 ,  // This show the start of n
            right = n ;  // This show the end of the n 

        while(left < right ){ // This we use when we have to find the fist occ so that the left crosses right not when left and right is equal
 
            int mid = left + (right - left ) / 2 ; // Normal Mid calculation 
            boolean res = isBadVersion(mid); // As the api return the boolean value good or bad i.e if version is bad it return true so we have to find the first bad version too 


            // From above we know that res is boolean if the res is true this we run(bad version ) 
            if(res){ 
                right = mid ; 
            }else{
                left = mid + 1; 
            }
        }
        return left;
    }
}
