
package project_datastructure;


public class Menue {
    TreeNode root;

    public Menue() {
        root = new TreeNode(1, "Menue");
    }

    
    public boolean havechild(int catgo) {
        return havechild(root, catgo);
    }

    private boolean havechild(TreeNode t, int catgo) {
        if (t == null)
            return false;
        if (t.getId() == catgo && t.List_children.size() > 0)
            return true;
        if (t.getId() == catgo)
            return false;
        t.List_children.moveToStart();
        for (int i = 0; i < t.List_children.size(); i++) {
            if (havechild(t.List_children.getValue(), catgo) == true)
                return true;
            t.List_children.next();
        }
        return false;

    }

    // التاكد من وجود قسم معين عن طريق رقم القسم checking if there is a specific
    // catgory using catgory id
    public boolean checkCategory(int cat) {
        return checkCategory(root, cat);
    }

    public boolean checkCategory(TreeNode t, int cat) {
        if (t == null)
            return false;
        if (t.getId() == cat)
            return true;
        t.List_children.moveToStart();
        for (int i = 0; i < t.List_children.size(); i++) {
            if (checkCategory(t.List_children.getValue(), cat) == true)
                return true;
            t.List_children.next();
        }
        return false;
    }

    // التاكد من كميه المنتج داخل المخازن checking quantity
    public boolean checkQuantity(int pid, int qu) {

        return checkQuantity(root, pid, qu);
    }

    private boolean checkQuantity(TreeNode t, int pid, int qu) {
        if (t == null)
            return false;

        if (t.cheakQuantity(pid, qu) == true)
            return true;
        t.List_children.moveToStart();
        for (int i = 0; i < t.List_children.size(); i++) {
            if (checkQuantity(t.List_children.getValue(), pid, qu) == true)
                return true;
            t.List_children.next();
        }
        return false;
    }

    // تنقيص كميه معينه من المخزن لمنتج معين dicrementing a specific quantity from a
    // speceific catgory
    public void dicrement(int pid, int qu) {
        dicrement(root, pid, qu);
    }

    private void dicrement(TreeNode t, int pid, int qu) {
        if (t == null)
            return;
        if (t.cheakQuantity(pid, qu) == true) {
            t.decrementcount(pid, qu);
            return;
        }
        t.List_children.moveToStart();
        for (int i = 0; i < t.List_children.size(); i++) {
            dicrement(t.List_children.getValue(), pid, qu);
            t.List_children.next();
        }
    }

    // اضافة قسم جديد داخل قسم سابق adding new sub catgory in another catgory
    public void addCategory(int parentid, TreeNode category) {
        if (root.getId() == parentid) {
            root.List_children.addLast(category);
            return;
        }
        addcategory(root.List_children, parentid, category);
    }

    public void addcategory(SinglyLinkedList<TreeNode> sl, int id, TreeNode cat) {
        sl.moveToStart();
        for (int i = 0; i < sl.size(); i++) {
            if (sl.getValue().getId() == id) {
                sl.getValue().List_children.addLast(cat);
                return;
            }
            addcategory(sl.getValue().List_children, id, cat);
            sl.next();
        }
    }

 //   اضافة منتج جديد داخل قسم معين adding new item in speceific catgory
    public void additem(int catid, Item t) {
        if (root.getId() == catid) {
            root.List_items.addLast(t);
            return;
        }
        additem(root.List_children, catid, t);
    }

    public void additem(SinglyLinkedList<TreeNode> sl, int id, Item t) {
        sl.moveToStart();
        for (int i = 0; i < sl.size(); i++) {
            if (sl.getValue().getId() == id) {
                sl.getValue().List_items.addLast(t);
                return;
            }
            additem(sl.getValue().List_children, id, t);
            sl.next();
        }
    }

    // طباعة كل الاقسام في القائمه printing all catgorys
    public void printMenue() {
        printMenue(root);
    }

    public void printMenue(TreeNode root) {
        if (root == null)
            return;
        System.out.println(root);
        root.List_children.moveToStart();
        for (int i = 0; i < root.List_children.size(); i++) {
            printMenue(root.List_children.getValue());
            root.List_children.next();
        }
    }

    // استرجاع بيانات منتج معين برقم المنتج من القائمه retreving data of a speceific
    // item with using id
    public Item getItem(int id) {
        return getItem(root, id);
    }

    public Item getItem(TreeNode t, int id) {
        if (t == null)
            return null;

        if (t.getitem(id) != null)
            return t.getitem(id);
        t.List_children.moveToStart();
        // t.SLL_of_children.next();
        for (int i = 0; i < t.List_children.size(); i++) {
            if (getItem(t.List_children.getValue(), id) != null)
                return getItem(t.List_children.getValue(), id);
            t.List_children.next();
        }
        return null;
    }

    // طباعة المنتجات الموجوده في قسم معين printing items in specific catgory
    public void printitem(int catnum) {
        printitem(root, catnum);
    }

    private void printitem(TreeNode t, int catnum) {
        if (t == null)
            return;
        if (t.getId() == catnum) {
            t.printitems();
            return;
        }
        t.List_children.moveToStart();
        for (int i = 0; i < t.List_children.size(); i++) {
            if (t.getId() == catnum) {
                t.printitems();
                return;
            }
            printitem(t.List_children.getValue(), catnum);
            t.List_children.next();
        }
    }

    public void printCategory() {
        root.printCategory();
    }

    // طباعة اقسام داخل قسم معين printing sub catgory of main catgory
    public void printChildCategory(int cat) {
        printChildCategory(root, cat);
    }

    private void printChildCategory(TreeNode t, int cat) {
        if (t == null)
            return;
        if (t.getId() == cat) {
            t.printCategory();
            return;
        }
        t.List_children.moveToStart();
        for (int i = 0; i < t.List_children.size(); i++) {
            printChildCategory(t.List_children.getValue(), cat);
            t.List_children.next();
        }

    }
}
