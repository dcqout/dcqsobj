package dcq.sobj;

import dcq.invcore.Api.Objects.DcqFunction;
import dcq.sobj.Objects.*;
import net.fabricmc.api.ClientModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Main implements ClientModInitializer {
	public static final String MOD_ID = "dcqsobj";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitializeClient() {
		DcqFunction.add("entity_follow_mouse",new EntityFollowsMouse());
		DcqFunction.add("smelt_animation",new Smelts());
		DcqFunction.add("armor_stand",new ArmorStand());
		DcqFunction.add("tooltip",new Tooltip());
		DcqFunction.add("label",new Label());
	}

}