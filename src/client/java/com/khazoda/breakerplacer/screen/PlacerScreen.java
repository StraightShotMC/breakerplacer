package com.khazoda.breakerplacer.screen;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;

public class PlacerScreen extends AbstractContainerScreen<PlacerScreenHandler> {
  //A path to the gui texture. In this example we use the texture from the dispenser
  private static final Identifier TEXTURE = Identifier.withDefaultNamespace("textures/gui/container/dispenser.png");

  public PlacerScreen(PlacerScreenHandler handler, Inventory inventory, Component title) {
    super(handler, inventory, title);
  }

  @Override
  public void extractRenderState(GuiGraphicsExtractor graphics) {
    super.extractRenderState(graphics);
  }

  @Override
  protected void init() {
    super.init();
    titleLabelX = (imageWidth - font.width(title)) / 2;
  }

  @Override
  public void extractBackground(final GuiGraphicsExtractor graphics) {
    super.extractBackground(graphics);
    int xo = (this.width - this.imageWidth) / 2;
    int yo = (this.height - this.imageHeight) / 2;
    graphics.blit(GuiPipeline.TEXTURED, TEXTURE, xo, yo, 0.0F, 0.0F, this.imageWidth, this.imageHeight, 256, 256);
  }
}
