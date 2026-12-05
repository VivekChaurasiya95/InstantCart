package in.swiggy.android.mndutils.navigation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class l1 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57321a;
    public final String b;

    public l1(String str, String str2) {
        str2.getClass();
        this.f57321a = str;
        this.b = str2;
    }

    public final String a() {
        return this.f57321a;
    }

    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l1)) {
            return false;
        }
        l1 l1Var = (l1) obj;
        return Intrinsics.e(this.f57321a, l1Var.f57321a) && Intrinsics.e(this.b, l1Var.b);
    }

    public final int hashCode() {
        String str = this.f57321a;
        return this.b.hashCode() + defpackage.w.c((str == null ? 0 : str.hashCode()) * 961, 31, false);
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.q("LaunchRestaurantMenu(rId=", this.f57321a, ", uuId=null, isSld=false, referrer=", this.b, ")");
    }
}
