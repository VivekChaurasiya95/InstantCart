package in.swiggy.android.mndutils.navigation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class v2 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57406a;

    public v2(String str) {
        this.f57406a = str;
    }

    public final String a() {
        return this.f57406a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v2) && Intrinsics.e(this.f57406a, ((v2) obj).f57406a);
    }

    public final int hashCode() {
        String str = this.f57406a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("SetRequestId(requestId=", this.f57406a, ")");
    }
}
