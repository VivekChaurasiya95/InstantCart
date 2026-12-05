package in.swiggy.android.widget.grid.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f71596a;
    public final Float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Float f71597c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h0 f71598d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final GridAssetPositionUi f71599e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j f71600f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f71601g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f71602h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f71603i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a0 f71604j;

    public g(String str, Float f2, Float f3, h0 h0Var, GridAssetPositionUi gridAssetPositionUi, j jVar, float f4, float f5, float f6, a0 a0Var) {
        str.getClass();
        gridAssetPositionUi.getClass();
        this.f71596a = str;
        this.b = f2;
        this.f71597c = f3;
        this.f71598d = h0Var;
        this.f71599e = gridAssetPositionUi;
        this.f71600f = jVar;
        this.f71601g = f4;
        this.f71602h = f5;
        this.f71603i = f6;
        this.f71604j = a0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f71596a, gVar.f71596a) && Intrinsics.e(this.b, gVar.b) && Intrinsics.e(this.f71597c, gVar.f71597c) && this.f71598d.equals(gVar.f71598d) && this.f71599e == gVar.f71599e && Intrinsics.e(this.f71600f, gVar.f71600f) && Float.compare(this.f71601g, gVar.f71601g) == 0 && Float.compare(this.f71602h, gVar.f71602h) == 0 && Float.compare(this.f71603i, gVar.f71603i) == 0 && this.f71604j.equals(gVar.f71604j);
    }

    public final int hashCode() {
        int iHashCode = this.f71596a.hashCode() * 31;
        Float f2 = this.b;
        int iHashCode2 = (iHashCode + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.f71597c;
        int iHashCode3 = (this.f71599e.hashCode() + ((this.f71598d.hashCode() + ((iHashCode2 + (f3 == null ? 0 : f3.hashCode())) * 31)) * 31)) * 31;
        j jVar = this.f71600f;
        return this.f71604j.hashCode() + androidx.appcompat.widget.a1.c(this.f71603i, androidx.appcompat.widget.a1.c(this.f71602h, androidx.appcompat.widget.a1.c(this.f71601g, (iHashCode3 + (jVar != null ? jVar.hashCode() : 0)) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GridAssetUiModel(url=");
        sb.append(this.f71596a);
        sb.append(", widthDp=");
        sb.append(this.b);
        sb.append(", heightDp=");
        sb.append(this.f71597c);
        sb.append(", padding=");
        sb.append(this.f71598d);
        sb.append(", position=");
        sb.append(this.f71599e);
        sb.append(", border=");
        sb.append(this.f71600f);
        sb.append(", borderGapDp=");
        com.google.android.gms.internal.ads.a.x(sb, this.f71601g, ", borderOpacity=", this.f71602h, ", cornerRadiusDp=");
        sb.append(this.f71603i);
        sb.append(", action=");
        sb.append(this.f71604j);
        sb.append(")");
        return sb.toString();
    }
}
