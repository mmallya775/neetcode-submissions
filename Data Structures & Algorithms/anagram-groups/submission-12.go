func groupAnagrams(strs []string) [][]string {
	counts := make(map[string][]string)

	for _, s := range strs {
		t := make([]int, 26)
		for _, c := range s {
			t[c-'a']++
		}
		arrayString := fmt.Sprint(t)
		counts[arrayString] = append(counts[arrayString], s)
	}

	var result [][]string
	for _, r := range counts {
		result = append(result, r)
	}
	return result
}
