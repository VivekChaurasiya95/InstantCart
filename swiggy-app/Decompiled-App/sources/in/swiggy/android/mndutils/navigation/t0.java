package in.swiggy.android.mndutils.navigation;

import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class t0 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BusinessLine f57382a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f57383c;

    public t0(BusinessLine businessLine, String str, String str2) {
        businessLine.getClass();
        str.getClass();
        this.f57382a = businessLine;
        this.b = str;
        this.f57383c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t0)) {
            return false;
        }
        t0 t0Var = (t0) obj;
        return this.f57382a == t0Var.f57382a && Intrinsics.e(this.b, t0Var.b) && Intrinsics.e(this.f57383c, t0Var.f57383c);
    }

    public final int hashCode() {
        int iB = defpackage.w.b(this.f57382a.hashCode() * 31, 31, this.b);
        String str = this.f57383c;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LaunchFilter(businessLine=");
        sb.append(this.f57382a);
        sb.append(", screenName=");
        sb.append(this.b);
        sb.append(", theme=");
        return androidx.camera.camera2.internal.l.v(sb, this.f57383c, ")");
    }
}
