class LambdaParameters {
	private final Comparator<P> comparator =
			(a, b) -> RenderPriority.compare(a.getHighestPriority(), b.getHighestPriority());

	private final Comparator<P> comparatorBad =
			(a, b) -> RenderPriority.compare(a.getHighestPriority(), b.getHighestPriority());

	void callArguments() {
		renderers[0] = new ConditionRenderer(new LogBlockRenderer<>(this,
													 WorldRenderPriority.LOG_BLOCK_VERT),
				() -> !isHorizontal());
	}

	void convert() {
		LevelConversion conversion = conversions.select(c -> c.name().equalsIgnoreCase(args[0]))
				.iterator()
				.next();
	}
}
