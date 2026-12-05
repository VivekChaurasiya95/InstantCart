package in.swiggy.android.dish.customisation.viewmodels;

import androidx.databinding.ObservableArrayList;
import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ComboItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class h implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43442a;
    public final /* synthetic */ in.swiggy.android.mvvm.aarch.a b;

    public /* synthetic */ h(in.swiggy.android.mvvm.aarch.a aVar, int i2) {
        this.f43442a = i2;
        this.b = aVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String name;
        ArrayList comboItems;
        ArrayList comboItems2;
        int i2 = this.f43442a;
        in.swiggy.android.mvvm.aarch.a aVar = this.b;
        switch (i2) {
            case 0:
                j jVar = (j) aVar;
                MenuItemInCart menuItemInCart = (MenuItemInCart) obj;
                menuItemInCart.getClass();
                jVar.f43459f.y(menuItemInCart.mAddons);
                MenuItemInCart menuItemInCart2 = jVar.f43459f;
                menuItemInCart2.z(menuItemInCart.mVariants);
                menuItemInCart2.v(menuItemInCart.m());
                menuItemInCart2.comboId = menuItemInCart.comboId;
                menuItemInCart2.comboHash = menuItemInCart.comboHash;
                jVar.R3();
                ((MutableLiveData) jVar.f43458e.b).setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.dishkit.i.f43877a));
                return Unit.f87273a;
            case 1:
                Throwable th = (Throwable) obj;
                if (((j) aVar).getClass().isAnonymousClass()) {
                    name = j.class.getName();
                    if (name.length() > 23) {
                        name = name.substring(name.length() - 23, name.length());
                    }
                } else {
                    name = j.class.getSimpleName();
                    if (name.length() > 23) {
                        name = name.substring(0, 23);
                    }
                }
                in.swiggy.android.commons.utils.w.l(name, th);
                return Unit.f87273a;
            default:
                g gVar = (g) aVar;
                List list = (List) obj;
                kotlin.reflect.k[] kVarArr = g.t;
                list.getClass();
                ObservableArrayList observableArrayList = gVar.q;
                observableArrayList.clear();
                ComboItemInCart comboItemInCart = (ComboItemInCart) CollectionsKt.firstOrNull(list);
                int size = (comboItemInCart == null || (comboItems2 = comboItemInCart.getComboItems()) == null) ? 0 : comboItems2.size();
                boolean z = true;
                if (gVar.n) {
                    gVar.r = (ComboItemInCart) CollectionsKt.firstOrNull(list);
                    ComboItemInCart comboItemInCart2 = (ComboItemInCart) CollectionsKt.firstOrNull(list);
                    if (comboItemInCart2 != null && (comboItems = comboItemInCart2.getComboItems()) != null) {
                        int i3 = 0;
                        for (Object obj2 : comboItems) {
                            int i4 = i3 + 1;
                            if (i3 < 0) {
                                kotlin.collections.a0.p();
                                throw null;
                            }
                            MenuItemInCart menuItemInCart3 = (MenuItemInCart) obj2;
                            boolean z2 = i3 == size + (-1) ? z : false;
                            in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar2 = gVar.f43437i;
                            Restaurant restaurant = gVar.f43441m;
                            String str = restaurant != null ? restaurant.mId : null;
                            io.reactivex.disposables.a aVar3 = gVar.f43438j;
                            boolean z3 = !gVar.n;
                            in.swiggy.android.mvvm.services.k kVar = gVar.f43433e;
                            if (kVar == null) {
                                Intrinsics.l("resourceService");
                                throw null;
                            }
                            boolean z4 = z;
                            IFeatureFlags iFeatureFlags = gVar.f43436h;
                            if (iFeatureFlags == null) {
                                Intrinsics.l("featureFlags");
                                throw null;
                            }
                            observableArrayList.add(new j(z2, aVar2, menuItemInCart3, str, aVar3, z3, kVar, iFeatureFlags, restaurant));
                            z = z4;
                            i3 = i4;
                        }
                    }
                    gVar.T3();
                } else {
                    int size2 = list.size();
                    int i5 = 0;
                    for (Object obj3 : list) {
                        int i6 = i5 + 1;
                        if (i5 < 0) {
                            kotlin.collections.a0.p();
                            throw null;
                        }
                        ComboItemInCart comboItemInCart3 = (ComboItemInCart) obj3;
                        in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar4 = gVar.f43437i;
                        Restaurant restaurant2 = gVar.f43441m;
                        String str2 = restaurant2 != null ? restaurant2.mId : null;
                        io.reactivex.disposables.a aVar5 = gVar.f43438j;
                        boolean z5 = i5 == size2 + (-1);
                        in.swiggy.android.mvvm.services.k kVar2 = gVar.f43433e;
                        if (kVar2 == null) {
                            Intrinsics.l("resourceService");
                            throw null;
                        }
                        IFeatureFlags iFeatureFlags2 = gVar.f43436h;
                        if (iFeatureFlags2 == null) {
                            Intrinsics.l("featureFlags");
                            throw null;
                        }
                        observableArrayList.add(new l(comboItemInCart3, aVar4, str2, aVar5, z5, kVar2, iFeatureFlags2, restaurant2));
                        i5 = i6;
                    }
                }
                return Unit.f87273a;
        }
    }
}
