package in.swiggy.android.mxn;

import androidx.appcompat.widget.a1;
import defpackage.w;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f58430a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f58431c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f58432d;

    public e(float f2, float f3, float f4, float f5) {
        this.f58430a = f2;
        this.b = f3;
        this.f58431c = f4;
        this.f58432d = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Float.compare(this.f58430a, eVar.f58430a) == 0 && Float.compare(this.b, eVar.b) == 0 && Float.compare(this.f58431c, eVar.f58431c) == 0 && Float.compare(this.f58432d, eVar.f58432d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f58432d) + a1.c(this.f58431c, a1.c(this.b, Float.hashCode(this.f58430a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.activity.a.m(w.t("CornerRadius(topLeft=", this.f58430a, ", topRight=", this.b, ", bottomLeft="), this.f58431c, ", bottomRight=", this.f58432d, ")");
    }
}
