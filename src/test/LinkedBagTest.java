package test;
import adt.LinkedBag;

public class LinkedBagTest {
    public static void main (String[] args){
        LinkedBag<String> bag = new LinkedBag<>();
        System.out.println("Current size of the bag: " + bag.getCurrentSize()); // Expect 0
        System.out.println("Is bag empty? " + bag.isEmpty());// Expect true
        bag.addNewEntry("A");
        bag.addNewEntry("B");
        bag.addNewEntry("C");
        System.out.println("Current size of the bag: " + bag.getCurrentSize());// Expect 3
        System.out.println("Is bag empty? " + bag.isEmpty());// Expect false
        System.out.println("Removing a specific entry (B): " + bag.remove("B"));// Expect true
        System.out.println("Removing an entry: " + bag.remove());// Expect C
        System.out.println("Current size of the bag: " + bag.getCurrentSize());// Expect 1
        System.out.println("Removing a specific entry (D, which is not in the bag): " + bag.remove("D"));// Expect false
        System.out.println("Current size of the bag: " + bag.getCurrentSize());// Expect 1
        bag.addNewEntry("A");
        System.out.println("Frequency of A: " + bag.getFrequencyOf("A")); // Expect 2
        System.out.println("Contains?: " + bag.contains("A")); // Expect true
        System.out.println("Contains?: " + bag.contains("Z"));// Expect false
        Object[] items = bag.toArray();
        System.out.println("To Array Check: " + items.length); // Expect 2
        bag.clear();
        System.out.println("Remove on Empty: " + bag.remove()); // Expect null
        System.out.println("Current size of the bag after clear: " + bag.getCurrentSize()); // Expect 0
        System.out.println("Is bag empty after clear? " + bag.isEmpty()); // Expect true

    }
}