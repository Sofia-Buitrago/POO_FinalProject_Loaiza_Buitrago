package domain;

import java.io.Serializable;

/**
 * A recommendation to restock a physical game.
 * The store creates it using simple rules (decision support).
 */
public class RestockSuggestion implements Serializable {
    private static final long serialVersionUID = 1L;

    public static final String HIGH = "HIGH";

    public static final String MEDIUM = "MEDIUM";
    private PhysicalGame game;
    private int unitsSold;
    private int suggestedQuantity;
    private String priority;

    /** Creates a suggestion with valid data. */
    public RestockSuggestion(PhysicalGame game, int unitsSold, int suggestedQuantity, String priority) {
        setGame(game);
        setUnitsSold(unitsSold);
        setSuggestedQuantity(suggestedQuantity);
        setPriority(priority);
    }

    /** Returns the game. */
    public PhysicalGame getGame() {
        return game;
    }

    // Private: a suggestion is never changed after it is created.
    private void setGame(PhysicalGame game) {
        if (game == null) {
            throw new IllegalArgumentException("The game cannot be null.");
        }
        this.game = game;
    }

    /** Returns the units sold. */
    public int getUnitsSold() {
        return unitsSold;
    }

    /** Sets the units sold after checking that it is valid. */
    private void setUnitsSold(int unitsSold) {
        if (unitsSold < 0) {
            throw new IllegalArgumentException("The units sold cannot be negative.");
        }
        this.unitsSold = unitsSold;
    }

    /** Returns the suggested quantity. */
    public int getSuggestedQuantity() {
        return suggestedQuantity;
    }

    /** Sets the suggested quantity after checking that it is valid. */
    private void setSuggestedQuantity(int suggestedQuantity) {
        if (suggestedQuantity <= 0) {
            throw new IllegalArgumentException("The suggested quantity must be greater than 0.");
        }
        this.suggestedQuantity = suggestedQuantity;
    }

    /** Returns the priority. */
    public String getPriority() {
        return priority;
    }

    /** Sets the priority after checking that it is valid. */
    private void setPriority(String priority) {
        if (!HIGH.equals(priority) && !MEDIUM.equals(priority)) {
            throw new IllegalArgumentException("The priority must be HIGH or MEDIUM.");
        }
        this.priority = priority;
    }

    /** Returns a short text with the main data, to show it in the console. */
    @Override
    public String toString() {
        return "[" + priority + "] " + game.getTitle() + " (" + game.getCode() + ")"
                + " - stock: " + game.getStock()
                + ", minimum: " + game.getMinStock()
                + ", sold: " + unitsSold
                + ", suggested order: " + suggestedQuantity;
    }
}