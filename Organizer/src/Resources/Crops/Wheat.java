package Resources.Crops;

import Resources.Crop;

public class Wheat extends Crop {
    public Wheat(){
        name = "Wheat";
        timeinMin = 2;
        neededResources.put("Wheat",1);
    }
}
