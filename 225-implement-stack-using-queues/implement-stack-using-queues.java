class MyStack {
    Queue<Integer> q = new LinkedList<>();

    // public MyStack() {
        
    // }
    
// ADD EFFICIENT APPROACH

    // public void push(int x) {
    //     q.add(x);
    // }
    
    // public int pop() {
    //     int n=q.size();
    //     for(int i=0;i<n-1;i++){
    //         q.add(q.remove());
    //     }
    //     return q.remove();
    // }
    
    // public int top() {
    //      int n=q.size();
    //     for(int i=0;i<n-1;i++){
    //         q.add(q.remove());
    //     }
    //     int p= q.peek();
    //     q.add(q.remove());
    //     return p;
    // }
    
    // public boolean empty() {
    //     return (q.size()==0);
    // }



     public MyStack() {
        
    }
    
    public void push(int x) {
        q.add(x);
        int n=q.size();
        for(int i=0;i<n-1;i++){
            q.add(q.remove());
        }
    }
    
// POP EFFICIENT APPROACH

    public int pop() {
        return q.remove();
    }
    
    public int top() {
        return q.peek();
    }
    
    public boolean empty() {
        return (q.size()==0);
    }
}

/**
 * Your MyStack object will be instantiated and called as such:
 * MyStack obj = new MyStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * boolean param_4 = obj.empty();
 */