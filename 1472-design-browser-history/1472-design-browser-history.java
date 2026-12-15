class BrowserHistory {
    public Deque<String> backStack;
    public Deque<String> forwardStack;
    public BrowserHistory(String homepage) {
        this.backStack = new ArrayDeque<>();
        this.forwardStack = new ArrayDeque<>();
        this.backStack.push(homepage);
    }
    
    public void visit(String url) {
        this.backStack.push(url);
        this.forwardStack.clear();
    }
    
    public String back(int steps) {
        while (steps > 0 && this.backStack.size() > 1){
            this.forwardStack.push(this.backStack.pop());
            steps--;
        }
        return this.backStack.peek();
    }
    
    public String forward(int steps) {
        while(steps > 0 && !this.forwardStack.isEmpty()){
            this.backStack.push(this.forwardStack.pop());
            steps--;
        }
        return this.backStack.peek();
    }
}

/**
 * Your BrowserHistory object will be instantiated and called as such:
 * BrowserHistory obj = new BrowserHistory(homepage);
 * obj.visit(url);
 * String param_2 = obj.back(steps);
 * String param_3 = obj.forward(steps);
 */