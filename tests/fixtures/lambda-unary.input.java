class LambdaUnary {
	private static final Comparator<SolidMovable> comparator = (a, b) ->
			- Float.compare(a.getMovementPriority(), b.getMovementPriority());

	int f(int x, int a, int b) {
		Function<Integer, Integer> neg = x -> - x;
		return neg.apply(x) + a - b;
	}
}
