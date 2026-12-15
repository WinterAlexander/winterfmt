class StaticCall {
	void f() {
		BatchUtil.draw(screen.getBatch(),
				fbo.getColorBufferTexture(),
				position.get(),
				origin.get(),
				size.get());
		GLE.base.glTexImage3D(GL30.GL_TEXTURE_2D_ARRAY,
				0,
				GLE.extra.bestSupportedDepthComponent(),
				getWidth(),
				getHeight(),
				getDepth(),
				0,
				getInternalFormat(),
				getGLType(),
				null);
		shadowMap.update(tmpVec3,
				boundingBox.getWidth() + PCF_PADDING,
				boundingBox.getHeight() + PCF_PADDING,
				boundingBox.getDepth());
	}
}
