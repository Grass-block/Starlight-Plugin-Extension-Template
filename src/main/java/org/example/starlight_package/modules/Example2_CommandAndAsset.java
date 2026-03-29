package org.example.starlight_package.modules;

import me.gb2022.commons.reflect.Inject;
import me.gb2022.gluon.module.ApplicationModule;
import org.atcraftmc.qlib.command.BukkitCommand;
import org.atcraftmc.qlib.command.execute.CommandExecution;
import org.atcraftmc.qlib.command.execute.CommandSuggestion;
import org.atcraftmc.starlight.data.assets.Asset;
import org.atcraftmc.starlight.foundation.command.CommandProvider;
import org.atcraftmc.starlight.foundation.command.ModuleCommand;
import org.atcraftmc.starlight.framework.module.BukkitAbstractModule;
import org.bukkit.command.CommandSender;

/**
 * Example2: Command and asset system
 */
@ApplicationModule(id = "example-2")
@CommandProvider(Example2_CommandAndAsset.ExampleCommand.class)//register module-related command :D
public final class Example2_CommandAndAsset extends BukkitAbstractModule {

    @Inject("example-asset.txt")//inject asset object ready.
    Asset exampleAsset;//if you change text in assets/example-asset.txt,texts displayed will be change.

    //note that enable() and disable() is not always needed.

    //we actually not recommend to do this little amount of action back in module.
    //but this is a demonstration, so who cares?
    public void doSomething(CommandSender sender, String arg) {
        sender.sendMessage(exampleAsset.asText() + ":" + arg);
    }

    @BukkitCommand(name = "example-command", permission = "+starlight.example.command")
    public static final class ExampleCommand extends ModuleCommand<Example2_CommandAndAsset> {
        @Override
        public void suggest(CommandSuggestion suggestion) {
            suggestion.suggest(0, "GuGuGaGa", "BiBiLaBu");//we give some suggestions.
        }

        @Override
        public void execute(CommandExecution context) {
            var arg = context.requireEnum(0, "GuGuGaGa", "BiBiLaBu", "Hidden");//here is the real syntax limitation.
            //for more argument conversion, explore CommandExecution.class.

            getModule().doSomething(context.requireSenderAsPlayer(), arg);//only player can do, yay!
        }
    }
}
