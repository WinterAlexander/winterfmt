class NestedParameterChain {
	void f() {
		bot.getDiscordClient()
				.getEventDispatcher()
				.on(MessageCreateEvent.class)
				.flatMap(event -> event.getMessage()
						.getChannel()
						.flatMap(chan -> chan
								.createMessage(event.getMessage()
										.getContent()
										.replace("!say ", ""))));
	}
}
