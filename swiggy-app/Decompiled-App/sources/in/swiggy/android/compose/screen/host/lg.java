package in.swiggy.android.compose.screen.host;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class lg implements ng {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35218a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.widget.menu.filter.badge.compose.kit.a f35219c;

    public lg(String str, boolean z, in.swiggy.android.widget.menu.filter.badge.compose.kit.a aVar) {
        str.getClass();
        this.f35218a = str;
        this.b = z;
        this.f35219c = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lg)) {
            return false;
        }
        lg lgVar = (lg) obj;
        return Intrinsics.e(this.f35218a, lgVar.f35218a) && this.b == lgVar.b && Intrinsics.e(this.f35219c, lgVar.f35219c);
    }

    public final int hashCode() {
        int iC = defpackage.w.c(this.f35218a.hashCode() * 31, 31, this.b);
        in.swiggy.android.widget.menu.filter.badge.compose.kit.a aVar = this.f35219c;
        return iC + (aVar == null ? 0 : aVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbR = com.airbnb.lottie.compose.a.r("UpdateAnchor(filterId=", this.f35218a, ", isSticky=", this.b, ", bounds=");
        sbR.append(this.f35219c);
        sbR.append(")");
        return sbR.toString();
    }
}
