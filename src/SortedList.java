import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

/*
გააერთიანე ორი დალაგებული ლისტი ერთ დალაგებულ ლისტში.
მაგ: list1 = [1,2,4], list2 = [1,3,4]
result=[1,1,2,3,4,4]
 */

public class SortedList {

    public List<Integer> sortedLists(List<Integer> list1, List<Integer> list2) {

        List<Integer> mergedList = new ArrayList<>();

        int i = 0;
        int j = 0;

        while (i < list1.size() && j < list2.size()) {

            if (list1.get(i) <= list2.get(j)) {
                mergedList.add(list1.get(i));
                i++;
            } else {
                mergedList.add(list2.get(j));
                j++;
            }
        }

        while (i < list1.size()) {
            mergedList.add(list1.get(i));
            i++;
        }

        while (j < list2.size()) {
            mergedList.add(list2.get(j));
            j++;
        }

        return mergedList;
    }

    public static void main(String[] args) {
        List<Integer> list1 = Arrays.asList(1, 2, 4);
        List<Integer> list2 = Arrays.asList(3, 4, 5, 5, 9);

        SortedList merger = new SortedList();
        List<Integer> result = merger.sortedLists(list1, list2);

        System.out.println(result);
    }
}
