package il.ac.tau.cs.software1.collections;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String, Integer>> tempMap = new HashMap<>();
		for (Map<Character, Set<String>> map : mapsList) {
			for (Map.Entry<Character, Set<String>> entry : map.entrySet()) {
				Character key = entry.getKey();
				Set<String> valueSet = entry.getValue();
				if (!tempMap.containsKey(key)) {
					tempMap.put(key, new HashMap<>());
				}
				Map<String, Integer> innerMap = tempMap.get(key);
				for (String value : valueSet) {
					innerMap.put(value, innerMap.getOrDefault(value, 0) + 1);
				}
			}
		}
		Map<Character, Integer> resultMap = new HashMap<>();
		for (Map.Entry<Character, Map<String, Integer>> entry : tempMap.entrySet()) {
			Character key = entry.getKey();
			Map<String, Integer> innerMap = entry.getValue();
			int maxCount = 0;
			for (Integer count : innerMap.values()) {
				if (count > maxCount) {
					maxCount = count;
				}
			}
			resultMap.put(key, maxCount);
		}
		return resultMap;
	}

	private static class ClassForWeirdSort implements Comparator<Integer> {
		private int p;

		public ClassForWeirdSort (int p){
			this.p = p;
		}
		public int compare(Integer a, Integer b) {
			if (Math.cos(a%p) > Math.cos(b%p)) {
				return 1;
			}
			else if (Math.cos(a%p) < Math.cos(b%p)) {
				return -1;
			}
			return 0;
		}	

	} 

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		ClassForWeirdSort comparator = new ClassForWeirdSort(p);
		List<Integer> sortedList = new ArrayList<>(lst);
		Collections.sort(sortedList, comparator);
		return sortedList;
	}
}
