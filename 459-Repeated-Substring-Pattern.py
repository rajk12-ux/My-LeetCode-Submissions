class Solution(object):
    def repeatedSubstringPattern(self, s):
        doubled = s + s
        doubled=doubled[1:len(doubled)-1]
        return s in doubled
        