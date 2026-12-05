package in.swiggy.android.widget.dish.compose.kit;

import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuComboItem f70925a;
    public final Restaurant b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MenuComboCartMutation f70926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f70927d;

    public m0(MenuComboItem menuComboItem, Restaurant restaurant, MenuComboCartMutation menuComboCartMutation) {
        q qVar = new q(1);
        menuComboItem.getClass();
        restaurant.getClass();
        menuComboCartMutation.getClass();
        this.f70925a = menuComboItem;
        this.b = restaurant;
        this.f70926c = menuComboCartMutation;
        this.f70927d = qVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m0)) {
            return false;
        }
        m0 m0Var = (m0) obj;
        return Intrinsics.e(this.f70925a, m0Var.f70925a) && Intrinsics.e(this.b, m0Var.b) && this.f70926c == m0Var.f70926c && this.f70927d.equals(m0Var.f70927d);
    }

    public final int hashCode() {
        return this.f70927d.hashCode() + ((this.f70926c.hashCode() + o6.b(this.b, this.f70925a.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        return "MenuComboCartMutationRequest(comboItem=" + this.f70925a + ", restaurant=" + this.b + ", mutation=" + this.f70926c + ", onAccepted=" + this.f70927d + ")";
    }
}
