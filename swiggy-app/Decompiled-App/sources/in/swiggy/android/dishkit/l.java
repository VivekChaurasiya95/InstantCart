package in.swiggy.android.dishkit;

import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class l extends w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuComboItem f43883a;
    public final Restaurant b;

    public l(MenuComboItem menuComboItem, Restaurant restaurant) {
        menuComboItem.getClass();
        restaurant.getClass();
        this.f43883a = menuComboItem;
        this.b = restaurant;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.e(this.f43883a, lVar.f43883a) && Intrinsics.e(this.b, lVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f43883a.hashCode() * 31);
    }

    public final String toString() {
        return "DecreaseComboQuantity(item=" + this.f43883a + ", restaurant=" + this.b + ")";
    }
}
