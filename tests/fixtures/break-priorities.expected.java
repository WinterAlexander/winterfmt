class BreakPriorities {
	public static class EntriesRedirectIterator<V> implements Iterable<Entry<V>>,
			Iterator<Entry<V>> {}

	private static final Polygon tmpPolygon1 = new Polygon(new float[6]),
			tmpPolygon2 = new Polygon(new float[6]),
			tmpPolygon3 = new Polygon(new float[6]);

	void f() {
		Runnable r = () -> {
			for(ModelInstance instance : instances) {
				boolean hasTex = instance.model.meshes.get(0).getVertexAttribute(TextureCoordinates)
						!= null;
				for(Mesh mesh : instance.model.meshes) {
					int norOffset = mesh.getVertexAttribute(VertexAttributes.Usage.Normal).offset
							/ 4;
				}
			}
		};
	}

	boolean shouldDelete(Editable object, float x, float y) {
		return !object.isUnique() && object.getSelectionRegion().contains(x, y)
				&& editor.isHighlighted(x, y);
	}
}

public class EditableLinkComponentImpl<T extends LinkIdentifier>
		implements EditableLinkComponent<T> {}
