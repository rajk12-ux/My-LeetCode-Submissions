func repeatedSubstringPattern(s string) bool {
    doubled := s+s
    doubled = doubled[1 : len(doubled)-1]
    return strings.Contains(doubled, s)
}