package in.swiggy.android.widget.menu.filter.badge.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class p implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75278a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f75279c;

    public p(String str, boolean z, a aVar) {
        str.getClass();
        this.f75278a = str;
        this.b = z;
        this.f75279c = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.e(this.f75278a, pVar.f75278a) && this.b == pVar.b && Intrinsics.e(this.f75279c, pVar.f75279c);
    }

    public final int hashCode() {
        int iC = w.c(this.f75278a.hashCode() * 31, 31, this.b);
        a aVar = this.f75279c;
        return iC + (aVar == null ? 0 : aVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbR = com.airbnb.lottie.compose.a.r("UpdateAnchor(filterId=", this.f75278a, ", isSticky=", this.b, ", bounds=");
        sbR.append(this.f75279c);
        sbR.append(")");
        return sbR.toString();
    }
}
