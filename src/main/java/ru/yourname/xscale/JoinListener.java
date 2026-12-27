package ru.yourname.xscale;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class JoinListener implements Listener {

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        Player player = event.getPlayer();
        try {
            Class<?> attributeClass = Class.forName("org.bukkit.attribute.Attribute");
            Object targetAttribute = null;

            try {
                Class<?> namespacedKeyClass = Class.forName("org.bukkit.NamespacedKey");
                java.lang.reflect.Method minecraftMethod = namespacedKeyClass.getMethod("minecraft", String.class);
                Object key = minecraftMethod.invoke(null, "scale");

                Class<?> registryClass = Class.forName("org.bukkit.Registry");
                Object attributeRegistry = registryClass.getField("ATTRIBUTE").get(null);
                targetAttribute = attributeRegistry.getClass().getMethod("get", namespacedKeyClass).invoke(attributeRegistry, key);
            } catch (Exception ignored) {}

            if (targetAttribute == null) {
                for (Object entry : attributeClass.getEnumConstants()) {
                    if (entry.toString().equals("SCALE")) {
                        targetAttribute = entry;
                        break;
                    }
                }
            }

            if (targetAttribute != null) {
                Object attributeInstance = player.getClass().getMethod("getAttribute", attributeClass).invoke(player, targetAttribute);
                if (attributeInstance != null) {
                    attributeInstance.getClass().getMethod("setBaseValue", double.class).invoke(attributeInstance, 1.0);
                }
            }
        } catch (Exception ignored) {}
    }
}
