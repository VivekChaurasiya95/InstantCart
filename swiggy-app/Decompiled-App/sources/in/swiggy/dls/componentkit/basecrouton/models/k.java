package in.swiggy.dls.componentkit.basecrouton.models;

import androidx.compose.foundation.lazy.layout.v0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class k extends in.swiggy.android.dish.dishviewmodels.s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f80060c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f80061d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f80062e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f80063f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final v0 f80064g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.mvvm.viewmodels.b f80065h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CroutonTypeConfig f80066i;

    public k(String str, String str2, in.swiggy.android.dls.imageloading.e eVar, Integer num, v0 v0Var, in.swiggy.android.mvvm.viewmodels.b bVar) {
        CroutonTypeConfig croutonTypeConfig = CroutonTypeConfig.BAD_FOOD_ORDER;
        v0Var.getClass();
        croutonTypeConfig.getClass();
        this.f80060c = str;
        this.f80061d = str2;
        this.f80062e = eVar;
        this.f80063f = num;
        this.f80064g = v0Var;
        this.f80065h = bVar;
        this.f80066i = croutonTypeConfig;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return Intrinsics.e(this.f80060c, kVar.f80060c) && Intrinsics.e(this.f80061d, kVar.f80061d) && Intrinsics.e(this.f80062e, kVar.f80062e) && Intrinsics.e(this.f80063f, kVar.f80063f) && Intrinsics.e(this.f80064g, kVar.f80064g) && Intrinsics.e(this.f80065h, kVar.f80065h) && this.f80066i == kVar.f80066i;
    }

    public final CroutonTypeConfig g0() {
        return this.f80066i;
    }

    public final in.swiggy.android.dls.imageloading.e h0() {
        return this.f80062e;
    }

    public final int hashCode() {
        int iB = defpackage.w.b(this.f80060c.hashCode() * 31, 31, this.f80061d);
        in.swiggy.android.dls.imageloading.e eVar = this.f80062e;
        int iHashCode = (iB + (eVar == null ? 0 : eVar.hashCode())) * 31;
        Integer num = this.f80063f;
        return (this.f80066i.hashCode() + ((this.f80065h.hashCode() + ((this.f80064g.hashCode() + ((iHashCode + (num != null ? num.hashCode() : 0)) * 31)) * 31)) * 31)) * 31;
    }

    public final Integer i0() {
        return this.f80063f;
    }

    public final Function0 j0() {
        return this.f80065h;
    }

    public final String k0() {
        return this.f80061d;
    }

    public final String l0() {
        return this.f80060c;
    }

    public final v0 m0() {
        return this.f80064g;
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("BadFoodOrder(title=", this.f80060c, ", subtitle=", this.f80061d, ", leadingImageData=");
        sbW.append(this.f80062e);
        sbW.append(", leadingImagePlaceholderRes=");
        sbW.append(this.f80063f);
        sbW.append(", trailingIcon=");
        sbW.append(this.f80064g);
        sbW.append(", onCroutonClick=");
        sbW.append(this.f80065h);
        sbW.append(", config=");
        sbW.append(this.f80066i);
        sbW.append(", onTrailingIconClick=null)");
        return sbW.toString();
    }
}
