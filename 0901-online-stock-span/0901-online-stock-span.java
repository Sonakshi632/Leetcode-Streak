class StockSpanner {
    ArrayList<Integer> v = new ArrayList<>();
    Stack<int[]> s = new Stack<>();

    public StockSpanner() {
        
    }
    
    public int next(int price) {
        int i = v.size();
        while(!s.isEmpty() && s.peek()[0] <= price){
            s.pop();
        }
        v.add(s.isEmpty() ? -1 : s.peek()[1]);
        s.push(new int[]{price , i});
        return i - v.get(i);
    }
}
