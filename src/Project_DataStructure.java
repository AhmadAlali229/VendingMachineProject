package project_datastructure;


import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Project_DataStructure {

    static Menue menue = new Menue();
    static Order order = new Order();
        

    static LinkedQueue<Order> queue_order = new LinkedQueue<>();
    static LinkedStack<Order> stackDrink = new LinkedStack<>();
    static drink_vending_machine Drink_machine = new drink_vending_machine();

    



 

    public static void Inventory_Management(Order neworder) {
        SinglyLinkedList<Item> orderslist = neworder.getSll();
        SinglyLinkedList<Integer> quan = neworder.getQuantity();
        orderslist.moveToStart();
        quan.moveToStart();
        for (int i = 0; i < orderslist.size(); i++) {
            menue.dicrement(orderslist.getValue().getId(), quan.getValue());
            orderslist.next();

            quan.next();
        }
    }

    public static void Machine_Organization() {
        if (stackDrink.size() == 0) {
            System.out.println("<<<<No Drink Order>>>>");
            return;
        }
        while (!stackDrink.isEmpty()) {
            Order order = stackDrink.pop();
            System.out.println("Order No>> " + order.getNum() + " Time: " + order.getTotal_Time());
            order.printDrink();
        }
    }
    public static void printmenue(){
        menue.printMenue();
    }
    //3 additem
    public static void additem(int cat,Item t){
        menue.additem(cat, t);
        printmenue();
    }

    public static void Order_Collection() throws InterruptedException {
        if (queue_order.length() == 0) {
            System.out.println("<<No Order in the Queue>>");
            return;
        }
        while (queue_order.length() > 0) {
            Order it = queue_order.dequeue();
            // Inventory_Management(it);
            System.out.println("Order No>> " + it.getNum() + " Time: " + it.getTotal_Time());
            it.printitem();
            if (it.getDrink().size() > 0)
                stackDrink.push(it);

        }
        System.out.println("ALL Orders Done>>>>>>>>>");
    }

    public static void readmenue() throws FileNotFoundException {
        Scanner readitem = new Scanner(new File("C:\\Users\\444000958\\Desktop\\252_Project\\items.txt"));
        int i = 2;
        TreeNode cat = new TreeNode();
        while (readitem.hasNext()) {
            String t = readitem.nextLine();
            String item[] = t.split(" ");
            if (item.length != 5 && i > 2) {
                menue.addCategory(1, cat);

                cat = new TreeNode(i, t);
                i++;
            } else if (item.length != 5) {
                cat = new TreeNode(i, t);
                i++;
            } else {
                cat.additem(new Item(Integer.parseInt(item[0]), item[1], Integer.parseInt(item[2]),
                        Float.parseFloat(item[3]), Integer.parseInt(item[4])));
            }
        }
        menue.addCategory(1, cat);
        readitem.close();
    }

    public static void main(String[] args) throws FileNotFoundException, InterruptedException {
        readmenue();
        int itemnum=25;
        Drink_machine.readdata();
        
        Scanner input = new Scanner(System.in);
        int ch, chcat = 1, chitem;
        char YN = ' ', YND = ' ';

        do {
            System.out.println(
                    "1-To Make Orderes(Print + order) \n2-Add New Item to the menu \n3-Kitchen status\n4-back to main menu\n5-Exit\n"
                            + "\nSelect >>>");
            ch = input.nextInt();
            switch (ch) {

                case 1:
                    do {
                        chcat = 1;
                        do {
                            System.out.println("<<Please enter your Category number>>");
                            menue.printChildCategory(chcat);
                            chcat = input.nextInt();
                        } while (menue.havechild(chcat));
                        if (menue.checkCategory(chcat) == true) {

                            System.out.println("Please enter Item_number");
                            menue.printitem(chcat);
                            chitem = input.nextInt();
                            System.out.println("Enter Quantity:");
                            int qu = input.nextInt();
                            if (menue.checkQuantity(chitem, qu))
                                order.addItem(menue.getItem(chitem), qu);
                            else
                                System.out.println("Please enter another Quantity");
                            System.out.println("Continue Y/N");
                            YN = input.next().charAt(0);
                        } else {
                            System.out.println("Select Another Category");
                        }
                    } while (YN != 'N' && YN != 'n');
                    input.nextLine();

                    System.out.println("YOu Need Drinks...!(Y/N)");
                    YND = input.next().charAt(0);
                    if (YND == 'Y' || YND == 'y') {
                        do {
                            System.out.println("1-Water 2-Cola 3-Juice 4-Exit");
                            chcat = input.nextInt();
                            if (chcat == 1) {
                                Drink_machine.printWater();
                                System.out.println("Please enter Item_number");
                                chitem = input.nextInt();

                                System.out.println("Enter Quantity:");
                                int quantity = input.nextInt();
                                Item dit = Drink_machine.discountwater(chitem, quantity);
                                if (dit == null)
                                    System.out.println("Enter another Quantity");
                                else
                                    order.addItemDrink(dit, quantity);

                            } else if (chcat == 2) {
                                Drink_machine.printcola();
                                System.out.println("Please enter Item_number");
                                chitem = input.nextInt();
                                System.out.println("Enter Quantity:");
                                int qu = input.nextInt();
                                Item dit = Drink_machine.discountcola(chitem, qu);
                                if (dit == null)
                                    System.out.println("Enter another Quantity");
                                else
                                    order.addItemDrink(dit, qu);
                            } else if (chcat == 3) {
                                Drink_machine.printjuice();
                                System.out.println("Please enter Item_number");
                                chitem = input.nextInt();
                                System.out.println("Enter Quantity:");
                                int qu = input.nextInt();
                                Item dit = Drink_machine.discountjuice(chitem, qu);
                                if (dit == null)
                                    System.out.println("Enter another Quantity");
                                else
                                    order.addItemDrink(dit, qu);
                            }
                        } while (chcat != 4);

                    }
                    queue_order.enqueue(order);
                    Inventory_Management(order);
                    System.out.println("<<<Order Confirmed>>>");
                    order.printOrder();
                    break;

                case 2 :
                System.out.println("Please enter id and the name , and cost and time and quantity");
                int id1 = input.nextInt();
                String name1 = input.next();
                float cost = input.nextFloat();
                int time = input.nextInt();
                int quan = input.nextInt();

                System.out.println("please enter the subcatgory to add the item");
                int id2 = input.nextInt();
               
                    Item newItem = new Item(id1, name1, time, cost, quan);
                    additem(id2, newItem);
                break;

                case 3 : 
            
                System.out.println("Orders in waiting :");
                
                order.printOrder();
                 order = new Order();

                
                break;

               
            }

        } while (ch != 5);

    }

}
