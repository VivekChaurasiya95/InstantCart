package in.swiggy.dls.componentkit.basecrouton.models;

import androidx.appcompat.widget.a1;
import androidx.compose.foundation.lazy.layout.v0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class l extends in.swiggy.android.dish.dishviewmodels.s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f80070c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f80071d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Integer f80072e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f80073f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final v0 f80074g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.dodigitalmenu.ui.bottomsheet.b f80075h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CroutonTypeConfig f80076i;

    public l(String str, String str2, Integer num, Integer num2, v0 v0Var, in.swiggy.android.dodigitalmenu.ui.bottomsheet.b bVar) {
        CroutonTypeConfig croutonTypeConfig = CroutonTypeConfig.DINEOUT_PAYMENT_SUCCESS;
        str.getClass();
        v0Var.getClass();
        croutonTypeConfig.getClass();
        this.f80070c = str;
        this.f80071d = str2;
        this.f80072e = num;
        this.f80073f = num2;
        this.f80074g = v0Var;
        this.f80075h = bVar;
        this.f80076i = croutonTypeConfig;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.e(this.f80070c, lVar.f80070c) && Intrinsics.e(this.f80071d, lVar.f80071d) && Intrinsics.e(this.f80072e, lVar.f80072e) && Intrinsics.e(this.f80073f, lVar.f80073f) && Intrinsics.e(this.f80074g, lVar.f80074g) && Intrinsics.e(this.f80075h, lVar.f80075h) && this.f80076i == lVar.f80076i;
    }

    public final CroutonTypeConfig g0() {
        return this.f80076i;
    }

    public final Integer h0() {
        return this.f80073f;
    }

    public final int hashCode() {
        int iB = defpackage.w.b(this.f80070c.hashCode() * 31, 31, this.f80071d);
        Integer num = this.f80072e;
        int iHashCode = (iB + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f80073f;
        return (this.f80076i.hashCode() + ((this.f80075h.hashCode() + ((this.f80074g.hashCode() + ((iHashCode + (num2 != null ? num2.hashCode() : 0)) * 31)) * 31)) * 31)) * 31;
    }

    public final Integer i0() {
        return this.f80072e;
    }

    public final Function0 j0() {
        return this.f80075h;
    }

    public final String k0() {
        return this.f80070c;
    }

    public final String l0() {
        return this.f80071d;
    }

    public final v0 m0() {
        return this.f80074g;
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("DineoutPaymentSuccess(titleText1=", this.f80070c, ", titleText2=", this.f80071d, ", leadingImageRes=");
        a1.A(sbW, this.f80072e, ", leadingImagePlaceholderRes=", this.f80073f, ", trailingIcon=");
        sbW.append(this.f80074g);
        sbW.append(", onCroutonClick=");
        sbW.append(this.f80075h);
        sbW.append(", config=");
        sbW.append(this.f80076i);
        sbW.append(", onTrailingIconClick=null)");
        return sbW.toString();
    }
}
