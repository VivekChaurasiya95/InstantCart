package in.swiggy.android.widget.restaurant.highlights.compose.kit;

import androidx.appcompat.widget.a1;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f77274a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f77275c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f77276d;

    public b(float f2, float f3, float f4, float f5) {
        this.f77274a = f2;
        this.b = f3;
        this.f77275c = f4;
        this.f77276d = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Float.compare(this.f77274a, bVar.f77274a) == 0 && Float.compare(this.b, bVar.b) == 0 && Float.compare(this.f77275c, bVar.f77275c) == 0 && Float.compare(this.f77276d, bVar.f77276d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f77276d) + a1.c(this.f77275c, a1.c(this.b, Float.hashCode(this.f77274a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.activity.a.m(w.t("EdgeInsetsDp(left=", this.f77274a, ", top=", this.b, ", right="), this.f77275c, ", bottom=", this.f77276d, ")");
    }
}
