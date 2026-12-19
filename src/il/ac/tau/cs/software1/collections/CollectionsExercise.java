package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * 
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Integer> ans = new HashMap<Character, Integer>();
		Set<Character> keys = new HashSet<Character>();
		for (int i = 0; i < mapsList.size(); i++) {
			for (Character s : mapsList.get(i).keySet()) {
				keys.add(s);
			}
		}
		for (Character c : keys) {
			Map<String, Integer> helper = new HashMap<String, Integer>();
			for (int i = 0; i < mapsList.size(); i++) {
				if (mapsList.get(i).containsKey(c)) {
					for (String str : mapsList.get(i).get(c)) {
						helper.put(str, helper.getOrDefault(str, 0) + 1);
					}
				}
			}
			int max = 0;
			for (Integer i : helper.values()) {
				max = Math.max(max, i);
			}
			ans.put(c, max);
		}
		return ans;
	}

	/*
	 * @pre: p is a prime number
	 * 
	 * @pre: the numbers in lst are not negative
	 * 
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> lstCopy = new ArrayList<Integer>();
		for (Integer item : lst) {
			lstCopy.add(item);
		}
		Collections.sort(lstCopy, new WeirdComperator(p));
		return lstCopy;
	}

	private static class WeirdComperator implements Comparator<Integer> {
		private int p;

		public WeirdComperator(int p) {
			this.p = p;
		}

		@Override
		public int compare(Integer a, Integer b) {
			if (Math.cos(a % p) > Math.cos(b % p)) {
				return 1;
			} else if (Math.cos(a % p) < Math.cos(b % p)) {
				return -1;
			} else {
				return 0;
			}
		}
	}
}
