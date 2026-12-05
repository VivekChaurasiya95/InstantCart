package in.swiggy.android.track.v4.repository;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66970a;
    public final String b;

    public g(String str, String str2) {
        this.f66970a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f66970a, gVar.f66970a) && Intrinsics.e(this.b, gVar.b);
    }

    public final int hashCode() {
        String str = this.f66970a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return l.q("ForceRefresh(trackPageState=", this.f66970a, ", requestId=", this.b, ")");
    }
}
