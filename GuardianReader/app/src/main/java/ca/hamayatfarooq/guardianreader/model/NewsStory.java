package ca.hamayatfarooq.guardianreader.model;

import java.io.Serializable;

/**
 * Plain data object that represents a single Guardian news story.
 * <p>
 * Instances are passed between activities through {@link android.content.Intent}
 * extras and are also the records written into / read from the local SQLite
 * bookmark table.
 *
 * @author Hamayat Farooq
 * @version 1.0
 */
public class NewsStory implements Serializable {

    /** Local database row id. {@code 0} means the story is not stored yet. */
    private long rowId;
    /** Headline shown to the reader. */
    private String headline;
    /** Guardian section the story belongs to (e.g. "Technology"). */
    private String section;
    /** Absolute web address of the story on theguardian.com. */
    private String link;
    /** Publication date string returned by the API (ISO 8601). */
    private String published;

    /** Empty constructor used when rebuilding a story from a database cursor. */
    public NewsStory() {
    }

    /**
     * Builds a fully populated story.
     *
     * @param headline  the article title
     * @param section   the Guardian section name
     * @param link       the canonical article URL
     * @param published the publication date string
     */
    public NewsStory(String headline, String section, String link, String published) {
        this.headline = headline;
        this.section = section;
        this.link = link;
        this.published = published;
    }

    /** @return the local database row id */
    public long getRowId() {
        return rowId;
    }

    /** @param rowId the local database row id to assign */
    public void setRowId(long rowId) {
        this.rowId = rowId;
    }

    /** @return the article headline */
    public String getHeadline() {
        return headline;
    }

    /** @return the Guardian section name */
    public String getSection() {
        return section;
    }

    /** @return the canonical article URL */
    public String getLink() {
        return link;
    }

    /** @return the publication date string */
    public String getPublished() {
        return published;
    }
}
