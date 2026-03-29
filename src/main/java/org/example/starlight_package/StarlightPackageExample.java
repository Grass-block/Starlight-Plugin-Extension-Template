package org.example.starlight_package;

import me.gb2022.gluon.pack.ApplicationPackageProvider;
import me.gb2022.gluon.pack.ContentBuilder;
import org.atcraftmc.starlight.framework.PluginPackageAttachment;
import org.atcraftmc.starlight.framework.pack.MultiPackageProvider;
import org.atcraftmc.starlight.framework.pack.SLPackageProvider;
import org.example.starlight_package.modules.Example1_DeathEvent;
import org.example.starlight_package.modules.Example2_CommandAndAsset;

@SLPackageProvider
public class StarlightPackageExample extends MultiPackageProvider {

    static void configs(ContentBuilder b) {
        var p = b.getAttachment(PluginPackageAttachment.class);

        p.language("starlight-example", "en-us");
        p.config("starlight-example");
    }

    //here is where u create a package.
    //We automatically scan this class so it's not needed to call it anywhere.
    @ApplicationPackageProvider(id = "starlight-core", internal = true, description = "An example package.")
    public /*PUBLIC is required*/ static void core(ContentBuilder b) {
        b.module(Example1_DeathEvent.class);
        b.module(Example2_CommandAndAsset.class);

        configs(b);
    }
}
