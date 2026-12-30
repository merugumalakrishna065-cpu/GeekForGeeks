
class Solution:
    def binaryToDecimal(self, b):
        r = 0
        for n in range(0, len(b)):
            i = 2 ** n * int(b[len(b)-1-n])
            r = r + i
        return r
