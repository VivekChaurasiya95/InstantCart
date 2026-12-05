package in.swiggy.android.mvvm.home;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class m extends c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57592a;

    public m(String str) {
        this.f57592a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m) && Intrinsics.e(this.f57592a, ((m) obj).f57592a);
    }

    public final int hashCode() {
        String str = this.f57592a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("HandleDeepLink(deepLink=", this.f57592a, ")");
    }
}
