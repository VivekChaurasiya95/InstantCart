package in.swiggy.android.mndutils.navigation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class v1 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57405a;

    public v1(String str) {
        this.f57405a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v1) && Intrinsics.e(this.f57405a, ((v1) obj).f57405a);
    }

    public final int hashCode() {
        String str = this.f57405a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("MakePhoneCall(phoneNo=", this.f57405a, ")");
    }
}
