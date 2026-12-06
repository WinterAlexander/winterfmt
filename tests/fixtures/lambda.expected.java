class Lambda {
	void f() {
		async(() -> game.getLevelService().getLevelHeader(game.getLevelService().getHubId(userId)))
				.then(header -> {
					// hub exists, make sure the tutorial is completed and then edit the existing
					// hub
					async(() -> {
						if(!game.getTutorialService().isTutorialCompleted(game.getAccount(),
								   tutorialType))
							game.getTutorialService().completeTutorial(game.getAccount(),
									tutorialType);
					})
							.exceptRetry(TransactionNetworkFailureException.class,
									this::reportConnectionProblem,
									gdxWrapper)
							.always(this::reportConnectionEstablished, gdxWrapper)
							.execute();

					edit(header, trans);
				}, gdxWrapper)
				.except(LevelNotFoundException.class, ex -> {
					// no hub, can proceed
					newEditorTutorialImpl(tutorialType, trans);
				}, gdxWrapper)
				.exceptRetry(TransactionNetworkFailureException.class,
						this::reportConnectionProblem,
						gdxWrapper)
				.execute();
	}
}
