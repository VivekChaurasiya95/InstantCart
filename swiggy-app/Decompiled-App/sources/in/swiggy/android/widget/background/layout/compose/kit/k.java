package in.swiggy.android.widget.background.layout.compose.kit;

import androidx.appcompat.widget.a1;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f69032a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f69033c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f69034d;

    public k(float f2, float f3, float f4, float f5) {
        this.f69032a = f2;
        this.b = f3;
        this.f69033c = f4;
        this.f69034d = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Float.compare(this.f69032a, kVar.f69032a) == 0 && Float.compare(this.b, kVar.b) == 0 && Float.compare(this.f69033c, kVar.f69033c) == 0 && Float.compare(this.f69034d, kVar.f69034d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f69034d) + a1.c(this.f69033c, a1.c(this.b, Float.hashCode(this.f69032a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.activity.a.m(w.t("BackgroundLayoutCornerRadii(topStartDp=", this.f69032a, ", topEndDp=", this.b, ", bottomStartDp="), this.f69033c, ", bottomEndDp=", this.f69034d, ")");
    }
}
