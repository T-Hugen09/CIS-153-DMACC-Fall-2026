public class MergeSortUtil {
    public enum SortCriteria {
        PRICE, PRIORITY
    }

    public static void mergeSort(Product[] array, SortCriteria criteria) {
        if (array == null || array.length < 2) {
            return;
        }
        int mid = array.length / 2;
        Product[] left = new Product[mid];
        Product[] right = new Product[array.length - mid];

        System.arraycopy(array, 0, left, 0, mid);
        System.arraycopy(array, mid, right, 0, array.length - mid);

        mergeSort(left, criteria);
        mergeSort(right, criteria);
        merge(array, left, right, criteria);
    }

    private static void merge(Product[] result, Product[] left, Product[] right, SortCriteria criteria) {
        int i = 0, j = 0, k = 0;

        while (i < left.length && j < right.length) {
            boolean leftComesFirst;
            if (criteria == SortCriteria.PRICE) {
                leftComesFirst = left[i].getPrice() <= right[j].getPrice();
            } else {
                leftComesFirst = left[i].getPriority() <= right[j].getPriority();
            }

            if (leftComesFirst) {
                result[k++] = left[i++];
            } else {
                result[k++] = right[j++];
            }
        }

        while (i < left.length) {
            result[k++] = left[i++];
        }
        while (j < right.length) {
            result[k++] = right[j++];
        }
    }
}