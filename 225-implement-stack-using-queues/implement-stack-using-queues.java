class MyStack {

    Queue<Integer> q1;
    Queue<Integer> q2;

    public MyStack() {
        q1 = new LinkedList<>();
        q2 = new LinkedList<>();
    }
    
    public void push(int x) {
        q1.add(x);
    }
    
    public int pop() {
        int value;
        int n = q1.size();

        for(int i=0;i<n-1;i++){
            q2.add(q1.remove());
        }

        value = q1.remove();

        for(int i=0;i<n-1;i++){
            q1.add(q2.remove());
        }

        return value;
    }
    
    public int top(){
        int value;
        int n = q1.size();
        for(int i=0;i<n-1;i++){
            q2.add(q1.remove());
        }

        value = q1.remove();
        q2.add(value);

        for(int i=0;i<n;i++){
            q1.add(q2.remove());
        }

        return value;
    }
    
    public boolean empty() {
        return q1.isEmpty();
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