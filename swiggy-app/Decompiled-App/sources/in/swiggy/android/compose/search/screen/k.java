package in.swiggy.android.compose.search.screen;

import kotlin.collections.builders.MapBuilder;

/* JADX INFO: loaded from: classes5.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MapBuilder f37359a;
    public final MapBuilder b;

    public k(MapBuilder mapBuilder, MapBuilder mapBuilder2) {
        this.f37359a = mapBuilder;
        this.b = mapBuilder2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f37359a.equals(kVar.f37359a) && this.b.equals(kVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f37359a.hashCode() * 31);
    }

    public final String toString() {
        return "SearchJankStatsMetadata(summary=" + this.f37359a + ", additionalAttributes=" + this.b + ")";
    }
}
