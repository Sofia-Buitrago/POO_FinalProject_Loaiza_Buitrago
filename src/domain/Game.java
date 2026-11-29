package domain;

import java.io.Serializable;

/**
 * Base class for every game sold in the store.
 * It is abstract: a game is always physical or digital.
 */
public abstract class Game implements Serializable {

    private static final long serialVersionUID = 1L;

    private String code;
    private String title;
    private String platform;
    private double basePrice;
    private Category category;
    private boolean active;

    /** Creates an active game with valid data. */
    public Game(String code, String title, String platform,
                double basePrice, Category category) {
        setCode(code);
        setTitle(title);
        setPlatform(platform);
        setBasePrice(basePrice);
        setCategory(category);
        this.active = true;
    }
    /** Returns the code. */

    public String getCode() {
        return code;
    }

    // Private: the code is set once and never changes.
    private void setCode(String code) {
        if (code == null || code.isBlank()) {
            throw new IllegalArgumentException("The game code cannot be empty.");
        }
        this.code = code.trim();
    }
    /** Returns the title. */

    public String getTitle() {
        return title;
    }
    /** Changes the title. It is checked before saving it. */

    public void setTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("The game title cannot be empty.");
        }
        this.title = title.trim();
    }
    /** Returns the platform. */

    public String getPlatform() {
        return platform;
    }
    /** Changes the platform. It is checked before saving it. */

    public void setPlatform(String platform) {
        if (platform == null || platform.isBlank()) {
            throw new IllegalArgumentException("The platform cannot be empty.");
        }
        this.platform = platform.trim();
    }
    /** Returns the base price. */

    public double getBasePrice() {
        return basePrice;
    }
    /** Changes the base price. It is checked before saving it. */

    public void setBasePrice(double basePrice) {
        if (basePrice <= 0) {
            throw new IllegalArgumentException("The base price must be greater than 0.");
        }
        this.basePrice = basePrice;
    }
    /** Returns the category. */

    public Category getCategory() {
        return category;
    }
    /** Changes the category. It is checked before saving it. */

    public void setCategory(Category category) {
        if (category == null) {
            throw new IllegalArgumentException("The game must have a category.");
        }
        this.category = category;
    }
     /** Tells if the game is active. */

    public boolean isActive() {
        return active;
    }

    /** Hides the game from new sales but keeps its history. */
    public void deactivate() {
        active = false;
    }
    /** Makes the game available for new sales again. */

    public void activate() {
        active = true;
    }

    /** Tells if the requested quantity can be delivered. */
    public abstract boolean isAvailable(int quantity);

    /** Delivers the quantity (reduces stock or uses license keys). */
    public abstract void deliver(int quantity);

    /** Returns "Physical" or "Digital". */
    public abstract String getType();    
}