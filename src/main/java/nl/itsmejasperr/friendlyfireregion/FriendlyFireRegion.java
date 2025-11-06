package nl.itsmejasperr.friendlyfireregion;

import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldguard.protection.flags.Flag;
import com.sk89q.worldguard.protection.flags.StateFlag;
import com.sk89q.worldguard.protection.flags.registry.FlagConflictException;
import com.sk89q.worldguard.protection.flags.registry.FlagRegistry;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public final class FriendlyFireRegion extends JavaPlugin {
    private StateFlag friendlyFire;

    @Override
    public void onEnable() {
        new FriendlyFireEvent(this);
    }

    @Override
    public void onLoad(){
        try {
            registerFlag();
        } catch (Exception e) {
            getLogger().severe("Register Failed " + e.getMessage());
        }
    }

    @Override
    public void onDisable() {

    }
    private void registerFlag(){
        FlagRegistry registry = WorldGuard.getInstance().getFlagRegistry();
        try {
            StateFlag flag = new StateFlag("kdc-friendlyfire", false);
            registry.register(flag);
            friendlyFire = flag;
        } catch (FlagConflictException e) {
            Flag<?> existing = registry.get("kdc-friendlyfire");
            if (existing instanceof StateFlag) {
                friendlyFire = (StateFlag) existing;
            } else {
                Bukkit.getLogger().info("Er is iets mis gegaan.");
            }
        }
    }

    public StateFlag getFriendlyFire() {
        return friendlyFire;
    }
}
