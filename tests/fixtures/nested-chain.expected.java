class ThenChain {
	void f() {
		bot.getDiscordClient()
				.getEventDispatcher()
				.on(MessageCreateEvent.class)
				.filter(event -> !event.getMember()
						.map(member -> member.getId()
								.equals(bot.getDiscordClient().getSelfId()))
						.orElse(false))
				.map(event -> event.getMessage()
						.delete()
						.then(event.getMember()
								.map(member -> (member.getRoleIds()
												.contains(role)
															? member.removeRole(role)
															: member.addRole(role)))
								.orElse(Mono.empty()))
						.subscribe())
				.doOnError(Throwable::printStackTrace)
				.subscribe();
	}
}
