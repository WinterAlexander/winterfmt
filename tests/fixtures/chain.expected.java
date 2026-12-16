class Chain {
	void f() {
		boolean found = object.getWorld()
				.getNeighbors(object)
				.getBottomNeighbors()
				.select(n -> n instanceof Solid && !(n instanceof Movable || n instanceof Liquid))
				.iterator()
				.hasNext();
	}

	void g() {
		long count = values.stream()
				.filter(value -> value.getChildWithAVeryLongName()
						.getLeafWithAnotherLongName()
						.getNameThatIsAlsoQuiteLong()
						.getAnotherPropertyWithALongName())
				.count();
	}
}
