package in.swiggy.android.widget.presearchquery.compose;

import androidx.appcompat.widget.a1;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.l2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class h extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f76213c = "search_ideas_for_you_shimmer";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f76214d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f76215e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f76216f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f76217g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f76218h;

    public h(float f2, float f3, float f4, float f5, float f6) {
        this.f76214d = f2;
        this.f76215e = f3;
        this.f76216f = f4;
        this.f76217g = f5;
        this.f76218h = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Intrinsics.e(this.f76213c, hVar.f76213c) && Float.compare(this.f76214d, hVar.f76214d) == 0 && Float.compare(this.f76215e, hVar.f76215e) == 0 && Float.compare(this.f76216f, hVar.f76216f) == 0 && Float.compare(this.f76217g, hVar.f76217g) == 0 && Float.compare(this.f76218h, hVar.f76218h) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f76218h) + a1.c(this.f76217g, a1.c(this.f76216f, a1.c(this.f76215e, a1.c(this.f76214d, this.f76213c.hashCode() * 31, 31), 31), 31), 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return "pre_search_ideas_for_you_shimmer";
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return l2.b;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f76213c;
    }

    public final String toString() {
        StringBuilder sbJ = com.google.android.gms.internal.ads.a.j("PreSearchIdeasShimmerUiItem(id=", this.f76213c, ", titleWidthDp=", this.f76214d, ", firstChipWidthDp=");
        com.google.android.gms.internal.ads.a.x(sbJ, this.f76215e, ", secondChipWidthDp=", this.f76216f, ", thirdChipWidthDp=");
        return androidx.activity.a.m(sbJ, this.f76217g, ", fourthChipWidthDp=", this.f76218h, ")");
    }
}
