func groupAnagrams(strs []string) [][]string {
	counts := make(map[[26]int][]string)

	for _, s := range strs {
		var t [26]int
		for _, c := range s {
			t[c-'a']++
		}
		counts[t] = append(counts[t], s)
	}

	var result [][]string
	for _, r := range counts {
		result = append(result, r)
	}
	return result
}
