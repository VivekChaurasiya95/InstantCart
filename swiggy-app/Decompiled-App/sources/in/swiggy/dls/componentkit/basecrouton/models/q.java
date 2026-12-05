package in.swiggy.dls.componentkit.basecrouton.models;

import androidx.compose.foundation.lazy.layout.v0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class q extends in.swiggy.android.dish.dishviewmodels.s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f80121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f80122d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f80123e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f80124f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.g f80125g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final v0 f80126h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.mvvm.viewmodels.x f80127i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.mvvm.viewmodels.x f80128j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final CroutonTypeConfig f80129k;

    public q(String str, String str2, String str3, Integer num, in.swiggy.android.commonsui.utils.dls.g gVar, v0 v0Var, in.swiggy.android.mvvm.viewmodels.x xVar, in.swiggy.android.mvvm.viewmodels.x xVar2) {
        CroutonTypeConfig croutonTypeConfig = CroutonTypeConfig.PAYMENT;
        v0Var.getClass();
        croutonTypeConfig.getClass();
        this.f80121c = str;
        this.f80122d = str2;
        this.f80123e = str3;
        this.f80124f = num;
        this.f80125g = gVar;
        this.f80126h = v0Var;
        this.f80127i = xVar;
        this.f80128j = xVar2;
        this.f80129k = croutonTypeConfig;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Intrinsics.e(this.f80121c, qVar.f80121c) && Intrinsics.e(this.f80122d, qVar.f80122d) && Intrinsics.e(this.f80123e, qVar.f80123e) && Intrinsics.e(this.f80124f, qVar.f80124f) && Intrinsics.e(this.f80125g, qVar.f80125g) && Intrinsics.e(this.f80126h, qVar.f80126h) && Intrinsics.e(this.f80127i, qVar.f80127i) && Intrinsics.e(this.f80128j, qVar.f80128j) && this.f80129k == qVar.f80129k;
    }

    public final CroutonTypeConfig g0() {
        return this.f80129k;
    }

    public final in.swiggy.android.dls.imageloading.g h0() {
        return this.f80125g;
    }

    public final int hashCode() {
        int iB = defpackage.w.b(this.f80121c.hashCode() * 31, 31, this.f80122d);
        String str = this.f80123e;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.f80124f;
        return this.f80129k.hashCode() + ((this.f80128j.hashCode() + ((this.f80127i.hashCode() + ((this.f80126h.hashCode() + ((this.f80125g.hashCode() + ((iHashCode + (num != null ? num.hashCode() : 0)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final Integer i0() {
        return this.f80124f;
    }

    public final String j0() {
        return this.f80123e;
    }

    public final Function0 k0() {
        return this.f80128j;
    }

    public final Function0 l0() {
        return this.f80127i;
    }

    public final String m0() {
        return this.f80122d;
    }

    public final String n0() {
        return this.f80121c;
    }

    public final v0 o0() {
        return this.f80126h;
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("Payment(title=", this.f80121c, ", subtitle=", this.f80122d, ", leadingImageUrl=");
        androidx.activity.a.y(this.f80124f, this.f80123e, ", leadingImagePlaceholderRes=", ", imageLoader=", sbW);
        sbW.append(this.f80125g);
        sbW.append(", trailingIcon=");
        sbW.append(this.f80126h);
        sbW.append(", onTrailingIconClick=");
        sbW.append(this.f80127i);
        sbW.append(", onCroutonClick=");
        sbW.append(this.f80128j);
        sbW.append(", config=");
        sbW.append(this.f80129k);
        sbW.append(")");
        return sbW.toString();
    }
}
