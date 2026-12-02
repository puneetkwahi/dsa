package phase_three;

import java.util.LinkedList;
import java.util.List;

public class MinStack {
    List<Integer> list = new LinkedList<>();
    List<Integer> minList = new LinkedList<>();
    MinStack() {
    }
    public void push(int num) {
        list.add(num);
        int lastElement = minList.size() - 1;
        if(minList.isEmpty() || num <= minList.get(lastElement)) {
            minList.add(num);
        } else {
            minList.add(minList.get(lastElement));
        }
    }
    public void pop() {
        list.remove(list.size()-1);
        minList.remove(minList.size()-1);
    }
    public int top() {
        return list.get(list.size()-1);
    }
    public int getMin() {
        return minList.get(list.size()-1);
    }
    public static void main(String[] args) {
        /*
        push(5) → main: [5]       mins: [5]        ← 5 is the min so far
        push(3) → main: [5,3]     mins: [5,3]      ← 3 < 5, new min is 3
        push(7) → main: [5,3,7]   mins: [5,3,3]    ← 7 > 3, min stays 3
        getMin() → peek mins → 3 ✅
        pop()   → main: [5,3]     mins: [5,3]      ← pop both
        pop()   → main: [5]       mins: [5]        ← pop both
        getMin() → peek mins → 5 ✅
         */
        MinStack ms = new MinStack();
        ms.push(5);
        ms.push(3);
        ms.push(7);
        System.out.println(ms.getMin());  // 3
        System.out.println(ms.top());     // 7
        ms.pop();
        System.out.println(ms.getMin());  // 3
        ms.pop();
        System.out.println(ms.getMin());  // 5
    }
}
