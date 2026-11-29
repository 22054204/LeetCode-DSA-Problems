class Solution {
    int n;
    public boolean divisorGame(int n) {
        this.n = n;
        int alice = 0;
        int bob = 0;
        for(int i=1;i<n;i++){
            if(helper()){
                if(alice<=bob) alice++;
                else if(alice>bob) bob++;
            }
            else if(!helper()) return false;
        }
        return alice>bob;
    }
    public boolean helper(){
        for(int x=1;x<n;x++){
            if(n%x==0){
                n=n-x;
                return true;
            }
        }
        return false;
    }
}