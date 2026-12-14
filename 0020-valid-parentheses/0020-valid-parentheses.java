class Solution {
    public boolean isValid(String s) {
                char []stack=new char[s.length()];
                int top=-1;
                boolean vaild=true;
                for(int i=0;i<s.length();i++){
                    char ch=s.charAt(i);
                    if(ch=='{'||ch=='('||ch=='['){
                        top++;
                        stack[top]=ch;
                    }
                    else if(top==-1){
                        vaild=false;
                        break;
                    }
                   else if (((ch == '}') && (stack[top] == '{')) ||
         ((ch == ']') && (stack[top] == '[')) ||
         ((ch == ')') && (stack[top] == '('))) {
                        top--;
                    }
                    else {
                        vaild =false;
                    }
                }
                return vaild && top==-1;
                    }
                    }
                    


    

              