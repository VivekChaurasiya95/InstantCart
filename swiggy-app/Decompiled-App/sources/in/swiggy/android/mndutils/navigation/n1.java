package in.swiggy.android.mndutils.navigation;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class n1 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f57337a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f57338c;

    public n1(String str, int i2, List list) {
        list.getClass();
        str.getClass();
        this.f57337a = list;
        this.b = str;
        this.f57338c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n1)) {
            return false;
        }
        n1 n1Var = (n1) obj;
        return Intrinsics.e(this.f57337a, n1Var.f57337a) && Intrinsics.e(this.b, n1Var.b) && this.f57338c == n1Var.f57338c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f57338c) + defpackage.w.b(this.f57337a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.r(com.google.android.gms.internal.ads.a.k("LaunchRestoHideWarningPopup(items=", ", sourceScreen=", this.b, this.f57337a, ", position="), this.f57338c, ")");
    }
}
