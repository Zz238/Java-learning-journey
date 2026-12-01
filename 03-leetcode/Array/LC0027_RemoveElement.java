
/*
*       利用快慢指针，首先快慢指针都指向零索引，
        * 当快指针不超过数组边界值的情况下判断，
        * 如果快指针不是要移除的目标，
        * 那就让慢指针的位置填入快指针的位置
        * 然后快慢指针同时自增继续寻找，
        * 当快指针的位置等于目标数的时候就移除目标数，然后快指针自增
        * 直到结束返回慢指针当前的位置就是数组剩余的元素
*
*
*
* */




public class LC0027_RemoveElement {
    public int removeElement(int[] nums, int val) {
        int slow = 0;
        int fast = 0;
        while(fast < nums.length){
            if(nums[fast] != val){
                nums[slow] = nums[fast];
                slow++;
            }
            fast++;
        }
        return slow;
    }
}
