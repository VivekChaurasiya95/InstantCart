package in.swiggy.dls.componentkit.menuitem;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81051a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f81052c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.widgetitem.dishfirst.n f81053d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.restaurantlist.datamodels.d0 f81054e;

    public e0(String str, String str2, String str3, in.swiggy.android.widgetitem.dishfirst.n nVar, in.swiggy.dls.componentkit.restaurantlist.datamodels.d0 d0Var) {
        str.getClass();
        d0Var.getClass();
        this.f81051a = str;
        this.b = str2;
        this.f81052c = str3;
        this.f81053d = nVar;
        this.f81054e = d0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e0) {
            e0 e0Var = (e0) obj;
            if (Intrinsics.e(this.f81051a, e0Var.f81051a) && this.b.equals(e0Var.b) && this.f81052c.equals(e0Var.f81052c) && this.f81053d == e0Var.f81053d && Intrinsics.e(this.f81054e, e0Var.f81054e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f81054e.hashCode() + ((this.f81053d.hashCode() + defpackage.w.b(defpackage.w.b(this.f81051a.hashCode() * 31, 31, this.b), 31, this.f81052c)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("RestaurantDetails(name=", this.f81051a, ", sla=", this.b, ", rating=");
        sbW.append(this.f81052c);
        sbW.append(", onRxClick=");
        sbW.append(this.f81053d);
        sbW.append(", slaInfo=");
        sbW.append(this.f81054e);
        sbW.append(")");
        return sbW.toString();
    }
}
