package in.swiggy.android.widget.dish.compose.kit;

import androidx.appcompat.widget.a1;

/* JADX INFO: loaded from: classes8.dex */
public final class g0 implements i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f70896a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f70897c;

    public g0(String str, float f2, float f3) {
        this.f70896a = str;
        this.b = f2;
        this.f70897c = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return this.f70896a.equals(g0Var.f70896a) && Float.compare(this.b, g0Var.b) == 0 && Float.compare(this.f70897c, g0Var.f70897c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f70897c) + a1.c(this.b, this.f70896a.hashCode() * 31, 31);
    }

    public final String toString() {
        return androidx.activity.a.h(this.f70897c, ")", com.google.android.gms.internal.ads.a.j("Image(url=", this.f70896a, ", widthDp=", this.b, ", heightDp="));
    }
}
