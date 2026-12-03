
/*
*       给你一个按 非递减顺序 排序的整数数组 nums，返回 每个数字的平方 组成的新数组，要求也按 非递减顺序 排序
        * 输入：nums = [-4,-1,0,3,10]
        输出：[0,1,9,16,100]
        解释：平方后，数组变为 [16,1,0,9,100]
        排序后，数组变为 [0,1,9,16,100]
        * ----
*       思路：使用双指针
*          1. 是一个从小到大的有序数组，根据示例可得，负数越靠近左边的负数平方越大，证书越靠近右边平方值越大
*           2.所以定义两个指针，一个指向最左边的值--left=0，一个指向数组最右边元素的值---right = nums.length -1
*           3.题目需求是返回一个新数组，，所以创建一个result 这个是最后返回的新数组，还需要再定义一个pos表示插入的位置
*           4.pos初始值为数组长度的最后一个元素的值，也就是排序所需要插入的值，因题目需求说最后返回的数组是需要排序，
*           所以从右往左边插入数值，当最左边数平方比最右边数平方大的时候就把大的那个数插入数组的最后一位，然后因为最左边的数已经比较过了，所
*           以进行自增，反之如果右边较大就存入，右边比过所以右边--，不管谁大pos都要--；最后返回新数组；
*
*
* */


public class LC0977_SortedSquares {
    class Solution {
        public int[] sortedSquares(int[] nums) {
            int n = nums.length;
            int[] result = new int[n];
            int left = 0;
            int right = n - 1;
            int pos = n -1;
            while (left <= right) {
                int leftSquare = nums[left] * nums[left];
                int rightSquare = nums[right] * nums[right];
                if (leftSquare > rightSquare) {
                    result[pos] = leftSquare;
                    left++;
                }else {
                    result[pos] = rightSquare;
                    right--;
                }
                pos--;
            }
            return  result;
        }
    }
}
