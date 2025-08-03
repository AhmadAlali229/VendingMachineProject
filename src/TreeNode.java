package project_datastructure;


class TreeNode {
    private int Id;
    private String Name;
    SinglyLinkedList<TreeNode> List_children;
    SinglyLinkedList<Item> List_items;

    public TreeNode() {
        List_children = new SinglyLinkedList<>();
        List_items = new SinglyLinkedList<>();
    }

    public TreeNode(int Id, String Name, SinglyLinkedList<TreeNode> List_children,
            SinglyLinkedList<Item> SLL_of_items) {
        this.Id = Id;
        this.Name = Name;
        this.List_children = List_children;
        this.List_items = SLL_of_items;
    }

    @Override
    public String toString() {
        String List_of_children = "";
        List_items.moveToStart();
        for (int i = 0; i < List_children.size(); i++) {
            List_of_children += List_children.getValue().getId() + ",";
            List_children.next();
        }
        String List_of_item = "";
        List_items.moveToStart();
        for (int i = 0; i < List_items.size(); i++) {
            List_of_item += List_items.getValue().getId() + ",";
            List_items.next();
        }
        return "Name=" + Name + "\nNode_Id=" + Id + "\nlist of child=[" + List_of_children + "]\nlist of item=["
                + List_of_item + "]";
    }

    public Item MaxPrice() {
        Item Max = new Item(0, null, 0, Float.MIN_VALUE, 0);
        if (List_items.size() == 0)
            return Max;

        List_items.moveToStart();
        for (int i = 0; i < List_items.size(); i++) {
            if (Max.getCost() < List_items.getValue().getCost())
                Max = List_items.getValue();
            List_items.next();
        }
        return Max;
    }

    public void printitems() {
        List_items.moveToStart();
        for (int i = 0; i < List_items.size(); i++) {
            System.out.println(List_items.getValue());
            List_items.next();
        }

    }

    public void printCategory() {
        List_children.moveToStart();
        for (int i = 0; i < List_children.size(); i++) {
            System.out.println(List_children.getValue().getId() + " -> " + List_children.getValue().getName());
            List_children.next();
        }
    }

    public TreeNode(int Id, String Name) {
        this.Id = Id;
        this.Name = Name;
        this.List_children = new SinglyLinkedList<>();
        this.List_items = new SinglyLinkedList<>();
    }

    public void addchild(TreeNode n) {

        List_children.addLast(n);
    }

    public void addchild_to_category(int cat_id, TreeNode n) {
        getcategory(cat_id).List_children.addLast(n);
    }

    public void additem(Item item) {
        List_items.addLast(item);
    }

    public void addItem_toCategory(int cat_id, Item n) {
        getcategory(cat_id).List_items.addLast(n);
    }

    public Item getitem(int id) {
        List_items.moveToStart();
        for (int i = 0; i < List_items.size(); i++) {
            if (List_items.getValue().getId() == id)
                return List_items.getValue();
            List_items.next();
        }
        return null;
    }

    public TreeNode getcategory(int id) {
        List_children.moveToStart();
        for (int i = 0; i < List_children.size(); i++) {
            if (List_children.getValue().getId() == id)
                return List_children.getValue();
            List_items.next();
        }
        return null;
    }

    public boolean cheakQuantity(int id, int q) {
        List_items.moveToStart();
        for (int i = 0; i < List_items.size(); i++) {
            if (List_items.getValue().getId() == id && List_items.getValue().getCount() >= q)
                return true;
            List_items.next();
        }
        return false;
    }

    public void decrementcount(int id, int q) {
        List_items.moveToStart();
        for (int i = 0; i < List_items.size(); i++) {
            if (List_items.getValue().getId() == id && List_items.getValue().getCount() >= q) {
                List_items.getValue().setCount(List_items.getValue().getCount() - q);
                return;
            }
            List_items.next();
        }

    }

    /**
     * @return the Id
     */
    public int getId() {
        return Id;
    }

    /**
     * @param Id the Id to set
     */
    public void setId(int Id) {
        this.Id = Id;
    }

    /**
     * @return the Name
     */
    public String getName() {
        return Name;
    }

    /**
     * @param Name the Name to set
     */
    public void setName(String Name) {
        this.Name = Name;
    }

}
