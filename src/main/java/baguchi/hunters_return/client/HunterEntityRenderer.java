package baguchi.hunters_return.client;

import baguchi.hunters_return.HuntersReturn;
import baguchi.hunters_return.client.render.BoomerangRender;
import baguchi.hunters_return.client.render.HunterRender;
import baguchi.hunters_return.entity.Hunter;
import baguchi.hunters_return.entity.projectile.Boomerang;
import baguchi.hunters_return.init.HunterEntityRegistry;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

public class HunterEntityRenderer {
    public static final DependentDeferredRegister.EntityRenderers ENTITIES_RENDER_REGISTRY = DependentDeferredRegister.createEntityRenderers(HuntersReturn.MODID);

    public static final DeferredHolder<EntityRendererProvider<?>, EntityRendererProvider<Hunter>> HUNTER = ENTITIES_RENDER_REGISTRY.registerRenderer(HunterEntityRegistry.HUNTER_ILLAGER, HunterRender::new);
    public static final DeferredHolder<EntityRendererProvider<?>, EntityRendererProvider<Boomerang>> BOOMERANG = ENTITIES_RENDER_REGISTRY.registerRenderer(HunterEntityRegistry.BOOMERANG, BoomerangRender::new);
}