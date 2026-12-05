package in.swiggy.android.dishkit;

import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class p extends w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuComboItem f43892a;
    public final Restaurant b;

    public p(MenuComboItem menuComboItem, Restaurant restaurant) {
        menuComboItem.getClass();
        restaurant.getClass();
        this.f43892a = menuComboItem;
        this.b = restaurant;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.e(this.f43892a, pVar.f43892a) && Intrinsics.e(this.b, pVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f43892a.hashCode() * 31);
    }

    public final String toString() {
        return "IncreaseComboQuantity(item=" + this.f43892a + ", restaurant=" + this.b + ")";
    }
}
