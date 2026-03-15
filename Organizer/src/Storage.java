import Resources.Resource;

import java.util.HashMap;
import java.util.Map;

public class Storage {
    public Map<String, Integer> ownedResources = new HashMap<>();

    public void removeResource(String name, int amount){
        if(amount > 0) {
            int newRes = ownedResources.get(name) - amount;
            if (newRes >= 0) {
                ownedResources.put(name, newRes);
            } else {
                //throw error here
            }
        } else {
            //throw error here
        }
    }

    public void addResource(String name, int amount){
        if(amount > 0){
            int newRes = ownedResources.get(name)+amount;
            ownedResources.put(name, newRes);
        } else{
            //throw error here
        }
    }

    public int getAmountResources(String name){
        return ownedResources.get(name);
    }
}
