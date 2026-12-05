package in.swiggy.android.splashcommon.models;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class g extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f64533a;

    public g(String str) {
        this.f64533a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && Intrinsics.e(this.f64533a, ((g) obj).f64533a);
    }

    public final int hashCode() {
        String str = this.f64533a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return w.D("LaunchDeepLink(url=", this.f64533a, ")");
    }
}
