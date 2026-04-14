import java.util.*;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.*;
public class TaskManager extends ArrayList<GeneralTask> {
	private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    // Notice how we do not have to implement constructors or methods such as add(), 
    // because we are extending ArrayList<GeneralTask>, so we get all of those methods by inheritance.

    public void printAll() {
        for(GeneralTask t : this) { // this object is a list of tasks, so we can use the keyword "this" to refer to the list
            t.print();
        }
    }
    
    /*
    public static ArrayList<GeneralTask> search(GeneralTask task_input,String str) {
       // Returns the list of all tasks whose description contains the string str.
       // For example, if the str = "cook", and a task's description is "Learn cooking" or "cook dinner", then
       // that task should be found in the returned list of tasks.
    	
    	ArrayList<GeneralTask> searchResult = new ArrayList<GeneralTask>();
        if (task_input.description.contains(str)) {
               searchResult.add(task_input);
               break;          // 找到一个匹配就跳出，不用检查剩下的 keyword
        }
    	
    	return searchResult;
        }
        */
    
    public int removeOld(int date) {
        // Removes all the tasks whose deadline is smaller than date. Returns the number of taks removed.
        // (The idea is that we're removing old tasks.)
        throw new UnsupportedOperationException("Feature not yet implemented!");
    }
    
    public int removeDuplicates() {
        // Removes any duplicate entries in the list. Returns the number of taks removed.
        throw new UnsupportedOperationException("Feature not yet implemented!"); 
    }
    
    public void saveToFile(String filename) throws IOException{
        // Saves all the information in this TaskManager to the file named in the argument.
        // The format of this file has to be such that it can be recognized by the loadFromFile method
    	try (BufferedWriter bw = new BufferedWriter(new FileWriter(filename))) {
    	    gson.toJson(this, bw);
    	    }
    }
    
    public void loadFromFile(String filename) {
        // Loads the information stored in the file named in the argument.
        // If the file was produced by the saveToFile method, 
        // this method should repopulate the TaskManager with the saved data.
        throw new UnsupportedOperationException("Feature not yet implemented!");
    }    
     
}
