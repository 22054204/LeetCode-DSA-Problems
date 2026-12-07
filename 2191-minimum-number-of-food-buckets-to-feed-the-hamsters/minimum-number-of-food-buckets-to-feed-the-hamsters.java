class Solution {
    public int minimumBuckets(String hamsters) {
        if(hamsters.length()==1 && hamsters.charAt(0)=='H') return -1;
        if(hamsters.length()==1 && hamsters.charAt(0)=='.') return 0;
        char[] arr = hamsters.toCharArray();

        int count = 0;
        for(int i=0;i<arr.length;i++){
            if(i==0){
                if(arr[i]=='.' || arr[i]=='B'){
                    continue;
                }
                else if(arr[i]=='H'){
                    if(arr[i+1]=='H') return -1;
                    else{
                        arr[i+1] = 'B';
                        count++;
                    }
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
            }
            else{
                if(arr[i]=='H'){
                    if(arr[i-1]=='B'){
                        continue;
                    }else if(arr[i+1]=='.'){
                        arr[i+1] = 'B';
                        count++;
                        continue;
                    }else if(arr[i-1]=='.'){
                        arr[i-1] = 'B';
                        count++;
                        continue;
                    }else{
                        return -1;
                    }
                }else if(arr[i]=='.'  || arr[i]=='B'){
                    continue;
                }
            }
        }
        return count;
    }
}