package in.swiggy.dls.do_component_kit.offerwidget.v3;

import androidx.camera.camera2.internal.l;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f83184a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f83185c;

    public i(int i2, int i3, int i4) {
        this.f83184a = i2;
        this.b = i3;
        this.f83185c = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f83184a == iVar.f83184a && this.b == iVar.b && this.f83185c == iVar.f83185c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f83185c) + l.b(this.b, Integer.hashCode(this.f83184a) * 31, 31);
    }

    public final String toString() {
        return l.r(w.u("AddonContentViewIds(dineCashInCard=", ", cardSeparator=", this.f83184a, this.b, ", addOnCouponCard="), this.f83185c, ")");
    }
}
