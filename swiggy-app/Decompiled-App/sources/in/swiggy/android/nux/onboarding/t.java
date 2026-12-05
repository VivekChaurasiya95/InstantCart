package in.swiggy.android.nux.onboarding;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class t extends d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f60905a;

    public t(String str) {
        this.f60905a = str;
    }

    public final String a() {
        return this.f60905a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t) && Intrinsics.e(this.f60905a, ((t) obj).f60905a);
    }

    public final int hashCode() {
        String str = this.f60905a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("LaunchSignUpFragmentV3(phoneNumber=", this.f60905a, ")");
    }
}
