class AsyncReturn {
	void f() {
		return async(this::fetchSomethingThatTakesAWhile)
				.then(value -> handleTheValueAfterTheAsyncCallCompletes(value))
				.except(Exception.class, this::handleTheFailureFromTheAsyncCall)
				.execute();
	}
}
