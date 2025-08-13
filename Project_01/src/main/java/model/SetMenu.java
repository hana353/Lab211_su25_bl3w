package model;


import java.util.Objects;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Hanne
 */
public class SetMenu {
    private String menuId;
    private String menuName;
    private double price;
    private String inredients;

    public SetMenu() {
    }

    public SetMenu(String menuId, String menuName, double price, String inredients) {
        this.menuId = menuId;
        this.menuName = menuName;
        this.price = price;
        this.inredients = inredients;
    }

    public String getMenuId() {
        return menuId;
    }

    public void setMenuId(String menuId) {
        this.menuId = menuId;
    }

    public String getMenuName() {
        return menuName;
    }

    public void setMenuName(String menuName) {
        this.menuName = menuName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getInredients() {
        return inredients;
    }

    public void setInredients(String inredients) {
        this.inredients = inredients;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final SetMenu other = (SetMenu) obj;
        if (Double.doubleToLongBits(this.price) != Double.doubleToLongBits(other.price)) {
            return false;
        }
        if (!Objects.equals(this.menuId, other.menuId)) {
            return false;
        }
        if (!Objects.equals(this.menuName, other.menuName)) {
            return false;
        }
        return Objects.equals(this.inredients, other.inredients);
    }

    @Override
    public String toString() {
        return "setMenu{" + "menuId=" + menuId + ", menuName=" + menuName + ", price=" + price + ", inredients=" + inredients + '}';
    }
    
}
