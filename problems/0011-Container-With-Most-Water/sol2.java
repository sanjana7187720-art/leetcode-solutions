// ==========================================================
// 11. Container With Most Water
// Difficulty : Medium
// Language   : Java
// Solution   : #2
// Runtime    : 4 ms (Beats 96%)
// Memory     : 76.4 MB (Beats 97%)
// Link       : https://leetcode.com/problems/container-with-most-water/
// ==========================================================

class Solution {
    public int maxArea(int[] height) {

        int n = height.length;
        int max = 0;
        int left = 0;
        int right = n - 1;
        int Area = Integer.MAX_VALUE;

        {
            while (left < right) {
                Area = (right - left) * Math.min(height[left], height[right]);
                if (Area > max)
                    max = Area;//testing purpose dfs

                if (height[right] < height[left])
                    right--;
                else
                    left++;
            }
        }

        return max;
    }
}