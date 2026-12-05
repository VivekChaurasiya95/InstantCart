package in.swiggy.android.widget.horizontal.menu.item.compose.kit;

import androidx.appcompat.widget.a1;

/* JADX INFO: loaded from: classes8.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f73195a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f73196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f73197d;

    public /* synthetic */ k(float f2, float f3, float f4, int i2) {
        this((i2 & 1) != 0 ? 0.0f : f2, (i2 & 2) != 0 ? 0.0f : f3, (i2 & 4) != 0 ? 0.0f : 6.0f, (i2 & 8) != 0 ? 0.0f : f4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Float.compare(this.f73195a, kVar.f73195a) == 0 && Float.compare(this.b, kVar.b) == 0 && Float.compare(this.f73196c, kVar.f73196c) == 0 && Float.compare(this.f73197d, kVar.f73197d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f73197d) + a1.c(this.f73196c, a1.c(this.b, Float.hashCode(this.f73195a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.activity.a.m(defpackage.w.t("HorizontalMenuItemPaddingUiModel(startDp=", this.f73195a, ", topDp=", this.b, ", endDp="), this.f73196c, ", bottomDp=", this.f73197d, ")");
    }

    public k(float f2, float f3, float f4, float f5) {
        this.f73195a = f2;
        this.b = f3;
        this.f73196c = f4;
        this.f73197d = f5;
    }
}
