package in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit;

import androidx.appcompat.widget.a1;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f73333a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f73334c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f73335d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f73336e;

    public p(float f2, float f3, float f4, k kVar, k kVar2) {
        this.f73333a = f2;
        this.b = f3;
        this.f73334c = f4;
        this.f73335d = kVar;
        this.f73336e = kVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Float.compare(this.f73333a, pVar.f73333a) == 0 && Float.compare(this.b, pVar.b) == 0 && Float.compare(this.f73334c, pVar.f73334c) == 0 && this.f73335d.equals(pVar.f73335d) && this.f73336e.equals(pVar.f73336e);
    }

    public final int hashCode() {
        return this.f73336e.hashCode() + ((this.f73335d.hashCode() + a1.c(this.f73334c, a1.c(this.b, Float.hashCode(this.f73333a) * 31, 31), 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbT = w.t("HorizontalMenuItemV2RatingLayoutUiModel(backgroundHeightDp=", this.f73333a, ", iconSizeDp=", this.b, ", cornerRadiusDp=");
        sbT.append(this.f73334c);
        sbT.append(", iconMargins=");
        sbT.append(this.f73335d);
        sbT.append(", valueMargins=");
        sbT.append(this.f73336e);
        sbT.append(")");
        return sbT.toString();
    }
}
