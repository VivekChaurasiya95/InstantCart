package in.swiggy.android.widget.stacked.widget.compose.factory;

import androidx.appcompat.widget.a1;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f78359a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f78360c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f78361d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f78362e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f78363f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f78364g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f78365h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f78366i;

    public c(float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9, float f10) {
        this.f78359a = f2;
        this.b = f3;
        this.f78360c = f4;
        this.f78361d = f5;
        this.f78362e = f6;
        this.f78363f = f7;
        this.f78364g = f8;
        this.f78365h = f9;
        this.f78366i = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Float.compare(this.f78359a, cVar.f78359a) == 0 && Float.compare(this.b, cVar.b) == 0 && Float.compare(this.f78360c, cVar.f78360c) == 0 && Float.compare(this.f78361d, cVar.f78361d) == 0 && Float.compare(this.f78362e, cVar.f78362e) == 0 && Float.compare(this.f78363f, cVar.f78363f) == 0 && Float.compare(this.f78364g, cVar.f78364g) == 0 && Float.compare(this.f78365h, cVar.f78365h) == 0 && Float.compare(this.f78366i, cVar.f78366i) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f78366i) + a1.c(this.f78365h, a1.c(this.f78364g, a1.c(this.f78363f, a1.c(this.f78362e, a1.c(this.f78361d, a1.c(this.f78360c, a1.c(this.b, Float.hashCode(this.f78359a) * 31, 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbT = w.t("FbtLayoutPin(itemSpacingDp=", this.f78359a, ", widgetPaddingStartDp=", this.b, ", widgetPaddingTopDp=");
        com.google.android.gms.internal.ads.a.x(sbT, this.f78360c, ", widgetPaddingEndDp=", this.f78361d, ", widgetPaddingBottomDp=");
        com.google.android.gms.internal.ads.a.x(sbT, this.f78362e, ", contentPaddingStartDp=", this.f78363f, ", contentPaddingTopDp=");
        com.google.android.gms.internal.ads.a.x(sbT, this.f78364g, ", contentPaddingEndDp=", this.f78365h, ", contentPaddingBottomDp=");
        return androidx.activity.a.h(this.f78366i, ")", sbT);
    }
}
