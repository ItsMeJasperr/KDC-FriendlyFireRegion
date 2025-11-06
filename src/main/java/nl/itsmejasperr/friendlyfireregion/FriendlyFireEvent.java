package nl.itsmejasperr.friendlyfireregion;

import com.gufli.kingdomcraft.api.KingdomCraftProvider;
import com.gufli.kingdomcraft.api.events.FriendlyFireCancelEvent;
import com.sk89q.worldedit.bukkit.BukkitWorld;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldguard.protection.ApplicableRegionSet;
import com.sk89q.worldguard.protection.managers.RegionManager;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;

public class FriendlyFireEvent {
    private FriendlyFireRegion main;
    public FriendlyFireEvent(FriendlyFireRegion main){
        this.main = main;
        KingdomCraftProvider.get().getEventManager().addListener(FriendlyFireCancelEvent.class, this::onFriendlyFire);
    }

    public void onFriendlyFire(FriendlyFireCancelEvent event){
        Player attacker = Bukkit.getPlayer(event.getAttacker().getUniqueId());
        Player victim = Bukkit.getPlayer(event.getPlayer().getUniqueId());

        if (attacker == null || victim == null ) return;
        if(ffAllowed(attacker)){
            event.setAllowed(true);
        }
    }

    private boolean ffAllowed(Player player){
        Location location = player.getLocation();
        RegionManager regions = WorldGuard.getInstance().getPlatform().getRegionContainer().get(new BukkitWorld(location.getWorld()));

        if (location.getWorld() == null || regions == null) return false;

        BlockVector3 blockVector = BlockVector3.at(location.getX(), location.getY(), location.getZ());
        ApplicableRegionSet set = regions.getApplicableRegions(blockVector);

        return set.testState(null, main.getFriendlyFire());
    }
}
