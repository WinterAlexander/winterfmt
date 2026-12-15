class StaticCall {
	void f() {
		BatchUtil.draw(screen.getBatch(),
				fbo.getColorBufferTexture(),
				position.get(),
				origin.get(),
				size.get());
	}
}
