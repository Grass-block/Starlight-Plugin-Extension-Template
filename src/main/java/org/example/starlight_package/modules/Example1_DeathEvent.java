package org.example.starlight_package.modules;

import me.gb2022.commons.compatibility.APIIncompatibleException;
import me.gb2022.commons.reflect.AutoRegister;
import me.gb2022.gluon.Registrations;
import me.gb2022.gluon.module.ApplicationModule;
import org.atcraftmc.starlight.foundation.platform.APIProfile;
import org.atcraftmc.starlight.foundation.platform.Compatibility;
import org.atcraftmc.starlight.framework.module.BukkitAbstractModule;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.PlayerDeathEvent;

/**
 * Example-1: basic lifecycle,registration and value data.
 */
@ApplicationModule(id = "example-1")
@AutoRegister(Registrations.SERVER_EVENT) //We mark as an event listener, so now it will automatically bind to bukkit.
public final class Example1_DeathEvent extends BukkitAbstractModule {

    @Override
    public void enable() throws Exception {
        //Just as what U do in a normal plugin.
    }

    @Override
    public void disable() {
        //Just as what U do in a normal plugin.
    }

    @Override
    public void checkCompatibility() throws APIIncompatibleException {
        Compatibility.blackListPlatform(APIProfile.SPIGOT); // this makes the module not loaded on spigot platform.
    }

    @EventHandler
    public void onPlayerDeath(final PlayerDeathEvent event) {
        if (!config().value("detect-death").bool()) {
            return;
        }

        language().item("detect-death").send(event.getPlayer());
    }
}
