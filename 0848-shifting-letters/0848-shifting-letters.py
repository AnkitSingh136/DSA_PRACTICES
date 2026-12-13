class Solution:
    def shiftingLetters(self, s: str, shifts: list[int]) -> str:
        add=sum(shifts)
        result=""
        for i in range(len(s)):
            c_i=ord(s[i])
            c_i+=add%26
            print((c_i-97)%26)
            result+=chr(97+(c_i-97)%26)
            add-=shifts[i]
        return result

        