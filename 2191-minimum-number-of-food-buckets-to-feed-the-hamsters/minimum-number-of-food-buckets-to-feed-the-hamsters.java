class Solution {
    public int minimumBuckets(String hamsters) {
        if(hamsters.length()==1 && hamsters.charAt(0)=='H') return -1;
        if(hamsters.length()==1 && hamsters.charAt(0)=='.') return 0;
        char[] arr = hamsters.toCharArray();
        
        int count = 0;
        int i=0;
        while(i<arr.length){
            if(i==0){
                if(arr[i]=='.' || arr[i]=='B'){
                    i++;
                    continue;
                }
                else if(arr[i]=='H'){
                    if(arr[i+1]=='H') return -1;
                    else{
                        arr[i+1] = 'B';
                        count++;
                    }
                    i++;
                }
            }
            else if(i==arr.length-1){
                if(arr[i]=='H'){
                    if(arr[i-1]!='.' && arr[i-1]!='B') return -1;
                    else if(arr[i-1]=='.'){
                        arr[i-1] = 'B';
                        count++;
                    }
                }
                i++;
            }
            else{
                if(arr[i]=='H'){
                    if(arr[i-1]=='B'){
                        i++;
                        continue;
                    }else if(arr[i+1]=='.'){
                        arr[i+1] = 'B';
                        count++;
                        i++;
                        continue;
                    }else if(arr[i-1]=='.'){
                        arr[i-1] = 'B';
                        count++;
                        i++;
                        continue;
                    }else{
                        return -1;
                    }
                }else if(arr[i]=='.'  || arr[i]=='B'){
                    i++;
                    continue;
                }
            }
        }
        return count;
    }
}


/*

class Solution {
    public int minimumBuckets(String hamsters) {
        if(hamsters.length()==1 && hamsters.charAt(0)=='H') return -1;
        if(hamsters.length()==1 && hamsters.charAt(0)=='.') return 0;
        char[] arr = hamsters.toCharArray();
        
        return solve(arr, 0, 0);
    }
    public int solve(char[] arr, int i, int count){
        if(i==arr.length) return count;
        if(arr[i]=='.' || arr[i]=='B') return solve(arr, i+1, count);
        if(i!=0 && arr[i-1]=='B') return solve(arr, i+1, count);
        
        if(i==0){
            if(arr[i]=='H' && arr[i+1] != '.') return -1;
        }
        if(i==arr.length-1){ 
            if(arr[i]=='H' && (arr[i-1] != '.' && arr[i-1]!='B') ) return -1;
        }
        if(i!=0 && i!=arr.length-1){
            if(arr[i-1]!='.' && arr[i+1]!='.') return -1;
        }
        if(i!=arr.length-1 && arr[i+1]=='.') arr[i+1] = 'B';
        else if(i!=0 && arr[i-1]=='.') arr[i-1] = 'B';
        
        return solve(arr, i+1, count+1);
    }
}

*/