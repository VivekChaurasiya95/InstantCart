package in.swiggy.android.dishkit;

import in.swiggy.android.commons.utils.e0;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.oldapi.models.cart.m0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuComboItem f43871a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m0 f43872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f43873d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e0 f43874e;

    public g(MenuComboItem menuComboItem, int i2, m0 m0Var, boolean z, in.swiggy.android.dish.customisation.viewmodels.f fVar) {
        menuComboItem.getClass();
        m0Var.getClass();
        fVar.getClass();
        this.f43871a = menuComboItem;
        this.b = i2;
        this.f43872c = m0Var;
        this.f43873d = z;
        this.f43874e = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Intrinsics.e(this.f43871a, gVar.f43871a) && this.b == gVar.b && Intrinsics.e(this.f43872c, gVar.f43872c) && this.f43873d == gVar.f43873d && Intrinsics.e(this.f43874e, gVar.f43874e);
    }

    public final int hashCode() {
        return this.f43874e.hashCode() + defpackage.w.c((this.f43872c.hashCode() + androidx.camera.camera2.internal.l.b(this.b, this.f43871a.hashCode() * 31, 31)) * 31, 31, this.f43873d);
    }

    public final String toString() {
        return "SyncCartWithLocalCart(menuComboItem=" + this.f43871a + ", quantity=" + this.b + ", restaurantMetaData=" + this.f43872c + ", increment=" + this.f43873d + ", action=" + this.f43874e + ")";
    }
}
