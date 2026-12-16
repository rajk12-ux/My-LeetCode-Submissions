class Solution(object):
    def toHex(self, num):
        if num == 0:
            return "0"
        n = num & 0xFFFFFFFF
        hex = []
        while n > 0:
            r = n % 16
            if r < 10:
                hex.append(chr(ord('0') + r))
            else:
                hex.append(chr(ord('a') + (r - 10)))
            n //= 16
        return ''.join(reversed(hex))
        