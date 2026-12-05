package in.swiggy.android.mvvm.home;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class t extends c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57686a;

    public t(String str) {
        str.getClass();
        this.f57686a = str;
    }

    public final String a() {
        return this.f57686a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t) && Intrinsics.e(this.f57686a, ((t) obj).f57686a);
    }

    public final int hashCode() {
        return this.f57686a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("LaunchDeeplink(deeplink=", this.f57686a, ")");
    }
}
