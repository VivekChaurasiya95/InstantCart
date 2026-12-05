package in.swiggy.android.widget.background.layout.compose.factory;

import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f68982a;
    public final LinkedHashSet b;

    public a(LinkedHashSet linkedHashSet, LinkedHashSet linkedHashSet2) {
        this.f68982a = linkedHashSet;
        this.b = linkedHashSet2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f68982a.equals(aVar.f68982a) && this.b.equals(aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f68982a.hashCode() * 31);
    }

    public final String toString() {
        return "BackgroundLayoutAssetManifest(imageUrls=" + this.f68982a + ", lottieUrls=" + this.b + ")";
    }
}
