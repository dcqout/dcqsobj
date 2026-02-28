package dcq.sobj.Objects;

import dcq.invcore.Api.Objects.DcqFunction;
import dcq.invcore.Api.ScreenAccess;
import dcq.invcore.Internal.DcqArguments;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SmithingTemplateItem;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public class Tooltip extends DcqFunction {
    public Tooltip() {
        super();
    }
    public Tooltip(String key, Map<String,Object> arguments, List<String> argumentList) {
        super(key,arguments,argumentList);
    }

    @Override
    public DcqFunction instantiate(DcqArguments arguments) {
        DcqFunction tooltip = new Tooltip(this.key,this.arguments,this.argumentList);
        tooltip.conditional = arguments.conditional();
        return tooltip;
    }

    @Override
    public <T extends AbstractContainerScreen<?>> void call(T screen, GuiGraphics guiGraphics, int xMouse, int yMouse, float f) {
        ScreenAccess access = (ScreenAccess) screen;
        Slot slot = this.arguments.containsKey("slot") ? screen.getMenu().getSlot(((Number)this.arguments.get("slot")).intValue()) : null;
        String string = (String) this.arguments.getOrDefault("tip","null");
        Component smithing = null;
        if (string.equals("smithing_base")) { ItemStack from = screen.getMenu().getSlot(0).getItem(); smithing = ((SmithingTemplateItem)from.getItem()).getBaseSlotDescription();
        } else if (string.equals("smithing_add")) { ItemStack from = screen.getMenu().getSlot(0).getItem(); smithing = ((SmithingTemplateItem)from.getItem()).getAdditionSlotDescription(); }
        int x = ((Number)this.arguments.getOrDefault("x",slot!=null?slot.x:0)).intValue();
        int y = ((Number)this.arguments.getOrDefault("y",slot!=null?slot.y:0)).intValue();
        int sizeX = ((Number)this.arguments.getOrDefault("sizeX",16)).intValue();
        int sizeY = ((Number)this.arguments.getOrDefault("sizeY",16)).intValue();
        int split = ((Number)this.arguments.getOrDefault("split_lines",115)).intValue();
        if (!access.hovering(x,y,sizeX,sizeY,xMouse,yMouse)) {return;}
        Optional<Component> optional = Optional.of(smithing!=null?smithing:Component.translatable(string));
        Font font = Minecraft.getInstance().font;
        optional.ifPresent(component->guiGraphics.setTooltipForNextFrame(font,font.split(component, split),xMouse,yMouse));
    }
}
