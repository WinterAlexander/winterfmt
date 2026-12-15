class FilterWhen {
	void f() {
		bot.getDiscordClient()
				.getEventDispatcher()
				.on(MessageCreateEvent.class)
				.filter(event -> !event.getMember()
						.map(member -> member.getId().equals(bot.getDiscordClient().getSelfId()))
						.orElse(false))
				.filter(event -> event.getMessage().getContent().startsWith("!addlangreacts "))
				.filterWhen(event -> event.getMember()
						.map(member -> member.getBasePermissions().map(
											perms -> perms.asEnumSet().contains(
														  Permission.ADMINISTRATOR)))
						.orElse(Mono.just(false)))
				.subscribe();
	}
}
