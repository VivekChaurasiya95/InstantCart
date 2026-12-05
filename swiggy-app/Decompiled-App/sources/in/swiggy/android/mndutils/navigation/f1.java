package in.swiggy.android.mndutils.navigation;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f1 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57264a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f57265c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f57266d;

    public f1(String str, String str2, String str3, HashMap map) {
        str2.getClass();
        this.f57264a = str;
        this.b = str2;
        this.f57265c = str3;
        this.f57266d = map;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f1)) {
            return false;
        }
        f1 f1Var = (f1) obj;
        return Intrinsics.e(this.f57264a, f1Var.f57264a) && Intrinsics.e(this.b, f1Var.b) && Intrinsics.e(this.f57265c, f1Var.f57265c) && Intrinsics.e(this.f57266d, f1Var.f57266d);
    }

    public final int hashCode() {
        String str = this.f57264a;
        int iB = defpackage.w.b((str == null ? 0 : str.hashCode()) * 31, 31, this.b);
        String str2 = this.f57265c;
        int iHashCode = (iB + (str2 == null ? 0 : str2.hashCode())) * 31;
        HashMap map = this.f57266d;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("LaunchMenuActivity(restaurantId=", this.f57264a, ", referrer=", this.b, ", source=");
        sbW.append(this.f57265c);
        sbW.append(", meta=");
        sbW.append(this.f57266d);
        sbW.append(")");
        return sbW.toString();
    }
}
