package in.swiggy.android.mndutils.navigation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class z0 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57435a;

    public z0(String str) {
        str.getClass();
        this.f57435a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z0) && Intrinsics.e(this.f57435a, ((z0) obj).f57435a);
    }

    public final int hashCode() {
        return this.f57435a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("LaunchInternalDeepLink(uri=", this.f57435a, ")");
    }
}
