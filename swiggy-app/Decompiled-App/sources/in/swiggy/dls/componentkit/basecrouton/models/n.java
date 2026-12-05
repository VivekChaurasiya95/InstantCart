package in.swiggy.dls.componentkit.basecrouton.models;

import androidx.compose.foundation.lazy.layout.v0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class n extends in.swiggy.android.dish.dishviewmodels.s {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f80092c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f80093d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final v0 f80094e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.mvvm.home.viewmodel.h f80095f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.mvvm.home.viewmodel.h f80096g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CroutonTypeConfig f80097h;

    public n(String str, String str2, v0 v0Var, in.swiggy.android.mvvm.home.viewmodel.h hVar, in.swiggy.android.mvvm.home.viewmodel.h hVar2) {
        CroutonTypeConfig croutonTypeConfig = CroutonTypeConfig.FOOD_RATING;
        str2.getClass();
        v0Var.getClass();
        croutonTypeConfig.getClass();
        this.f80092c = str;
        this.f80093d = str2;
        this.f80094e = v0Var;
        this.f80095f = hVar;
        this.f80096g = hVar2;
        this.f80097h = croutonTypeConfig;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.e(this.f80092c, nVar.f80092c) && Intrinsics.e(this.f80093d, nVar.f80093d) && Intrinsics.e(this.f80094e, nVar.f80094e) && Intrinsics.e(this.f80095f, nVar.f80095f) && Intrinsics.e(this.f80096g, nVar.f80096g) && this.f80097h == nVar.f80097h;
    }

    public final CroutonTypeConfig g0() {
        return this.f80097h;
    }

    public final Function0 h0() {
        return this.f80096g;
    }

    public final int hashCode() {
        return this.f80097h.hashCode() + ((this.f80096g.hashCode() + ((this.f80095f.hashCode() + ((this.f80094e.hashCode() + defpackage.w.b(this.f80092c.hashCode() * 31, 31, this.f80093d)) * 31)) * 31)) * 31);
    }

    public final Function0 i0() {
        return this.f80095f;
    }

    public final String j0() {
        return this.f80093d;
    }

    public final String k0() {
        return this.f80092c;
    }

    public final v0 l0() {
        return this.f80094e;
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("FoodRating(title=", this.f80092c, ", subtitle=", this.f80093d, ", trailingIcon=");
        sbW.append(this.f80094e);
        sbW.append(", onTrailingIconClick=");
        sbW.append(this.f80095f);
        sbW.append(", onCroutonClick=");
        sbW.append(this.f80096g);
        sbW.append(", config=");
        sbW.append(this.f80097h);
        sbW.append(")");
        return sbW.toString();
    }
}
