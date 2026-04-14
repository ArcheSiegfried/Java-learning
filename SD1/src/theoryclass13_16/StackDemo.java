package theoryclass13_16;
import java.util.ArrayList;

public class StackDemo {
	
	    private ArrayList<String> elements;
	    
	    public StackDemo() {
	        this.elements = new ArrayList<String>();
	    }
	    
	    public boolean isEmpty() {
	    	if (elements.isEmpty()) {
	    		return true;
	    	}
	    	else {
	    		return false;
	    	}
	    }
	    
	    public int getSize() {
	        return elements.size();
	    }
	    
	    // 出栈，从容器中真正移除最上面的元素（栈顶元素）
	    public String pop() {
	    	String top = elements.get(0);
	    	elements.remove(0);
	        return top;
	    }
	    // 返回最上面的元素（栈顶元素），但不移除
	    public String peek() {
	        return elements.get(0);
	    }
	    
	    // 向栈中压入一个元素（压栈）
	    public void push(String element) {
	    	elements.add(0,element);
	    }
	    // 返回元素所在的位置
	    public int search(String element) {
	        return elements.indexOf(element);
	    }
	    
	    public String getIndexOf(int index) {
	    	return elements.get(index);
	    	}

	
}
