package in.swiggy.android.tejas.feature.restaurant.model;

/* JADX INFO: loaded from: classes7.dex */
public final class i {
    private final VisibilityType visibilityType;

    public i(VisibilityType visibilityType) {
        this.visibilityType = visibilityType;
    }

    public final VisibilityType a() {
        return this.visibilityType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && this.visibilityType == ((i) obj).visibilityType;
    }

    public final int hashCode() {
        VisibilityType visibilityType = this.visibilityType;
        if (visibilityType == null) {
            return 0;
        }
        return visibilityType.hashCode();
    }

    public final String toString() {
        return "SortViewConfig(visibilityType=" + this.visibilityType + ")";
    }

    public i() {
        this(null);
    }
}
