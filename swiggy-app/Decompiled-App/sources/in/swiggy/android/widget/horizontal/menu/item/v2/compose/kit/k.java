package in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit;

import androidx.appcompat.widget.a1;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f73327a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f73328c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f73329d;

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
        return Float.compare(this.f73327a, kVar.f73327a) == 0 && Float.compare(this.b, kVar.b) == 0 && Float.compare(this.f73328c, kVar.f73328c) == 0 && Float.compare(this.f73329d, kVar.f73329d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f73329d) + a1.c(this.f73328c, a1.c(this.b, Float.hashCode(this.f73327a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.activity.a.m(w.t("HorizontalMenuItemV2PaddingUiModel(startDp=", this.f73327a, ", topDp=", this.b, ", endDp="), this.f73328c, ", bottomDp=", this.f73329d, ")");
    }

    public k(float f2, float f3, float f4, float f5) {
        this.f73327a = f2;
        this.b = f3;
        this.f73328c = f4;
        this.f73329d = f5;
    }
}
