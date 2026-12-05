package in.swiggy.android.composer.feature.manageAddress.state;

import androidx.camera.camera2.internal.l;
import defpackage.w;

/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f37984a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f37985c;

    public d(int i2, int i3, int i4) {
        this.f37984a = i2;
        this.b = i3;
        this.f37985c = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f37984a == dVar.f37984a && this.b == dVar.b && this.f37985c == dVar.f37985c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f37985c) + l.b(this.b, Integer.hashCode(this.f37984a) * 31, 31);
    }

    public final String toString() {
        return l.r(w.u("EmptyAddressUIState(drawable=", ", titleRes=", this.f37984a, this.b, ", descRes="), this.f37985c, ")");
    }
}
