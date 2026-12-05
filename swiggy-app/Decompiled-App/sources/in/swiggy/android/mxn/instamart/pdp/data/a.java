package in.swiggy.android.mxn.instamart.pdp.data;

import androidx.camera.camera2.internal.l;
import defpackage.w;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f59936a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f59937c;

    public a(int i2, int i3, int i4) {
        this.f59936a = i2;
        this.b = i3;
        this.f59937c = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f59936a == aVar.f59936a && this.b == aVar.b && this.f59937c == aVar.f59937c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f59937c) + l.b(this.b, Integer.hashCode(this.f59936a) * 31, 31);
    }

    public final String toString() {
        return l.r(w.u("IMPdpGridPosition(horizontalPosition=", ", verticalPosition=", this.f59936a, this.b, ", itemPosition="), this.f59937c, ")");
    }
}
