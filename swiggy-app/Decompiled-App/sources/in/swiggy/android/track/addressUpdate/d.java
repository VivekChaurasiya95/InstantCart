package in.swiggy.android.track.addressUpdate;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66179a;
    public final String b;

    public d(String str, String str2) {
        str.getClass();
        this.f66179a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f66179a, dVar.f66179a) && Intrinsics.e(this.b, dVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.f66179a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("ShowError(orderId=", this.f66179a, ", statusMessage=", this.b, ")");
    }
}
