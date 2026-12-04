
package de.dronemod.client.model;

import de.dronemod.client.state.DroneRenderState;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.PartPose;

public class DroneModelOld extends EntityModel<DroneRenderState> {

    private final ModelPart body;

    public DroneModelOld(ModelPart root) {
        super(root);
        this.body = root.getChild("body");
    }

    public static LayerDefinition getTexturedModelData() {
        MeshDefinition mesh = new MeshDefinition();

        mesh.getRoot().addOrReplaceChild(
                "body",
                CubeListBuilder.create()
                        .texOffs(0, 0)
                        .addBox(-4, -4, -4, 8, 8, 8),
                PartPose.offset(0, 16, 0)
        );

        return LayerDefinition.create(mesh, 32, 16);
    }
}
