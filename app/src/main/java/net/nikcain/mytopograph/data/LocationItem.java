package net.nikcain.mytopograph.data;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "locations")
public class LocationItem {
    @PrimaryKey(autoGenerate = true)
    public int id;
    
    public String name;
    public double latitude;
    public double longitude;
    public boolean isSelected;

    public LocationItem(String name, double latitude, double longitude, boolean isSelected) {
        this.name = name;
        this.latitude = latitude;
        this.longitude = longitude;
        this.isSelected = isSelected;
    }
}
