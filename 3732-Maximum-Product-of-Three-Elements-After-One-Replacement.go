func maxProduct(nums []int) int64 {
    maxx := -1
    maxIdx := -1
    for i, x := range nums {
        if(x<0){
            x=-x
        }
        if x > maxx {
            maxx = x
            maxIdx = i
        }
    }
    sec_max := -1
    for i, x := range nums {
        if(x<0){
            x=-x
        }
        if(i==maxIdx){
            continue
        }
        if x > sec_max {
            sec_max = x
        }
    }
    return int64(100000)*int64(maxx)*int64(sec_max)
}