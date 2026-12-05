package in.swiggy.dls.componentkit.basecrouton.models;

import android.graphics.drawable.GradientDrawable;
import androidx.compose.foundation.lazy.layout.v0;
import in.swiggy.android.dls.icon.Icon;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class s extends in.swiggy.android.dish.dishviewmodels.s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f80140c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f80141d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Pair f80142e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f80143f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final v0 f80144g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f80145h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function0 f80146i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final List f80147j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final GradientDrawable.Orientation f80148k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Icon f80149l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final CroutonTypeConfig f80150m;

    public s(String str, String str2, Pair pair, Integer num, v0 v0Var, Function0 function0, Function0 function1, List list, GradientDrawable.Orientation orientation, Icon icon, CroutonTypeConfig croutonTypeConfig) {
        orientation.getClass();
        croutonTypeConfig.getClass();
        this.f80140c = str;
        this.f80141d = str2;
        this.f80142e = pair;
        this.f80143f = num;
        this.f80144g = v0Var;
        this.f80145h = function0;
        this.f80146i = function1;
        this.f80147j = list;
        this.f80148k = orientation;
        this.f80149l = icon;
        this.f80150m = croutonTypeConfig;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f80140c.equals(sVar.f80140c) && this.f80141d.equals(sVar.f80141d) && Intrinsics.e(this.f80142e, sVar.f80142e) && Intrinsics.e(this.f80143f, sVar.f80143f) && Intrinsics.e(this.f80144g, sVar.f80144g) && Intrinsics.e(this.f80145h, sVar.f80145h) && Intrinsics.e(this.f80146i, sVar.f80146i) && Intrinsics.e(this.f80147j, sVar.f80147j) && this.f80148k == sVar.f80148k && this.f80149l == sVar.f80149l && this.f80150m == sVar.f80150m;
    }

    public final CroutonTypeConfig g0() {
        return this.f80150m;
    }

    public final Pair h0() {
        return this.f80142e;
    }

    public final int hashCode() {
        int iB = defpackage.w.b(this.f80140c.hashCode() * 31, 31, this.f80141d);
        Pair pair = this.f80142e;
        int iHashCode = (iB + (pair == null ? 0 : pair.hashCode())) * 31;
        Integer num = this.f80143f;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        v0 v0Var = this.f80144g;
        int iHashCode3 = (iHashCode2 + (v0Var == null ? 0 : v0Var.hashCode())) * 31;
        Function0 function0 = this.f80145h;
        int iHashCode4 = (iHashCode3 + (function0 == null ? 0 : function0.hashCode())) * 31;
        Function0 function1 = this.f80146i;
        int iHashCode5 = (iHashCode4 + (function1 == null ? 0 : function1.hashCode())) * 31;
        List list = this.f80147j;
        int iHashCode6 = (this.f80148k.hashCode() + ((iHashCode5 + (list == null ? 0 : list.hashCode())) * 31)) * 31;
        Icon icon = this.f80149l;
        return this.f80150m.hashCode() + ((iHashCode6 + (icon != null ? icon.hashCode() : 0)) * 31);
    }

    public final Integer i0() {
        return this.f80143f;
    }

    public final List j0() {
        return this.f80147j;
    }

    public final GradientDrawable.Orientation k0() {
        return this.f80148k;
    }

    public final Function0 l0() {
        return this.f80145h;
    }

    public final Function0 m0() {
        return this.f80146i;
    }

    public final String n0() {
        return this.f80141d;
    }

    public final String o0() {
        return this.f80140c;
    }

    public final Icon p0() {
        return this.f80149l;
    }

    public final v0 q0() {
        return this.f80144g;
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("Track(title=", this.f80140c, ", subtitle=", this.f80141d, ", eta=");
        sbW.append(this.f80142e);
        sbW.append(", etaImgRes=");
        sbW.append(this.f80143f);
        sbW.append(", trailingIcon=");
        sbW.append(this.f80144g);
        sbW.append(", onCroutonClick=");
        sbW.append(this.f80145h);
        sbW.append(", onTrailingIconClick=");
        sbW.append(this.f80146i);
        sbW.append(", etaPillBgColors=");
        sbW.append(this.f80147j);
        sbW.append(", etaPillBgOrientation=");
        sbW.append(this.f80148k);
        sbW.append(", titleTrailingIcon=");
        sbW.append(this.f80149l);
        sbW.append(", config=");
        sbW.append(this.f80150m);
        sbW.append(")");
        return sbW.toString();
    }
}
