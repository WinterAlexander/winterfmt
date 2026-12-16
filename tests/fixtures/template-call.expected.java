class TemplateCall {
	void f() {
		keySelectBox.setItems((Optional<MusicalKey>[])mapArray(
				mergeArrays(new MusicalKey[] { null }, MusicalKey.values),
				Optional::ofNullable)
						.toArray(Optional.class));
	}
}
