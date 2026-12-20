/**
 * // This is the interface that allows for creating nested lists.
 * // You should not implement it, or speculate about its implementation
 * public interface NestedInteger {
 *
 *     // @return true if this NestedInteger holds a single integer, rather than a nested list.
 *     public boolean isInteger();
 *
 *     // @return the single integer that this NestedInteger holds, if it holds a single integer
 *     // Return null if this NestedInteger holds a nested list
 *     public Integer getInteger();
 *
 *     // @return the nested list that this NestedInteger holds, if it holds a nested list
 *     // Return empty list if this NestedInteger holds a single integer
 *     public List<NestedInteger> getList();
 * }
 */
public class NestedIterator implements Iterator<Integer> {
    public Queue<Integer> Q;
    public NestedIterator(List<NestedInteger> nestedList) {
        Q = new LinkedList<>();
        helper(Q, nestedList, 0, nestedList.size());
    }

    public static void helper(Queue<Integer> Q, List<NestedInteger> list, int idx, int size){
        if(idx == size){
            return;
        }

        //Case 1 - Encounter a Nested List
        if(!list.get(idx).isInteger()){
            helper(Q, list.get(idx).getList(), 0, list.get(idx).getList().size());
        }else{
            Q.add(list.get(idx).getInteger());
        }
            
        helper(Q, list, ++idx, size);
        return;
    }

    @Override
    public Integer next(){
        return Q.remove();
    }

    @Override
    public boolean hasNext() {
        if(Q.isEmpty()){
            return false;
        }

        return true;
    }
}

/**
 * Your NestedIterator object will be instantiated and called as such:
 * NestedIterator i = new NestedIterator(nestedList);
 * while (i.hasNext()) v[f()] = i.next();
 */