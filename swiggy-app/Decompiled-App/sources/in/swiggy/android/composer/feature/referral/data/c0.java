package in.swiggy.android.composer.feature.referral.data;

import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f38161a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a1 f38162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e1 f38163d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f38164e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function0 f38165f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f38166g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f38167h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f38168i;

    public c0(ArrayList arrayList, String str, a1 a1Var, e1 e1Var, Function0 function0, Function0 function1, a aVar, int i2) {
        aVar = (i2 & 256) != 0 ? null : aVar;
        this.f38161a = arrayList;
        this.b = str;
        this.f38162c = a1Var;
        this.f38163d = e1Var;
        this.f38164e = function0;
        this.f38165f = function1;
        this.f38166g = aVar;
        this.f38167h = LazyKt.lazy(new in.swiggy.android.compose.search.screen.m(16));
        this.f38168i = LazyKt.lazy(new in.swiggy.android.compose.cartcrouton.f(this, 15));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return this.f38161a.equals(c0Var.f38161a) && this.b.equals(c0Var.b) && Intrinsics.e(this.f38162c, c0Var.f38162c) && Intrinsics.e(this.f38163d, c0Var.f38163d) && this.f38164e.equals(c0Var.f38164e) && this.f38165f.equals(c0Var.f38165f) && Intrinsics.e(this.f38166g, c0Var.f38166g);
    }

    public final int hashCode() {
        int iB = defpackage.w.b(this.f38161a.hashCode() * 31, 961, this.b);
        a1 a1Var = this.f38162c;
        int iHashCode = (iB + (a1Var == null ? 0 : a1Var.hashCode())) * 31;
        e1 e1Var = this.f38163d;
        int iE = androidx.activity.a.e(this.f38165f, androidx.activity.a.e(this.f38164e, (iHashCode + (e1Var == null ? 0 : e1Var.hashCode())) * 961, 31), 31);
        a aVar = this.f38166g;
        return iE + (aVar != null ? aVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReferralInviteType2DataModel(title=");
        sb.append(this.f38161a);
        sb.append(", imageId=");
        sb.append(this.b);
        sb.append(", primaryCTAModel=null, secondaryCTAModel=");
        sb.append(this.f38162c);
        sb.append(", contactTab=");
        sb.append(this.f38163d);
        sb.append(", reminderTab=null, logSearchBarImpression=");
        com.swiggy.assure.v1.x0.C(sb, this.f38164e, ", logSearchBarClick=", this.f38165f, ", groupShareBanner=");
        sb.append(this.f38166g);
        sb.append(")");
        return sb.toString();
    }
}
