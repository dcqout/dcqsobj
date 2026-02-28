package dcq.sobj.Objects;

import dcq.invcore.Api.Objects.DcqFunction;
import dcq.invcore.Api.Objects.DcqRenderer;
import dcq.invcore.Api.ScreenAccess;
import dcq.invcore.Internal.DcqArguments;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;

import java.util.List;
import java.util.Map;

public class Label extends DcqFunction {
    public Label() {
        super();
    }
    public Label(String key, Map<String,Object> arguments, List<String> argumentList) {
        super(key,arguments,argumentList);
    }

    @Override
    public DcqFunction instantiate(DcqArguments arguments) {
        return new Label(this.key,this.arguments,this.argumentList);
    }

    @Override
    public <T extends AbstractContainerScreen<?>> void call(T screen, GuiGraphics guiGraphics, int xMouse, int yMouse, float f) {
        ScreenAccess access = (ScreenAccess) screen;
        Font font = Minecraft.getInstance().font;
        String string = (String)this.arguments.getOrDefault("title","default");
        Component title = string.equals("default")?screen.getTitle():Component.translatable(string);
        int axis = ((Number)this.arguments.getOrDefault("axis",1)).intValue();
        boolean centralized = (boolean) this.arguments.get("centralized");
        boolean shadow = (boolean) this.arguments.get("has_shadow");
        int x = DcqRenderer.applyXAxis(axis,((Number)this.arguments.get("x")).intValue(),access.left(),access.imgWidth())
                +(centralized?(access.imgWidth()-font.width(title))/2:0);
        int y = DcqRenderer.applyYAxis(axis,((Number)this.arguments.get("y")).intValue(),access.top(),access.imgHeight());
        int color = ((Number)this.arguments.get("color")).intValue();
        guiGraphics.drawString(font,title,x,y,color,shadow);
    }
}
