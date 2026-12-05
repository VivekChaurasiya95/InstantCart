package in.swiggy.android.mndutils.navigation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class z2 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57437a;

    public z2(String str) {
        this.f57437a = str;
    }

    public final String a() {
        return this.f57437a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z2) && Intrinsics.e(this.f57437a, ((z2) obj).f57437a);
    }

    public final int hashCode() {
        String str = this.f57437a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("ShowAddressDefaultingNudge(addressId=", this.f57437a, ")");
    }
}
