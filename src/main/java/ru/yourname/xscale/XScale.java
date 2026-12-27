package ru.yourname.xscale;

import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

public final class XScale extends JavaPlugin {

    @Override
    public void onEnable() {
        saveDefaultConfig();

        ScaleCommand scaleCommand = new ScaleCommand(this);

        
        registerPaperCommand("scale", scaleCommand);

        getServer().getPluginManager().registerEvents(new JoinListener(), this);
        getLogger().info("xScale успешно включен!");
    }

     
                                                                              
     
    private void registerPaperCommand(String name, ScaleCommand command) {
        try {
            
            Constructor<PluginCommand> commandConstructor = PluginCommand.class.getDeclaredConstructor(String.class, org.bukkit.plugin.Plugin.class);
            commandConstructor.setAccessible(true);
            PluginCommand pluginCommand = commandConstructor.newInstance(name, this);
            
            pluginCommand.setExecutor(command);
            pluginCommand.setTabCompleter(command);
            pluginCommand.setPermission("xscale.use");
            
            
            Method getCommandMapMethod = getServer().getClass().getMethod("getCommandMap");
            Object commandMap = getCommandMapMethod.invoke(getServer());
            
            
            if (commandMap != null) {
                commandMap.getClass().getMethod("register", String.class, org.bukkit.command.Command.class)
                        .invoke(commandMap, name, pluginCommand);
            }
        } catch (Exception e) {
            
            try {
                Method getCmd = JavaPlugin.class.getDeclaredMethod("getCommand", String.class);
                Object cmdObj = getCmd.invoke(this, name);
                if (cmdObj != null) {
                    cmdObj.getClass().getMethod("setExecutor", org.bukkit.command.CommandExecutor.class).invoke(cmdObj, command);
                    cmdObj.getClass().getMethod("setTabCompleter", org.bukkit.command.TabCompleter.class).invoke(cmdObj, command);
                }
            } catch (Exception ignored) {}
        }
    }

    @Override
    public void onDisable() {
        getLogger().info("xScale выключен.");
    }
}
