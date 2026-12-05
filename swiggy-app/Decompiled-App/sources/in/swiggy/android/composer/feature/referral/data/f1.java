package in.swiggy.android.composer.feature.referral.data;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38213a;

    public f1(String str) {
        str.getClass();
        this.f38213a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f1) && Intrinsics.e(this.f38213a, ((f1) obj).f38213a);
    }

    public final int hashCode() {
        return this.f38213a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("ToingReferralStaticConfigModel(referLeadingIcon=", this.f38213a, ")");
    }
}
