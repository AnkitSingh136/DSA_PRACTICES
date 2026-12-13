class Solution:
    def replaceDigits(self, s: str) -> str:
        result=""
        for i in range(len(s)):

            if i%2==0:
                a=ord(s[i])
                result+=s[i]
            else:
                n=int(s[i])
                n+=a
                result+=chr(n)
        return result


