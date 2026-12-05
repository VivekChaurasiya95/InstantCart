package in.swiggy.android.composer.feature.referral.data;

import in.swiggy.android.tejas.commons.feature.referral.model.MediaReferralData;

/* JADX INFO: loaded from: classes5.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlinx.coroutines.flow.e0 f38237a;
    public final MediaReferralData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f38238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.referral.k0 f38239d;

    public i0(kotlinx.coroutines.flow.e0 e0Var, MediaReferralData mediaReferralData, boolean z, in.swiggy.android.referral.k0 k0Var) {
        this.f38237a = e0Var;
        this.b = mediaReferralData;
        this.f38238c = z;
        this.f38239d = k0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof i0) {
            i0 i0Var = (i0) obj;
            return this.f38237a == i0Var.f38237a && this.b.equals(i0Var.b) && this.f38238c == i0Var.f38238c && this.f38239d == i0Var.f38239d;
        }
        return false;
    }

    public final int hashCode() {
        return this.f38239d.hashCode() + defpackage.w.c((this.b.hashCode() + (this.f38237a.hashCode() * 31)) * 31, 31, this.f38238c);
    }

    public final String toString() {
        return "ReferralMediaStateV3(uiState=" + this.f38237a + ", data=" + this.b + ", riveFallbackEnabled=" + this.f38238c + ", callbacks=" + this.f38239d + ")";
    }
}
