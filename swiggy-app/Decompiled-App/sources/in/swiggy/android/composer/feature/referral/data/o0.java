package in.swiggy.android.composer.feature.referral.data;

import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f38262a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f38263c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f38264d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f38265e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f38266f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f38267g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.referral.v f38268h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f38269i = LazyKt.lazy(new in.swiggy.android.compose.search.screen.m(18));

    public o0(String str, String str2, String str3, ArrayList arrayList, k kVar, int i2, int i3, in.swiggy.android.referral.v vVar) {
        this.f38262a = str;
        this.b = str2;
        this.f38263c = str3;
        this.f38264d = arrayList;
        this.f38265e = kVar;
        this.f38266f = i2;
        this.f38267g = i3;
        this.f38268h = vVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof o0) {
            o0 o0Var = (o0) obj;
            return this.f38262a.equals(o0Var.f38262a) && this.b.equals(o0Var.b) && this.f38263c.equals(o0Var.f38263c) && this.f38264d.equals(o0Var.f38264d) && Intrinsics.e(this.f38265e, o0Var.f38265e) && this.f38266f == o0Var.f38266f && this.f38267g == o0Var.f38267g && this.f38268h == o0Var.f38268h;
        }
        return false;
    }

    public final int hashCode() {
        int iC = androidx.activity.a.c(this.f38264d, defpackage.w.b(defpackage.w.b(this.f38262a.hashCode() * 31, 31, this.b), 31, this.f38263c), 31);
        k kVar = this.f38265e;
        return this.f38268h.hashCode() + androidx.camera.camera2.internal.l.b(this.f38267g, androidx.camera.camera2.internal.l.b(this.f38266f, (iC + (kVar == null ? 0 : kVar.hashCode())) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("ReferralProgressState(balance=", this.f38262a, ", title=", this.b, ", subtitle=");
        sbW.append(this.f38263c);
        sbW.append(", description=");
        sbW.append(this.f38264d);
        sbW.append(", swiggyMoneyWidget=");
        sbW.append(this.f38265e);
        sbW.append(", successfulReferral=");
        sbW.append(this.f38266f);
        sbW.append(", totalReferral=");
        sbW.append(this.f38267g);
        sbW.append(", logImpressionEvent=");
        sbW.append(this.f38268h);
        sbW.append(")");
        return sbW.toString();
    }
}
