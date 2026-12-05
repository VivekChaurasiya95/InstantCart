package in.swiggy.android.compose.screen.host;

import kotlin.collections.builders.MapBuilder;

/* JADX INFO: loaded from: classes5.dex */
public final class nd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MapBuilder f35312a;
    public final MapBuilder b;

    public nd(MapBuilder mapBuilder, MapBuilder mapBuilder2) {
        this.f35312a = mapBuilder;
        this.b = mapBuilder2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nd)) {
            return false;
        }
        nd ndVar = (nd) obj;
        return this.f35312a.equals(ndVar.f35312a) && this.b.equals(ndVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f35312a.hashCode() * 31);
    }

    public final String toString() {
        return "MenuJankStatsMetadata(summary=" + this.f35312a + ", additionalAttributes=" + this.b + ")";
    }
}
