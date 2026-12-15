class Solution {
    public int compress(char[] chars) {
        int stop=0, index=0, size = chars.length;
        while(index<size){
            char ch = chars[index];
            int count=0;
            while(index<size&&chars[index]==ch){
                index++;
                count++;
            }
            chars[stop]=ch;
            stop++;
            if (count>1){
                String digit= String.valueOf(count);
                for (int pos=0; pos<digit.length(); pos++){
                    chars[stop]=digit.charAt(pos);
                    stop++;
                }
            }
        }
        return stop;
    }
}