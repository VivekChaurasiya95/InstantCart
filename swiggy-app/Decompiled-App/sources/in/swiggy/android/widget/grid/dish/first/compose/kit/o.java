package in.swiggy.android.widget.grid.dish.first.compose.kit;

import androidx.appcompat.widget.a1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f72245a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f72246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f72247d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f72248e;

    public o(String str, float f2, float f3, float f4, float f5) {
        str.getClass();
        this.f72245a = str;
        this.b = f2;
        this.f72246c = f3;
        this.f72247d = f4;
        this.f72248e = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.e(this.f72245a, oVar.f72245a) && Float.compare(this.b, oVar.b) == 0 && Float.compare(this.f72246c, oVar.f72246c) == 0 && Float.compare(this.f72247d, oVar.f72247d) == 0 && Float.compare(this.f72248e, oVar.f72248e) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f72248e) + a1.c(this.f72247d, a1.c(this.f72246c, a1.c(this.b, this.f72245a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbJ = com.google.android.gms.internal.ads.a.j("GridDishFirstImageBadgeUi(assetId=", this.f72245a, ", widthRatio=", this.b, ", heightRatio=");
        com.google.android.gms.internal.ads.a.x(sbJ, this.f72246c, ", topPaddingDp=", this.f72247d, ", endPaddingDp=");
        return androidx.activity.a.h(this.f72248e, ")", sbJ);
    }
}
