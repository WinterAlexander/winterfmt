class DeclarationChain {
	void f() {
		AccountDetailsReport detailsReport = context.master()
				.getAccountService()
				.getAccountDetails(userId);
	}
}
