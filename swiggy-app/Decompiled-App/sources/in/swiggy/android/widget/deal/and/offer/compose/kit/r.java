package in.swiggy.android.widget.deal.and.offer.compose.kit;

import androidx.appcompat.widget.a1;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f70147a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f70148c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f70149d;

    public r(float f2, float f3, float f4, float f5) {
        this.f70147a = f2;
        this.b = f3;
        this.f70148c = f4;
        this.f70149d = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Float.compare(this.f70147a, rVar.f70147a) == 0 && Float.compare(this.b, rVar.b) == 0 && Float.compare(this.f70148c, rVar.f70148c) == 0 && Float.compare(this.f70149d, rVar.f70149d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f70149d) + a1.c(this.f70148c, a1.c(this.b, Float.hashCode(this.f70147a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.activity.a.m(w.t("OfferPadding(left=", this.f70147a, ", top=", this.b, ", right="), this.f70148c, ", bottom=", this.f70149d, ")");
    }
}
