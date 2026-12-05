package in.swiggy.dls.common_component_kit.model;

import androidx.appcompat.widget.a1;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f79671a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f79672c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f79673d;

    public /* synthetic */ l(float f2, float f3, int i2) {
        this((i2 & 1) != 0 ? 0.0f : f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, (i2 & 4) != 0 ? 0.0f : f3, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
    }

    public static l a(l lVar, float f2, float f3, int i2) {
        float f4 = lVar.f79671a;
        if ((i2 & 2) != 0) {
            f2 = lVar.b;
        }
        float f5 = lVar.f79672c;
        if ((i2 & 8) != 0) {
            f3 = lVar.f79673d;
        }
        lVar.getClass();
        return new l(f4, f2, f5, f3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Float.compare(this.f79671a, lVar.f79671a) == 0 && Float.compare(this.b, lVar.b) == 0 && Float.compare(this.f79672c, lVar.f79672c) == 0 && Float.compare(this.f79673d, lVar.f79673d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f79673d) + a1.c(this.f79672c, a1.c(this.b, Float.hashCode(this.f79671a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.activity.a.m(w.t("Padding(left=", this.f79671a, ", top=", this.b, ", right="), this.f79672c, ", bottom=", this.f79673d, ")");
    }

    public l(float f2, float f3, float f4, float f5) {
        this.f79671a = f2;
        this.b = f3;
        this.f79672c = f4;
        this.f79673d = f5;
    }
}
