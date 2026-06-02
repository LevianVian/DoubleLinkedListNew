public class TrainInsertion {

    static class CarNode {
        String itemCode;
        CarNode next;

        CarNode(String itemCode) {
            this.itemCode = itemCode;
            this.next = null;
        }
    }

    public static void main(String[] args) {
        CarNode head = new CarNode("B");
        head.next = new CarNode("C");

        CarNode newCar = new CarNode("A");
        
        newCar.next = head;
        head = newCar;

        System.out.print("Train car chain: ");
        CarNode current = head;
        while (current != null) {
            System.out.print(current.itemCode + (current.next != null ? " -> " : ""));
            current = current.next;
        }
        System.out.println();
    }
}