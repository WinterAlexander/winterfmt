class Desired {
	void f() {
		bot.getDiscordClient()
				.getEventDispatcher()
				.on(ReactionAddEvent.class)
				.filterWhen(event -> event.getMessage()
						.flatMap(message -> Mono.just(message.getAuthor()
								.map(author -> author.getId()
										.equals(bot.getDiscordClient().getSelfId()))
								.orElse(false))))
				.flatMap(event -> event.getGuild()
						.flatMap(guild -> guild.getMemberById(event.getUserId())))
				.subscribe();
	}
}
