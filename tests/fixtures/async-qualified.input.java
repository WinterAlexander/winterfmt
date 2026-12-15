class AsyncQualified {
	void f() {
		AsyncCall.async(() -> fetch())
		.then(content -> {
			receive(content);
		}, gdxWrapper)
		.exceptRetry(connectionErrorTypes, failHandler::reportConnectionProblem, gdxWrapper)
		.except(Exception.class, this::handleError, gdxWrapper)
		.execute();
	}
}
