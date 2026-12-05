package in.swiggy.android.dls.compose.filterchip.dropdown;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f44227a;
    public final boolean b;

    public g(String str, boolean z) {
        str.getClass();
        this.f44227a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f44227a, gVar.f44227a) && this.b == gVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.f44227a.hashCode() * 31);
    }

    public final String toString() {
        return com.google.android.gms.internal.ads.a.g("RadioItem(label=", this.f44227a, ", isEnabled=", this.b, ")");
    }
}
