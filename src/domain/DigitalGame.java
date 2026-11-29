package domain;

import java.util.ArrayList;
import java.util.List;

/**
 * A game sold as a digital download.
 * It is controlled by the license keys available in the store.
 */
public class DigitalGame extends Game {
    private static final long serialVersionUID = 1L;

    private double downloadSizeGb;
    private List<String> licenseKeys;

    /** Creates a digital game with no license keys yet. */
    public DigitalGame(String code, String title, String platform,
                       double basePrice, Category category,
                       double downloadSizeGb) {
        super(code, title, platform, basePrice, category);
        setDownloadSizeGb(downloadSizeGb);
        licenseKeys = new ArrayList<>();
    }

    /** Returns the download size (GB). */
    public double getDownloadSizeGb() {
        return downloadSizeGb;
    }
    
    /** Changes the download size (GB). It is checked before saving it. */
    public void setDownloadSizeGb(double downloadSizeGb) {
        if (downloadSizeGb <= 0) {
            throw new IllegalArgumentException("The download size must be greater than 0.");
        }
        this.downloadSizeGb = downloadSizeGb;
    }

    /** Returns a copy, so the original list cannot be changed from outside. */
    public List<String> getLicenseKeys() {
        return new ArrayList<>(licenseKeys);
    }

    /** Adds a new license key to sell. */
    public void addLicenseKey(String key) {
        if (key == null || key.isBlank()) {
            throw new IllegalArgumentException("The license key cannot be empty.");
        }
        if (licenseKeys.contains(key.trim())) {
            throw new IllegalArgumentException("The license key already exists.");
        }
        licenseKeys.add(key.trim());
    }

    /** Returns how many keys are still available. */
    public int getAvailableKeys() {
        return licenseKeys.size();
    }

    /** Tells if there are enough license keys for the quantity. */
    @Override
    public boolean isAvailable(int quantity) {
        return quantity > 0 && licenseKeys.size() >= quantity;
    }

    /** Uses (removes) the license keys that are delivered. */
    @Override
    public void deliver(int quantity) {
        if (!isAvailable(quantity)) {
            throw new IllegalArgumentException("There are not enough license keys to deliver.");
        }
        for (int i = 0; i < quantity; i++) {
            licenseKeys.remove(0);
        }
    }

    /** Returns "Digital". */
    @Override
    public String getType() {
        return "Digital";
    }
}