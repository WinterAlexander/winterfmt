class EmptyCatch {
	void f() {
		try {
			g();
		} catch(Exception ignored) {
		}

		try {
			g();
		} catch(Exception ignored) {
			// keep this block
		}

		if(condition) {
		}
	}
}
