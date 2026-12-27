package ru.yourname.xscale;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ScaleCommand implements CommandExecutor, TabCompleter {

    private final XScale plugin;

    public ScaleCommand(XScale plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (args.length < 1) {
            if (sender instanceof Player) {
                sendMessage(sender, plugin.getConfig().getString("messages.usage", "&cUsage: /scale <value>"));
            } else {
                sender.sendMessage("§cИспользование из консоли: /scale reload");
            }
            return true;
        }

        if (args[0].equalsIgnoreCase("reload")) {
            if (!sender.hasPermission("xscale.reload")) {
                sendMessage(sender, plugin.getConfig().getString("messages.no-permission", "&cУ вас нет прав!"));
                return true;
            }
            plugin.reloadConfig();
            sendMessage(sender, plugin.getConfig().getString("messages.reload-success", "&aКонфигурация перезагружена!"));
            return true;
        }

        if (!(sender instanceof Player)) {
            sendMessage(sender, plugin.getConfig().getString("messages.only-players", "&cOnly players can use this command!"));
            return true;
        }

        Player player = (Player) sender;

        try {
            double scaleValue = Double.parseDouble(args[0]);
            double maxLimit = getMaxScaleLimit(player);

            if (scaleValue < 0.1 || scaleValue > maxLimit) {
                String errorMsg = plugin.getConfig().getString("messages.out-of-bounds", "&cInvalid scale!")
                        .replace("%max%", String.valueOf(maxLimit));
                sendMessage(player, errorMsg);
                return true;
            }

            
            boolean success = applyScaleDirectly(player, scaleValue);

            if (success) {
                String successMsg = plugin.getConfig().getString("messages.success", "&aScale changed to %scale%")
                        .replace("%scale%", String.valueOf(scaleValue));
                sendMessage(player, successMsg);
            } else {
                sendMessage(player, plugin.getConfig().getString("messages.attribute-error", "&cАтрибут изменения размера недоступен."));
            }

        } catch (NumberFormatException e) {
            sendMessage(player, plugin.getConfig().getString("messages.invalid-number", "&cInvalid number."));
        }

        return true;
    }

     
                                                                                     
     
    private boolean applyScaleDirectly(Player player, double value) {
        try {
            Class<?> attributeClass = Class.forName("org.bukkit.attribute.Attribute");
            Object targetAttribute = null;

            
            try {
                Class<?> namespacedKeyClass = Class.forName("org.bukkit.NamespacedKey");
                java.lang.reflect.Method minecraftMethod = namespacedKeyClass.getMethod("minecraft", String.class);
                Object key = minecraftMethod.invoke(null, "scale"); 

                Class<?> registryClass = Class.forName("org.bukkit.Registry");
                java.lang.reflect.Field attributeRegistryField = registryClass.getField("ATTRIBUTE");
                Object attributeRegistry = attributeRegistryField.get(null);

                java.lang.reflect.Method getMethod = attributeRegistry.getClass().getMethod("get", namespacedKeyClass);
                targetAttribute = getMethod.invoke(attributeRegistry, key);
            } catch (Exception ignored) {}

            
            if (targetAttribute == null) {
                for (Object entry : attributeClass.getEnumConstants()) {
                    if (entry.toString().equals("SCALE") || entry.toString().equals("GENERIC_SCALE")) {
                        targetAttribute = entry;
                        break;
                    }
                }
            }

            
            if (targetAttribute != null) {
                java.lang.reflect.Method getAttributeMethod = player.getClass().getMethod("getAttribute", attributeClass);
                Object attributeInstance = getAttributeMethod.invoke(player, targetAttribute);
                
                if (attributeInstance != null) {
                    java.lang.reflect.Method setBaseValueMethod = attributeInstance.getClass().getMethod("setBaseValue", double.class);
                    setBaseValueMethod.invoke(attributeInstance, value);
                    return true;
                }
            }
        } catch (Exception ignored) {}
        return false;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        List<String> completions = new ArrayList<>();
        if (args.length == 1) {
            if (sender.hasPermission("xscale.reload")) {
                completions.add("reload");
            }
            completions.add("0.5");
            completions.add("1.0");
            completions.add("2.0");
        }
        return completions;
    }

    private void sendMessage(CommandSender sender, String message) {
        if (message != null && !message.isEmpty()) {
            sender.sendMessage(ChatColor.translateAlternateColorCodes('&', message));
        }
    }

    private double getMaxScaleLimit(Player player) {
        List<?> limitsList = plugin.getConfig().getList("size-limits");
        if (limitsList == null) return 2.0;

        for (Object obj : limitsList) {
            if (obj instanceof Map<?, ?> map) {
                String permission = String.valueOf(map.get("permission"));
                if (player.hasPermission(permission) || permission.equals("xscale.limit.default")) {
                    Object maxObj = map.get("max");
                    if (maxObj instanceof Number number) {
                        return number.doubleValue();
                    }
                }
            }
        }
        return 2.0;
    }
}
