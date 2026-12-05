package in.swiggy.android.widget.discovery.facets.compose.kit;

import androidx.appcompat.widget.a1;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f70682a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f70683c;

    public j(float f2, float f3, int i2) {
        f2 = (i2 & 2) != 0 ? 12.0f : f2;
        float f4 = (i2 & 4) != 0 ? 8.0f : 16.0f;
        f3 = (i2 & 8) != 0 ? 12.0f : f3;
        this.f70682a = f2;
        this.b = f4;
        this.f70683c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Float.compare(16.0f, 16.0f) == 0 && Float.compare(this.f70682a, jVar.f70682a) == 0 && Float.compare(this.b, jVar.b) == 0 && Float.compare(this.f70683c, jVar.f70683c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f70683c) + a1.c(this.b, a1.c(this.f70682a, Float.hashCode(16.0f) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.activity.a.h(this.f70683c, ")", w.t("DiscoveryFacetsPadding(leftDp=16.0, topDp=", this.f70682a, ", rightDp=", this.b, ", bottomDp="));
    }
}
