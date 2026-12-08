class Solution(object):
    def convertToBase7(self, num):
        if num == 0:
             return "0"
        neg = (num < 0)
        num = abs(num)
        rem=[]
        while num != 0 :
            rem.append(str(num % 7))
            num //= 7
        rem.reverse()
        if neg:
            return "-" + ''.join(rem)
        return ''.join(rem)
        