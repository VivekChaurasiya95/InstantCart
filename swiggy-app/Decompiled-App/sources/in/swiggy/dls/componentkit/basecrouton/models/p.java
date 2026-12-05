package in.swiggy.dls.componentkit.basecrouton.models;

import androidx.compose.foundation.lazy.layout.v0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class p extends in.swiggy.android.dish.dishviewmodels.s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f80108c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f80109d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f80110e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f80111f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Integer f80112g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f80113h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function0 f80114i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final v0 f80115j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final CroutonTypeConfig f80116k;

    public p(String str, String str2, String str3, Integer num, Integer num2, Function0 function0, Function0 function1, v0 v0Var) {
        CroutonTypeConfig croutonTypeConfig = CroutonTypeConfig.GROUP_ORDER_CONFIRMATION;
        str.getClass();
        str2.getClass();
        str3.getClass();
        function0.getClass();
        function1.getClass();
        v0Var.getClass();
        croutonTypeConfig.getClass();
        this.f80108c = str;
        this.f80109d = str2;
        this.f80110e = str3;
        this.f80111f = num;
        this.f80112g = num2;
        this.f80113h = function0;
        this.f80114i = function1;
        this.f80115j = v0Var;
        this.f80116k = croutonTypeConfig;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.e(this.f80108c, pVar.f80108c) && Intrinsics.e(this.f80109d, pVar.f80109d) && Intrinsics.e(this.f80110e, pVar.f80110e) && Intrinsics.e(this.f80111f, pVar.f80111f) && Intrinsics.e(this.f80112g, pVar.f80112g) && Intrinsics.e(this.f80113h, pVar.f80113h) && Intrinsics.e(this.f80114i, pVar.f80114i) && Intrinsics.e(this.f80115j, pVar.f80115j) && this.f80116k == pVar.f80116k;
    }

    public final CroutonTypeConfig g0() {
        return this.f80116k;
    }

    public final Integer h0() {
        return this.f80112g;
    }

    public final int hashCode() {
        int iB = defpackage.w.b(defpackage.w.b(this.f80108c.hashCode() * 31, 31, this.f80109d), 31, this.f80110e);
        Integer num = this.f80111f;
        int iHashCode = (iB + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f80112g;
        return (this.f80116k.hashCode() + ((this.f80115j.hashCode() + androidx.activity.a.e(this.f80114i, androidx.activity.a.e(this.f80113h, (iHashCode + (num2 != null ? num2.hashCode() : 0)) * 31, 31), 31)) * 31)) * 31;
    }

    public final Integer i0() {
        return this.f80111f;
    }

    public final Function0 j0() {
        return this.f80114i;
    }

    public final Function0 k0() {
        return this.f80113h;
    }

    public final String l0() {
        return this.f80110e;
    }

    public final String m0() {
        return this.f80108c;
    }

    public final String n0() {
        return this.f80109d;
    }

    public final v0 o0() {
        return this.f80115j;
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("GroupOrderConfirmation(titlePrefix=", this.f80108c, ", titleSuffix=", this.f80109d, ", subtitle=");
        androidx.activity.a.y(this.f80111f, this.f80110e, ", leadingImageRes=", ", leadingImagePlaceholderRes=", sbW);
        sbW.append(this.f80112g);
        sbW.append(", onTrailingIconClick=");
        sbW.append(this.f80113h);
        sbW.append(", onLeadingIconClick=");
        sbW.append(this.f80114i);
        sbW.append(", trailingIcon=");
        sbW.append(this.f80115j);
        sbW.append(", config=");
        sbW.append(this.f80116k);
        sbW.append(", onCroutonClick=null)");
        return sbW.toString();
    }
}
