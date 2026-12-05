package in.swiggy.android.compose.screen.host;

import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.menu.virtualcombos.model.MenuComboItem;
import in.swiggy.android.tejas.commons.listing.grid.model.MealEntity;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class e6 implements kotlinx.coroutines.flow.h, kotlin.jvm.internal.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34852a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e6(Object obj, int i2) {
        this.f34852a = i2;
        this.b = obj;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        MenuComboItem menuComboItem;
        String str;
        int i2 = this.f34852a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ((in.swiggy.android.dagger.p6) obj2).a((in.swiggy.android.widget.dish.compose.kit.r) obj);
                Unit unit = Unit.f87273a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                return unit;
            case 1:
                in.swiggy.android.widget.meals.compose.kit.b bVar = (in.swiggy.android.widget.meals.compose.kit.b) obj;
                in.swiggy.android.dagger.n7 n7Var = (in.swiggy.android.dagger.n7) obj2;
                Set set = n7Var.f40041a;
                in.swiggy.android.cartkit.interfaces.a aVar = n7Var.b;
                bVar.getClass();
                if (!in.swiggy.android.menupage.fragment.g.D(set)) {
                    MealEntity mealEntity = bVar.f74883a;
                    Restaurant data = mealEntity.getRestaurant().getData();
                    List<MenuItemV2Entity> dishes = mealEntity.getDishes();
                    ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(dishes, 10));
                    Iterator<T> it = dishes.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((MenuItemV2Entity) it.next()).getData().getMenuItem());
                    }
                    if (mealEntity.getDishes().size() <= 1) {
                        mealEntity = null;
                    }
                    if (mealEntity != null) {
                        List<MenuItemV2Entity> dishes2 = mealEntity.getDishes();
                        ArrayList arrayList2 = new ArrayList();
                        Iterator<T> it2 = dishes2.iterator();
                        while (it2.hasNext()) {
                            String str2 = ((MenuItemV2Entity) it2.next()).getData().getMenuItem().mName;
                            if (str2 != null) {
                                arrayList2.add(str2);
                            }
                        }
                        String strB0 = CollectionsKt.b0(arrayList2, ", ", null, null, null, 62);
                        String id = mealEntity.getId();
                        List<MenuItemV2Entity> dishes3 = mealEntity.getDishes();
                        if ((dishes3 instanceof Collection) && dishes3.isEmpty()) {
                            str = MenuItem.VEG;
                        } else {
                            Iterator<T> it3 = dishes3.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    str = MenuItem.VEG;
                                } else if (!((MenuItemV2Entity) it3.next()).getData().getMenuItem().mIsVeg) {
                                    str = MenuItem.NON_VEG;
                                }
                            }
                        }
                        List<MenuItemV2Entity> dishes4 = mealEntity.getDishes();
                        ArrayList arrayList3 = new ArrayList(kotlin.collections.b0.q(dishes4, 10));
                        Iterator<T> it4 = dishes4.iterator();
                        while (it4.hasNext()) {
                            arrayList3.add(((MenuItemV2Entity) it4.next()).getData());
                        }
                        MenuComboItem menuComboItem2 = new MenuComboItem(strB0, id, str, arrayList3, mealEntity.getPrice(), mealEntity.getFinalPrice(), null, null, null, 384, null);
                        menuComboItem2.setNewVegClassifier();
                        menuComboItem = menuComboItem2;
                    } else {
                        menuComboItem = null;
                    }
                    bVar.f74884c.invoke();
                    int i3 = in.swiggy.android.dagger.o7.f40082a[bVar.b.ordinal()];
                    if (i3 != 1) {
                        if (i3 != 2) {
                            androidx.work.impl.model.p.j();
                            return null;
                        }
                        if (menuComboItem != null) {
                            aVar.g(menuComboItem, data, MenuItem.NON_VEG);
                        } else {
                            MenuItem menuItem = (MenuItem) CollectionsKt.p0(arrayList);
                            if (menuItem != null) {
                                aVar.e(menuItem, data, menuItem.r());
                            }
                        }
                    } else if (menuComboItem != null) {
                        aVar.d(menuComboItem, data, MenuItem.NON_VEG);
                    } else {
                        MenuItem menuItem2 = (MenuItem) CollectionsKt.p0(arrayList);
                        if (menuItem2 != null) {
                            aVar.j(menuItem2, data, menuItem2.r());
                        }
                    }
                }
                Unit unit2 = Unit.f87273a;
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                return unit2;
            case 2:
                float fFloatValue = ((Number) obj).floatValue();
                in.swiggy.android.compose.screen.host.usecase.b bVar2 = (in.swiggy.android.compose.screen.host.usecase.b) obj2;
                kotlinx.coroutines.flow.q0 q0Var = bVar2.f35741g;
                in.swiggy.android.compose.screen.host.usecase.a aVar2 = (in.swiggy.android.compose.screen.host.usecase.a) q0Var.getValue();
                if (aVar2 != null) {
                    in.swiggy.android.tejas.feature.restaurant.model.a aVar3 = aVar2.f35735a;
                    if (!aVar2.b && fFloatValue >= ((Number) bVar2.f35744j.getF87262a()).floatValue()) {
                        q0Var.l(null, new in.swiggy.android.compose.screen.host.usecase.a(aVar3, true));
                        bVar2.a(aVar3);
                    }
                }
                Unit unit3 = Unit.f87273a;
                CoroutineSingletons coroutineSingletons3 = CoroutineSingletons.COROUTINE_SUSPENDED;
                return unit3;
            default:
                int iIntValue = ((Number) obj).intValue();
                in.swiggy.android.floatingcta.g gVarP3 = ((j1) obj2).P3();
                if (gVarP3 != null) {
                    gVarP3.F = iIntValue;
                    if (((Boolean) gVarP3.f50734f.getValue()).booleanValue()) {
                        gVarP3.d(iIntValue);
                    }
                }
                Unit unit4 = Unit.f87273a;
                CoroutineSingletons coroutineSingletons4 = CoroutineSingletons.COROUTINE_SUSPENDED;
                return unit4;
        }
    }

    public final boolean equals(Object obj) {
        switch (this.f34852a) {
            case 0:
                if ((obj instanceof kotlinx.coroutines.flow.h) && (obj instanceof kotlin.jvm.internal.j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((kotlin.jvm.internal.j) obj).getFunctionDelegate());
                }
                return false;
            case 1:
                if ((obj instanceof kotlinx.coroutines.flow.h) && (obj instanceof kotlin.jvm.internal.j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((kotlin.jvm.internal.j) obj).getFunctionDelegate());
                }
                return false;
            case 2:
                if ((obj instanceof kotlinx.coroutines.flow.h) && (obj instanceof kotlin.jvm.internal.j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((kotlin.jvm.internal.j) obj).getFunctionDelegate());
                }
                return false;
            default:
                if ((obj instanceof kotlinx.coroutines.flow.h) && (obj instanceof kotlin.jvm.internal.j)) {
                    return Intrinsics.e(getFunctionDelegate(), ((kotlin.jvm.internal.j) obj).getFunctionDelegate());
                }
                return false;
        }
    }

    @Override // kotlin.jvm.internal.j
    public final kotlin.f getFunctionDelegate() {
        int i2 = this.f34852a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return new AdaptedFunctionReference(2, (in.swiggy.android.dagger.p6) obj, in.swiggy.android.dagger.p6.class, "mutate", "mutate(Lin/swiggy/android/widget/dish/compose/kit/DishFirstCartMutationRequest;)V", 4);
            case 1:
                return new AdaptedFunctionReference(2, (in.swiggy.android.dagger.n7) obj, in.swiggy.android.dagger.n7.class, "mutate", "mutate(Lin/swiggy/android/widget/meals/compose/kit/MealCartMutationRequest;)V", 4);
            case 2:
                return new AdaptedFunctionReference(2, (in.swiggy.android.compose.screen.host.usecase.b) obj, in.swiggy.android.compose.screen.host.usecase.b.class, "onScrolled", "onScrolled(F)V", 4);
            default:
                return new AdaptedFunctionReference(2, (j1) obj, j1.class, "onFloatingCtaGridScrolled", "onFloatingCtaGridScrolled(I)V", 4);
        }
    }

    public final int hashCode() {
        switch (this.f34852a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return getFunctionDelegate().hashCode();
    }
}
