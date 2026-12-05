package in.swiggy.dls.componentkit.basecrouton.models;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class o extends in.swiggy.android.dish.dishviewmodels.s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f80098c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f80099d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f80100e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f80101f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Integer f80102g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f80103h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function0 f80104i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f80105j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final CroutonTypeConfig f80106k;

    public o(String str, String str2, String str3, in.swiggy.android.dls.imageloading.e eVar, Integer num, Function0 function0, Function0 function1, String str4) {
        CroutonTypeConfig croutonTypeConfig = CroutonTypeConfig.GROUP_CART;
        function0.getClass();
        function1.getClass();
        croutonTypeConfig.getClass();
        this.f80098c = str;
        this.f80099d = str2;
        this.f80100e = str3;
        this.f80101f = eVar;
        this.f80102g = num;
        this.f80103h = function0;
        this.f80104i = function1;
        this.f80105j = str4;
        this.f80106k = croutonTypeConfig;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.e(this.f80098c, oVar.f80098c) && Intrinsics.e(this.f80099d, oVar.f80099d) && Intrinsics.e(this.f80100e, oVar.f80100e) && Intrinsics.e(this.f80101f, oVar.f80101f) && Intrinsics.e(this.f80102g, oVar.f80102g) && Intrinsics.e(this.f80103h, oVar.f80103h) && Intrinsics.e(this.f80104i, oVar.f80104i) && Intrinsics.e(this.f80105j, oVar.f80105j) && this.f80106k == oVar.f80106k;
    }

    public final String g0() {
        return this.f80105j;
    }

    public final CroutonTypeConfig h0() {
        return this.f80106k;
    }

    public final int hashCode() {
        int iB = defpackage.w.b(defpackage.w.b(this.f80098c.hashCode() * 31, 31, this.f80099d), 31, this.f80100e);
        in.swiggy.android.dls.imageloading.e eVar = this.f80101f;
        int iHashCode = (iB + (eVar == null ? 0 : eVar.hashCode())) * 31;
        Integer num = this.f80102g;
        int iE = androidx.activity.a.e(this.f80104i, androidx.activity.a.e(this.f80103h, (iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31), 31);
        String str = this.f80105j;
        return (this.f80106k.hashCode() + ((iE + (str != null ? str.hashCode() : 0)) * 31)) * 29791;
    }

    public final in.swiggy.android.dls.imageloading.e i0() {
        return this.f80101f;
    }

    public final Integer j0() {
        return this.f80102g;
    }

    public final Function0 k0() {
        return this.f80104i;
    }

    public final Function0 l0() {
        return this.f80103h;
    }

    public final String m0() {
        return this.f80100e;
    }

    public final String n0() {
        return this.f80098c;
    }

    public final String o0() {
        return this.f80099d;
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("GroupCart(titlePrefix=", this.f80098c, ", titleSuffix=", this.f80099d, ", subtitle=");
        sbW.append(this.f80100e);
        sbW.append(", leadingImageData=");
        sbW.append(this.f80101f);
        sbW.append(", leadingImagePlaceholderRes=");
        sbW.append(this.f80102g);
        sbW.append(", onViewMenuClick=");
        sbW.append(this.f80103h);
        sbW.append(", onButtonClick=");
        sbW.append(this.f80104i);
        sbW.append(", buttonText=");
        sbW.append(this.f80105j);
        sbW.append(", config=");
        sbW.append(this.f80106k);
        sbW.append(", trailingIcon=null, onTrailingIconClick=null, onCroutonClick=null)");
        return sbW.toString();
    }
}
