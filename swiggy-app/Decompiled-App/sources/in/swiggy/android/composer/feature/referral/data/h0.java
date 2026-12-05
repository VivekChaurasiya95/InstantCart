package in.swiggy.android.composer.feature.referral.data;

import in.swiggy.android.tejas.commons.feature.referral.model.MediaReferralData;

/* JADX INFO: loaded from: classes5.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlinx.coroutines.flow.e0 f38226a;
    public final MediaReferralData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.referral.j0 f38227c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.referral.j0 f38228d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.referral.j0 f38229e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.referral.j0 f38230f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f38231g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f38232h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.referral.i0 f38233i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.referral.i0 f38234j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.referral.i0 f38235k;

    public h0(kotlinx.coroutines.flow.e0 e0Var, MediaReferralData mediaReferralData, in.swiggy.android.referral.j0 j0Var, in.swiggy.android.referral.j0 j0Var2, in.swiggy.android.referral.j0 j0Var3, in.swiggy.android.referral.j0 j0Var4, boolean z, boolean z2, in.swiggy.android.referral.i0 i0Var, in.swiggy.android.referral.i0 i0Var2, in.swiggy.android.referral.i0 i0Var3) {
        this.f38226a = e0Var;
        this.b = mediaReferralData;
        this.f38227c = j0Var;
        this.f38228d = j0Var2;
        this.f38229e = j0Var3;
        this.f38230f = j0Var4;
        this.f38231g = z;
        this.f38232h = z2;
        this.f38233i = i0Var;
        this.f38234j = i0Var2;
        this.f38235k = i0Var3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h0) {
            h0 h0Var = (h0) obj;
            return this.f38226a == h0Var.f38226a && this.b.equals(h0Var.b) && this.f38227c == h0Var.f38227c && this.f38228d == h0Var.f38228d && this.f38229e == h0Var.f38229e && this.f38230f == h0Var.f38230f && this.f38231g == h0Var.f38231g && this.f38232h == h0Var.f38232h && this.f38233i == h0Var.f38233i && this.f38234j == h0Var.f38234j && this.f38235k == h0Var.f38235k;
        }
        return false;
    }

    public final int hashCode() {
        return this.f38235k.hashCode() + ((this.f38234j.hashCode() + ((this.f38233i.hashCode() + defpackage.w.c(defpackage.w.c((this.f38230f.hashCode() + ((this.f38229e.hashCode() + ((this.f38228d.hashCode() + ((this.f38227c.hashCode() + ((this.b.hashCode() + (this.f38226a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31, 31, this.f38231g), 31, this.f38232h)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReferralMediaState(uiState=");
        sb.append(this.f38226a);
        sb.append(", data=");
        sb.append(this.b);
        sb.append(", onClick=");
        sb.append(this.f38227c);
        sb.append(", logReferralMediaImpression=");
        sb.append(this.f38228d);
        sb.append(", logReferralMediaClick=");
        sb.append(this.f38229e);
        sb.append(", logNewRelicEvent=");
        sb.append(this.f38230f);
        sb.append(", riveFallbackEnabled=");
        com.airbnb.lottie.compose.a.A(sb, this.f38231g, ", enableRiveV2=", this.f38232h, ", onImageSuccess=");
        sb.append(this.f38233i);
        sb.append(", onImageError=");
        sb.append(this.f38234j);
        sb.append(", onRiveSetupFailed=");
        sb.append(this.f38235k);
        sb.append(")");
        return sb.toString();
    }
}
