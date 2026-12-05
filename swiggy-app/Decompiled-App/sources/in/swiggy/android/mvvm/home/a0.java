package in.swiggy.android.mvvm.home;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57553a;

    public a0(String str) {
        str.getClass();
        this.f57553a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a0) && Intrinsics.e(this.f57553a, ((a0) obj).f57553a);
    }

    public final int hashCode() {
        return this.f57553a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("LaunchRefundsPage(url=", this.f57553a, ")");
    }
}
