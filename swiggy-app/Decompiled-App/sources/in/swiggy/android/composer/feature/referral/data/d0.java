package in.swiggy.android.composer.feature.referral.data;

import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f38180a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a1 f38181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e1 f38182d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e1 f38183e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function0 f38184f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function0 f38185g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f38186h = LazyKt.lazy(new in.swiggy.android.compose.search.screen.m(17));

    public d0(ArrayList arrayList, String str, a1 a1Var, e1 e1Var, e1 e1Var2, in.swiggy.android.referral.x xVar, in.swiggy.android.referral.x xVar2) {
        this.f38180a = arrayList;
        this.b = str;
        this.f38181c = a1Var;
        this.f38182d = e1Var;
        this.f38183e = e1Var2;
        this.f38184f = xVar;
        this.f38185g = xVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return this.f38180a.equals(d0Var.f38180a) && this.b.equals(d0Var.b) && Intrinsics.e(this.f38181c, d0Var.f38181c) && Intrinsics.e(this.f38182d, d0Var.f38182d) && Intrinsics.e(this.f38183e, d0Var.f38183e) && this.f38184f.equals(d0Var.f38184f) && this.f38185g.equals(d0Var.f38185g);
    }

    public final int hashCode() {
        int iB = defpackage.w.b(this.f38180a.hashCode() * 31, 961, this.b);
        a1 a1Var = this.f38181c;
        int iHashCode = (iB + (a1Var == null ? 0 : a1Var.hashCode())) * 31;
        e1 e1Var = this.f38182d;
        int iHashCode2 = (iHashCode + (e1Var == null ? 0 : e1Var.hashCode())) * 31;
        e1 e1Var2 = this.f38183e;
        return this.f38185g.hashCode() + androidx.activity.a.e(this.f38184f, (iHashCode2 + (e1Var2 != null ? e1Var2.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReferralInviteType3DataModel(title=");
        sb.append(this.f38180a);
        sb.append(", imageId=");
        sb.append(this.b);
        sb.append(", primaryCTAModel=null, secondaryCTAModel=");
        sb.append(this.f38181c);
        sb.append(", contactTab=");
        sb.append(this.f38182d);
        sb.append(", reminderTab=");
        sb.append(this.f38183e);
        sb.append(", logSearchBarImpression=");
        sb.append(this.f38184f);
        sb.append(", logSearchBarClick=");
        return com.swiggy.assure.v1.x0.o(sb, this.f38185g, ")");
    }
}
