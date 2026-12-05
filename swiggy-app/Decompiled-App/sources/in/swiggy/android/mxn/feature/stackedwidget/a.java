package in.swiggy.android.mxn.feature.stackedwidget;

import androidx.appcompat.widget.a1;
import defpackage.w;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f59135a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f59136c;

    public a(float f2, float f3, long j2) {
        this.f59135a = f2;
        this.b = f3;
        this.f59136c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(this.f59135a, aVar.f59135a) == 0 && Float.compare(this.b, aVar.b) == 0 && this.f59136c == aVar.f59136c;
    }

    public final int hashCode() {
        return Long.hashCode(300L) + androidx.camera.camera2.internal.l.c(a1.c(this.b, Float.hashCode(this.f59135a) * 31, 31), 31, this.f59136c);
    }

    public final String toString() {
        return w.i(this.f59136c, ", duration=300)", w.t("ShimmerAnimator(start=", this.f59135a, ", end=", this.b, ", delta="));
    }
}
