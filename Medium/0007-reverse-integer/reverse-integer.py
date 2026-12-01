class Solution:
    def reverse(self, x: int) -> int:
        rev=0
        su=0
        sign = -1 if x < 0 else 1
        x = abs(x)

        while x>0:
            if rev>214748364:
                return 0
            rev = rev*10 + x%10
            x//=10
        rev*=sign
            
        return rev

        