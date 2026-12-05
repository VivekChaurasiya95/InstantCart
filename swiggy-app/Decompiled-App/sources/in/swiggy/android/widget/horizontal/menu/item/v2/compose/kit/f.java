package in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit;

import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f73309a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f73310c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HorizontalMenuItemV2ExtraOfferStyle f73311d;

    public f(String str, String str2, String str3, HorizontalMenuItemV2ExtraOfferStyle horizontalMenuItemV2ExtraOfferStyle) {
        horizontalMenuItemV2ExtraOfferStyle.getClass();
        this.f73309a = str;
        this.b = str2;
        this.f73310c = str3;
        this.f73311d = horizontalMenuItemV2ExtraOfferStyle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f73309a.equals(fVar.f73309a) && this.b.equals(fVar.b) && this.f73310c.equals(fVar.f73310c) && this.f73311d == fVar.f73311d;
    }

    public final int hashCode() {
        return this.f73311d.hashCode() + w.b(w.b(this.f73309a.hashCode() * 31, 31, this.b), 31, this.f73310c);
    }

    public final String toString() {
        StringBuilder sbW = w.w("HorizontalMenuItemV2ExtraOfferUiModel(amount=", this.f73309a, ", lockedMessage=", this.b, ", unlockedMessage=");
        sbW.append(this.f73310c);
        sbW.append(", style=");
        sbW.append(this.f73311d);
        sbW.append(")");
        return sbW.toString();
    }
}
