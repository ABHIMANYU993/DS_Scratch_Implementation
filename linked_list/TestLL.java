import java.util.LinkedList;

public class TestLL {
  public static void main(String[] args) {

    // Create LinkedList
    LinkedList<Integer> list = new LinkedList<>();

    // Add elements
    list.add(10);
    list.add(20);
    list.add(30);

    // Add at beginning
    list.addFirst(5);

    // Add at end
    list.addLast(40);

    // Print list
    System.out.println("List: " + list);

    // Access elements
    System.out.println("First: " + list.getFirst());
    System.out.println("Last: " + list.getLast());

    // Remove elements
    list.removeFirst();
    list.removeLast();

    System.out.println("After removal: " + list);

    // Check size
    System.out.println("Size: " + list.size());

    // Iterate
    System.out.print("Elements: ");
    for (int val : list) {
      System.out.print(val + " ");
    }
  }
}
