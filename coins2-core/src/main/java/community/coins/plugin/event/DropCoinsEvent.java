package community.coins.plugin.event;

import community.coins.plugin.economy.DepositType;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.event.Cancellable;
import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.Nullable;
import org.jspecify.annotations.NullMarked;

import java.util.List;

/**
 * @author Eli
 * @since December 23, 2026
 */
@NullMarked
public final class DropCoinsEvent extends Event implements Cancellable {
    private final String eventTypeIdentifier;
    private final List<ItemStack> coinItems;
    private final Location dropLocation;
    private final DepositType depositType;
    private final @Nullable Entity initiator;
    private final String definedDropIdentifier;

    public DropCoinsEvent(String eventType, List<ItemStack> items, Location location, DepositType type, @Nullable Entity initiator, String definedDrop) {
        this.eventTypeIdentifier = eventType;
        this.coinItems = items;
        this.dropLocation = location;
        this.depositType = type;
        this.initiator = initiator;
        this.definedDropIdentifier = definedDrop;
    }

    public String getEventTypeIdentifier() {
        return eventTypeIdentifier;
    }

    public List<ItemStack> getCoinItems() {
        return coinItems;
    }

    public Location getDropLocation() {
        return dropLocation;
    }

    public DepositType getDepositType() {
        return depositType;
    }

    public @Nullable Entity getInitiator() {
        return initiator;
    }

    public String getDefinedDropIdentifier() {
        return definedDropIdentifier;
    }

    // -- Cancellable --

    private boolean cancelled;

    @Override
    public boolean isCancelled() {
        return cancelled;
    }

    @Override
    public void setCancelled(boolean cancel) {
        this.cancelled = cancel;
    }

    // -- HandlerList --

    private static final HandlerList HANDLERS = new HandlerList();

    public HandlerList getHandlers() {
        return HANDLERS;
    }

    public static HandlerList getHandlerList() {
        return HANDLERS;
    }
}
