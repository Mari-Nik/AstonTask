package org.example.task1;

public class Bowl {
    private int food;
    public Bowl(int food){
        this.food = food;
    }
    public void addFood(int amount) {
        if (amount > 0) {
            food += amount;
        }
    }
    public boolean decreaseFood(int amount) {
        if (amount <= food) {
            food -= amount;
            return true;
        }
        return false;
    }
    public int getFood() {
        return food;
    }
}
