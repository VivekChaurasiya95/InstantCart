package in.swiggy.android.widget.page.section.navigator.compose.kit;

import androidx.appcompat.widget.a1;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f76049a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f76050c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f76051d;

    public b(float f2, float f3, float f4, float f5) {
        this.f76049a = f2;
        this.b = f3;
        this.f76050c = f4;
        this.f76051d = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Float.compare(this.f76049a, bVar.f76049a) == 0 && Float.compare(this.b, bVar.b) == 0 && Float.compare(this.f76050c, bVar.f76050c) == 0 && Float.compare(this.f76051d, bVar.f76051d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f76051d) + a1.c(this.f76050c, a1.c(this.b, Float.hashCode(this.f76049a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.activity.a.m(w.t("EdgeInsetsDp(left=", this.f76049a, ", top=", this.b, ", right="), this.f76050c, ", bottom=", this.f76051d, ")");
    }
}
