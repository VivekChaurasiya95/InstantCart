package in.swiggy.android.widget.deal.and.offer.compose.kit;

import androidx.appcompat.widget.a1;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f70126a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f70127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f70128d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f70129e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f70130f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f70131g;

    public o(int i2, String str, String str2, float f2, float f3, float f4, float f5) {
        str.getClass();
        str2.getClass();
        this.f70126a = i2;
        this.b = str;
        this.f70127c = str2;
        this.f70128d = f2;
        this.f70129e = f3;
        this.f70130f = f4;
        this.f70131g = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f70126a == oVar.f70126a && Intrinsics.e(this.b, oVar.b) && Intrinsics.e(this.f70127c, oVar.f70127c) && Float.compare(this.f70128d, oVar.f70128d) == 0 && Float.compare(this.f70129e, oVar.f70129e) == 0 && Float.compare(this.f70130f, oVar.f70130f) == 0 && Float.compare(this.f70131g, oVar.f70131g) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f70131g) + a1.c(this.f70130f, a1.c(this.f70129e, a1.c(this.f70128d, w.b(w.b(Integer.hashCode(this.f70126a) * 31, 31, this.b), 31, this.f70127c), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbN = androidx.compose.ui.unit.a.n(this.f70126a, "DotIndicatorUi(count=", ", activeColorHex=", this.b, ", inactiveColorHex=");
        sbN.append(this.f70127c);
        sbN.append(", activeSizeDp=");
        sbN.append(this.f70128d);
        sbN.append(", inactiveSizeDp=");
        com.google.android.gms.internal.ads.a.x(sbN, this.f70129e, ", spacingDp=", this.f70130f, ", inactiveAlpha=");
        return androidx.activity.a.h(this.f70131g, ")", sbN);
    }
}
