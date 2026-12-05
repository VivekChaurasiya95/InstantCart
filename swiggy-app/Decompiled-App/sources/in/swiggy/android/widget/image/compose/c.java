package in.swiggy.android.widget.image.compose;

import androidx.appcompat.widget.a1;
import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f73532a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f73533c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f73534d;

    public c(float f2, float f3, float f4, float f5) {
        this.f73532a = f2;
        this.b = f3;
        this.f73533c = f4;
        this.f73534d = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Float.compare(this.f73532a, cVar.f73532a) == 0 && Float.compare(this.b, cVar.b) == 0 && Float.compare(this.f73533c, cVar.f73533c) == 0 && Float.compare(this.f73534d, cVar.f73534d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f73534d) + a1.c(this.f73533c, a1.c(this.b, Float.hashCode(this.f73532a) * 31, 31), 31);
    }

    public final String toString() {
        return androidx.activity.a.m(w.t("ImageCornerRadius(topLeft=", this.f73532a, ", topRight=", this.b, ", bottomLeft="), this.f73533c, ", bottomRight=", this.f73534d, ")");
    }
}
