class Solution:
    def trap(self, height: List[int]) -> int:
        n = len(height)
        l = 0
        r = n - 1
        leftMax, rightMax = height[l], height[r]
        sum = 0

        while l < r :
            if leftMax < rightMax :
                l += 1
                leftMax = max(leftMax, height[l])
                sum += leftMax - height[l]
            else :
                r -= 1
                rightMax = max(rightMax, height[r])
                sum += rightMax - height[r]
        return sum
        