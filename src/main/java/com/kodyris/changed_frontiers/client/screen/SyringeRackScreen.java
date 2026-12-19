package com.kodyris.changed_frontiers.client.screen;

import com.kodyris.changed_frontiers.ChangedFrontiers;
import com.kodyris.changed_frontiers.client.menu.SyringeRackMenu;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;


public class SyringeRackScreen extends AbstractContainerScreen<SyringeRackMenu> {
	private static final ResourceLocation TEXTURE = ChangedFrontiers.modResource("textures/gui/syringe_rack_screen.png");

	public SyringeRackScreen(SyringeRackMenu pMenu, Inventory pPlayerInventory, Component pTitle) {
		super(pMenu, pPlayerInventory, pTitle);
	}
	@Override
	protected void renderBg(GuiGraphics pGuiGraphics, float pPartialTick, int pMouseX, int pMouseY) {

		RenderSystem.setShader(GameRenderer::getPositionTexShader);
		RenderSystem.setShaderColor(1.0f, 1.0f, 1.0f, 1.0f);
		RenderSystem.setShaderTexture(0,TEXTURE);
		int x = (width - imageWidth) / 2;
		int y = (height - imageHeight) / 2;

		//TODO: FIX COORDINATES
		pGuiGraphics.blit(TEXTURE, x, y, 0, 0, 176, 145, 176, 145);

	}

	@Override
	public void render( GuiGraphics gui_graphics, int mouseX, int mouseY, float delta) {
		renderBackground(gui_graphics);
		super.render(gui_graphics, mouseX, mouseY, delta);
		renderTooltip(gui_graphics, mouseX, mouseY);
	}
}
