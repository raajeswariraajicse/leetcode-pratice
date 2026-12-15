class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> s=new Stack<>();
        for(int i=0;i<tokens.length;i++){
            String t=tokens[i];
           if(t.equals("+") || t.equals("*") ||
               t.equals("-") || t.equals("/") ||
               t.equals("%")) {
                int a=s.pop();
                int b=s.pop();
                int result=0;
                switch(t){
                    case "+":
                    result=a+b;
                    break;
                    case "-":
                    result=b-a;
                    break;
                    case "/":
                    result=b/a;
                    break;
                    case "*":
                    result=a*b;
                    break;
                    case"%":
                    result=a%b;
                    break;
                }
                s.push(result);
            }
            else{
                s.push(Integer.parseInt(t));
            }
        }
        return s.pop();
            }

                    
                }
            
        
        

        