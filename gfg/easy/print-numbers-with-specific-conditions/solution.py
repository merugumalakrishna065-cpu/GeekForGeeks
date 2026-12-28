class Solution:
    def printNumbers(self, n: int) -> list[int]:
        arr = []

        for i in range(1, n + 1):
            if i % 3 == 0:
                continue
            elif i % 7 == 0:
                break

            arr.append(i)

        return arr