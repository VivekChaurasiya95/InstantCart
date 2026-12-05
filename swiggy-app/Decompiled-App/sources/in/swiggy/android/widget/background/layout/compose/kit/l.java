package in.swiggy.android.widget.background.layout.compose.kit;

import androidx.appcompat.widget.a1;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f69035a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f69036c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f69037d;

    public l(float f2, float f3, float f4, float f5) {
        this.f69035a = f2;
        this.b = f3;
        this.f69036c = f4;
        this.f69037d = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Float.compare(this.f69035a, lVar.f69035a) == 0 && Float.compare(this.b, lVar.b) == 0 && Float.compare(this.f69036c, lVar.f69036c) == 0 && Float.compare(this.f69037d, lVar.f69037d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f69037d) + a1.c(this.f69036c, a1.c(this.b, Float.hashCode(this.f69035a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.activity.a.m(w.t("BackgroundLayoutSpacing(startDp=", this.f69035a, ", topDp=", this.b, ", endDp="), this.f69036c, ", bottomDp=", this.f69037d, ")");
    }
}
