class Solution {

    public String encode(List<String> strs) {
        String encode = "";
        for(int i=0; i<strs.size(); i++){
            String len = Integer.toString(strs.get(i).length());
            if(len.length()==1){
                len = new String("00" + len);
            }else if(len.length()==2){
                len = new String("0" + len);
            }
            encode = new String(encode + len + strs.get(i));
        }
        System.out.println(encode);
        return encode;
    }

    public List<String> decode(String str) {
         
        List<String> res = new ArrayList<>();
        if(str.length()==0) return res;
        int size = Integer.parseInt(str.substring(0,3));
        for(int i=3; ;){
            String s = str.substring(i, i+size);
            res.add(s);
            i = i+size;
            if(i>=str.length()) break;
            
            size = Integer.parseInt(str.substring(i,i+3));
            i=i+3;
        }
        return res;
    }
}
