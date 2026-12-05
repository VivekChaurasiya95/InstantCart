package in.swiggy.android.composer.feature.referral.data;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f38193a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f38194c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f38195d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f38196e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f38197f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.referral.k f38198g;

    public e0(String str, String str2, String str3, String str4, String str5, in.swiggy.android.referral.k kVar) {
        this.f38193a = str;
        this.b = str2;
        this.f38194c = str3;
        this.f38195d = str4;
        this.f38196e = str5;
        this.f38198g = kVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e0) {
            e0 e0Var = (e0) obj;
            return this.f38193a.equals(e0Var.f38193a) && this.b.equals(e0Var.b) && this.f38194c.equals(e0Var.f38194c) && this.f38195d.equals(e0Var.f38195d) && this.f38196e.equals(e0Var.f38196e) && Intrinsics.e(this.f38197f, e0Var.f38197f) && this.f38198g == e0Var.f38198g;
        }
        return false;
    }

    public final int hashCode() {
        return this.f38198g.hashCode() + defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(defpackage.w.b(this.f38193a.hashCode() * 31, 31, this.b), 31, this.f38194c), 31, this.f38195d), 31, this.f38196e), 31, this.f38197f);
    }

    public final String toString() {
        String str = this.f38193a;
        String str2 = this.b;
        String str3 = this.f38194c;
        String str4 = this.f38195d;
        String str5 = this.f38197f;
        StringBuilder sbW = defpackage.w.w("ReferralItemState(title=", str, ", subTitle=", str2, ", ctaText=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", state=", str4, ", incentiveId=");
        androidx.compose.ui.unit.a.z(sbW, this.f38196e, ", errorTitle=", str5, ", logClickEvent=");
        sbW.append(this.f38198g);
        sbW.append(")");
        return sbW.toString();
    }
}
