class Solution {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        int len = flowerbed.length;
        if (n == 0) return true;
        if(len == 1){
            return flowerbed[0] == 0 ? true : false;
        }
        int k = n;
        for(int i = 0; i < len; i++){
            if(flowerbed[i] == 1) continue;
            else {
                if(i == 0 && flowerbed[i+1] == 0){
                    k--;
                    flowerbed[i] = 1;
                } else if(i == len - 1 && flowerbed[i-1] == 0){
                    k--;
                    flowerbed[i] = 1;
                }
                else if(i > 0 && i < len && flowerbed[i-1] == 0 && flowerbed[i+1] == 0){
                    k--;
                    flowerbed[i] = 1;
                }
            }
        }

        return k <= 0 ? true : false;
    }
}