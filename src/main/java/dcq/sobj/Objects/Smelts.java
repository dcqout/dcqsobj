package dcq.sobj.Objects;

import dcq.invcore.Api.Objects.DcqFunction;
import dcq.invcore.Api.Objects.DcqRenderer;
import dcq.invcore.Api.ScreenAccess;
import dcq.invcore.Internal.DcqArguments;
import dcq.invcore.Internal.DcqObjects;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.AbstractFurnaceMenu;

import java.util.List;
import java.util.Map;

public class Smelts extends DcqFunction {
    public Smelts() {
        super();
    }
    public Smelts(String key, Map<String,Object> arguments, List<String> argumentList) {
        super(key,arguments,argumentList);
    }

    @Override
    public DcqFunction instantiate(DcqArguments arguments) {
        return new Smelts(this.key,this.arguments,this.argumentList);
    }

    @Override
    public <T extends AbstractContainerScreen<?>> void call(T screen, GuiGraphics guiGraphics, int xMouse, int yMouse, float f) {
        ScreenAccess access = (ScreenAccess) screen;
        DcqObjects.DcqTexture litTexture = (DcqObjects.DcqTexture) this.arguments.get("lit");
        DcqObjects.DcqTexture progressTexture = (DcqObjects.DcqTexture) this.arguments.get("progress");
        int axis = ((Number)this.arguments.getOrDefault("axis",1)).intValue();
        int lit_x = DcqRenderer.applyXAxis(axis,((Number)this.arguments.get("lit_x")).intValue(),access.left(),access.imgWidth());
        int lit_y = DcqRenderer.applyYAxis(axis,((Number)this.arguments.get("lit_y")).intValue(),access.top(),access.imgHeight());
        int x = DcqRenderer.applyXAxis(axis,((Number)this.arguments.get("x")).intValue(),access.left(),access.imgWidth());
        int y = DcqRenderer.applyYAxis(axis,((Number)this.arguments.get("y")).intValue(),access.top(),access.imgHeight());
        AbstractFurnaceMenu menu = screen.getMenu() instanceof AbstractFurnaceMenu fur ? fur : null; if (menu == null) { return; }
        if (menu.isLit()) { float m = litTexture.y; int n = Mth.ceil(menu.getLitProgress() * (m-1.0F)) + 1;
            guiGraphics.blitSprite(RenderPipelines.GUI_TEXTURED,litTexture.texture,litTexture.x,litTexture.y,0,litTexture.y-n,lit_x,lit_y+litTexture.y-n,litTexture.x,n);
        }
        float m = progressTexture.x; int n = Mth.ceil(menu.getBurnProgress() * m);
        guiGraphics.blitSprite(RenderPipelines.GUI_TEXTURED,progressTexture.texture,progressTexture.x,progressTexture.y,0,0,x,y,n,progressTexture.y);
    }
}
