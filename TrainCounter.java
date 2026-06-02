public class TrainCounter {
    static class CarNode {
        String itemCode;
        CarNode next;

        CarNode(String itemCode) {
            this.itemCode = itemCode;
            this.next = null;
        }
    }

    public static void main(String[] args) {
        CarNode head = new CarNode("A");
        head.next = new CarNode("B");
        head.next.next = new CarNode("C");

        int totalCars = 0;
        CarNode current = head;
        
        while (current != null) {
            totalCars++;
            current = current.next;
        }

        System.out.println("Total number of cars in the chain: " + totalCars);
    }
}