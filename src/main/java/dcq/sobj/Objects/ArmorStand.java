package dcq.sobj.Objects;

import dcq.invcore.Api.Objects.DcqFunction;
import dcq.invcore.Api.Objects.DcqRenderer;
import dcq.invcore.Api.ScreenAccess;
import dcq.invcore.Internal.DcqArguments;
import dcq.sobj.Interfaces.IArmorStandGetter;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.entity.state.ArmorStandRenderState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.ItemStack;
import org.joml.Quaternionf;
import org.joml.Vector3f;

import java.util.List;
import java.util.Map;

public class ArmorStand extends DcqFunction {

    private final ArmorStandRenderState armorStandPreview;
    private ItemStack stack = ItemStack.EMPTY;

    public ArmorStand() {
        super();
        this.armorStandPreview = null;
    }
    public ArmorStand(String key, Map<String,Object> arguments, List<String> argumentList) {
        super(key,arguments,argumentList);
        this.armorStandPreview = new ArmorStandRenderState();
        this.armorStandPreview.entityType = EntityType.ARMOR_STAND;
        this.armorStandPreview.xRot = 25.0F;
    }

    @Override
    public DcqFunction instantiate(DcqArguments arguments) {
        return new ArmorStand(this.key,this.arguments,this.argumentList);
    }

    @Override
    public <T extends AbstractContainerScreen<?>> void call(T screen, GuiGraphics guiGraphics, int xMouse, int yMouse, float f) {
        ScreenAccess access = (ScreenAccess) screen;
        if (screen instanceof IArmorStandGetter getter) { getter.armor_stand_render(this.armorStandPreview);}
        int axis = ((Number)this.arguments.getOrDefault("axis",1)).intValue();
        int startX = DcqRenderer.applyXAxis(axis,((Number)this.arguments.get("startX")).intValue(),access.left(),access.imgWidth());
        int startY = DcqRenderer.applyYAxis(axis,((Number)this.arguments.get("startY")).intValue(),access.top(),access.imgHeight());
        int endX = DcqRenderer.applyXAxis(axis,((Number)this.arguments.get("endX")).intValue(),access.left(),access.imgWidth());
        int endY = DcqRenderer.applyYAxis(axis,((Number)this.arguments.get("endY")).intValue(),access.top(),access.imgHeight());
        int size = ((Number)this.arguments.get("size")).intValue();
        float angleX = ((Number)this.arguments.getOrDefault("angleX",0.43633232F)).floatValue();
        float angleY = ((Number)this.arguments.getOrDefault("angleY",0.0F)).floatValue();
        float translationX = ((Number)this.arguments.getOrDefault("translationX",0.0F)).floatValue();
        float translationY = ((Number)this.arguments.getOrDefault("translationY",1.0F)).floatValue();
        float translationZ = ((Number)this.arguments.getOrDefault("translationZ",0.0F)).floatValue();
        this.armorStandPreview.bodyRot = ((Number)this.arguments.get("rotation")).intValue();
        this.armorStandPreview.showBasePlate = (boolean) this.arguments.getOrDefault("basePlate",true);
        this.armorStandPreview.showArms =  (boolean) this.arguments.getOrDefault("arms",true);
        Vector3f translation = new Vector3f(translationX, translationY, translationZ);
        Quaternionf angle = new Quaternionf().rotationXYZ(angleX,angleY,(float)Math.PI);
        guiGraphics.submitEntityRenderState(this.armorStandPreview,size,translation,angle,null,startX,startY,endX,endY);
    }
}
