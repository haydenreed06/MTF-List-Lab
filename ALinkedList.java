
import java.util.NoSuchElementException;
import java.util.Iterator;

class Node<T> {
   T value;
   Node<T> next;

   public Node(T value) {
      this.value = value;
   }

   public Node(T value, Node<T> next) {
      this.value = value;
      this.next = next;
   }
}

public class ALinkedList<T> implements ListInterface<T> {
   protected Node<T> head;
   protected Node<T> tail;
   protected int numOfElements;

   /**
    * add the node to the head.
    */
   @Override
   public void add(T element) {
      if (element == null)
         return;

      Node<T> newNode = new Node<T>(element);

      if (head == null) {
         head = tail = newNode;
      } else {
         tail.next = newNode;
         tail = tail.next;
      }

      numOfElements++;
   }

   @Override
   public T remove(T element) {
      Node<T> prev = head, it = head;

      // find the element's prev
      // so that we can bypass the node
      // from prev to the next node
      while (it != null) {
         // if break, the node that contains the element is found
         if (it.value.equals(element))
            break;
         prev = it;
         it = it.next;
      }

      // if it not null, it holds the element to remove
      // prev hold the node before it - almost true
      if (it != null) {
         // head is the node 
         // that contains the element
         if (head == it) {
            head = it.next;

            if (head == null) {
               tail = null;
            }
         } else {
            prev.next = it.next;

            if (tail == it) {
               tail = prev;
            }
         }

         numOfElements--;

         return it.value;
      }

      // we didn't find the element to remove
      return null;
   }


   @Override
   public boolean isEmpty() {
      return numOfElements == 0;
   }

   @Override
   public int size() {
      return numOfElements;
   }
   
   
   @Override
   public boolean contains(T element) {
      return findHelper(element) != null;
   }

   /** 
    * call the recursive findAux method.
    */
   @Override
   public T find(T element) {
      Node<T> it = findHelper(element);

      return it == null ? null : it.value;
   }
   
  //make a MTF list
   public Node<T> findHelper(T element) {
       Node<T> current = head, prev = null;

      // searching for the key
      while (current != null) {
         // if the element is found
         if (current.value.equals(element)) {
            // if the current is not the first element
            if (prev != null) {
               /* re-arranging the elements, write the code here here */
              
               prev.next = current.next;
               current.next = head;
               head = current;
                             
            }
            return current;
         }

         prev = current;
         current = current.next;
      }

      return null;
   
   }
   
   // complete the implementation of toString method
   public String toString() {
     Node<T> stringNode = head;
     String s = "";
     while (stringNode != null) {
         s = s + stringNode.value;
         stringNode = stringNode.next;
         if (stringNode != null) {
            s = s + " -> ";
         }
     }
     
     return s;
   }
  
   @Override
   public Iterator<T> iterator() {
      return new Iterator<T>() {

         private Node<T> currentNode = null;
         private Node<T> prevNode = null;
         private Node<T> nextNode = head;

         @Override
         public boolean hasNext() {
            return nextNode != null;
         }

         @Override
         public T next() {
            if (hasNext()) {
               prevNode = currentNode;
               currentNode = nextNode;
               nextNode = nextNode.next;
               return currentNode.value;
            } else
               throw new NoSuchElementException();
         }

         @Override
         public void remove() {
            if (currentNode == null) {
               throw new IllegalStateException("no current value");
            } else {
               // currentNode is the head, so set head to null
               if (prevNode == null) {
                  head = nextNode;
               } else {
                  prevNode.next = nextNode;
               }

               currentNode = null;
            }
         }
      };
   }

   

}
