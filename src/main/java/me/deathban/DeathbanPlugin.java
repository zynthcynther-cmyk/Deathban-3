package me.deathban;

import com.destroystokyo.paper.profile.PlayerProfile;
import net.kyori.adventure.text.Component;
import org.bukkit.BanList;
import org.bukkit.Bukkit;
import org.bukkit.ban.ProfileBanList;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.Date;

public final class DeathbanPlugin extends JavaPlugin implements Listener {

    private static final String REASON = "You died! You have been deathbanned.";

    @Override
    public void onEnable() {
        getServer().getPluginManager().registerEvents(this, this);
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onDeath(PlayerDeathEvent event) {
        Player player = event.getEntity();

        // Ban right away, on the same list /pardon uses. Null date = permanent.
        ProfileBanList banList = Bukkit.getBanList(BanList.Type.PROFILE);
        PlayerProfile profile = player.getPlayerProfile();
        banList.addBan(profile, REASON, (Date) null, "Deathban");

        // Kick on the next tick (normally 0.05s) so item drops finish safely.
        Bukkit.getScheduler().runTask(this, () -> player.kick(Component.text(REASON)));
    }
}
