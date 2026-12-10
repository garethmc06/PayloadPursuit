package adt;

// Interface for a linked bag ADT
public interface BagInterface<T> {
    // Returns the number of entries currently within the bag.
    int getCurrentSize();

    // Return true if the bag is empty, false otherwise.
    boolean isEmpty();

    // Adds a new entry into the bag and confirms if it was successful by returning true or false.
    boolean addNewEntry(T newEntry);

    // Removes one unspecified entry from the bag and returns it, or null if the bag is empty.
    T remove();

    // Removes one occurrence of a given entry from the bag, if possible. Returns true or false depending on whether the removal was successful.
    boolean remove(T anEntry);

    // Removes all entries from the bag.
    void clear();

    // Returns the number of times a specific entry appears in the bag.
    int getFrequencyOf(T anEntry);

    // Return true if the bag contains the specified entry, false otherwise.
    boolean contains(T anEntry);

    // Returns an array containing all the entries in the bag.
    T[] toArray();


}
