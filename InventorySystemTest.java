import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class InventorySystemTest {

    @Test
    public void testHashTablePutGetAndCollision() {
        CustomHashTable table = new CustomHashTable(2); // Force collisions
        Product p1 = new Product("SKU-1", "Item A", 10.0, 5, 1);
        Product p2 = new Product("SKU-2", "Item B", 20.0, 3, 2);
        Product p3 = new Product("SKU-3", "Item C", 30.0, 8, 3);

        table.put("SKU-1", p1);
        table.put("SKU-2", p2);
        table.put("SKU-3", p3);

        assertEquals(3, table.size());
        assertEquals("Item B", table.get("SKU-2").getName());
        assertTrue(table.remove("SKU-2"));
        assertNull(table.get("SKU-2"));
    }

    @Test
    public void testSinglyLinkedListOperations() {
        SinglyLinkedList list = new SinglyLinkedList();
        list.add(new Product("SKU-10", "Tape", 5.0, 100, 1));
        list.add(new Product("SKU-20", "Wrap", 15.0, 50, 2));

        assertEquals(2, list.size());
        assertTrue(list.removeBySku("SKU-10"));
        assertEquals(1, list.size());
        assertEquals("SKU-20", list.toArray()[0].getSku());
    }

    @Test
    public void testMergeSortByPriceAndPriority() {
        Product[] items = {
            new Product("A", "Expensive", 99.99, 5, 3),
            new Product("B", "Cheap", 9.99, 10, 1),
            new Product("C", "Mid", 49.99, 2, 2)
        };

        MergeSortUtil.mergeSort(items, MergeSortUtil.SortCriteria.PRICE);
        assertEquals("Cheap", items[0].getName());
        assertEquals("Mid", items[1].getName());
        assertEquals("Expensive", items[2].getName());

        MergeSortUtil.mergeSort(items, MergeSortUtil.SortCriteria.PRIORITY);
        assertEquals(1, items[0].getPriority());
        assertEquals(2, items[1].getPriority());
        assertEquals(3, items[2].getPriority());
    }
}