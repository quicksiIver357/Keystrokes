package quicksiiver.keystrokes.client;

import org.lwjgl.glfw.GLFW;
import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import quicksiiver.keystrokes.Keystrokes;

public class KeystrokesClient implements ClientModInitializer {
	// get all of the textures
	private static final Identifier wUp = Identifier.fromNamespaceAndPath("keystrokes", "textures/hud/w-up.png");
	private static final Identifier wDown = Identifier.fromNamespaceAndPath("keystrokes", "textures/hud/w-down.png");

	private static final Identifier aUp = Identifier.fromNamespaceAndPath("keystrokes", "textures/hud/a-up.png");
	private static final Identifier aDown = Identifier.fromNamespaceAndPath("keystrokes", "textures/hud/a-down.png");

	private static final Identifier sUp = Identifier.fromNamespaceAndPath("keystrokes", "textures/hud/s-up.png");
	private static final Identifier sDown = Identifier.fromNamespaceAndPath("keystrokes", "textures/hud/s-down.png");

	private static final Identifier dUp = Identifier.fromNamespaceAndPath("keystrokes", "textures/hud/d-up.png");
	private static final Identifier dDown = Identifier.fromNamespaceAndPath("keystrokes", "textures/hud/d-down.png");

	private static final Identifier lmUp = Identifier.fromNamespaceAndPath("keystrokes", "textures/hud/lm-up.png");
	private static final Identifier lmDown = Identifier.fromNamespaceAndPath("keystrokes", "textures/hud/lm-down.png");

	private static final Identifier rmUp = Identifier.fromNamespaceAndPath("keystrokes", "textures/hud/rm-up.png");
	private static final Identifier rmDown = Identifier.fromNamespaceAndPath("keystrokes", "textures/hud/rm-down.png");

	private static final Identifier spaceUp = Identifier.fromNamespaceAndPath("keystrokes", "textures/hud/space-up.png");
	private static final Identifier spaceDown = Identifier.fromNamespaceAndPath("keystrokes", "textures/hud/space-down.png");

	@Override
	public void onInitializeClient() {
		// This entrypoint is suitable for setting up client-specific logic, such as rendering.

		// render custom HUD elements
		HudElementRegistry.attachElementBefore(VanillaHudElements.CHAT, Identifier.fromNamespaceAndPath(Keystrokes.MOD_ID, "before_chat"), hudLayer());
	}

	private HudElement hudLayer() {
        return (graphics, deltaTracker) -> {
			// get width and height
			int width = graphics.guiWidth();
			int height = graphics.guiHeight();

			// coordinates to blit to
			int wx = (int) (width * 0.9);
			int wy = (int) (height * 0.765);

			int ax = wx - 18;
			int ay = wy + 18;

			int sx = wx;
			int sy = wy + 18;

			int dx = wx + 18;
			int dy = wy + 18;

			int lmx = wx - 18;
			int lmy = wy;
			
			int rmx = wx + 18;
			int rmy = wy;

			int spacex = wx - 18;
			int spacey = wy + 36;

			// check if the keys are down
			boolean wPressed = InputConstants.isKeyDown(
				Minecraft.getInstance().getWindow(),
				GLFW.GLFW_KEY_W
			);

			boolean aPressed = InputConstants.isKeyDown(
				Minecraft.getInstance().getWindow(),
				GLFW.GLFW_KEY_A
			);

			boolean sPressed = InputConstants.isKeyDown(
				Minecraft.getInstance().getWindow(),
				GLFW.GLFW_KEY_S
			);

			boolean dPressed = InputConstants.isKeyDown(
				Minecraft.getInstance().getWindow(),
				GLFW.GLFW_KEY_D
			);

			// mouse handling is a bit different
			boolean lmPressed = Minecraft.getInstance().mouseHandler.isLeftPressed();
			boolean rmPressed = Minecraft.getInstance().mouseHandler.isRightPressed();

			boolean spacePressed = InputConstants.isKeyDown(
				Minecraft.getInstance().getWindow(),
				GLFW.GLFW_KEY_SPACE
			);

			// render the textures
			// renderLayer, texture, x, y, u, v, width, height, textureWidth, textureHeight

			if (wPressed) { graphics.blit(RenderPipelines.GUI_TEXTURED, wDown, wx, wy, 0, 0, 16, 16, 16, 16); } 
			else { graphics.blit(RenderPipelines.GUI_TEXTURED, wUp, wx, wy, 0, 0, 16, 16, 16, 16); }

			if (aPressed) { graphics.blit(RenderPipelines.GUI_TEXTURED, aDown, ax, ay, 0, 0, 16, 16, 16, 16); } 
			else { graphics.blit(RenderPipelines.GUI_TEXTURED, aUp, ax, ay, 0, 0, 16, 16, 16, 16); }

			if (sPressed) { graphics.blit(RenderPipelines.GUI_TEXTURED, sDown, sx, sy, 0, 0, 16, 16, 16, 16); } 
			else { graphics.blit(RenderPipelines.GUI_TEXTURED, sUp, sx, sy, 0, 0, 16, 16, 16, 16); }

			if (dPressed) { graphics.blit(RenderPipelines.GUI_TEXTURED, dDown, dx, dy, 0, 0, 16, 16, 16, 16); } 
			else { graphics.blit(RenderPipelines.GUI_TEXTURED, dUp, dx, dy, 0, 0, 16, 16, 16, 16); }

			if (lmPressed) { graphics.blit(RenderPipelines.GUI_TEXTURED, lmDown, lmx, lmy, 0, 0, 16, 16, 16, 16); } 
			else { graphics.blit(RenderPipelines.GUI_TEXTURED, lmUp, lmx, lmy, 0, 0, 16, 16, 16, 16); }

			if (rmPressed) { graphics.blit(RenderPipelines.GUI_TEXTURED, rmDown, rmx, rmy, 0, 0, 16, 16, 16, 16); } 
			else { graphics.blit(RenderPipelines.GUI_TEXTURED, rmUp, rmx, rmy, 0, 0, 16, 16, 16, 16); }

			if (spacePressed) { graphics.blit(RenderPipelines.GUI_TEXTURED, spaceDown, spacex, spacey, 0, 0, 52, 16, 52, 16); } 
			else { graphics.blit(RenderPipelines.GUI_TEXTURED, spaceUp, spacex, spacey, 0, 0, 52, 16, 52, 16); }

        };
    }
}
