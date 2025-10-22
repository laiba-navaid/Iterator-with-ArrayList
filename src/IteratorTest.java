import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class IteratorTest {
    public static void main(String[] args) {
        List<String> nameList = new ArrayList<>();

        nameList.add("Laiba");
        nameList.add("Aisha");
        nameList.add("Yousuf");
        nameList.add("Subhan");
        nameList.add("Samreen");
        nameList.add("Navaid");

        // Create iterator
        // Iterator<Type> iteratorName = collectionObject.iterator();
        Iterator<String> it = nameList.iterator(); // we assigned "it" according to nameList.
        // "it" points to nameList --> "it" has same reference(address) as nameList.
        // iterator() gives the address of nameList.
        // using this address we can read and write in the nameList

        System.out.println("Using toString() of Iterator: ");
        System.out.println(it.toString()); // it will print address(reference) of "it" which is pointing to nameList.

        // Q: Can we create using new keyword?
        // Iterator<String> itr = new Iterator();
        // We cannot point "itr" (reference) to a new object. But we can assign a reference.
        // No, Iterator is abstract; cannot be instantiated. (Compile-time error)

        System.out.println(nameList); // calls toString() method of ArrayList

        System.out.println("\nTraverse the elements of list: ");

        System.out.println("\nUsing Iterator: ");
        // Q: Traverse the list using Iterator
        while(it.hasNext()) {
            System.out.println(it.next()); // We can directly use next() using reference(it)
            // ==OR==
            // String name = it.next();
            // System.out.println(name);
        }
        // After this loop finishes, the iterator "it" has reached the end of the list. We can't use the remove() using "it" bcz it.hasNext() is already false.

        System.out.println("Using traditional for loop: ");
        // Q: Using traditional for loop
        for(int i = 0; i < nameList.size(); i++) {
            // System.out.println(nameList[i]); // Error: Array type expected; found: 'java.util.List<java.lang.String>
            System.out.println(nameList.get(i));
        }

        System.out.println("Using for-each loop: ");
        // Q: Using for-each loop
        for(String name : nameList) {
            System.out.println(name);
        }

        System.out.println("\nExamples of remove(): ");

        // Create Iterator
        Iterator<String> it2 = nameList.iterator();

        System.out.println("\nUsing Iterator: ");

        while(it2.hasNext()) {
            String s = it2.next();
            // System.out.println("Checking: [" + s + "]"); // (to check)
            if(s.equals("Laiba")){
                it2.remove();
            }
        }

        System.out.println(nameList); // toString() of ArrayList

        System.out.println("Using for-each loop: ");
        // read --> access value.
        // write --> change the value.
        // Q: Can we remove elements in for-each loop? No, unsafe (causes exception: ConcurrentModificationException)
        // For-each is only used for traversal(read: access the values), not modify(write: change value).
        // **Why?:
        // It creates a local copy of each element inside the list, So if we make changes, the "list" won't be modified(no write).
        // **Java automatically uses an "Iterator" behind the scenes, but you don’t have access to that Iterator object.
        for(String n : nameList) { // n is a copy of each element in nameList. ("n" is not a list)
            if(n.equals("Laiba")){
                // n.remove("Laiba"); // String class doesn’t have a remove() method.
                // n is a String, not a list or collection. (String is immutable: cannot be changed/modified once created)
                // You can only create a new String and assign it:
                n = ""; // makes n point to a new empty string
                // It only changes element inside the local copy(n), but not the element inside the list (nameList)
            }
        }

        System.out.println(nameList); // prints the same list without removing

        System.out.println("Using traditional for loop: ");
        for(int i = 0; i < nameList.size(); i++) { // Here we aren't creating copy of the list. (read and write both with nameList)
            if(nameList.get(i).equals("Laiba")) { // read(access values) using nameList
                nameList.remove(i); // write(change/modify value) using nameList
                i--; // decrease the count
            }
        }

        System.out.println(nameList); // It prints after removing element form the list.

    }
}