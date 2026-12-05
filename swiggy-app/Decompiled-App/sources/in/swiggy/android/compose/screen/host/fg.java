package in.swiggy.android.compose.screen.host;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class fg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34941a;
    public final boolean b;

    public fg(String str, boolean z) {
        str.getClass();
        this.f34941a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fg)) {
            return false;
        }
        fg fgVar = (fg) obj;
        return Intrinsics.e(this.f34941a, fgVar.f34941a) && this.b == fgVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f34941a.hashCode() * 31);
    }

    public final String toString() {
        return com.google.android.gms.internal.ads.a.g("AnchorKey(filterId=", this.f34941a, ", isSticky=", this.b, ")");
    }
}
