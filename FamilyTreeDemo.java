import java.util.*;

// Class to represent a Person
class Person {
    String name;
    List<Person> children;

    public Person(String name) {
        this.name = name;
        this.children = new ArrayList<>();
    }

    // Add a child
    public void addChild(Person child) {
        children.add(child);
    }

    // Get children
    public List<Person> getChildren() {
        return children;
    }
}

// Family Tree Class
class FamilyTree {
    Map<String, Person> people;

    public FamilyTree() {
        people = new HashMap<>();
    }

    // Add a person
    public void addPerson(String name) {
        people.putIfAbsent(name, new Person(name));
    }

    // Define parent-child relationship
    public void addParentChild(String parentName, String childName) {
        addPerson(parentName);
        addPerson(childName);
        people.get(parentName).addChild(people.get(childName));
    }

    // Check if X is parent of Y
    public boolean isParentOf(String parent, String child) {
        Person p = people.get(parent);
        Person c = people.get(child);
        return p != null && c != null && p.getChildren().contains(c);
    }

    // Check if X is grandparent of Y
    public boolean isGrandparentOf(String grandparent, String grandchild) {
        Person gp = people.get(grandparent);
        Person gc = people.get(grandchild);
        if (gp == null || gc == null) return false;
        for (Person child : gp.getChildren()) {
            if (child.getChildren().contains(gc)) {
                return true;
            }
        }
        return false;
    }

    // Check if X is ancestor of Y
    public boolean isAncestorOf(String ancestor, String descendant) {
        Person a = people.get(ancestor);
        Person d = people.get(descendant);
        if (a == null || d == null) return false;
        return isAncestorHelper(a, d);
    }

    private boolean isAncestorHelper(Person a, Person d) {
        if (a.getChildren().contains(d)) return true;
        for (Person child : a.getChildren()) {
            if (isAncestorHelper(child, d)) return true;
        }
        return false;
    }

    // Check if X and Y are siblings
    public boolean areSiblings(String name1, String name2) {
        Person p1 = people.get(name1);
        Person p2 = people.get(name2);
        if (p1 == null || p2 == null) return false;

        for (Person parent : people.values()) {
            if (parent.getChildren().contains(p1) && parent.getChildren().contains(p2)) {
                return !name1.equals(name2);
            }
        }
        return false;
    }
}

// Main class to test
public class FamilyTreeDemo {
    public static void main(String[] args) {
        FamilyTree ft = new FamilyTree();

        // Add relationships
        ft.addParentChild("John", "Alice");
        ft.addParentChild("Mary", "Alice");
        ft.addParentChild("John", "Bob");
        ft.addParentChild("Mary", "Bob");
        ft.addParentChild("Alice", "Carol");

        // Queries
        System.out.println("Is John parent of Alice? " + ft.isParentOf("John", "Alice")); // true
        System.out.println("Is John grandparent of Carol? " + ft.isGrandparentOf("John", "Carol")); // true
        System.out.println("Is John ancestor of Carol? " + ft.isAncestorOf("John", "Carol")); // true
        System.out.println("Are Alice and Bob siblings? " + ft.areSiblings("Alice", "Bob")); // true
        System.out.println("Are Alice and Carol siblings? " + ft.areSiblings("Alice", "Carol")); // false
        System.out.println("Is Mary ancestor of Bob? " + ft.isAncestorOf("Mary", "Bob")); // true
        System.out.println("Is Bob ancestor of Carol? " + ft.isAncestorOf("Bob", "Carol")); // false
        System.out.println("Is Alice parent of Carol? " + ft.isParentOf("Alice", "Carol")); // true
        System.out.println("Is Mary grandparent of Carol? " + ft.isGrandparentOf("Mary", "Carol")); // true
        System.out.println("Are John and Mary siblings? " + ft.areSiblings("John", "Mary")); // false
        System.out.println("Is Carol ancestor of John? " + ft.isAncestorOf("Carol", "John")); // false
        System.out.println("Is Bob parent of Alice? " + ft.isParentOf("Bob", "Alice")); // false
        System.out.println("Is Alice grandparent of Bob? " + ft.isGrandparentOf("Alice", "Bob")); // false
        System.out.println("Are Bob and Carol siblings? " + ft.areSiblings("Bob", "Carol")); // false
        System.out.println("Is Mary parent of Bob? " + ft.isParentOf("Mary", "Bob")); // true
        System.out.println("Is John ancestor of Alice? " + ft.isAncestorOf("John", "Alice")); // true
        System.out.println("Is Alice ancestor of Carol? " + ft.isAncestorOf("Alice", "Carol")); // true
        System.out.println("Are John and Alice siblings? " + ft.areSiblings("John", "Alice")); // false
        System.out.println("Is Mary grandparent of Alice? " + ft.isGrandparentOf("Mary", "Alice")); // false
        System.out.println("Is Bob ancestor of Alice? " + ft.isAncestorOf("Bob", "Alice")); // false
        System.out.println("Is Carol parent of Bob? " + ft.isParentOf("Carol", "Bob")); // false
        System.out.println("Is John grandparent of Bob? " + ft.isGrandparentOf("John", "Bob")); // false
        System.out.println("Are Mary and Alice siblings? " + ft.areSiblings("Mary", "Alice")); // false
        System.out.println("Is Alice ancestor of Bob? " + ft.isAncestorOf("Alice", "Bob")); // false
        System.out.println("Is Bob grandparent of Carol? " + ft.isGrandparentOf("Bob", "Carol")); // false
        System.out.println("Are John and Bob siblings? " + ft.areSiblings("John", "Bob")); // false
        System.out.println("Is Mary ancestor of Carol? " + ft.isAncestorOf("Mary", "Carol")); // true  
        System.out.println("Is Carol ancestor of Mary? " + ft.isAncestorOf("Carol", "Mary")); // false
        System.out.println("Is Alice parent of Bob? " + ft.isParentOf("Alice", "Bob")); // false
        System.out.println("Is Bob grandparent of Alice? " + ft.isGrandparentOf("Bob", "Alice")); // false
        System.out.println("Are Alice and Mary siblings? " + ft.areSiblings("Alice", "Mary")); // false
        System.out.println("Is John ancestor of Mary? " + ft.isAncestorOf("John", "Mary")); // false
        System.out.println("Is Carol grandparent of John? " + ft.isGrandparentOf("Carol", "John")); // false
        System.out.println("Are Bob and Mary siblings? " + ft.areSiblings("Bob  ", "Mary")); // false   
        System.out.println("Is Alice ancestor of John? " + ft.isAncestorOf("Alice", "John")); // false
        System.out.println("Is Carol parent of Alice? " + ft.isParentOf("Carol", "Alice")); // false
        System.out.println("Is Bob grandparent of John? " + ft.isGrandparentOf("Bob", "John")); // false
        System.out.println("Are John and Carol siblings? " + ft.areSiblings("John", "Carol")); // false
        System.out.println("Is Mary ancestor of John? " + ft.isAncestorOf("Mary", "John")); // false
        System.out.println("Is Carol grandparent of Mary? " + ft.isGrandparentOf("Carol", "Mary")); // false
        System.out.println("Are Alice and Carol siblings? " + ft.areSiblings("Alice", "Carol")); // false
    }

}
