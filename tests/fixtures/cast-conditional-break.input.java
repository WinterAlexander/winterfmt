class CastConditionalBreak {
	void conditional() {
		ObjectSet<T> set = initialCapacity <= 0 ? new ObjectSet<>() : new ObjectSet<>(initialCapacity);
	}

	void conditionalBad() {
		ObjectSet<T> set = initialCapacity <= 0
				? new ObjectSet<>()
				: new ObjectSet<>(
						  initialCapacity);
	}

	void cast() {
		@SuppressWarnings("unchecked")
		T[] result = (T[])java.lang.reflect.Array.newInstance(type, totalLength);
	}

	void castBad() {
		@SuppressWarnings("unchecked")
		T[] result = (
				T[])java.lang.reflect.Array.newInstance(type, totalLength);
	}

	void castMultiAnnotation() {
		@SuppressWarnings("unchecked")
		@Deprecated
		T[] result = (T[])java.lang.reflect.Array.newInstance(type, totalLength);
	}

	void parenthesized() {
		Runnable r = new Runnable() {
			public void run() {
				float amount = (Gdx.input.isKeyPressed(Input.Keys.CONTROL_LEFT) ? -1f : 1f) * Gdx.graphics.getDeltaTime();
			}
		};
	}

	void parenthesizedBad() {
		Runnable r = new Runnable() {
			public void run() {
				float amount = (
									   Gdx.input.isKeyPressed(Input.Keys.CONTROL_LEFT) ? -1f : 1f)
						* Gdx.graphics.getDeltaTime();
			}
		};
	}
}
