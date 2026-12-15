class AsyncInline {
	void f() {
		async(this::fetch).then(this::done).execute();
	}
}
