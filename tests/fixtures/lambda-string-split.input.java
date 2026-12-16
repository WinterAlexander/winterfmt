class StringSplitTrigger {
	void f() {
		renderer = new MultiLayerMobPartRenderer<>(
				(part,
						textureProvider,
						priority,
						index) -> new LitEditableMobPartRenderer(part,
								textureProvider,
								priority,
								new MobColorBound(index == 0
										? () -> getPropertyValue(Color.class,
												"mobpart_color")
										: () -> Color.WHITE)),
				this,
				Assets.MOBPART_EARS.get(earConfig.getType()),
				MobPartRenderPriority.EAR);
	}
}
