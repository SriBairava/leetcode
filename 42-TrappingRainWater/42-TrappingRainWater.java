// Last updated: 31/12/2026, 14:17:19
1class Solution {
2    public int trap(int[] height) {
3        int left = 0;
4        int right = height.length - 1;
5        int maxleft = height[left];
6        int maxright = height[right];
7        int water = 0;
8        while(left < right){
9            if(maxleft < maxright){
10                left ++;
11                maxleft = Math.max(maxleft,height[left]);
12                water += maxleft - height[left];
13            }
14            else{
15                right --;
16                maxright = Math.max(maxright,height[right]);
17                water += maxright - height[right];
18            }
19        }
20    return water;
21    }
22}