package in.swiggy.android.searchlanding.helper;

import androidx.camera.camera2.internal.l;
import defpackage.w;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f63683a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f63684c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f63685d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f63686e;

    public b(int i2, int i3, int i4, int i5, int i6) {
        this.f63683a = i2;
        this.b = i3;
        this.f63684c = i4;
        this.f63685d = i5;
        this.f63686e = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f63683a == bVar.f63683a && this.b == bVar.b && this.f63684c == bVar.f63684c && this.f63685d == bVar.f63685d && this.f63686e == bVar.f63686e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f63686e) + l.b(this.f63685d, l.b(this.f63684c, l.b(this.b, Integer.hashCode(this.f63683a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbU = w.u("PreSearchAnimatorViewIds(collapseViewId=", ", queryLayoutId=", this.f63683a, this.b, ", headerBoxId=");
        l.B(this.f63684c, this.f63685d, ", topBarrier=", ", bottomBarrier=", sbU);
        return l.r(sbU, this.f63686e, ")");
    }
}
