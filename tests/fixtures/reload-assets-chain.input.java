package com.greenfrisbee.makerking.client.command.debug;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.assets.loaders.ShaderProgramLoader.ShaderProgramParameter;
import com.badlogic.gdx.graphics.glutils.ShaderProgram;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.utils.GdxRuntimeException;
import com.greenfrisbee.makerking.client.MakerKing;
import com.greenfrisbee.makerking.client.command.Command;
import com.greenfrisbee.makerking.client.editor.PlatformerEditorScreen;
import com.greenfrisbee.makerking.client.editor.playtest.PlatformerPlayTestScreenImpl;
import com.greenfrisbee.makerking.client.overworld.OverworldGameScreen;
import com.greenfrisbee.makerking.client.overworld.editor.OverworldEditorScreen;
import com.greenfrisbee.makerking.client.ui.dialog.OkDialog;
import com.greenfrisbee.makerking.client.world.local.LocalPlatformerGameScreen;
import com.greenfrisbee.makerking.client.world.online.OnlinePlatformerGameScreen;
import com.greenfrisbee.makerking.render.Assets;
import com.greenfrisbee.makerking.util.ui.skin.BetterSkinLoader;
import com.winteralexander.gdx.utils.input.InputUtil;

import java.io.File;
import java.lang.reflect.Field;
import java.util.function.Consumer;

import static com.greenfrisbee.makerking.client.MakerKing.STAGE_WIDTH;
import static com.winteralexander.gdx.utils.Validation.ensureNotNull;

/**
 * Command to force the reloading of assets or shaders
 * <p>
 * Created on 2025-07-15.
 *
 * @author Alexander Winter
 */
public class ReloadAssetsCommand implements Command {
	private final MakerKing game;

	public ReloadAssetsCommand(MakerKing game) {
		ensureNotNull(game, "game");
		this.game = game;
	}

	@Override
	public void execute(String name, String[] args, Consumer<String> callback) {
		if(args.length > 0) {
			for(String arg : args) {
				Class<?> type = game.getAssets().getAssetType(arg);

				if(type == null) {
					game.getLogger()
							.error("Could not reload asset " + arg
									+ ". Not found in current assets loaded");
					continue;
				}

				game.getAssets().unload(arg);
				game.getAssets().load(arg, type);
				game.getAssets().finishLoadingAsset(arg);
			}
			return;
		}

		try {
			if(Gdx.input.isKeyPressed(Input.Keys.A)) {
				for(String asset : game.getAssets().getAssetNames()) {
					if(asset.startsWith("lang/") || asset.startsWith("demo/"))
						continue;

					if(game.getAssets().getAssetType(asset) != null)
						game.getAssets().unload(asset);
				}
				Assets.loadAll(game.getAssets());

				ShaderProgramParameter tintShaderParam = (ShaderProgramParameter)game.getAssets()
						.getParams(Assets.TINT_SHADER.getShaderName(), ShaderProgram.class);

				BetterSkinLoader.SkinParameter param = new BetterSkinLoader.SkinParameter(
						"gfx/uiskin.atlas",
						STAGE_WIDTH,
						Gdx.graphics.getWidth(),
						tintShaderParam);

				game.getAssets().load("gfx/uiskin.skin", Skin.class, param);

				game.getAssets().finishLoading();
			} else if(Gdx.input.isKeyPressed(Input.Keys.S)) {
				if(!new File("shaders").exists()) {
					new OkDialog(game.getAssets(),
							"Working directory must contain shaders folder to be able to reload "
									+ "shaders")
							.show(game.getScreen().getStage());
					return;
				}

				for(Field field : Assets.class.getFields())
					if(field.getName().endsWith("_SHADER")) {
						Object obj = field.get(null);

						try {
							Assets.unloadObj(obj, game.getAssets());
						} catch(GdxRuntimeException ignored) {}
						Assets.loadObj(obj, game.getAssets());
						Assets.finishLoadingObj(obj, game.getAssets());
					}
			}

			game.getScreen().safeQuit(
					() -> {
						if(game.getScreen() instanceof OverworldGameScreen)
							game.getNavigator()
							.joinOnline(((OverworldGameScreen)game.getScreen()).getLevel().getId());
						else if(game.getScreen() instanceof OverworldEditorScreen)
							game.getNavigator()
							.edit(((OverworldEditorScreen)game.getScreen()).getLevel().getHeader());
						else if(game.getScreen() instanceof OnlinePlatformerGameScreen)
							game.getNavigator()
							.joinOnline(((OnlinePlatformerGameScreen)game.getScreen())
									.getLevel()
									.getId());
						else if(game.getScreen() instanceof PlatformerEditorScreen)
							game.getNavigator()
							.edit(((PlatformerEditorScreen)game.getScreen())
									.getLevel()
									.getHeader());
						else if(game.getScreen() instanceof PlatformerPlayTestScreenImpl)
							game.getNavigator()
							.edit(((PlatformerPlayTestScreenImpl)game.getScreen())
									.getLevel()
									.getHeader());
						else if(game.getScreen() instanceof LocalPlatformerGameScreen)
							game.getNavigator()
							.join(((LocalPlatformerGameScreen)game.getScreen())
									.getLevel()
									.getHeader());
					});
		} catch(Exception ex) {
			game.getLogger().error("Failed to reload assets", ex);
		}
	}

	@Override
	public boolean matches(String name) {
		return "reload-assets".equalsIgnoreCase(name);
	}

	@Override
	public boolean matchesKeyShortcut(int keyCode) {
		return InputUtil.isCtrlPressed() && InputUtil.isAltPressed()
				&& (keyCode == Input.Keys.S || keyCode == Input.Keys.A);
	}
}