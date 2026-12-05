package in.swiggy.dls.componentkit.basecrouton.models;

import androidx.appcompat.widget.a1;
import androidx.compose.foundation.lazy.layout.v0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class r extends in.swiggy.android.dish.dishviewmodels.s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f80131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f80132d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f80133e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f80134f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final v0 f80135g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.mvvm.viewmodels.x f80136h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.mvvm.viewmodels.x f80137i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final CroutonTypeConfig f80138j;

    public r(String str, String str2, Integer num, Integer num2, v0 v0Var, in.swiggy.android.mvvm.viewmodels.x xVar, in.swiggy.android.mvvm.viewmodels.x xVar2) {
        CroutonTypeConfig croutonTypeConfig = CroutonTypeConfig.REFUND;
        v0Var.getClass();
        croutonTypeConfig.getClass();
        this.f80131c = str;
        this.f80132d = str2;
        this.f80133e = num;
        this.f80134f = num2;
        this.f80135g = v0Var;
        this.f80136h = xVar;
        this.f80137i = xVar2;
        this.f80138j = croutonTypeConfig;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Intrinsics.e(this.f80131c, rVar.f80131c) && Intrinsics.e(this.f80132d, rVar.f80132d) && Intrinsics.e(this.f80133e, rVar.f80133e) && Intrinsics.e(this.f80134f, rVar.f80134f) && Intrinsics.e(this.f80135g, rVar.f80135g) && Intrinsics.e(this.f80136h, rVar.f80136h) && Intrinsics.e(this.f80137i, rVar.f80137i) && this.f80138j == rVar.f80138j;
    }

    public final CroutonTypeConfig g0() {
        return this.f80138j;
    }

    public final Integer h0() {
        return this.f80134f;
    }

    public final int hashCode() {
        int iB = defpackage.w.b(this.f80131c.hashCode() * 31, 31, this.f80132d);
        Integer num = this.f80133e;
        int iHashCode = (iB + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f80134f;
        return this.f80138j.hashCode() + ((this.f80137i.hashCode() + ((this.f80136h.hashCode() + ((this.f80135g.hashCode() + ((iHashCode + (num2 != null ? num2.hashCode() : 0)) * 31)) * 31)) * 31)) * 31);
    }

    public final Integer i0() {
        return this.f80133e;
    }

    public final Function0 j0() {
        return this.f80137i;
    }

    public final Function0 k0() {
        return this.f80136h;
    }

    public final String l0() {
        return this.f80132d;
    }

    public final String m0() {
        return this.f80131c;
    }

    public final v0 n0() {
        return this.f80135g;
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("Refund(title=", this.f80131c, ", subtitle=", this.f80132d, ", leadingImageRes=");
        a1.A(sbW, this.f80133e, ", leadingImagePlaceholderRes=", this.f80134f, ", trailingIcon=");
        sbW.append(this.f80135g);
        sbW.append(", onTrailingIconClick=");
        sbW.append(this.f80136h);
        sbW.append(", onCroutonClick=");
        sbW.append(this.f80137i);
        sbW.append(", config=");
        sbW.append(this.f80138j);
        sbW.append(")");
        return sbW.toString();
    }
}
