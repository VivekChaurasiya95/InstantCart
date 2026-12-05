package in.swiggy.android.dodigitalmenu.usecase;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.dish.dishviewmodels.c0;
import in.swiggy.android.dodigitalmenu.viewmodel.b0;
import in.swiggy.android.dodigitalmenu.viewmodel.e0;
import in.swiggy.android.menucommons.datamodel.h1;
import in.swiggy.android.mxn.grid.nativemxn.u;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ApplicableFacetsEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.collections.k0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.r;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    @NotNull
    public static final e Companion = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dodigitalmenu.repository.a f46245a;
    public final dagger.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.dodigitalmenu.crosssell.b f46246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.a f46247d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h1 f46248e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final BusinessLine f46249f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.docart.cart.d f46250g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f46251h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.dish.crosssell.d f46252i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f46253j;

    public f(in.swiggy.android.dodigitalmenu.repository.a aVar, dagger.b bVar, in.swiggy.android.dodigitalmenu.crosssell.b bVar2, dagger.a aVar2, h1 h1Var, BusinessLine businessLine, in.swiggy.android.docart.cart.d dVar, in.swiggy.android.analytics.interfaces.a aVar3) {
        bVar.getClass();
        bVar2.getClass();
        aVar2.getClass();
        h1Var.getClass();
        businessLine.getClass();
        dVar.getClass();
        aVar3.getClass();
        this.f46245a = aVar;
        this.b = bVar;
        this.f46246c = bVar2;
        this.f46247d = aVar2;
        this.f46248e = h1Var;
        this.f46249f = businessLine;
        this.f46250g = dVar;
        this.f46251h = aVar3;
        this.f46253j = -1;
        p0.c();
    }

    public static void a(ListingCardEntity listingCardEntity, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2) {
        List<String> facetIds;
        if (!(listingCardEntity instanceof MenuItemV2Entity)) {
            if (listingCardEntity instanceof MenuItemEntity) {
                MenuItemEntity menuItemEntity = (MenuItemEntity) listingCardEntity;
                String str = menuItemEntity.getData().getMenuItem().mId;
                if (str != null) {
                    linkedHashMap.put(str, menuItemEntity.getData());
                    return;
                }
                return;
            }
            return;
        }
        MenuItemV2Entity menuItemV2Entity = (MenuItemV2Entity) listingCardEntity;
        String str2 = menuItemV2Entity.getData().getMenuItem().mId;
        if (str2 != null) {
            linkedHashMap.put(str2, menuItemV2Entity.getData());
            ApplicableFacetsEntity applicableFacets = menuItemV2Entity.getApplicableFacets();
            if (applicableFacets == null || (facetIds = applicableFacets.getFacetIds()) == null) {
                facetIds = EmptyList.f87280a;
            }
            linkedHashMap2.put(str2, facetIds);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Pair c(b0 b0Var, String str) {
        Integer num;
        Object next;
        ArrayList<in.swiggy.android.mvvm.base.a> arrayList;
        ListingMenuItem listingMenuItemB3;
        MenuItem menuItem;
        boolean zE;
        ArrayList arrayList2;
        ListingMenuItem listingMenuItemB4;
        MenuItem menuItem2;
        e0 e0Var = b0Var.f46378a;
        int iD = r.d(e0Var.R, 0, e0Var.J.size());
        ObservableArrayList observableArrayList = e0Var.J;
        Iterator it = r.k(iD, observableArrayList.size()).iterator();
        do {
            num = null;
            if (!((kotlin.ranges.j) it).f87490c) {
                next = null;
                break;
            }
            next = ((k0) it).next();
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) observableArrayList.get(((Number) next).intValue());
            if (aVar instanceof c0) {
                zE = Intrinsics.e(((c0) aVar).L.getData().getMenuItem().mId, str);
            } else {
                if (!(aVar instanceof u) || ((arrayList2 = ((u) aVar).I) != null && arrayList2.isEmpty())) {
                    zE = false;
                    break;
                }
                Iterator it2 = arrayList2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        zE = false;
                        break;
                        break;
                    }
                    in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) it2.next();
                    in.swiggy.android.menucommons.helpers.a aVar3 = aVar2 instanceof in.swiggy.android.menucommons.helpers.a ? (in.swiggy.android.menucommons.helpers.a) aVar2 : null;
                    if (Intrinsics.e((aVar3 == null || (listingMenuItemB4 = aVar3.b3()) == null || (menuItem2 = listingMenuItemB4.getMenuItem()) == null) ? null : menuItem2.mId, str)) {
                        zE = true;
                        break;
                    }
                }
            }
        } while (!zE);
        Integer num2 = (Integer) next;
        int i2 = -1;
        if (num2 == null) {
            return new Pair(-1, null);
        }
        T t = observableArrayList.get(num2.intValue());
        u uVar = t instanceof u ? (u) t : null;
        if (uVar != null && (arrayList = uVar.I) != null) {
            int i3 = 0;
            for (in.swiggy.android.mvvm.base.a aVar4 : arrayList) {
                in.swiggy.android.menucommons.helpers.a aVar5 = aVar4 instanceof in.swiggy.android.menucommons.helpers.a ? (in.swiggy.android.menucommons.helpers.a) aVar4 : null;
                if (Intrinsics.e((aVar5 == null || (listingMenuItemB3 = aVar5.b3()) == null || (menuItem = listingMenuItemB3.getMenuItem()) == null) ? null : menuItem.mId, str)) {
                    i2 = i3;
                    break;
                }
                i3++;
            }
            Integer numValueOf = Integer.valueOf(i2);
            if (i2 >= 0) {
                num = numValueOf;
            }
        }
        return new Pair(num2, num);
    }

    public static int e(Map map) {
        map.getClass();
        Set set = (Set) map.get("isVeg");
        if (set == null) {
            set = EmptySet.f87282a;
        }
        if (set.contains("isVegfacetquery0")) {
            return 2;
        }
        return set.contains("isVegfacetquery1") ? 1 : 7;
    }

    public final void b(b0 b0Var, String str, String str2, d0 d0Var) {
        b0Var.getClass();
        str.getClass();
        str2.getClass();
        d0Var.getClass();
        if (StringsKt.T(str) || StringsKt.T(str2)) {
            return;
        }
        n.w(d0Var, null, null, new DigitalMenuCrossSellUseCase$fetchCrossSellItems$1(this, str, str2, b0Var, null), 3);
    }

    public final String d(HashMap map) {
        String strW3;
        in.swiggy.android.dish.crosssell.d dVar = this.f46252i;
        if (dVar == null || (strW3 = dVar.W3()) == null) {
            strW3 = "";
        }
        return androidx.camera.core.impl.utils.executor.i.m(androidx.camera.core.impl.utils.executor.i.m(androidx.camera.core.impl.utils.executor.i.m(androidx.camera.core.impl.utils.executor.i.m(androidx.camera.core.impl.utils.executor.i.k(strW3, "parent_order_id", String.valueOf(map.get("parent_order_id"))), "table_id", String.valueOf(map.get("table_id"))), CollectionLinkProcessor.QUERY_PARAM_REST_ID, String.valueOf(map.get(CollectionLinkProcessor.QUERY_PARAM_REST_ID))), "section", "cross-sell"), "is_v2_config", "true");
    }

    public final void f(b0 b0Var) {
        ObservableBoolean observableBoolean;
        e0 e0Var = b0Var.f46378a;
        if (this.f46253j < 0) {
            return;
        }
        ObservableArrayList observableArrayList = e0Var.J;
        Iterator<T> it = e0Var.J.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            } else if (((in.swiggy.android.mvvm.base.a) it.next()) instanceof in.swiggy.android.dish.crosssell.d) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 >= 0) {
            if (i2 > 0) {
                in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) observableArrayList.get(i2 - 1);
                c0 c0Var = aVar instanceof c0 ? (c0) aVar : null;
                if (c0Var != null) {
                    c0Var.z4();
                }
                u uVar = aVar instanceof u ? (u) aVar : null;
                if (uVar != null && (observableBoolean = uVar.V) != null) {
                    observableBoolean.f(((u) aVar).T.getSeparatorConfig() != null);
                }
            }
            observableArrayList.remove(i2);
            e0Var.D4();
        }
        this.f46253j = -1;
    }
}
