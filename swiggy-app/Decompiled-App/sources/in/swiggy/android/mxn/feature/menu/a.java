package in.swiggy.android.mxn.feature.menu;

import androidx.compose.animation.core.v1;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.e;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends v1 implements in.swiggy.android.mxn.feature.menu.callbacks.a {
    public a() {
        super(6);
    }

    @Override // in.swiggy.android.mxn.feature.menu.callbacks.a
    public final void b(String str) {
        Iterator it = ((HashSet) this.b).iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.mxn.feature.menu.callbacks.a) it.next()).b(str);
        }
    }

    @Override // in.swiggy.android.mxn.feature.menu.callbacks.a
    public final void c(Restaurant restaurant, e eVar, in.swiggy.android.mxn.feature.menu.model.a aVar) {
        restaurant.getClass();
        HashSet hashSet = (HashSet) this.b;
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.mxn.feature.menu.callbacks.a) it.next()).c(restaurant, eVar, aVar);
        }
        hashSet.clear();
    }
}
