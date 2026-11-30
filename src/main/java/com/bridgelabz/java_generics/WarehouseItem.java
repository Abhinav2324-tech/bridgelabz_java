/*
 * Uses bounded generic storage and wildcard lists to display different kinds
 * of warehouse items.
 */
package com.bridgelabz.java_generics;
import java.util.ArrayList;
import java.util.List;

abstract class WarehouseItem {
    String name;
    WarehouseItem(String name){
        // Store the values needed by the warehouse item.
        this.name=name;
    }
    public void display(){
        // Print the fields that describe the current object.
        System.out.println(name);
    }
}
class Electronics extends WarehouseItem{
    Electronics(String name){
        // Store the values needed by the electronics.
        super(name);
    }
}
class Groceries extends WarehouseItem{
    Groceries(String name){
        // Store the values needed by the groceries.
        super(name);
    }
}
class Furniture extends WarehouseItem{
    Furniture(String name){
        // Store the values needed by the furniture.
        super(name);
    }
}
class Storage<T extends WarehouseItem>{
    private List<T> list=new ArrayList<>();
    public void setList(T item){
        list.add(item);
    }
    public List<T> getList(){
        return list;
    }
}
 class SmartWarehouse{
    public static void displayItems(List<? extends WarehouseItem> items){
        // Visit each item in the items.
        for(WarehouseItem item : items){
            item.display();
        }
    }

    public static void main(String[] args) {
        // Run the sample and display the result at the command line.
        Storage<Electronics>electronicsStorage=new Storage<>();
        electronicsStorage.setList(new Electronics("Laptop"));
        electronicsStorage.setList(new Electronics("Mobile"));

        Storage<Groceries>groceriesStorage=new Storage<>();
        groceriesStorage.setList(new Groceries("Rice"));
        groceriesStorage.setList(new Groceries("Wheat"));

        Storage<Furniture>furnitureStorage=new Storage<>();
        furnitureStorage.setList(new Furniture("Table"));
        furnitureStorage.setList(new Furniture("Bed"));

        displayItems(electronicsStorage.getList());
        displayItems(groceriesStorage.getList());
        displayItems(furnitureStorage.getList());
    }
}
