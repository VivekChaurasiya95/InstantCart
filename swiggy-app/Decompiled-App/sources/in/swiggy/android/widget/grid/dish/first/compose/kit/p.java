package in.swiggy.android.widget.grid.dish.first.compose.kit;

import androidx.appcompat.widget.a1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f72249a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f72250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f72251d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f72252e;

    public p(String str, float f2, float f3, float f4, float f5) {
        str.getClass();
        this.f72249a = str;
        this.b = f2;
        this.f72250c = f3;
        this.f72251d = f4;
        this.f72252e = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.e(this.f72249a, pVar.f72249a) && Float.compare(this.b, pVar.b) == 0 && Float.compare(this.f72250c, pVar.f72250c) == 0 && Float.compare(this.f72251d, pVar.f72251d) == 0 && Float.compare(this.f72252e, pVar.f72252e) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f72252e) + a1.c(this.f72251d, a1.c(this.f72250c, a1.c(this.b, this.f72249a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbJ = com.google.android.gms.internal.ads.a.j("GridDishFirstImageBadgeUiData(assetId=", this.f72249a, ", widthRatio=", this.b, ", heightRatio=");
        com.google.android.gms.internal.ads.a.x(sbJ, this.f72250c, ", topPaddingDp=", this.f72251d, ", endPaddingDp=");
        return androidx.activity.a.h(this.f72252e, ")", sbJ);
    }
}
