
package project_datastructure;

public class Item {
    private int id;
    private String Name;
    private int preperaing_time;
    private float cost;
    private int count;

    public Item(int id, String Name, int preperaing_time, float cost, int count) {
        this.id = id;
        this.Name = Name;
        this.preperaing_time = preperaing_time;
        this.cost = cost;
        this.count = count;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return Name;
    }

    public void setName(String Name) {
        this.Name = Name;
    }

    public int getPreperaing_time() {
        return preperaing_time;
    }

    public void setPreperaing_time(int preperaing_time) {
        this.preperaing_time = preperaing_time;
    }

    public float getCost() {
        return cost;
    }

    public void setCost(float cost) {
        this.cost = cost;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    @Override
    public String toString() {
        return "Item{" + "id=" + id + ", Name=" + Name + ", preperaing_time=" + preperaing_time + ", cost=" + cost
                + "Count= " + count + '}';
    }

    public boolean IsAvailable(int qu) {
        return qu <= count;
    }

    public void dicount(int qu) {
        if (qu <= count)
            count -= qu;
    }
}
