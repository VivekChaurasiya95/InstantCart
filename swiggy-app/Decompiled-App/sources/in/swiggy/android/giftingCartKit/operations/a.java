package in.swiggy.android.giftingCartKit.operations;

import androidx.camera.camera2.internal.l;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MenuItem f51685a;
    public final Restaurant b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f51686c;

    public a(MenuItem menuItem, Restaurant restaurant, String str) {
        menuItem.getClass();
        restaurant.getClass();
        this.f51685a = menuItem;
        this.b = restaurant;
        this.f51686c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f51685a, aVar.f51685a) && Intrinsics.e(this.b, aVar.b) && this.f51686c.equals(aVar.f51686c);
    }

    public final int hashCode() {
        return this.f51686c.hashCode() + o6.b(this.b, this.f51685a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DecrementFoodItem(menuItem=");
        sb.append(this.f51685a);
        sb.append(", restaurant=");
        sb.append(this.b);
        sb.append(", vegClassifier=");
        return l.v(sb, this.f51686c, ")");
    }
}
