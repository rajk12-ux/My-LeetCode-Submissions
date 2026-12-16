func toHex(num int) string {
    if num == 0 {
        return "0"
    }
    var rep uint32 = uint32(num)
    var hex strings.Builder
    for rep > 0 {
        r := rep % 16
        if r < 10 {
            hex.WriteByte(byte('0' + r))
        } else {
            hex.WriteByte(byte('a' + (r - 10)))
        }
        rep /= 16
    }
    // Reverse
    s := []byte(hex.String())
    var size int=len(s)
    for i:=0;i<size/2;i++ {
        s[i], s[size-i-1] = s[size-i-1], s[i]
    }

    return string(s)
}