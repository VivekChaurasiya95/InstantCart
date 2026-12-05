package in.swiggy.android.mvvm.home;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class w extends c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57870a;

    public w(String str) {
        this.f57870a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w) && Intrinsics.e(this.f57870a, ((w) obj).f57870a);
    }

    public final int hashCode() {
        String str = this.f57870a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("LaunchLoginLimitErrorActivity(deviceLimit=", this.f57870a, ")");
    }
}
