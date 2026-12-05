package in.swiggy.android.mndutils.navigation;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class n2 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f57339a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BusinessLine f57340c;

    public n2(List list, String str, BusinessLine businessLine) {
        businessLine.getClass();
        this.f57339a = list;
        this.b = str;
        this.f57340c = businessLine;
    }

    public final BusinessLine a() {
        return this.f57340c;
    }

    public final List b() {
        return this.f57339a;
    }

    public final String c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n2)) {
            return false;
        }
        n2 n2Var = (n2) obj;
        return Intrinsics.e(this.f57339a, n2Var.f57339a) && this.b.equals(n2Var.b) && this.f57340c == n2Var.f57340c;
    }

    public final int hashCode() {
        List list = this.f57339a;
        return this.f57340c.hashCode() + defpackage.w.b((list == null ? 0 : list.hashCode()) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbK = com.google.android.gms.internal.ads.a.k("ProcessL1BottomBarResponse(homeConfigList=", ", requestId=", this.b, this.f57339a, ", businessLine=");
        sbK.append(this.f57340c);
        sbK.append(")");
        return sbK.toString();
    }
}
