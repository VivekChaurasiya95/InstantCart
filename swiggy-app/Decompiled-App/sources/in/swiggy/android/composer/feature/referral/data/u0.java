package in.swiggy.android.composer.feature.referral.data;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38284a;

    public u0(String str) {
        str.getClass();
        this.f38284a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u0) && Intrinsics.e(this.f38284a, ((u0) obj).f38284a);
    }

    public final int hashCode() {
        return this.f38284a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("ReferralTopBarState(title=", this.f38284a, ")");
    }
}
