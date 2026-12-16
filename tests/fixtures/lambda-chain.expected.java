class LambdaChain {
	void f() {
		bot.getDiscordClient()
				.getEventDispatcher()
				.on(MessageCreateEvent.class)
				.flatMap(event -> event.getMessage()
						.getChannel()
						.flatMap(chan -> chan
								.getMessageById(Snowflake.of(event.getMessage()
										.getContent()
										.split(" ")[1]))
								.flatMap(msg -> {
									List<Mono<Void>> tasks = new ArrayList<>();
									tasks.add(msg.removeAllReactions());
									int start = Integer.parseInt(
											event.getMessage().getContent().split(" ")[2]);
									int end = Integer.parseInt(
											event.getMessage().getContent().split(" ")[3]);
									return Mono.when(tasks);
								})))
				.doOnError(Throwable::printStackTrace)
				.subscribe();
	}
}
