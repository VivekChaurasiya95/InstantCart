package in.swiggy.android.mvvm.home;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class d extends c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57562a;

    public d(String str) {
        this.f57562a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && Intrinsics.e(this.f57562a, ((d) obj).f57562a);
    }

    public final int hashCode() {
        String str = this.f57562a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("AppRatingLaunch(rateValue=", this.f57562a, ")");
    }
}
