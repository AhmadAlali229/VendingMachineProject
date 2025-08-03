
package project_datastructure;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class drink_vending_machine {
    LinkedStack<Item> List_juice;
    LinkedStack<Item> List_cola;
    LinkedStack<Item> List_water;

    public drink_vending_machine() {
        List_juice = new LinkedStack<>();
        List_cola = new LinkedStack<>();
        List_water = new LinkedStack<>();
    }

    // قرائة البياناات المشروبات من الملف
    public void readdata() throws FileNotFoundException {
        Scanner input = new Scanner(new File("C:\\Users\\444000958\\Desktop\\252_Project\\Drinks.txt"));
        while (input.hasNext()) {
            String[] drink = input.nextLine().split(" ");
            if (drink[1].equalsIgnoreCase("Juice")) {
                List_juice.push(new Item(Integer.parseInt(drink[0]), drink[1], 0, Float.parseFloat(drink[3]),
                        Integer.parseInt(drink[2])));
            } else if (drink[1].equalsIgnoreCase("Cola"))
                List_cola.push(new Item(Integer.parseInt(drink[0]), drink[1], 0, Float.parseFloat(drink[3]),
                        Integer.parseInt(drink[2])));
            else if (drink[1].equalsIgnoreCase("Water"))
                List_water.push(new Item(Integer.parseInt(drink[0]), drink[1], 0, Float.parseFloat(drink[3]),
                        Integer.parseInt(drink[2])));

        }
        // Stack_of_water.print();
    }

    // طباعة المياه فقط
    public void printWater() {
        List_water.print();
    }

    // طباعة الكولا فقط
    public void printcola() {
        List_cola.print();
    }

    // طباعة العصير فقط
    public void printjuice() {
        List_juice.print();
    }

    // تقلقل كمية منتج معين من المخزون للمياه
    public Item discountwater(int id, int qu) {
        LinkedStack<Item> s = new LinkedStack<>();
        Item Available = null;
        while (!List_water.isEmpty()) {
            Item item = List_water.pop();
            if (item.getId() == id)
                if (item.getCount() >= qu) {
                    item.dicount(qu);
                    Available = item;
                }
            s.push(item);
        }
        while (!s.isEmpty())
            List_water.push(s.pop());
        return Available;
    }
    // تقلقل كمية منتج معين من المخزون العصير

    public Item discountjuice(int id, int qu) {
        LinkedStack<Item> s = new LinkedStack<>();
        Item Available = null;
        while (!List_water.isEmpty()) {
            Item item = List_water.pop();
            if (item.getId() == id)
                if (item.getCount() >= qu) {
                    item.setCount(item.getCount() - qu);
                    Available = item;
                }
            s.push(item);
        }
        while (!s.isEmpty())
            List_water.push(s.pop());
        return Available;
    }
    // تقلقل كمية منتج معين من المخزون الكولا

    public Item discountcola(int id, int qu) {
        LinkedStack<Item> s = new LinkedStack<>();
        Item Available = null;
        while (!List_cola.isEmpty()) {
            Item item = List_cola.pop();
            if (item.getId() == id)
                if (item.getCount() >= qu) {
                    item.setCount(item.getCount() - qu);
                    Available = item;
                }
            s.push(item);
        }
        while (!s.isEmpty())
            List_cola.push(s.pop());
        return Available;
    }

}
