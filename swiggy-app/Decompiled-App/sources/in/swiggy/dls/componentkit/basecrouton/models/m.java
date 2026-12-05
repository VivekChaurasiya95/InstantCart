package in.swiggy.dls.componentkit.basecrouton.models;

import androidx.compose.foundation.lazy.layout.v0;
import com.swiggy.assure.v1.x0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class m extends in.swiggy.android.dish.dishviewmodels.s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f80081c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f80082d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final v0 f80083e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function0 f80084f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Function0 f80085g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f80086h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f80087i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Integer f80088j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f80089k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f80090l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f80091m;
    public final CroutonTypeConfig n;

    public m(String str, String str2, v0 v0Var, Function0 function0, Function0 function1, Function0 function2, in.swiggy.android.dls.imageloading.e eVar, Integer num, String str3, String str4, String str5) {
        CroutonTypeConfig croutonTypeConfig = CroutonTypeConfig.FOOD_CART;
        str2.getClass();
        v0Var.getClass();
        str5.getClass();
        croutonTypeConfig.getClass();
        this.f80081c = str;
        this.f80082d = str2;
        this.f80083e = v0Var;
        this.f80084f = function0;
        this.f80085g = function1;
        this.f80086h = function2;
        this.f80087i = eVar;
        this.f80088j = num;
        this.f80089k = str3;
        this.f80090l = str4;
        this.f80091m = str5;
        this.n = croutonTypeConfig;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.e(this.f80081c, mVar.f80081c) && Intrinsics.e(this.f80082d, mVar.f80082d) && Intrinsics.e(this.f80083e, mVar.f80083e) && Intrinsics.e(this.f80084f, mVar.f80084f) && Intrinsics.e(this.f80085g, mVar.f80085g) && Intrinsics.e(this.f80086h, mVar.f80086h) && Intrinsics.e(this.f80087i, mVar.f80087i) && Intrinsics.e(this.f80088j, mVar.f80088j) && Intrinsics.e(this.f80089k, mVar.f80089k) && Intrinsics.e(this.f80090l, mVar.f80090l) && Intrinsics.e(this.f80091m, mVar.f80091m) && this.n == mVar.n;
    }

    public final String g0() {
        return this.f80091m;
    }

    public final CroutonTypeConfig h0() {
        return this.n;
    }

    public final int hashCode() {
        int iE = androidx.activity.a.e(this.f80086h, androidx.activity.a.e(this.f80085g, androidx.activity.a.e(this.f80084f, (this.f80083e.hashCode() + defpackage.w.b(this.f80081c.hashCode() * 31, 31, this.f80082d)) * 31, 31), 31), 31);
        in.swiggy.android.dls.imageloading.e eVar = this.f80087i;
        int iHashCode = (iE + (eVar == null ? 0 : eVar.hashCode())) * 31;
        Integer num = this.f80088j;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.f80089k;
        return (this.n.hashCode() + defpackage.w.b(defpackage.w.b((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31, 31, this.f80090l), 31, this.f80091m)) * 31;
    }

    public final String i0() {
        return this.f80090l;
    }

    public final in.swiggy.android.dls.imageloading.e j0() {
        return this.f80087i;
    }

    public final Integer k0() {
        return this.f80088j;
    }

    public final Function0 l0() {
        return this.f80086h;
    }

    public final Function0 m0() {
        return this.f80084f;
    }

    public final Function0 n0() {
        return this.f80085g;
    }

    public final String o0() {
        return this.f80089k;
    }

    public final String p0() {
        return this.f80082d;
    }

    public final String q0() {
        return this.f80081c;
    }

    public final v0 r0() {
        return this.f80083e;
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("FoodCart(title=", this.f80081c, ", subtitle=", this.f80082d, ", trailingIcon=");
        sbW.append(this.f80083e);
        sbW.append(", onTrailingIconClick=");
        sbW.append(this.f80084f);
        sbW.append(", onViewMenuClick=");
        x0.C(sbW, this.f80085g, ", onCartButtonClick=", this.f80086h, ", leadingImageData=");
        sbW.append(this.f80087i);
        sbW.append(", leadingImagePlaceholderRes=");
        sbW.append(this.f80088j);
        sbW.append(", pocketHeroOfferNudgeText=");
        androidx.compose.ui.unit.a.z(sbW, this.f80089k, ", itemCountAndAmountText=", this.f80090l, ", buttonTitleText=");
        sbW.append(this.f80091m);
        sbW.append(", config=");
        sbW.append(this.n);
        sbW.append(", onCroutonClick=null)");
        return sbW.toString();
    }
}
