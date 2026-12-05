package in.swiggy.android.widget.compose.kit;

/* JADX INFO: loaded from: classes8.dex */
public final class c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f69860a;
    public final float b;

    public c1(String str, int i2) {
        float f2 = (i2 & 4) != 0 ? in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO : 8.0f;
        this.f69860a = str;
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c1)) {
            return false;
        }
        c1 c1Var = (c1) obj;
        return this.f69860a.equals(c1Var.f69860a) && Float.compare(this.b, c1Var.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + androidx.camera.camera2.internal.l.b(0, this.f69860a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "StickySlotConfig(groupKey=" + this.f69860a + ", stackOrder=0, standaloneTopSpacingDp=" + this.b + ")";
    }
}
