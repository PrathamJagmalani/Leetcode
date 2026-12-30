class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        if(nums1.length>nums2.length){
           return intersection(nums2,nums1);
        }
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        
        List<Integer> list=new ArrayList<>();
        int i=0;
        int start=0;
        while(i<nums1.length){
        if(i>0 && nums1[i]==nums1[i-1]){
            i++;
            continue;
        }
        
        int end=nums2.length-1;
       int target=nums1[i];
        
        while(start<=end){
            
            int mid=start+(end-start)/2;

            if(nums2[mid]==target){
             list.add(target);
             start=mid+1;
             break;
            }else if(nums2[mid]<target) start=mid+1;
            else end=mid-1;
        }
        if(start>=nums2.length) break;
        i++;
      }
      int[] result=new int[list.size()];
      int j=0;
      for(Integer p : list){
        result[j++]=p;
      }
      return result;
      
    }
}