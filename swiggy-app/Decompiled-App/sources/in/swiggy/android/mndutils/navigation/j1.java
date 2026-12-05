package in.swiggy.android.mndutils.navigation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class j1 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57305a;

    public j1(String str) {
        this.f57305a = str;
    }

    public final String a() {
        return this.f57305a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j1) && Intrinsics.e(this.f57305a, ((j1) obj).f57305a);
    }

    public final int hashCode() {
        String str = this.f57305a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("LaunchPNPermission(deeplink=", this.f57305a, ")");
    }
}
