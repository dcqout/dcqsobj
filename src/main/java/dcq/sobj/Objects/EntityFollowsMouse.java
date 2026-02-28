package dcq.sobj.Objects;

import dcq.invcore.Api.Objects.DcqFunction;
import dcq.invcore.Api.Objects.DcqRenderer;
import dcq.invcore.Api.ScreenAccess;
import dcq.invcore.Internal.DcqArguments;
import dcq.sobj.Interfaces.IMountGetter;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;

import java.util.List;
import java.util.Map;

import static net.minecraft.client.gui.screens.inventory.InventoryScreen.renderEntityInInventoryFollowsMouse;

public class EntityFollowsMouse extends DcqFunction {
    public EntityFollowsMouse() {
        super();
    }
    public EntityFollowsMouse(String key, Map<String,Object> arguments,List<String> argumentList) {
        super(key,arguments,argumentList);
    }

    @Override
    public DcqFunction instantiate(DcqArguments arguments) {
        return new EntityFollowsMouse(this.key,this.arguments,this.argumentList);
    }

    @Override
    public <T extends AbstractContainerScreen<?>> void call(T screen, GuiGraphics guiGraphics, int xMouse, int yMouse, float f) {
        ScreenAccess access = (ScreenAccess) screen;
        int axis = ((Number)this.arguments.getOrDefault("axis",1)).intValue();
        int startX = DcqRenderer.applyXAxis(axis,((Number)this.arguments.get("startX")).intValue(),access.left(),access.imgWidth());
        int startY = DcqRenderer.applyYAxis(axis,((Number)this.arguments.get("startY")).intValue(),access.top(),access.imgHeight());
        int endX = DcqRenderer.applyXAxis(axis,((Number)this.arguments.get("endX")).intValue(),access.left(),access.imgWidth());
        int endY = DcqRenderer.applyYAxis(axis,((Number)this.arguments.get("endY")).intValue(),access.top(),access.imgHeight());
        float back = ((Number)this.arguments.getOrDefault("back",0.0625F)).floatValue();
        int size = ((Number)this.arguments.get("size")).intValue();
        String entity_name = (String) this.arguments.getOrDefault("entity","localplayer");
        LivingEntity entity = entity_name.equals("localplayer") ? Minecraft.getInstance().player
        : (entity_name.equals("ride") && Minecraft.getInstance().player.getVehicle() instanceof LivingEntity aliver ? aliver
        : (entity_name.equals("mount") && screen instanceof IMountGetter getter ? getter.getMount() : getEntity(entity_name)));
        renderEntityInInventoryFollowsMouse(guiGraphics,startX,startY,endX,endY,size,back,xMouse,yMouse,entity);
    }

    public static LivingEntity getEntity(String name) {
        Identifier id = Identifier.tryParse(name);
        EntityType<?> type = BuiltInRegistries.ENTITY_TYPE.getValue(id);
        ClientLevel world = Minecraft.getInstance().level;
        return (LivingEntity) type.create(world, EntitySpawnReason.LOAD);
    }
}
