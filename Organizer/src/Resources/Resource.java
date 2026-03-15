package Resources;

import Producers.Producer;

import java.util.HashMap;
import java.util.Map;

public abstract class Resource {
    public String name = "";
    public Producer producedBy = null;
    public int timeinMin = 0;
    public Map<String, Integer> neededResources = new HashMap<>();

    public void produce(){
    }

    public int collect(){
        return 0;
    }
}
