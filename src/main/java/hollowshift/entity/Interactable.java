package hollowshift.entity;

/** Something the player can use with the Interact key. */
public interface Interactable {
    /** Short prompt shown above the object, e.g. "Pick up fuse"; null hides the prompt. */
    String prompt(Player p);

    boolean canInteract(Player p);

    void interact(Player p);

    /** Seconds the key must be held; 0 for instant. */
    default double holdTime() {
        return 0;
    }

<<<<<<< HEAD
    /** Initial hold progress when starting to hold (allows resuming partially pulled mechanisms). */
    default double initialHoldProgress() {
        return 0;
    }

    /** Maps linear hold progress (0..1) to perceived mechanical progress with resistance. */
    default double resistanceProgress(double rawProgress) {
        return rawProgress;
    }

    /** Called every tick while the player is holding Interact on this object. */
    default void onHold(Player p, double rawProgress, double dt) {
    }

    /** Called when the player releases Interact, loses focus, or completes the hold. */
    default void onHoldEnd(Player p) {
    }

=======
>>>>>>> fe42283ca596ea817078a1799b533fc561c977d0
    default double interactRange() {
        return 18;
    }
}
