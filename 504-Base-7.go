func convertToBase7(num int) string {
    if num==0{
        return "0"
    }
    neg:=(num<0)
    if neg{
        num =-num
    }
    rem:=[]byte{}
    for num>0{
        rem=append(rem,'0'+byte(num%7))
        num /= 7
    }
    slices.Reverse(rem)
    if neg{
        return "-"+string(rem)
    }
    return string(rem)
}