package in.swiggy.android.deeplink;

import androidx.camera.camera2.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f41415a;
    public final String b;

    public g(String str, String str2) {
        str.getClass();
        this.f41415a = str;
        this.b = str2;
    }

    public final String a() {
        return this.f41415a;
    }

    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f41415a, gVar.f41415a) && Intrinsics.e(this.b, gVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.f41415a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return l.q("InPlaceDeepLinkRouteRequest(deeplink=", this.f41415a, ", source=", this.b, ")");
    }
}
