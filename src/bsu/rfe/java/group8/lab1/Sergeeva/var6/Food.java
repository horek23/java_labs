package bsu.rfe.java.group8.lab1.Sergeeva.var6;

public abstract class Food implements IConsumable {

    private String name = null;

    public Food(String name) {
        this.name = name;
    }

    public boolean equals(Object arg0) {
        if (!(arg0 instanceof Food)) return false;
        if (name==null || ((Food)arg0).name==null) return false;
        return name.equals(((Food)arg0).name);
    }

    public String toString() {
        return name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public static int quantityFood(Food[] breakfast, Food nameProduct) {
        int n = 0;
        for (Food i : breakfast) {
            if (i != null && i.equals(nameProduct)) {
                n++;
            }
        }
        return n;
    }
}

