package com.reggarf.mods.better_lib.configs.gui.widget;

import java.util.LinkedList;
import java.util.List;
import java.util.function.BiConsumer;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;

public abstract class BetterWidgetBase extends AbstractWidget {

	public static final int HEADER_RGB = 0x5391E1;
	public static final int HINT_RGB = 0x96B7E0;

	protected float z;
	protected boolean wasHovered = false;
	protected List<Component> toolTip = new LinkedList<>();
	protected BiConsumer<Integer, Integer> onClick = (_$, _$$) -> {};

	public int lockedTooltipX = -1;
	public int lockedTooltipY = -1;

	protected BetterWidgetBase(int x, int y) {
		this(x, y, 16, 16);
	}

	protected BetterWidgetBase(int x, int y, int width, int height) {
		this(x, y, width, height, CommonComponents.EMPTY);
	}

	protected BetterWidgetBase(int x, int y, int width, int height, Component message) {
		super(x, y, width, height, message);
	}

	@SuppressWarnings("unchecked")
	public <T extends BetterWidgetBase> T withCallback(BiConsumer<Integer, Integer> cb) {
		this.onClick = cb;
		return (T) this;
	}

	public <T extends BetterWidgetBase> T withCallback(Runnable cb) {
		return withCallback((_$, _$$) -> cb.run());
	}

	@SuppressWarnings("unchecked")
	public <T extends BetterWidgetBase> T atZLevel(float z) {
		this.z = z;
		return (T) this;
	}

	public List<Component> getToolTip() {
		return toolTip;
	}

	public void tick() {}

	@Override
	public void extractWidgetRenderState(GuiGraphicsExtractor graphics) {
		int mouseX = graphics.mouseX();
		int mouseY = graphics.mouseY();
		float partialTicks = graphics.partialTicks();
		beforeRender(graphics, mouseX, mouseY, partialTicks);
		doRender(graphics, mouseX, mouseY, partialTicks);
		afterRender(graphics, mouseX, mouseY, partialTicks);
		wasHovered = isHovered() || isFocused();
	}

	protected void beforeRender(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTicks) {
		graphics.pose().pushMatrix();
	}

	protected void doRender(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTicks) {}

	protected void afterRender(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTicks) {
		graphics.pose().popMatrix();
	}

	public void runCallback(double mouseX, double mouseY) {
		onClick.accept((int) mouseX, (int) mouseY);
	}

	@Override
	public void onClick(MouseButtonEvent event, boolean doubleClick) {
		runCallback(event.x(), event.y());
	}

	@Override
	public void updateWidgetNarration(NarrationElementOutput pNarrationElementOutput) {
		defaultButtonNarrationText(pNarrationElementOutput);
	}
}
