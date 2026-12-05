package in.swiggy.android.mxn.grid.viewmodels.decorations;

import androidx.camera.camera2.internal.l;
import defpackage.w;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f59560a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f59561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f59562d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f59563e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f59564f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f59565g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f59566h;

    public b(int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        this.f59560a = i2;
        this.b = i3;
        this.f59561c = i4;
        this.f59562d = i5;
        this.f59563e = i6;
        this.f59564f = i7;
        this.f59565g = i8;
        this.f59566h = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f59560a == bVar.f59560a && this.b == bVar.b && this.f59561c == bVar.f59561c && this.f59562d == bVar.f59562d && this.f59563e == bVar.f59563e && this.f59564f == bVar.f59564f && this.f59565g == bVar.f59565g && this.f59566h == bVar.f59566h;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f59566h) + l.b(this.f59565g, l.b(this.f59564f, l.b(this.f59563e, l.b(this.f59562d, l.b(this.f59561c, l.b(this.b, Integer.hashCode(this.f59560a) * 31, 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbU = w.u("GridDecoratorData(gridStartPadding=", ", gridEndPadding=", this.f59560a, this.b, ", gridSpacingHorizontal=");
        l.B(this.f59561c, this.f59562d, ", gridSpacingVertical=", ", itemCount=", sbU);
        l.B(this.f59563e, this.f59564f, ", noOfRows=", ", noOfColumn=", sbU);
        sbU.append(this.f59565g);
        sbU.append(", separatorsVisible=");
        sbU.append(this.f59566h);
        sbU.append(")");
        return sbU.toString();
    }
}
