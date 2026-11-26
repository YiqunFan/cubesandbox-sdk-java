package io.github.fanyiqun.cubesandbox.model;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Paginated snapshot listing result containing items and an optional {@code x-next-token} cursor.
 */
public class SnapshotPage {
    private List<SnapshotListItem> snapshots;
    private String nextToken;

    /**
     * Creates an empty {@link SnapshotPage}.
     */
    public SnapshotPage() {
    }

    private SnapshotPage(Builder builder) {
        this.snapshots = builder.snapshots != null ? List.copyOf(builder.snapshots) : Collections.emptyList();
        this.nextToken = builder.nextToken;
    }

    /** @return a new builder instance */
    public static Builder builder() {
        return new Builder();
    }

    /** @return unmodifiable list of snapshot items on this page */
    public List<SnapshotListItem> getSnapshots() {
        return snapshots == null ? Collections.emptyList() : Collections.unmodifiableList(snapshots);
    }

    /** @return pagination cursor for the next page, or {@code null} on the last page */
    public String getNextToken() {
        return nextToken;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SnapshotPage that)) {
            return false;
        }
        return Objects.equals(snapshots, that.snapshots) && Objects.equals(nextToken, that.nextToken);
    }

    @Override
    public int hashCode() {
        return Objects.hash(snapshots, nextToken);
    }

    @Override
    public String toString() {
        return "SnapshotPage{snapshots=" + snapshots + ", nextToken='" + nextToken + "'}";
    }

    /** Builder for {@link SnapshotPage}. */
    public static final class Builder {
        private List<SnapshotListItem> snapshots;
        private String nextToken;

        private Builder() {
        }

        /** @param snapshots page items @return this builder */
        public Builder snapshots(List<SnapshotListItem> snapshots) {
            this.snapshots = snapshots;
            return this;
        }

        /** @param nextToken continuation token @return this builder */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /** @return a new {@link SnapshotPage} */
        public SnapshotPage build() {
            return new SnapshotPage(this);
        }
    }
}
