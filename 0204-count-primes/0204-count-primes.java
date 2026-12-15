class Solution {
    public int countPrimes(int limit) {
        if (limit<2) return 0;
        boolean[] sieves = new boolean[limit];
        for (int index= 0; index < limit; index++)
            sieves [index] = true;
            sieves[0] = false; sieves [1] = false;
            for (int index = 2; index*index<limit; index++) {
                if (sieves [index]){
                    for (int jack = index*index; jack < limit; jack += index)
                        sieves [jack] =false;
                }
            }
            int count = 0;
            for (int index = 2; index < limit; index++){
                if (sieves[index]) count++;
            }
            return count;
    }
}