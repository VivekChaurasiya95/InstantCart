package in.swiggy.android.widget.item.meals;

import android.os.SystemClock;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboEntity;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.listing.grid.model.MealEntity;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MealEntity f74542a;
    public final kotlin.jvm.functions.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f74543c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f74544d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Long f74545e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f74546f;

    public g(MealEntity mealEntity, kotlin.jvm.functions.c cVar, Function1 function1, Function0 function0) {
        mealEntity.getClass();
        this.f74542a = mealEntity;
        this.b = cVar;
        this.f74543c = function1;
        this.f74544d = function0;
        if (mealEntity.getDeferredAction() instanceof in.swiggy.android.tejas.feature.deferredaction.c) {
            mealEntity.setDeferredAction(null);
            a(p0.c());
        }
        this.f74546f = "open_pdp";
    }

    public final void a(Map map) {
        String str;
        map.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Long l2 = this.f74545e;
        if (l2 == null || jElapsedRealtime - l2.longValue() >= 500) {
            this.f74545e = Long.valueOf(jElapsedRealtime);
            this.f74544d.invoke();
            MealEntity mealEntity = this.f74542a;
            int size = mealEntity.getDishes().size();
            if (size != 0) {
                if (size == 1) {
                    this.b.invoke(CollectionsKt.U(mealEntity.getDishes()), Double.valueOf(mealEntity.getPrice()), Double.valueOf(mealEntity.getFinalPrice()));
                    return;
                }
                List<MenuItemV2Entity> dishes = mealEntity.getDishes();
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = dishes.iterator();
                while (it.hasNext()) {
                    String str2 = ((MenuItemV2Entity) it.next()).getData().getMenuItem().mName;
                    if (str2 != null) {
                        arrayList.add(str2);
                    }
                }
                String strB0 = CollectionsKt.b0(arrayList, ", ", null, null, null, 62);
                String id = mealEntity.getId();
                List<MenuItemV2Entity> dishes2 = mealEntity.getDishes();
                if (!(dishes2 instanceof Collection) || !dishes2.isEmpty()) {
                    Iterator<T> it2 = dishes2.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            str = MenuItem.VEG;
                            break;
                        } else if (!((MenuItemV2Entity) it2.next()).getData().getMenuItem().mIsVeg) {
                            str = MenuItem.NON_VEG;
                            break;
                        }
                    }
                } else {
                    str = MenuItem.VEG;
                    break;
                }
                String str3 = str;
                List<MenuItemV2Entity> dishes3 = mealEntity.getDishes();
                ArrayList arrayList2 = new ArrayList(b0.q(dishes3, 10));
                Iterator<T> it3 = dishes3.iterator();
                while (it3.hasNext()) {
                    arrayList2.add(((MenuItemV2Entity) it3.next()).getData());
                }
                MenuComboItem menuComboItem = new MenuComboItem(strB0, id, str3, arrayList2, mealEntity.getPrice(), mealEntity.getFinalPrice(), null, null, null, 384, null);
                menuComboItem.setNewVegClassifier();
                this.f74543c.invoke(new MenuComboEntity(menuComboItem, null, 2, null));
            }
        }
    }
}
