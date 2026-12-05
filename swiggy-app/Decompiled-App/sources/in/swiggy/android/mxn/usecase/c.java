package in.swiggy.android.mxn.usecase;

import androidx.appcompat.widget.a1;
import defpackage.w;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f60088a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f60089c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f60090d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f60091e;

    public c(float f2, float f3, boolean z, boolean z2, boolean z3) {
        this.f60088a = f2;
        this.b = f3;
        this.f60089c = z;
        this.f60090d = z2;
        this.f60091e = z3;
    }

    public static c a(c cVar, float f2, float f3, boolean z, boolean z2, int i2) {
        if ((i2 & 1) != 0) {
            f2 = cVar.f60088a;
        }
        float f4 = f2;
        if ((i2 & 2) != 0) {
            f3 = cVar.b;
        }
        float f5 = f3;
        if ((i2 & 4) != 0) {
            z = cVar.f60089c;
        }
        boolean z3 = z;
        if ((i2 & 8) != 0) {
            z2 = cVar.f60090d;
        }
        return new c(f4, f5, z3, z2, (i2 & 16) != 0 ? cVar.f60091e : true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Float.compare(this.f60088a, cVar.f60088a) == 0 && Float.compare(this.b, cVar.b) == 0 && this.f60089c == cVar.f60089c && this.f60090d == cVar.f60090d && this.f60091e == cVar.f60091e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f60091e) + w.c(w.c(a1.c(this.b, Float.hashCode(this.f60088a) * 31, 31), 31, this.f60089c), 31, this.f60090d);
    }

    public final String toString() {
        StringBuilder sbT = w.t("ParallexViewData(currentItemExistingXTranslation=", this.f60088a, ", newTranslation=", this.b, ", applyXTranslationAsFirstItem=");
        com.airbnb.lottie.compose.a.A(sbT, this.f60089c, ", applyXTranslationAsLastItem=", this.f60090d, ", isFirstOrLastItemTranslationApplied=");
        return w.q(sbT, this.f60091e, ")");
    }
}
