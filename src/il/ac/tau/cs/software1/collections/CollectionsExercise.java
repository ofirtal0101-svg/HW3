package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map <Character,Integer> temp=new HashMap<>();
		Map<Character, Map<String, Integer>> counts = new HashMap<>();		
		for (Map<Character, Set<String>> map : mapsList) {
			for (Map.Entry<Character, Set<String>> entry : map.entrySet()) {
				Character key=entry.getKey();
				Set<String> values=entry.getValue();
				temp.putIfAbsent(key, 0);
				if (!counts.containsKey(key)) {
					counts.put(key, new HashMap<>());
				}
				for (String value:values){
					Map<String, Integer> valueCounts = counts.get(key);
					valueCounts.put(value, valueCounts.getOrDefault(value, 0)+1);	
				}
				
			}
		}
		for (Map.Entry<Character, Map<String, Integer>> cEntry : counts.entrySet()) {
            int maxCount = 0;
            for (int count : cEntry.getValue().values()) {
                if (count > maxCount) {
                    maxCount = count;
                }
            }
            temp.put(cEntry.getKey(), maxCount);
        }
				
		return temp;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> retlst= new ArrayList<>(lst);
		Comparator<Integer> comper=Comparator.comparingDouble(n -> Math.cos(n%p));
		 Collections.sort(retlst,comper);
		return retlst;
	}


}
