// class Solution {
//     public boolean isAnagram(String s, String t) {
//         if(s.length()!=t.length()){
//             return false;
//         }
//         char[] a=s.toCharArray();
//         char[] b=t.toCharArray();
//         Arrays.sort(a);
//         Arrays.sort(b);
//         return Arrays.equals(a,b);
//     }
// }
// class Solution {
//     public boolean isAnagram(String s, String t) {
//         if(s.length()!=t.length()){
//             return false;
//         }
//         int[] count=new int[26];
//         for(int i=0;i<s.length();i++){
//             count[s.charAt(i)-'a']++;
//             count[t.charAt(i)-'a']--;
//         }
//         for(int i=0;i<26;i++){
//             if(count[i]!=0){
//                 return false;
//             }
//         }
//         return true;
//     }
// }
class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length())
            return false;

        HashMap<Character, Integer> map = new HashMap<>();

        for(int i = 0; i < s.length(); i++) {
            map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0) + 1);
            map.put(t.charAt(i), map.getOrDefault(t.charAt(i), 0) - 1);
        }

        for(int value : map.values()) {
            if(value != 0)
                return false;
        }

        return true;
    }
}