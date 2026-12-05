package in.swiggy.android.mndutils.interfaces;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57133a;
    public final HashMap b;

    public b(String str, HashMap map) {
        this.f57133a = str;
        this.b = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f57133a, bVar.f57133a) && Intrinsics.e(this.b, bVar.b);
    }

    public final int hashCode() {
        String str = this.f57133a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        HashMap map = this.b;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "LaunchDeeplink(uri=" + this.f57133a + ", meta=" + this.b + ")";
    }
}
