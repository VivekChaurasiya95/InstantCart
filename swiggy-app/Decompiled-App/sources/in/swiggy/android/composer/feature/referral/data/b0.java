package in.swiggy.android.composer.feature.referral.data;

import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f38151a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p f38152c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a1 f38153d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w0 f38154e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f38155f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e1 f38156g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f38157h = LazyKt.lazy(new in.swiggy.android.compose.search.screen.m(15));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f38158i = LazyKt.lazy(new in.swiggy.android.compose.cartcrouton.f(this, 14));

    public b0(ArrayList arrayList, String str, p pVar, a1 a1Var, w0 w0Var, a aVar, e1 e1Var) {
        this.f38151a = arrayList;
        this.b = str;
        this.f38152c = pVar;
        this.f38153d = a1Var;
        this.f38154e = w0Var;
        this.f38155f = aVar;
        this.f38156g = e1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return this.f38151a.equals(b0Var.f38151a) && this.b.equals(b0Var.b) && Intrinsics.e(this.f38152c, b0Var.f38152c) && Intrinsics.e(this.f38153d, b0Var.f38153d) && Intrinsics.e(this.f38154e, b0Var.f38154e) && Intrinsics.e(this.f38155f, b0Var.f38155f) && Intrinsics.e(this.f38156g, b0Var.f38156g);
    }

    public final int hashCode() {
        int iB = defpackage.w.b(this.f38151a.hashCode() * 31, 31, this.b);
        p pVar = this.f38152c;
        int iHashCode = (iB + (pVar == null ? 0 : pVar.hashCode())) * 31;
        a1 a1Var = this.f38153d;
        int iHashCode2 = (iHashCode + (a1Var == null ? 0 : a1Var.hashCode())) * 31;
        w0 w0Var = this.f38154e;
        int iHashCode3 = (iHashCode2 + (w0Var == null ? 0 : w0Var.hashCode())) * 31;
        a aVar = this.f38155f;
        int iHashCode4 = (iHashCode3 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        e1 e1Var = this.f38156g;
        return iHashCode4 + (e1Var != null ? e1Var.hashCode() : 0);
    }

    public final String toString() {
        return "ReferralInviteType1DataModel(title=" + this.f38151a + ", imageId=" + this.b + ", primaryCTAModel=" + this.f38152c + ", secondaryCTAModel=" + this.f38153d + ", remind=" + this.f38154e + ", groupShareBanner=" + this.f38155f + ", contactTabModel=" + this.f38156g + ")";
    }
}
