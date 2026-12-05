package in.swiggy.android.dls.titleBar.state;

import in.swiggy.android.discovery.services.b0;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends b0 {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m) && Float.compare(30.0f, 30.0f) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(30.0f);
    }

    public final String toString() {
        return "PositionBasedScroll(scrollThresholdDp=30.0)";
    }
}
