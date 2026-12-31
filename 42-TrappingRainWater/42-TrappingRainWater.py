# Last updated: 31/12/2026, 14:27:54
1class Solution(object):
2    def trap(self, height):
3        left = 0
4        right = len(height) - 1
5        max_left = height[left]
6        max_right = height[right]
7        water = 0
8        while left < right:
9            if max_left < max_right:
10                left +=1
11                max_left = max(max_left,height[left])
12                water += max_left - height[left]
13            else:
14                right -=1
15                max_right = max(max_right,height[right])
16                water += max_right - height[right]
17        return water
18            