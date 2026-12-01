/*
*          二分查找思路：
*                   首先定义两个一个左边的边界，一个右边的边界 右边边界是数组长度减一
*                   循环结束条件是当左边边界<=右边边界时候就结束循环，因为数组中直接一个值了
*                   定义中点位置进行判断，如果中点的值刚好是目标数那直接返回中点的下标
*                   继续判断如果nums[mid]这个下标的数<目标数的话说明目标数在右边然后左边的边界变成当前中点位置加1，
*                   因为此时nums[mid]已经被检查过了，所以mid+1检查右边的数，如果>的话说明目标在左边区间所以让mid-1
*
* */


public class LC0704_BinarySearch {
    public int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length -1;
        while(left <= right){
            int mid = left + (right -left) / 2;
            if(nums[mid] == target){
                return mid;
            } else if(nums[mid] < target){
                left = mid +1;
            }else{
                right = mid -1;
            }

        }
        return -1;

    }
}
