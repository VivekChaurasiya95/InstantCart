package in.swiggy.android.perfmetrics;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes.dex */
public final class g extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f62119a;
    public final String b;

    public g(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f62119a = str;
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
        return Intrinsics.e(this.f62119a, gVar.f62119a) && Intrinsics.e(this.b, gVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f62119a.hashCode() * 31);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("PageLoadStart(from=", this.f62119a, ", to=", this.b, ")");
    }
}
