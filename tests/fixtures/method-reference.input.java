class MethodReference {
	void f() {
		AssetResolution[] first = stream.toArray(AssetResolution[] ::new);
		AssetResolution[] second = stream.toArray(AssetResolution[]::new);
		Supplier<List<String>> third = ArrayList<String>::new;
		Supplier<String[]> fourth = String[] ::new;
		Supplier<String[][]> fifth = String[][]::new;
	}
}
