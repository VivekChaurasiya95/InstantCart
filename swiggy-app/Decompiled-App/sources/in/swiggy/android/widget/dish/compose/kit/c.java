package in.swiggy.android.widget.dish.compose.kit;

import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuItem f70859a;
    public final Restaurant b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DishCartMutation f70860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f70861d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function1 f70862e;

    public c(MenuItem menuItem, Restaurant restaurant, DishCartMutation dishCartMutation, Function0 function0, Function1 function1) {
        menuItem.getClass();
        restaurant.getClass();
        dishCartMutation.getClass();
        this.f70859a = menuItem;
        this.b = restaurant;
        this.f70860c = dishCartMutation;
        this.f70861d = function0;
        this.f70862e = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f70859a, cVar.f70859a) && Intrinsics.e(this.b, cVar.b) && this.f70860c == cVar.f70860c && this.f70861d.equals(cVar.f70861d) && this.f70862e.equals(cVar.f70862e);
    }

    public final int hashCode() {
        return this.f70862e.hashCode() + androidx.activity.a.e(this.f70861d, (this.f70860c.hashCode() + o6.b(this.b, this.f70859a.hashCode() * 31, 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DishCartMutationRequest(menuItem=");
        sb.append(this.f70859a);
        sb.append(", restaurant=");
        sb.append(this.b);
        sb.append(", mutation=");
        sb.append(this.f70860c);
        sb.append(", onAccepted=");
        sb.append(this.f70861d);
        sb.append(", onResult=");
        return androidx.activity.a.q(sb, this.f70862e, ")");
    }
}
