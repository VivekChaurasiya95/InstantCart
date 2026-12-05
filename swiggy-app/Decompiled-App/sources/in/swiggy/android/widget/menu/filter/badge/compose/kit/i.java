package in.swiggy.android.widget.menu.filter.badge.compose.kit;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class i implements in.swiggy.android.widget.compose.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f75256a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f75257c;

    public i(String str, boolean z, a aVar) {
        str.getClass();
        this.f75256a = str;
        this.b = z;
        this.f75257c = aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.f75256a, iVar.f75256a) && this.b == iVar.b && Intrinsics.e(this.f75257c, iVar.f75257c);
    }

    public final int hashCode() {
        int iC = w.c(this.f75256a.hashCode() * 31, 31, this.b);
        a aVar = this.f75257c;
        return iC + (aVar == null ? 0 : aVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbR = com.airbnb.lottie.compose.a.r("TooltipAnchorChanged(filterId=", this.f75256a, ", isSticky=", this.b, ", bounds=");
        sbR.append(this.f75257c);
        sbR.append(")");
        return sbR.toString();
    }
}
