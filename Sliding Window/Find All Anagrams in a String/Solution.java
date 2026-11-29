class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> res=new ArrayList<>();

        if(s.length()<p.length()){
            return res;
        }
            int freqs[]=new int[26];
            int freqp[]=new int[26];
        for(int i=0;i<p.length();i++){
                freqp[p.charAt(i)-'a']++;
        }

        int left=0;
        for(int right=0;right<s.length();right++){
                freqs[s.charAt(right)-'a']++;

                if(right-left+1>p.length()){
                    freqs[s.charAt(left)-'a']--;
                    left++;
                }
                

                if (right - left + 1 == p.length()) {

                if (Arrays.equals(freqs, freqp)) {
                    res.add(left);
                }
            }
        }
        return res;
    }
}
