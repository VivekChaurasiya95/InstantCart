package in.swiggy.android.widget.horizontal.menu.item.compose.kit;

import androidx.appcompat.widget.a1;

/* JADX INFO: loaded from: classes8.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f73210a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f73211c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f73212d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f73213e;

    public r(float f2, float f3, float f4, k kVar, k kVar2) {
        this.f73210a = f2;
        this.b = f3;
        this.f73211c = f4;
        this.f73212d = kVar;
        this.f73213e = kVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Float.compare(this.f73210a, rVar.f73210a) == 0 && Float.compare(this.b, rVar.b) == 0 && Float.compare(this.f73211c, rVar.f73211c) == 0 && this.f73212d.equals(rVar.f73212d) && this.f73213e.equals(rVar.f73213e);
    }

    public final int hashCode() {
        return this.f73213e.hashCode() + ((this.f73212d.hashCode() + a1.c(this.f73211c, a1.c(this.b, Float.hashCode(this.f73210a) * 31, 31), 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbT = defpackage.w.t("HorizontalMenuItemRatingLayoutUiModel(backgroundHeightDp=", this.f73210a, ", iconSizeDp=", this.b, ", cornerRadiusDp=");
        sbT.append(this.f73211c);
        sbT.append(", iconMargins=");
        sbT.append(this.f73212d);
        sbT.append(", valueMargins=");
        sbT.append(this.f73213e);
        sbT.append(")");
        return sbT.toString();
    }
}
