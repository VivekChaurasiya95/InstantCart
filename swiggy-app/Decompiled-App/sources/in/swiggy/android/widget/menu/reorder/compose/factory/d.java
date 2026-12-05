package in.swiggy.android.widget.menu.reorder.compose.factory;

import android.graphics.drawable.GradientDrawable;
import androidx.concurrent.futures.q;
import androidx.databinding.ObservableBoolean;
import com.facebook.appevents.j;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.view.fonts.DlsFontV2;
import in.swiggy.android.dagger.r6;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.menucommons.datamodel.h1;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.saveablecontexts.h;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.MenuItemV2Entity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.RatingsPresentationConfig;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.menu.health.model.MenuSpecialItemCategoryTags;
import in.swiggy.android.tejas.commons.gradient.LinearGradientWithOrientation;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ComboItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.DishImageBadge;
import in.swiggy.android.tejas.commons.oldapi.models.menu.ItemLevelOfferTags;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonComms;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonCommsItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonHeaderStyling;
import in.swiggy.android.tejas.commons.oldapi.models.menu.PriceComparisonTextBox;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.f;
import in.swiggy.android.widget.compose.kit.f0;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.menu.reorder.compose.MenuReorderBuyMoreSaveMoreTag;
import in.swiggy.android.widget.menu.reorder.compose.MenuReorderDietaryType;
import in.swiggy.android.widget.menu.reorder.compose.MenuReorderGradientOrientation;
import in.swiggy.android.widget.menu.reorder.compose.c0;
import in.swiggy.android.widget.menu.reorder.compose.d0;
import in.swiggy.android.widget.menu.reorder.compose.e0;
import in.swiggy.android.widget.menu.reorder.compose.o;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.x0;
import kotlin.collections.y0;
import kotlin.collections.z;
import kotlin.coroutines.g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.e;
import kotlinx.coroutines.w1;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class d implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f75761a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.b f75762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.widget.menu.vertical.item.compose.factory.a f75763d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final r6 f75764e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ICartServiceProvider f75765f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f75766g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final k f75767h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f75768i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final h1 f75769j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final io.reactivex.internal.disposables.a f75770k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final IFeatureFlags f75771l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f75772m;
    public final LinkedHashMap n;
    public final q o;

    public d(in.swiggy.android.analytics.interfaces.a aVar, String str, in.swiggy.android.repositories.interfaces.b bVar, in.swiggy.android.widget.menu.vertical.item.compose.factory.a aVar2, r6 r6Var, ICartServiceProvider iCartServiceProvider, in.swiggy.android.repositories.interfaces.a aVar3, k kVar, in.swiggy.android.commons.utils.a aVar4, h1 h1Var, io.reactivex.internal.disposables.a aVar5, IFeatureFlags iFeatureFlags) {
        aVar.getClass();
        str.getClass();
        bVar.getClass();
        r6Var.getClass();
        iCartServiceProvider.getClass();
        aVar3.getClass();
        kVar.getClass();
        aVar4.getClass();
        h1Var.getClass();
        aVar5.getClass();
        iFeatureFlags.getClass();
        this.f75761a = aVar;
        this.b = str;
        this.f75762c = bVar;
        this.f75763d = aVar2;
        this.f75764e = r6Var;
        this.f75765f = iCartServiceProvider;
        this.f75766g = aVar3;
        this.f75767h = kVar;
        this.f75768i = aVar4;
        this.f75769j = h1Var;
        this.f75770k = aVar5;
        this.f75771l = iFeatureFlags;
        this.n = new LinkedHashMap();
        w1 w1VarD = n.d();
        e eVar = o0.f88175a;
        this.o = n.a(g.c(w1VarD, m.f88127a.f87714d));
    }

    public static List h(ICartService iCartService) {
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = iCartService.getCart();
        if (cart == null) {
            return EmptyList.f87280a;
        }
        ArrayList arrayListB = cart.B();
        ArrayList arrayList = new ArrayList(b0.q(arrayListB, 10));
        Iterator it = arrayListB.iterator();
        while (it.hasNext()) {
            arrayList.add(((MenuItemInCart) it.next()).m().mId);
        }
        ArrayList arrayListG0 = CollectionsKt.G0(arrayList);
        for (ComboItemInCart comboItemInCart : cart.I()) {
            in.swiggy.android.commons.utils.gson.c cVarT = kotlin.jvm.internal.m.t();
            ArrayList comboItems = comboItemInCart.getComboItems();
            ArrayList arrayList2 = new ArrayList(b0.q(comboItems, 10));
            Iterator it2 = comboItems.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((MenuItemInCart) it2.next()).m().mId);
            }
            arrayListG0.add(cVarT.c(arrayList2));
        }
        return arrayListG0;
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final Set a() {
        return x0.b(kotlin.jvm.internal.q.a(in.swiggy.android.tejas.feature.menu.reorder.model.b.class));
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final int b(ListingCardEntity listingCardEntity) {
        return j.O(((h) this.f75762c).b("vertical_reorder_widget", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false) ? 1 : 2;
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final h0 c(ListingCardEntity listingCardEntity, in.swiggy.android.widget.compose.kit.h hVar) {
        boolean z;
        MenuItemV2Entity menuItemV2Entity;
        ICartService iCartServiceF;
        String strD;
        in.swiggy.android.tejas.feature.menu.header.model.c cVarA;
        in.swiggy.android.tejas.feature.menu.header.model.c cVarA2;
        String strF;
        in.swiggy.android.tejas.feature.menu.header.model.c cVarA3;
        String strJ;
        char c2;
        in.swiggy.android.widget.compose.kit.h hVar2 = hVar;
        listingCardEntity.getClass();
        in.swiggy.android.tejas.feature.menu.reorder.model.b bVar = listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.reorder.model.b ? (in.swiggy.android.tejas.feature.menu.reorder.model.b) listingCardEntity : null;
        if (bVar != null) {
            int i2 = 0;
            this.f75769j.f56068f = false;
            in.swiggy.android.tejas.feature.menu.header.model.d dVarB = bVar.b();
            String str = (dVarB == null || (cVarA3 = dVarB.a()) == null || (strJ = cVarA3.j()) == null || StringsKt.T(strJ)) ? null : strJ;
            String strB0 = CollectionsKt.b0(a0.j("menu_reorder", bVar.getWidgetId(), Integer.valueOf(hVar2.f69877a)), "_", null, null, null, 62);
            in.swiggy.android.tejas.feature.menu.header.model.d dVarB2 = bVar.b();
            String str2 = (dVarB2 == null || (cVarA2 = dVarB2.a()) == null || (strF = cVarA2.f()) == null || StringsKt.T(strF)) ? null : strF;
            List listA = bVar.a().a();
            ArrayList arrayList = new ArrayList(b0.q(listA, 10));
            Iterator it = listA.iterator();
            while (true) {
                boolean z2 = true;
                c2 = 1;
                if (!it.hasNext()) {
                    break;
                }
                MenuItemV2Entity menuItemV2Entity2 = (MenuItemV2Entity) it.next();
                if (bVar.getWidgetType() != WidgetType.WIDGET_TYPE_MENU_REORDER_REVAMP) {
                    z2 = false;
                }
                arrayList.add(i(menuItemV2Entity2, z2));
            }
            List listA2 = bVar.a().a();
            if ((listA2 instanceof Collection) && listA2.isEmpty()) {
                z = false;
            } else {
                Iterator it2 = listA2.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        MenuItemV2Entity menuItemV2Entity3 = (MenuItemV2Entity) it2.next();
                        if (!menuItemV2Entity3.getData().getParentHasTags()) {
                            Collection collection = menuItemV2Entity3.getData().getMenuItem().newSpecialCategoryTags;
                            if (collection == null) {
                                collection = EmptyList.f87280a;
                            }
                            if (!collection.isEmpty()) {
                            }
                        }
                        z = true;
                    } else {
                        z = false;
                    }
                }
            }
            in.swiggy.android.widget.menu.reorder.compose.a0 a0Var = new in.swiggy.android.widget.menu.reorder.compose.a0(strB0, str, str2, arrayList, z, Intrinsics.e(hVar2.q, Boolean.TRUE));
            if (!a0Var.f75716f.isEmpty()) {
                final c0 c0Var = new c0(a0Var, new a(this, bVar, hVar2, i2), new a(this, bVar, hVar2, c2 == true ? 1 : 0));
                Iterator it3 = bVar.a().a().iterator();
                final int i3 = 0;
                while (true) {
                    boolean zHasNext = it3.hasNext();
                    io.reactivex.internal.disposables.a aVar = this.f75770k;
                    if (!zHasNext) {
                        c0 c0Var2 = c0Var;
                        in.swiggy.android.widget.menu.reorder.compose.a0 a0Var2 = a0Var;
                        if ((bVar.getWidgetType() == WidgetType.WIDGET_TYPE_MENU_REORDER_REVAMP || com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) this.f75768i).a())) && (menuItemV2Entity = (MenuItemV2Entity) CollectionsKt.firstOrNull(bVar.a().a())) != null && (iCartServiceF = f(menuItemV2Entity)) != null) {
                            aVar.b(iCartServiceF.subscribeToCartItemChanged().k(new in.swiggy.android.tejas.payment.manager.b(new in.swiggy.android.widget.dish.compose.factory.j(12, bVar, c0Var2, this), 27)));
                        }
                        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                        MenuReorderComposeWidgetFactory$toItemSlots$3 menuReorderComposeWidgetFactory$toItemSlots$3 = new MenuReorderComposeWidgetFactory$toItemSlots$3(1, c0Var2, c0.class, "onAction", "onAction(Lin/swiggy/android/widget/compose/kit/ClickAction;)V", 0);
                        in.swiggy.android.compose.search.result.filters.v vVar = new in.swiggy.android.compose.search.result.filters.v(ref$BooleanRef, this, hVar, str, c0Var2, 18);
                        in.swiggy.android.tejas.feature.menu.header.model.d dVarB3 = bVar.b();
                        if (dVarB3 == null || (cVarA = dVarB3.a()) == null || (strD = cVarA.d()) == null || StringsKt.T(strD)) {
                            strD = null;
                        }
                        Set setE = y0.e(strD);
                        ListBuilder listBuilderB = z.b();
                        listBuilderB.add(new in.swiggy.android.widget.compose.kit.b0(a0Var2.f75713c, 6, (Set) null));
                        String widgetId = bVar.getWidgetId();
                        if (StringsKt.T(widgetId)) {
                            widgetId = null;
                        }
                        if (widgetId != null) {
                            listBuilderB.add(new in.swiggy.android.widget.compose.kit.b0(widgetId, 6, (Set) null));
                        }
                        if (!setE.isEmpty()) {
                            listBuilderB.add(new in.swiggy.android.widget.compose.kit.b0((String) null, 5, setE));
                        }
                        Iterator it4 = bVar.a().a().iterator();
                        while (it4.hasNext()) {
                            String str3 = ((MenuItemV2Entity) it4.next()).getData().getMenuItem().mId;
                            if (str3 != null) {
                                if (StringsKt.T(str3)) {
                                    str3 = null;
                                }
                                if (str3 != null) {
                                    listBuilderB.add(new in.swiggy.android.widget.compose.kit.b0(str3, str3, setE));
                                }
                            }
                        }
                        return new h0(c0Var2.f75734f, menuReorderComposeWidgetFactory$toItemSlots$3, vVar, null, null, null, false, null, null, null, null, z.a(listBuilderB), null, null, null, null, 63480);
                    }
                    Object next = it3.next();
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        a0.p();
                        throw null;
                    }
                    MenuItemV2Entity menuItemV2Entity4 = (MenuItemV2Entity) next;
                    in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVarA = this.f75764e.a(menuItemV2Entity4.getData().getRestaurant().mId);
                    final MenuItem menuItem = menuItemV2Entity4.getData().getMenuItem();
                    final Ref$IntRef ref$IntRef = new Ref$IntRef();
                    ref$IntRef.f87427a = aVarA.L(menuItem);
                    final in.swiggy.android.widget.compose.kit.h hVar3 = hVar2;
                    final in.swiggy.android.widget.menu.reorder.compose.a0 a0Var3 = a0Var;
                    final String str4 = str;
                    c0 c0Var3 = c0Var;
                    aVar.b(aVarA.T(menuItem, new Function1() { // from class: in.swiggy.android.widget.menu.reorder.compose.factory.b
                        /* JADX WARN: Code duplicated, block: B:14:0x0025  */
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            MenuItem menuItem2;
                            Object next2;
                            int iIntValue = ((Integer) obj).intValue();
                            Ref$IntRef ref$IntRef2 = ref$IntRef;
                            int i5 = ref$IntRef2.f87427a;
                            boolean z3 = i5 > 0 && iIntValue <= 0;
                            boolean z4 = iIntValue > i5;
                            MenuItem menuItem3 = menuItem;
                            if (z3 || z4) {
                                d dVar = this;
                                String str5 = dVar.f75772m;
                                String str6 = menuItem3.mId;
                                if (str6 == null) {
                                    str6 = "";
                                }
                                if (Intrinsics.e(str5, str6)) {
                                    dVar.f75772m = null;
                                    in.swiggy.android.widget.compose.kit.h hVar4 = hVar3;
                                    Function1 function1 = hVar4.p;
                                    String str7 = menuItem3.mId;
                                    if (str7 == null) {
                                        str7 = "";
                                    }
                                    menuItem2 = menuItem3;
                                    function1.invoke(new in.swiggy.android.widget.dish.compose.kit.d(str7, a0Var3.f75713c, ref$IntRef2.f87427a, iIntValue, str4, hVar4.f69877a + 1, i3, 0, false, menuItem3.mName, true ^ z3, 128));
                                } else {
                                    menuItem2 = menuItem3;
                                }
                            } else {
                                menuItem2 = menuItem3;
                            }
                            String str8 = menuItem2.mId;
                            if (str8 == null) {
                                str8 = "";
                            }
                            c0 c0Var4 = c0Var;
                            q0 q0Var = c0Var4.f75733e;
                            Object value = q0Var.getValue();
                            in.swiggy.android.widget.menu.reorder.compose.a0 a0Var4 = value instanceof in.swiggy.android.widget.menu.reorder.compose.a0 ? (in.swiggy.android.widget.menu.reorder.compose.a0) value : null;
                            if (a0Var4 != null) {
                                List<in.swiggy.android.widget.menu.reorder.compose.j> list = a0Var4.f75716f;
                                Iterator it5 = list.iterator();
                                do {
                                    if (!it5.hasNext()) {
                                        next2 = null;
                                        break;
                                    }
                                    next2 = it5.next();
                                } while (!((in.swiggy.android.widget.menu.reorder.compose.j) next2).f75775a.equals(str8));
                                in.swiggy.android.widget.menu.reorder.compose.j jVar = (in.swiggy.android.widget.menu.reorder.compose.j) next2;
                                if (jVar != null) {
                                    int i6 = jVar.w;
                                    int i7 = iIntValue < 0 ? 0 : iIntValue;
                                    ArrayList arrayList2 = new ArrayList(b0.q(list, 10));
                                    for (in.swiggy.android.widget.menu.reorder.compose.j jVarA : list) {
                                        if (jVarA.f75775a.equals(str8)) {
                                            jVarA = in.swiggy.android.widget.menu.reorder.compose.j.a(jVarA, i7);
                                        }
                                        arrayList2.add(jVarA);
                                    }
                                    q0Var.l(null, in.swiggy.android.widget.menu.reorder.compose.a0.n(a0Var4, arrayList2, false, 55));
                                    if (i6 != i7) {
                                        c0Var4.f75731c.invoke(str8, Integer.valueOf(i6), Integer.valueOf(i7));
                                    }
                                }
                            }
                            ref$IntRef2.f87427a = iIntValue;
                            return Unit.f87273a;
                        }
                    }));
                    String str5 = menuItemV2Entity4.getData().getRestaurant().mId;
                    if (str5 == null) {
                        str5 = "";
                    }
                    ObservableBoolean customizationSheetDismissCallback = this.f75765f.getCartService(new CartServiceProviderContext(str5, null, 2, null)).getCustomizationSheetDismissCallback();
                    if (customizationSheetDismissCallback != null) {
                        in.swiggy.android.composer.common.m mVar = new in.swiggy.android.composer.common.m(16, this, menuItem);
                        customizationSheetDismissCallback.z(mVar);
                        aVar.b(io.reactivex.disposables.c.b(new in.swiggy.android.commons.utils.n(customizationSheetDismissCallback, mVar, 4)));
                    }
                    hVar2 = hVar;
                    c0Var = c0Var3;
                    a0Var = a0Var3;
                    i3 = i4;
                }
            }
        }
        return null;
    }

    @Override // in.swiggy.android.widget.compose.kit.f
    public final List d(ListingCardEntity listingCardEntity, in.swiggy.android.widget.compose.kit.h hVar) {
        int i2;
        boolean z;
        int i3;
        int i4;
        String str;
        kotlinx.coroutines.flow.c0 c0Var;
        String str2;
        ArrayList arrayList;
        in.swiggy.android.tejas.feature.menu.header.model.c cVarA;
        String strD;
        in.swiggy.android.tejas.feature.menu.header.model.c cVarA2;
        in.swiggy.android.tejas.feature.menu.header.model.c cVarA3;
        listingCardEntity.getClass();
        in.swiggy.android.tejas.feature.menu.reorder.model.b bVar = listingCardEntity instanceof in.swiggy.android.tejas.feature.menu.reorder.model.b ? (in.swiggy.android.tejas.feature.menu.reorder.model.b) listingCardEntity : null;
        if (bVar == null) {
            return EmptyList.f87280a;
        }
        boolean z2 = false;
        if (!j.O(((h) this.f75762c).b("vertical_reorder_widget", v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false)) {
            return a0.k(c(listingCardEntity, hVar));
        }
        this.f75769j.f56068f = false;
        in.swiggy.android.tejas.feature.menu.header.model.d dVarB = bVar.b();
        String strJ = (dVarB == null || (cVarA3 = dVarB.a()) == null) ? null : cVarA3.j();
        in.swiggy.android.tejas.feature.menu.header.model.d dVarB2 = bVar.b();
        String strF = (dVarB2 == null || (cVarA2 = dVarB2.a()) == null) ? null : cVarA2.f();
        String widgetId = bVar.getWidgetId();
        int i5 = hVar.f69877a;
        int i6 = hVar.b;
        String str3 = "menu_vertical_reorder_" + widgetId + "_" + i5;
        in.swiggy.android.tejas.feature.menu.header.model.d dVarB3 = bVar.b();
        String str4 = (dVarB3 == null || (cVarA = dVarB3.a()) == null || (strD = cVarA.d()) == null || StringsKt.T(strD)) ? null : strD;
        int iS = j.S(Integer.parseInt("5"), this.f75771l.getValue("menu_vertical_reorder_items_count"));
        List listP = CollectionsKt.P(bVar.a().a(), iS);
        LinkedHashMap linkedHashMap = this.n;
        Object objA = linkedHashMap.get(str3);
        if (objA == null) {
            objA = i.a(Boolean.FALSE);
            linkedHashMap.put(str3, objA);
        }
        kotlinx.coroutines.flow.c0 c0Var2 = (kotlinx.coroutines.flow.c0) objA;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = bVar.a().a().iterator();
        int i7 = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            q qVar = this.o;
            if (!zHasNext) {
                String str5 = str3;
                kotlinx.coroutines.flow.c0 c0Var3 = c0Var2;
                ArrayList arrayList3 = arrayList2;
                if (!listP.isEmpty()) {
                    q0 q0VarA = i.a(new in.swiggy.android.widget.menu.reorder.compose.m(str5.concat("_footer"), listP.size(), this.f75767h.g(new Object[]{Integer.valueOf(listP.size())}, e0.menu_reorder_view_more_dishes, listP.size())));
                    n.w(qVar, null, null, new MenuReorderComposeWidgetFactory$toItemSlotList$2(c0Var3, q0VarA, str5, listP, this, null), 3);
                    arrayList3.add(new h0(q0VarA, new in.swiggy.android.widget.animated.carousel.compose.factory.a(21, c0Var3, this), new MenuReorderComposeWidgetFactory$toItemSlotList$4(0, this, d.class, "sendFooterImpressionEvent", "sendFooterImpressionEvent()V", 0), null, null, null, false, null, null, null, null, null, null, null, null, null, 65528));
                }
                return arrayList3;
            }
            Object next = it.next();
            int i8 = i7 + 1;
            if (i7 < 0) {
                a0.p();
                throw null;
            }
            MenuItemV2Entity menuItemV2Entity = (MenuItemV2Entity) next;
            in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVarA = this.f75764e.a(menuItemV2Entity.getData().getRestaurant().mId);
            MenuItem menuItem = menuItemV2Entity.getData().getMenuItem();
            String str6 = strJ;
            Ref$IntRef ref$IntRef = new Ref$IntRef();
            ref$IntRef.f87427a = aVarA.L(menuItem);
            this.f75770k.b(aVarA.T(menuItem, new in.swiggy.android.mxn.grid.viewmodels.itemcollection.d(ref$IntRef, hVar, menuItem, i8, str6)));
            in.swiggy.android.widget.menu.vertical.item.compose.factory.a aVar = this.f75763d;
            if (i7 < iS || listP.isEmpty()) {
                String str7 = str3;
                i2 = i5;
                z = z2;
                i3 = i6;
                i4 = iS;
                kotlinx.coroutines.flow.c0 c0Var4 = c0Var2;
                ArrayList arrayList4 = arrayList2;
                int i9 = i7;
                h0 h0VarA = aVar.a(menuItemV2Entity, i7 == 0 ? str6 : null, i7 == 0 ? strF : null, i7 < a0.i(bVar.a().a()) ? true : z, str7, bVar.getWidgetId(), str4, i8, in.swiggy.android.widget.compose.kit.h.a(hVar, i2 + i7, i3 + i7, null, false, null, null, null, null, null, null, null, null, 33554428));
                str = str7;
                if (i9 == 0) {
                    Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                    p0 p0Var = h0VarA.f69889a;
                    f0 f0Var = h0VarA.t;
                    c0Var = c0Var4;
                    in.swiggy.android.compose.search.result.filters.v vVar = new in.swiggy.android.compose.search.result.filters.v(ref$BooleanRef, this, hVar, str6, h0VarA, 19);
                    str2 = str6;
                    h0VarA = new h0(p0Var, f0Var, vVar, null, null, null, false, null, null, null, null, h0VarA.f69897j, null, null, null, null, 63480);
                } else {
                    c0Var = c0Var4;
                    str2 = str6;
                }
                arrayList = arrayList4;
                arrayList.add(h0VarA);
            } else {
                kotlinx.coroutines.flow.c0 c0Var5 = c0Var2;
                ArrayList arrayList5 = arrayList2;
                String str8 = str3;
                i2 = i5;
                i3 = i6;
                i4 = iS;
                z = z2;
                h0 h0VarA2 = aVar.a(menuItemV2Entity, i7 == 0 ? str6 : null, i7 == 0 ? strF : null, i7 < a0.i(bVar.a().a()) ? true : z2, str8, bVar.getWidgetId(), str4, i8, in.swiggy.android.widget.compose.kit.h.a(hVar, i5 + i7, i6 + i7, null, false, null, null, null, null, null, null, null, null, 33554428));
                q0 q0VarA2 = i.a(new d0(((c2) h0VarA2.f69889a.getValue()).k()));
                arrayList5.add(new h0(q0VarA2, h0VarA2.t, h0VarA2.u, null, null, null, false, null, null, null, null, h0VarA2.f69897j, new in.swiggy.android.widget.instamart.item.component.reels.b(n.w(qVar, null, null, new MenuReorderComposeWidgetFactory$toItemSlotList$1$syncJob$1(h0VarA2, c0Var5, q0VarA2, null), 3), 6), null, null, null, 59384));
                c0Var = c0Var5;
                arrayList = arrayList5;
                str = str8;
                str2 = str6;
            }
            str3 = str;
            c0Var2 = c0Var;
            arrayList2 = arrayList;
            strJ = str2;
            i7 = i8;
            z2 = z;
            i6 = i3;
            iS = i4;
            i5 = i2;
        }
    }

    public final AnalyticsData e(MenuItemV2Entity menuItemV2Entity, in.swiggy.android.tejas.feature.menu.reorder.model.b bVar, int i2, in.swiggy.android.widget.compose.kit.h hVar) {
        String context;
        String strJ;
        String str;
        String screenName;
        String value;
        String clickObjectName;
        String requestId;
        Integer position;
        in.swiggy.android.tejas.feature.menu.header.model.c cVarA;
        AnalyticsData analyticsData = menuItemV2Entity.getAnalyticsData();
        if (analyticsData == null || (context = analyticsData.getContext()) == null) {
            context = "{}";
        }
        in.swiggy.android.tejas.feature.menu.header.model.d dVarB = bVar.b();
        if (dVarB == null || (cVarA = dVarB.a()) == null || (strJ = cVarA.j()) == null) {
            strJ = "reorder-item";
        }
        String strK = androidx.camera.core.impl.utils.executor.i.k(context, "section", strJ);
        String str2 = menuItemV2Entity.getData().getRestaurant().mId;
        str2.getClass();
        String strM = androidx.camera.core.impl.utils.executor.i.m(strK, "Restaurant_id", str2);
        Iterable iterable = menuItemV2Entity.getData().getMenuItem().itemLevelOfferTag;
        if (iterable == null) {
            iterable = EmptyList.f87280a;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            String id = ((ItemLevelOfferTags) it.next()).getId();
            if (id != null) {
                arrayList.add(id);
            }
        }
        Iterable iterable2 = menuItemV2Entity.getData().getMenuItem().specialCategoryTags;
        if (iterable2 == null) {
            iterable2 = EmptyList.f87280a;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = iterable2.iterator();
        while (it2.hasNext()) {
            String id2 = ((MenuSpecialItemCategoryTags) it2.next()).getId();
            if (id2 != null) {
                arrayList2.add(id2);
            }
        }
        String strB0 = CollectionsKt.b0(CollectionsKt.j0(arrayList2, arrayList), null, null, null, null, 63);
        strM.getClass();
        try {
            JSONObject jSONObject = new JSONObject(strM);
            jSONObject.put("Badge_id", strB0);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            str = string;
        } catch (JSONException e2) {
            w.l("DishUtils", e2);
            str = strM;
        }
        if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
            screenName = hVar.f69878c;
            if (StringsKt.T(screenName)) {
                screenName = null;
            }
            if (screenName == null) {
                screenName = this.b;
            }
        }
        String str3 = screenName;
        if (analyticsData == null || (value = analyticsData.getValue()) == null) {
            value = menuItemV2Entity.getData().getMenuItem().mId;
        }
        String str4 = value;
        int iIntValue = (analyticsData == null || (position = analyticsData.getPosition()) == null) ? i2 : position.intValue();
        if (analyticsData == null || (clickObjectName = analyticsData.getClickObjectName()) == null) {
            clickObjectName = "click-item";
        }
        String str5 = clickObjectName;
        String impressionObjectName = analyticsData != null ? analyticsData.getImpressionObjectName() : null;
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        RequestContextMetadata contextMetadata = menuItemV2Entity.getContextMetadata();
        if (contextMetadata == null || (requestId = contextMetadata.getRequestId()) == null) {
            RequestContextMetadata contextMetadata2 = bVar.getContextMetadata();
            requestId = contextMetadata2 != null ? contextMetadata2.getRequestId() : null;
        }
        String widgetId = menuItemV2Entity.getWidgetId();
        if (StringsKt.T(widgetId)) {
            widgetId = bVar.getWidgetId();
        }
        Map<String, String> extraData = analyticsData != null ? analyticsData.getExtraData() : null;
        aVar.getClass();
        return new AnalyticsData(str3, str4, str, impressionObjectName, str5, Integer.valueOf(iIntValue), null, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.e(requestId, widgetId, extraData), 64, null);
    }

    public final ICartService f(MenuItemV2Entity menuItemV2Entity) {
        String str = menuItemV2Entity.getData().getRestaurant().mId;
        if (str == null) {
            str = "";
        }
        return this.f75765f.getCartService(new CartServiceProviderContext(str, null, 2, null));
    }

    public final void g(in.swiggy.android.widget.compose.kit.h hVar, String str) {
        String str2;
        String str3;
        String str4 = hVar.f69878c;
        if (StringsKt.T(str4)) {
            str4 = null;
        }
        if (str4 == null) {
            str4 = this.b;
        }
        String str5 = str4;
        Restaurant restaurantA = this.f75769j.a();
        String str6 = (restaurantA == null || (str3 = restaurantA.mId) == null) ? "-" : str3;
        int i2 = hVar.f69877a + 1;
        if (str == null) {
            str = "-";
        }
        try {
            JSONObject jSONObject = new JSONObject("{}");
            jSONObject.put("section", str);
            String string = JSONObjectInstrumentation.toString(jSONObject);
            string.getClass();
            str2 = string;
        } catch (JSONException e2) {
            w.l("DishUtils", e2);
            str2 = "{}";
        }
        in.swiggy.android.analytics.interfaces.a aVar = this.f75761a;
        aVar.a(aVar.f(i2, str5, "impression-widget", str6, str2));
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0120  */
    /* JADX WARN: Code duplicated, block: B:102:0x012b  */
    /* JADX WARN: Code duplicated, block: B:103:0x012e  */
    /* JADX WARN: Code duplicated, block: B:104:0x0131  */
    /* JADX WARN: Code duplicated, block: B:105:0x0134  */
    /* JADX WARN: Code duplicated, block: B:106:0x0137  */
    /* JADX WARN: Code duplicated, block: B:107:0x013a  */
    /* JADX WARN: Code duplicated, block: B:108:0x013d  */
    /* JADX WARN: Code duplicated, block: B:109:0x0140  */
    /* JADX WARN: Code duplicated, block: B:111:0x0144  */
    /* JADX WARN: Code duplicated, block: B:113:0x0151  */
    /* JADX WARN: Code duplicated, block: B:116:0x015d  */
    /* JADX WARN: Code duplicated, block: B:118:0x0164  */
    /* JADX WARN: Code duplicated, block: B:121:0x016e  */
    /* JADX WARN: Code duplicated, block: B:122:0x0179  */
    /* JADX WARN: Code duplicated, block: B:125:0x0184  */
    /* JADX WARN: Code duplicated, block: B:132:0x019a  */
    /* JADX WARN: Code duplicated, block: B:135:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:142:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:145:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:146:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:149:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:150:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:153:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:157:0x0200  */
    /* JADX WARN: Code duplicated, block: B:160:0x020c  */
    /* JADX WARN: Code duplicated, block: B:162:0x020f  */
    /* JADX WARN: Code duplicated, block: B:163:0x0212  */
    /* JADX WARN: Code duplicated, block: B:164:0x0215  */
    /* JADX WARN: Code duplicated, block: B:167:0x021b  */
    /* JADX WARN: Code duplicated, block: B:171:0x023a  */
    /* JADX WARN: Code duplicated, block: B:173:0x025e  */
    /* JADX WARN: Code duplicated, block: B:178:0x026d  */
    /* JADX WARN: Code duplicated, block: B:182:0x028f  */
    /* JADX WARN: Code duplicated, block: B:185:0x029a  */
    /* JADX WARN: Code duplicated, block: B:187:0x029d  */
    /* JADX WARN: Code duplicated, block: B:190:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:192:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:194:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:198:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:200:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:202:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:205:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:206:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:209:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:210:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:213:0x0305  */
    /* JADX WARN: Code duplicated, block: B:216:0x0311  */
    /* JADX WARN: Code duplicated, block: B:218:0x031f  */
    /* JADX WARN: Code duplicated, block: B:221:0x0324  */
    /* JADX WARN: Code duplicated, block: B:224:0x0334  */
    /* JADX WARN: Code duplicated, block: B:227:0x033f  */
    /* JADX WARN: Code duplicated, block: B:230:0x034a  */
    /* JADX WARN: Code duplicated, block: B:233:0x035c  */
    /* JADX WARN: Code duplicated, block: B:235:0x0360  */
    /* JADX WARN: Code duplicated, block: B:236:0x0365  */
    /* JADX WARN: Code duplicated, block: B:238:0x0368  */
    /* JADX WARN: Code duplicated, block: B:242:0x0381  */
    /* JADX WARN: Code duplicated, block: B:244:0x038d  */
    /* JADX WARN: Code duplicated, block: B:245:0x0392  */
    /* JADX WARN: Code duplicated, block: B:248:0x039c  */
    /* JADX WARN: Code duplicated, block: B:251:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:253:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:256:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:257:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:259:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:260:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:262:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:263:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:265:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:268:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:275:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:277:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:278:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:282:0x0418  */
    /* JADX WARN: Code duplicated, block: B:285:0x0429  */
    /* JADX WARN: Code duplicated, block: B:298:0x0455  */
    /* JADX WARN: Code duplicated, block: B:301:0x0467  */
    /* JADX WARN: Code duplicated, block: B:302:0x046e  */
    /* JADX WARN: Code duplicated, block: B:69:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:89:0x0106  */
    /* JADX WARN: Code duplicated, block: B:91:0x0109  */
    /* JADX WARN: Code duplicated, block: B:92:0x010e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0112  */
    /* JADX WARN: Code duplicated, block: B:96:0x0116  */
    /* JADX WARN: Code duplicated, block: B:97:0x011b  */
    /* JADX WARN: Code duplicated, block: B:99:0x011e  */
    public final in.swiggy.android.widget.menu.reorder.compose.j i(MenuItemV2Entity menuItemV2Entity, boolean z) {
        String strG;
        boolean z2;
        MenuReorderDietaryType menuReorderDietaryType;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        List colors;
        GradientDrawable.Orientation gradientDirection;
        int i2;
        MenuReorderGradientOrientation menuReorderGradientOrientation;
        String ratingIconColor;
        String ratingTextColor;
        String ratingCountTextColor;
        RatingsPresentationConfig ratingsPresentationConfig;
        TextStyleV2 textStyleV2L0;
        TextStyleV2 textStyleV2;
        String str8;
        boolean z3;
        String str9;
        String str10;
        boolean z4;
        int i3;
        MenuReorderBuyMoreSaveMoreTag menuReorderBuyMoreSaveMoreTag;
        Iterable iterable;
        ArrayList arrayList;
        MenuReorderDietaryType menuReorderDietaryType2;
        Iterator it;
        DishImageBadge dishImageBadge;
        in.swiggy.android.widget.menu.reorder.compose.n nVar;
        String str11;
        MenuReorderDietaryType menuReorderDietaryType3;
        String str12;
        String str13;
        String str14;
        in.swiggy.android.dependencyconfig.d dVar;
        ArrayList arrayList2;
        in.swiggy.android.widget.menu.reorder.compose.n nVar2;
        List list;
        boolean z5;
        int i4;
        PriceComparisonComms priceComparisonComms;
        PriceComparisonComms priceComparisonComms2;
        Iterable data;
        ArrayList arrayList3;
        Iterator it2;
        PriceComparisonTextBox textbox;
        PriceComparisonHeaderStyling headerStyling;
        String assetId;
        String assetType;
        String str15;
        PriceComparisonTextBox textbox2;
        String text;
        String str16;
        String textColor;
        TextStyleV2 textStyleV2L1;
        int maxLines;
        LabelFont textFontName;
        DlsFontV2 dlsFontV2B0;
        float width;
        Float fValueOf;
        float bottom;
        float fFloatValue;
        float height;
        Float fValueOf2;
        float fFloatValue2;
        Padding padding;
        float left;
        Padding padding2;
        float top;
        Padding padding3;
        LabelFont font;
        TextStyleV2 textStyleV2L2;
        DlsFontV2 dlsFontV2B1;
        LabelFont ratingCountFontName;
        LabelFont ratingFontName;
        DlsFontV2 dlsFontV2B2;
        MenuItem menuItem = menuItemV2Entity.getData().getMenuItem();
        String strM = menuItem.m();
        if (strM == null) {
            strM = "";
        }
        if (menuItem.mIsInStock) {
            strM = null;
        }
        if (strM == null) {
            strM = "";
        }
        boolean z6 = menuItemV2Entity.getData().getRestaurant().q() && StringsKt.T(strM);
        RatingsPresentationConfig ratingsPresentationConfig2 = menuItem.ratingsPresentationConfig;
        LinearGradientWithOrientation bgGradient = ratingsPresentationConfig2 != null ? ratingsPresentationConfig2.getBgGradient() : null;
        String str17 = menuItem.mId;
        if (str17 == null) {
            str17 = "";
        }
        String str18 = menuItem.mName;
        if (str18 == null) {
            str18 = "";
        }
        String strF = menuItem.u() ? menuItem.f() : menuItem.h();
        IFeatureFlags iFeatureFlags = this.f75771l;
        if (com.payu.otpparser.d.d0(iFeatureFlags)) {
            strG = menuItem.u() ? menuItem.g() : menuItem.i();
        } else {
            strG = null;
        }
        String strH = menuItem.h();
        if (!menuItem.u()) {
            strH = null;
        }
        String strR = menuItem.r();
        if (strR != null) {
            int iHashCode = strR.hashCode();
            z2 = true;
            if (iHashCode != -1986526805) {
                if (iHashCode != 68581) {
                    if (iHashCode == 84856 && strR.equals(MenuItem.VEG)) {
                        menuReorderDietaryType = MenuReorderDietaryType.VEG;
                    }
                } else if (strR.equals(MenuItem.EGG)) {
                    menuReorderDietaryType = MenuReorderDietaryType.EGG;
                }
            } else if (strR.equals(MenuItem.NON_VEG)) {
                menuReorderDietaryType = MenuReorderDietaryType.NON_VEG;
            }
            str = menuItem.mImagePath;
            if (str != null || StringsKt.T(str)) {
                str2 = null;
            } else {
                str2 = str;
            }
            str3 = menuItem.boltImageId;
            if (str3 != null || !menuItem.isBolt.booleanValue() || StringsKt.T(str3)) {
                str3 = null;
            }
            Boolean bool = menuItem.isBestSeller;
            bool.getClass();
            boolean zBooleanValue = bool.booleanValue();
            str4 = strM;
            str5 = menuItem.rating;
            if (str5 != null || StringsKt.T(str5)) {
                str6 = null;
            } else {
                str6 = str5;
            }
            str7 = menuItem.ratingCountV2;
            if (str7 != null || StringsKt.T(str7)) {
                str7 = null;
            }
            if (bgGradient != null) {
                colors = bgGradient.getColors();
            } else {
                colors = null;
            }
            if (colors == null) {
                colors = EmptyList.f87280a;
            }
            if (bgGradient != null) {
                gradientDirection = bgGradient.getGradientDirection();
            } else {
                gradientDirection = null;
            }
            if (gradientDirection == null) {
                i2 = -1;
            } else {
                i2 = c.f75760a[gradientDirection.ordinal()];
            }
            switch (i2) {
                case 1:
                    menuReorderGradientOrientation = MenuReorderGradientOrientation.RIGHT_LEFT;
                    break;
                case 2:
                    menuReorderGradientOrientation = MenuReorderGradientOrientation.TOP_BOTTOM;
                    break;
                case 3:
                    menuReorderGradientOrientation = MenuReorderGradientOrientation.BOTTOM_TOP;
                    break;
                case 4:
                    menuReorderGradientOrientation = MenuReorderGradientOrientation.TOP_LEFT_BOTTOM_RIGHT;
                    break;
                case 5:
                    menuReorderGradientOrientation = MenuReorderGradientOrientation.TOP_RIGHT_BOTTOM_LEFT;
                    break;
                case 6:
                    menuReorderGradientOrientation = MenuReorderGradientOrientation.BOTTOM_RIGHT_TOP_LEFT;
                    break;
                case 7:
                    menuReorderGradientOrientation = MenuReorderGradientOrientation.BOTTOM_LEFT_TOP_RIGHT;
                    break;
                default:
                    menuReorderGradientOrientation = MenuReorderGradientOrientation.LEFT_RIGHT;
                    break;
            }
            if (ratingsPresentationConfig2 != null) {
                ratingIconColor = ratingsPresentationConfig2.getRatingIconColor();
            } else {
                ratingIconColor = null;
            }
            TextColor textColorC = in.swiggy.android.dlsutils.e.c(ratingIconColor, "color_positive");
            if (ratingsPresentationConfig2 != null) {
                ratingTextColor = ratingsPresentationConfig2.getRatingTextColor();
            } else {
                ratingTextColor = null;
            }
            TextColor textColorC2 = in.swiggy.android.dlsutils.e.c(ratingTextColor, "text_color_high_emphasis");
            if (ratingsPresentationConfig2 != null) {
                ratingCountTextColor = ratingsPresentationConfig2.getRatingCountTextColor();
            } else {
                ratingCountTextColor = null;
            }
            TextColor textColorC3 = in.swiggy.android.dlsutils.e.c(ratingCountTextColor, "text_color_high_emphasis");
            if (ratingsPresentationConfig2 != null) {
                ratingFontName = ratingsPresentationConfig2.getRatingFontName();
                ratingsPresentationConfig = ratingsPresentationConfig2;
                if (ratingFontName != null || (dlsFontV2B2 = in.swiggy.android.instamart_widgets.di.b.b0(ratingFontName, null)) == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B2)) == null) {
                }
                if (ratingsPresentationConfig == null && (ratingCountFontName = ratingsPresentationConfig.getRatingCountFontName()) != null) {
                    textStyleV2 = textStyleV2L0;
                    str8 = null;
                    DlsFontV2 dlsFontV2B3 = in.swiggy.android.instamart_widgets.di.b.b0(ratingCountFontName, null);
                    if (dlsFontV2B3 == null || (textStyleV2L0 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B3)) == null) {
                    }
                    if (ratingsPresentationConfig != null) {
                        z3 = z2;
                    } else {
                        z3 = false;
                    }
                    if (StringsKt.T(str4)) {
                        str9 = str8;
                    } else {
                        str9 = str4;
                    }
                    boolean zY = menuItem.y();
                    TextStyleV2 textStyleV3 = textStyleV2L0;
                    int iL = this.f75764e.a(menuItemV2Entity.getData().getRestaurant().mId).L(menuItem);
                    str10 = menuItem.mDescription;
                    if (str10 != null || StringsKt.T(str10)) {
                        z4 = z2;
                    } else {
                        z4 = false;
                    }
                    boolean z7 = !z4;
                    i3 = menuItem.itemLevelDiscount;
                    if (i3 == z2) {
                        menuReorderBuyMoreSaveMoreTag = MenuReorderBuyMoreSaveMoreTag.B1G1;
                    } else if (i3 != 3) {
                        menuReorderBuyMoreSaveMoreTag = MenuReorderBuyMoreSaveMoreTag.NONE;
                    } else {
                        menuReorderBuyMoreSaveMoreTag = MenuReorderBuyMoreSaveMoreTag.B2G1;
                    }
                    iterable = menuItem.newSpecialCategoryTags;
                    if (iterable == null) {
                        iterable = EmptyList.f87280a;
                    }
                    Iterable iterable2 = iterable;
                    MenuReorderBuyMoreSaveMoreTag menuReorderBuyMoreSaveMoreTag2 = menuReorderBuyMoreSaveMoreTag;
                    menuReorderDietaryType2 = menuReorderDietaryType;
                    arrayList = new ArrayList(b0.q(iterable2, 10));
                    it = iterable2.iterator();
                    while (it.hasNext()) {
                        MenuSpecialItemCategoryTags menuSpecialItemCategoryTags = (MenuSpecialItemCategoryTags) it.next();
                        Iterator it3 = it;
                        String text2 = menuSpecialItemCategoryTags.getText();
                        String str19 = str3;
                        TextColor textColorC4 = in.swiggy.android.dlsutils.e.c(menuSpecialItemCategoryTags.getTextColor(), "color_highlight");
                        font = menuSpecialItemCategoryTags.getFont();
                        MenuReorderGradientOrientation menuReorderGradientOrientation2 = menuReorderGradientOrientation;
                        if (font != null || (dlsFontV2B1 = in.swiggy.android.instamart_widgets.di.b.b0(font, DlsFontV2.V2OverlineNeutralMedium)) == null || (textStyleV2L2 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B1)) == null) {
                            textStyleV2L2 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
                        }
                        arrayList.add(new in.swiggy.android.widget.menu.reorder.compose.z(textColorC4, textStyleV2L2, text2));
                        it = it3;
                        menuReorderGradientOrientation = menuReorderGradientOrientation2;
                        str3 = str19;
                    }
                    String str20 = str3;
                    MenuReorderGradientOrientation menuReorderGradientOrientation3 = menuReorderGradientOrientation;
                    List<DishImageBadge> list2 = menuItem.imageBadges;
                    list2.getClass();
                    dishImageBadge = (DishImageBadge) CollectionsKt.firstOrNull(list2);
                    if (dishImageBadge == null) {
                        nVar = null;
                    } else {
                        if (StringsKt.T(dishImageBadge.getImageId())) {
                            dishImageBadge = null;
                        }
                        if (dishImageBadge != null) {
                            String imageId = dishImageBadge.getImageId();
                            width = dishImageBadge.getSize().getWidth();
                            fValueOf = Float.valueOf(width);
                            bottom = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            if (width <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                fValueOf = null;
                            }
                            if (fValueOf != null) {
                                fFloatValue = fValueOf.floatValue();
                            } else {
                                fFloatValue = 0.34862f;
                            }
                            float f2 = fFloatValue;
                            height = dishImageBadge.getSize().getHeight();
                            fValueOf2 = Float.valueOf(height);
                            if (height <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                fValueOf2 = null;
                            }
                            if (fValueOf2 != null) {
                                fFloatValue2 = fValueOf2.floatValue();
                            } else {
                                fFloatValue2 = 1.0f;
                            }
                            float f3 = fFloatValue2;
                            padding = dishImageBadge.getPadding();
                            if (padding != null) {
                                left = padding.getLeft();
                            } else {
                                left = 0.0f;
                            }
                            padding2 = dishImageBadge.getPadding();
                            if (padding2 != null) {
                                top = padding2.getTop();
                            } else {
                                top = 6.0f;
                            }
                            Padding padding4 = dishImageBadge.getPadding();
                            float right = padding4 != null ? padding4.getRight() : 6.0f;
                            padding3 = dishImageBadge.getPadding();
                            if (padding3 != null) {
                                bottom = padding3.getBottom();
                            }
                            nVar = new in.swiggy.android.widget.menu.reorder.compose.n(imageId, f2, f3, left, top, right, bottom);
                        } else {
                            nVar = null;
                        }
                    }
                    str11 = menuItem.offerHeader;
                    if (str11 != null || StringsKt.T(str11)) {
                        menuReorderDietaryType3 = menuReorderDietaryType2;
                        str12 = null;
                    } else {
                        str12 = str11;
                        menuReorderDietaryType3 = menuReorderDietaryType2;
                    }
                    str13 = menuItem.offerSubHeader;
                    if (str13 != null || StringsKt.T(str13)) {
                        str14 = null;
                    } else {
                        str14 = str13;
                    }
                    dVar = (in.swiggy.android.dependencyconfig.d) this.f75768i;
                    if (com.bumptech.glide.d.h0(dVar.a())) {
                        priceComparisonComms2 = menuItem.priceComparisonComms;
                        if (priceComparisonComms2 != null) {
                            data = priceComparisonComms2.getData();
                        } else {
                            data = null;
                        }
                        if (data == null) {
                            data = EmptyList.f87280a;
                        }
                        Iterable iterable3 = data;
                        arrayList3 = new ArrayList(b0.q(iterable3, 10));
                        it2 = iterable3.iterator();
                        while (it2.hasNext()) {
                            PriceComparisonCommsItem priceComparisonCommsItem = (PriceComparisonCommsItem) it2.next();
                            textbox = priceComparisonCommsItem.getTextbox();
                            if (textbox != null) {
                                headerStyling = textbox.getHeaderStyling();
                            } else {
                                headerStyling = null;
                            }
                            assetId = priceComparisonCommsItem.getAssetId();
                            if (assetId == null) {
                                assetId = "";
                            }
                            assetType = priceComparisonCommsItem.getAssetType();
                            Iterator it4 = it2;
                            if (assetType == null) {
                                str15 = r23;
                            } else {
                                str15 = assetType;
                            }
                            ArrayList arrayList4 = arrayList;
                            in.swiggy.android.widget.menu.reorder.compose.n nVar3 = nVar;
                            boolean zK = StringsKt.K(str15, "LOTTIE", true);
                            textbox2 = priceComparisonCommsItem.getTextbox();
                            if (textbox2 != null) {
                                text = textbox2.getText();
                            } else {
                                text = null;
                            }
                            if (text == null) {
                                str16 = r23;
                            } else {
                                str16 = text;
                            }
                            if (headerStyling != null) {
                                textColor = headerStyling.getTextColor();
                            } else {
                                textColor = null;
                            }
                            if (textColor == null) {
                                textColor = r23;
                            }
                            TextColor textColorC5 = in.swiggy.android.dlsutils.e.c(textColor, "text_color_high_emphasis");
                            if (headerStyling != null || (textFontName = headerStyling.getTextFontName()) == null || (dlsFontV2B0 = in.swiggy.android.instamart_widgets.di.b.b0(textFontName, DlsFontV2.V2OverlineNeutralRegular)) == null || (textStyleV2L1 = androidx.camera.core.impl.utils.executor.i.l0(dlsFontV2B0)) == null) {
                                textStyleV2L1 = TextStyleV2.OVERLINE_NEUTRAL_REGULAR;
                            }
                            TextStyleV2 textStyleV4 = textStyleV2L1;
                            if (headerStyling != null) {
                                maxLines = headerStyling.getMaxLines();
                            } else {
                                maxLines = 1;
                            }
                            arrayList3.add(new o(assetId, zK, str16, textColorC5, textStyleV4, maxLines));
                            it2 = it4;
                            arrayList = arrayList4;
                            nVar = nVar3;
                        }
                        arrayList2 = arrayList;
                        nVar2 = nVar;
                        list = arrayList3;
                    } else {
                        arrayList2 = arrayList;
                        nVar2 = nVar;
                        list = EmptyList.f87280a;
                    }
                    List list3 = list;
                    if (com.bumptech.glide.d.h0(dVar.a()) || (priceComparisonComms = menuItem.priceComparisonComms) == null || !priceComparisonComms.getIsAnimationEnabled()) {
                        z5 = false;
                    } else {
                        PriceComparisonComms priceComparisonComms3 = menuItem.priceComparisonComms;
                        List data2 = priceComparisonComms3 != null ? priceComparisonComms3.getData() : null;
                        if (data2 == null) {
                            data2 = EmptyList.f87280a;
                        }
                        if (data2.size() >= 2) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                    }
                    if (com.bumptech.glide.d.h0(dVar.a())) {
                        i4 = in.swiggy.android.apputils.f0.a(iFeatureFlags).f30322a;
                    } else {
                        i4 = 0;
                    }
                    return new in.swiggy.android.widget.menu.reorder.compose.j(str17, str18, strF, strG, strH, menuReorderDietaryType3, str2, str20, zBooleanValue, str6, str7, colors, menuReorderGradientOrientation3, textColorC, textColorC2, textColorC3, textStyleV2, textStyleV3, z3, z6, str9, zY, iL, z7, menuReorderBuyMoreSaveMoreTag2, arrayList2, nVar2, str12, str14, list3, z5, i4, j(menuItemV2Entity, z));
                }
                textStyleV2 = textStyleV2L0;
                str8 = null;
                TextStyleV2 textStyleV2L3 = TextStyleV2.OVERLINE_NEUTRAL_BOLD;
                if (ratingsPresentationConfig != null) {
                    z3 = z2;
                } else {
                    z3 = false;
                }
                if (StringsKt.T(str4)) {
                    str9 = str4;
                } else {
                    str9 = str8;
                }
                boolean zY2 = menuItem.y();
                TextStyleV2 textStyleV5 = textStyleV2L3;
                int iL2 = this.f75764e.a(menuItemV2Entity.getData().getRestaurant().mId).L(menuItem);
                str10 = menuItem.mDescription;
                if (str10 != null) {
                    z4 = z2;
                } else {
                    z4 = z2;
                }
                boolean z8 = !z4;
                i3 = menuItem.itemLevelDiscount;
                if (i3 == z2) {
                    menuReorderBuyMoreSaveMoreTag = MenuReorderBuyMoreSaveMoreTag.B1G1;
                } else if (i3 != 3) {
                    menuReorderBuyMoreSaveMoreTag = MenuReorderBuyMoreSaveMoreTag.NONE;
                } else {
                    menuReorderBuyMoreSaveMoreTag = MenuReorderBuyMoreSaveMoreTag.B2G1;
                }
                iterable = menuItem.newSpecialCategoryTags;
                if (iterable == null) {
                    iterable = EmptyList.f87280a;
                }
                Iterable iterable4 = iterable;
                MenuReorderBuyMoreSaveMoreTag menuReorderBuyMoreSaveMoreTag3 = menuReorderBuyMoreSaveMoreTag;
                menuReorderDietaryType2 = menuReorderDietaryType;
                arrayList = new ArrayList(b0.q(iterable4, 10));
                it = iterable4.iterator();
                while (it.hasNext()) {
                    MenuSpecialItemCategoryTags menuSpecialItemCategoryTags2 = (MenuSpecialItemCategoryTags) it.next();
                    Iterator it5 = it;
                    String text3 = menuSpecialItemCategoryTags2.getText();
                    String str110 = str3;
                    TextColor textColorC6 = in.swiggy.android.dlsutils.e.c(menuSpecialItemCategoryTags2.getTextColor(), "color_highlight");
                    font = menuSpecialItemCategoryTags2.getFont();
                    MenuReorderGradientOrientation menuReorderGradientOrientation4 = menuReorderGradientOrientation;
                    if (font != null) {
                        textStyleV2L2 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
                    } else {
                        textStyleV2L2 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
                    }
                    arrayList.add(new in.swiggy.android.widget.menu.reorder.compose.z(textColorC6, textStyleV2L2, text3));
                    it = it5;
                    menuReorderGradientOrientation = menuReorderGradientOrientation4;
                    str3 = str110;
                }
                String str21 = str3;
                MenuReorderGradientOrientation menuReorderGradientOrientation5 = menuReorderGradientOrientation;
                List<DishImageBadge> list4 = menuItem.imageBadges;
                list4.getClass();
                dishImageBadge = (DishImageBadge) CollectionsKt.firstOrNull(list4);
                if (dishImageBadge == null) {
                    nVar = null;
                } else {
                    if (StringsKt.T(dishImageBadge.getImageId())) {
                        dishImageBadge = null;
                    }
                    if (dishImageBadge != null) {
                        String imageId2 = dishImageBadge.getImageId();
                        width = dishImageBadge.getSize().getWidth();
                        fValueOf = Float.valueOf(width);
                        bottom = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        if (width <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            fValueOf = null;
                        }
                        if (fValueOf != null) {
                            fFloatValue = fValueOf.floatValue();
                        } else {
                            fFloatValue = 0.34862f;
                        }
                        float f4 = fFloatValue;
                        height = dishImageBadge.getSize().getHeight();
                        fValueOf2 = Float.valueOf(height);
                        if (height <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                            fValueOf2 = null;
                        }
                        if (fValueOf2 != null) {
                            fFloatValue2 = fValueOf2.floatValue();
                        } else {
                            fFloatValue2 = 1.0f;
                        }
                        float f5 = fFloatValue2;
                        padding = dishImageBadge.getPadding();
                        if (padding != null) {
                            left = padding.getLeft();
                        } else {
                            left = 0.0f;
                        }
                        padding2 = dishImageBadge.getPadding();
                        if (padding2 != null) {
                            top = padding2.getTop();
                        } else {
                            top = 6.0f;
                        }
                        Padding padding5 = dishImageBadge.getPadding();
                        float right2 = padding5 != null ? padding5.getRight() : 6.0f;
                        padding3 = dishImageBadge.getPadding();
                        if (padding3 != null) {
                            bottom = padding3.getBottom();
                        }
                        nVar = new in.swiggy.android.widget.menu.reorder.compose.n(imageId2, f4, f5, left, top, right2, bottom);
                    } else {
                        nVar = null;
                    }
                }
                str11 = menuItem.offerHeader;
                if (str11 != null) {
                    menuReorderDietaryType3 = menuReorderDietaryType2;
                    str12 = null;
                } else {
                    menuReorderDietaryType3 = menuReorderDietaryType2;
                    str12 = null;
                }
                str13 = menuItem.offerSubHeader;
                if (str13 != null) {
                    str14 = null;
                } else {
                    str14 = null;
                }
                dVar = (in.swiggy.android.dependencyconfig.d) this.f75768i;
                if (com.bumptech.glide.d.h0(dVar.a())) {
                    priceComparisonComms2 = menuItem.priceComparisonComms;
                    if (priceComparisonComms2 != null) {
                        data = priceComparisonComms2.getData();
                    } else {
                        data = null;
                    }
                    if (data == null) {
                        data = EmptyList.f87280a;
                    }
                    Iterable iterable5 = data;
                    arrayList3 = new ArrayList(b0.q(iterable5, 10));
                    it2 = iterable5.iterator();
                    while (it2.hasNext()) {
                        PriceComparisonCommsItem priceComparisonCommsItem2 = (PriceComparisonCommsItem) it2.next();
                        textbox = priceComparisonCommsItem2.getTextbox();
                        if (textbox != null) {
                            headerStyling = textbox.getHeaderStyling();
                        } else {
                            headerStyling = null;
                        }
                        assetId = priceComparisonCommsItem2.getAssetId();
                        if (assetId == null) {
                            assetId = "";
                        }
                        assetType = priceComparisonCommsItem2.getAssetType();
                        Iterator it6 = it2;
                        if (assetType == null) {
                            str15 = r23;
                        } else {
                            str15 = assetType;
                        }
                        ArrayList arrayList5 = arrayList;
                        in.swiggy.android.widget.menu.reorder.compose.n nVar4 = nVar;
                        boolean zK2 = StringsKt.K(str15, "LOTTIE", true);
                        textbox2 = priceComparisonCommsItem2.getTextbox();
                        if (textbox2 != null) {
                            text = textbox2.getText();
                        } else {
                            text = null;
                        }
                        if (text == null) {
                            str16 = r23;
                        } else {
                            str16 = text;
                        }
                        if (headerStyling != null) {
                            textColor = headerStyling.getTextColor();
                        } else {
                            textColor = null;
                        }
                        if (textColor == null) {
                            textColor = r23;
                        }
                        TextColor textColorC7 = in.swiggy.android.dlsutils.e.c(textColor, "text_color_high_emphasis");
                        if (headerStyling != null) {
                            textStyleV2L1 = TextStyleV2.OVERLINE_NEUTRAL_REGULAR;
                        } else {
                            textStyleV2L1 = TextStyleV2.OVERLINE_NEUTRAL_REGULAR;
                        }
                        TextStyleV2 textStyleV6 = textStyleV2L1;
                        if (headerStyling != null) {
                            maxLines = headerStyling.getMaxLines();
                        } else {
                            maxLines = 1;
                        }
                        arrayList3.add(new o(assetId, zK2, str16, textColorC7, textStyleV6, maxLines));
                        it2 = it6;
                        arrayList = arrayList5;
                        nVar = nVar4;
                    }
                    arrayList2 = arrayList;
                    nVar2 = nVar;
                    list = arrayList3;
                } else {
                    arrayList2 = arrayList;
                    nVar2 = nVar;
                    list = EmptyList.f87280a;
                }
                List list5 = list;
                if (com.bumptech.glide.d.h0(dVar.a())) {
                    z5 = false;
                } else {
                    z5 = false;
                }
                if (com.bumptech.glide.d.h0(dVar.a())) {
                    i4 = in.swiggy.android.apputils.f0.a(iFeatureFlags).f30322a;
                } else {
                    i4 = 0;
                }
                return new in.swiggy.android.widget.menu.reorder.compose.j(str17, str18, strF, strG, strH, menuReorderDietaryType3, str2, str21, zBooleanValue, str6, str7, colors, menuReorderGradientOrientation5, textColorC, textColorC2, textColorC3, textStyleV2, textStyleV5, z3, z6, str9, zY2, iL2, z8, menuReorderBuyMoreSaveMoreTag3, arrayList2, nVar2, str12, str14, list5, z5, i4, j(menuItemV2Entity, z));
            }
            ratingsPresentationConfig = ratingsPresentationConfig2;
            textStyleV2L0 = TextStyleV2.OVERLINE_NEUTRAL_BOLD;
            if (ratingsPresentationConfig == null) {
                textStyleV2 = textStyleV2L0;
                str8 = null;
                TextStyleV2 textStyleV2L4 = TextStyleV2.OVERLINE_NEUTRAL_BOLD;
            } else {
                textStyleV2 = textStyleV2L0;
                str8 = null;
                TextStyleV2 textStyleV2L5 = TextStyleV2.OVERLINE_NEUTRAL_BOLD;
            }
            if (ratingsPresentationConfig != null) {
                z3 = z2;
            } else {
                z3 = false;
            }
            if (StringsKt.T(str4)) {
                str9 = str4;
            } else {
                str9 = str8;
            }
            boolean zY3 = menuItem.y();
            TextStyleV2 textStyleV7 = textStyleV2L5;
            int iL3 = this.f75764e.a(menuItemV2Entity.getData().getRestaurant().mId).L(menuItem);
            str10 = menuItem.mDescription;
            if (str10 != null) {
                z4 = z2;
            } else {
                z4 = z2;
            }
            boolean z9 = !z4;
            i3 = menuItem.itemLevelDiscount;
            if (i3 == z2) {
                menuReorderBuyMoreSaveMoreTag = MenuReorderBuyMoreSaveMoreTag.B1G1;
            } else if (i3 != 3) {
                menuReorderBuyMoreSaveMoreTag = MenuReorderBuyMoreSaveMoreTag.NONE;
            } else {
                menuReorderBuyMoreSaveMoreTag = MenuReorderBuyMoreSaveMoreTag.B2G1;
            }
            iterable = menuItem.newSpecialCategoryTags;
            if (iterable == null) {
                iterable = EmptyList.f87280a;
            }
            Iterable iterable6 = iterable;
            MenuReorderBuyMoreSaveMoreTag menuReorderBuyMoreSaveMoreTag4 = menuReorderBuyMoreSaveMoreTag;
            menuReorderDietaryType2 = menuReorderDietaryType;
            arrayList = new ArrayList(b0.q(iterable6, 10));
            it = iterable6.iterator();
            while (it.hasNext()) {
                MenuSpecialItemCategoryTags menuSpecialItemCategoryTags3 = (MenuSpecialItemCategoryTags) it.next();
                Iterator it7 = it;
                String text4 = menuSpecialItemCategoryTags3.getText();
                String str111 = str3;
                TextColor textColorC8 = in.swiggy.android.dlsutils.e.c(menuSpecialItemCategoryTags3.getTextColor(), "color_highlight");
                font = menuSpecialItemCategoryTags3.getFont();
                MenuReorderGradientOrientation menuReorderGradientOrientation6 = menuReorderGradientOrientation;
                if (font != null) {
                    textStyleV2L2 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
                } else {
                    textStyleV2L2 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
                }
                arrayList.add(new in.swiggy.android.widget.menu.reorder.compose.z(textColorC8, textStyleV2L2, text4));
                it = it7;
                menuReorderGradientOrientation = menuReorderGradientOrientation6;
                str3 = str111;
            }
            String str22 = str3;
            MenuReorderGradientOrientation menuReorderGradientOrientation7 = menuReorderGradientOrientation;
            List<DishImageBadge> list6 = menuItem.imageBadges;
            list6.getClass();
            dishImageBadge = (DishImageBadge) CollectionsKt.firstOrNull(list6);
            if (dishImageBadge == null) {
                nVar = null;
            } else {
                if (StringsKt.T(dishImageBadge.getImageId())) {
                    dishImageBadge = null;
                }
                if (dishImageBadge != null) {
                    String imageId3 = dishImageBadge.getImageId();
                    width = dishImageBadge.getSize().getWidth();
                    fValueOf = Float.valueOf(width);
                    bottom = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    if (width <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        fValueOf = null;
                    }
                    if (fValueOf != null) {
                        fFloatValue = fValueOf.floatValue();
                    } else {
                        fFloatValue = 0.34862f;
                    }
                    float f6 = fFloatValue;
                    height = dishImageBadge.getSize().getHeight();
                    fValueOf2 = Float.valueOf(height);
                    if (height <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        fValueOf2 = null;
                    }
                    if (fValueOf2 != null) {
                        fFloatValue2 = fValueOf2.floatValue();
                    } else {
                        fFloatValue2 = 1.0f;
                    }
                    float f7 = fFloatValue2;
                    padding = dishImageBadge.getPadding();
                    if (padding != null) {
                        left = padding.getLeft();
                    } else {
                        left = 0.0f;
                    }
                    padding2 = dishImageBadge.getPadding();
                    if (padding2 != null) {
                        top = padding2.getTop();
                    } else {
                        top = 6.0f;
                    }
                    Padding padding6 = dishImageBadge.getPadding();
                    float right3 = padding6 != null ? padding6.getRight() : 6.0f;
                    padding3 = dishImageBadge.getPadding();
                    if (padding3 != null) {
                        bottom = padding3.getBottom();
                    }
                    nVar = new in.swiggy.android.widget.menu.reorder.compose.n(imageId3, f6, f7, left, top, right3, bottom);
                } else {
                    nVar = null;
                }
            }
            str11 = menuItem.offerHeader;
            if (str11 != null) {
                menuReorderDietaryType3 = menuReorderDietaryType2;
                str12 = null;
            } else {
                menuReorderDietaryType3 = menuReorderDietaryType2;
                str12 = null;
            }
            str13 = menuItem.offerSubHeader;
            if (str13 != null) {
                str14 = null;
            } else {
                str14 = null;
            }
            dVar = (in.swiggy.android.dependencyconfig.d) this.f75768i;
            if (com.bumptech.glide.d.h0(dVar.a())) {
                priceComparisonComms2 = menuItem.priceComparisonComms;
                if (priceComparisonComms2 != null) {
                    data = priceComparisonComms2.getData();
                } else {
                    data = null;
                }
                if (data == null) {
                    data = EmptyList.f87280a;
                }
                Iterable iterable7 = data;
                arrayList3 = new ArrayList(b0.q(iterable7, 10));
                it2 = iterable7.iterator();
                while (it2.hasNext()) {
                    PriceComparisonCommsItem priceComparisonCommsItem3 = (PriceComparisonCommsItem) it2.next();
                    textbox = priceComparisonCommsItem3.getTextbox();
                    if (textbox != null) {
                        headerStyling = textbox.getHeaderStyling();
                    } else {
                        headerStyling = null;
                    }
                    assetId = priceComparisonCommsItem3.getAssetId();
                    if (assetId == null) {
                        assetId = "";
                    }
                    assetType = priceComparisonCommsItem3.getAssetType();
                    Iterator it8 = it2;
                    if (assetType == null) {
                        str15 = r23;
                    } else {
                        str15 = assetType;
                    }
                    ArrayList arrayList6 = arrayList;
                    in.swiggy.android.widget.menu.reorder.compose.n nVar5 = nVar;
                    boolean zK3 = StringsKt.K(str15, "LOTTIE", true);
                    textbox2 = priceComparisonCommsItem3.getTextbox();
                    if (textbox2 != null) {
                        text = textbox2.getText();
                    } else {
                        text = null;
                    }
                    if (text == null) {
                        str16 = r23;
                    } else {
                        str16 = text;
                    }
                    if (headerStyling != null) {
                        textColor = headerStyling.getTextColor();
                    } else {
                        textColor = null;
                    }
                    if (textColor == null) {
                        textColor = r23;
                    }
                    TextColor textColorC9 = in.swiggy.android.dlsutils.e.c(textColor, "text_color_high_emphasis");
                    if (headerStyling != null) {
                        textStyleV2L1 = TextStyleV2.OVERLINE_NEUTRAL_REGULAR;
                    } else {
                        textStyleV2L1 = TextStyleV2.OVERLINE_NEUTRAL_REGULAR;
                    }
                    TextStyleV2 textStyleV8 = textStyleV2L1;
                    if (headerStyling != null) {
                        maxLines = headerStyling.getMaxLines();
                    } else {
                        maxLines = 1;
                    }
                    arrayList3.add(new o(assetId, zK3, str16, textColorC9, textStyleV8, maxLines));
                    it2 = it8;
                    arrayList = arrayList6;
                    nVar = nVar5;
                }
                arrayList2 = arrayList;
                nVar2 = nVar;
                list = arrayList3;
            } else {
                arrayList2 = arrayList;
                nVar2 = nVar;
                list = EmptyList.f87280a;
            }
            List list7 = list;
            if (com.bumptech.glide.d.h0(dVar.a())) {
                z5 = false;
            } else {
                z5 = false;
            }
            if (com.bumptech.glide.d.h0(dVar.a())) {
                i4 = in.swiggy.android.apputils.f0.a(iFeatureFlags).f30322a;
            } else {
                i4 = 0;
            }
            return new in.swiggy.android.widget.menu.reorder.compose.j(str17, str18, strF, strG, strH, menuReorderDietaryType3, str2, str22, zBooleanValue, str6, str7, colors, menuReorderGradientOrientation7, textColorC, textColorC2, textColorC3, textStyleV2, textStyleV7, z3, z6, str9, zY3, iL3, z9, menuReorderBuyMoreSaveMoreTag4, arrayList2, nVar2, str12, str14, list7, z5, i4, j(menuItemV2Entity, z));
        }
        z2 = true;
        menuReorderDietaryType = MenuReorderDietaryType.NONE;
        str = menuItem.mImagePath;
        if (str != null) {
            str2 = null;
        } else {
            str2 = null;
        }
        str3 = menuItem.boltImageId;
        if (str3 != null) {
            str3 = null;
        } else {
            str3 = null;
        }
        Boolean bool2 = menuItem.isBestSeller;
        bool2.getClass();
        boolean zBooleanValue2 = bool2.booleanValue();
        str4 = strM;
        str5 = menuItem.rating;
        if (str5 != null) {
            str6 = null;
        } else {
            str6 = null;
        }
        str7 = menuItem.ratingCountV2;
        if (str7 != null) {
            str7 = null;
        } else {
            str7 = null;
        }
        if (bgGradient != null) {
            colors = bgGradient.getColors();
        } else {
            colors = null;
        }
        if (colors == null) {
            colors = EmptyList.f87280a;
        }
        if (bgGradient != null) {
            gradientDirection = bgGradient.getGradientDirection();
        } else {
            gradientDirection = null;
        }
        if (gradientDirection == null) {
            i2 = -1;
        } else {
            i2 = c.f75760a[gradientDirection.ordinal()];
        }
        switch (i2) {
            case 1:
                menuReorderGradientOrientation = MenuReorderGradientOrientation.RIGHT_LEFT;
                break;
            case 2:
                menuReorderGradientOrientation = MenuReorderGradientOrientation.TOP_BOTTOM;
                break;
            case 3:
                menuReorderGradientOrientation = MenuReorderGradientOrientation.BOTTOM_TOP;
                break;
            case 4:
                menuReorderGradientOrientation = MenuReorderGradientOrientation.TOP_LEFT_BOTTOM_RIGHT;
                break;
            case 5:
                menuReorderGradientOrientation = MenuReorderGradientOrientation.TOP_RIGHT_BOTTOM_LEFT;
                break;
            case 6:
                menuReorderGradientOrientation = MenuReorderGradientOrientation.BOTTOM_RIGHT_TOP_LEFT;
                break;
            case 7:
                menuReorderGradientOrientation = MenuReorderGradientOrientation.BOTTOM_LEFT_TOP_RIGHT;
                break;
            default:
                menuReorderGradientOrientation = MenuReorderGradientOrientation.LEFT_RIGHT;
                break;
        }
        if (ratingsPresentationConfig2 != null) {
            ratingIconColor = ratingsPresentationConfig2.getRatingIconColor();
        } else {
            ratingIconColor = null;
        }
        TextColor textColorC10 = in.swiggy.android.dlsutils.e.c(ratingIconColor, "color_positive");
        if (ratingsPresentationConfig2 != null) {
            ratingTextColor = ratingsPresentationConfig2.getRatingTextColor();
        } else {
            ratingTextColor = null;
        }
        TextColor textColorC11 = in.swiggy.android.dlsutils.e.c(ratingTextColor, "text_color_high_emphasis");
        if (ratingsPresentationConfig2 != null) {
            ratingCountTextColor = ratingsPresentationConfig2.getRatingCountTextColor();
        } else {
            ratingCountTextColor = null;
        }
        TextColor textColorC12 = in.swiggy.android.dlsutils.e.c(ratingCountTextColor, "text_color_high_emphasis");
        if (ratingsPresentationConfig2 != null) {
            ratingFontName = ratingsPresentationConfig2.getRatingFontName();
            ratingsPresentationConfig = ratingsPresentationConfig2;
            if (ratingFontName != null) {
            }
            if (ratingsPresentationConfig == null) {
                textStyleV2 = textStyleV2L0;
                str8 = null;
                TextStyleV2 textStyleV2L6 = TextStyleV2.OVERLINE_NEUTRAL_BOLD;
            } else {
                textStyleV2 = textStyleV2L0;
                str8 = null;
                TextStyleV2 textStyleV2L7 = TextStyleV2.OVERLINE_NEUTRAL_BOLD;
            }
            if (ratingsPresentationConfig != null) {
                z3 = z2;
            } else {
                z3 = false;
            }
            if (StringsKt.T(str4)) {
                str9 = str4;
            } else {
                str9 = str8;
            }
            boolean zY4 = menuItem.y();
            TextStyleV2 textStyleV9 = textStyleV2L7;
            int iL4 = this.f75764e.a(menuItemV2Entity.getData().getRestaurant().mId).L(menuItem);
            str10 = menuItem.mDescription;
            if (str10 != null) {
                z4 = z2;
            } else {
                z4 = z2;
            }
            boolean z10 = !z4;
            i3 = menuItem.itemLevelDiscount;
            if (i3 == z2) {
                menuReorderBuyMoreSaveMoreTag = MenuReorderBuyMoreSaveMoreTag.B1G1;
            } else if (i3 != 3) {
                menuReorderBuyMoreSaveMoreTag = MenuReorderBuyMoreSaveMoreTag.NONE;
            } else {
                menuReorderBuyMoreSaveMoreTag = MenuReorderBuyMoreSaveMoreTag.B2G1;
            }
            iterable = menuItem.newSpecialCategoryTags;
            if (iterable == null) {
                iterable = EmptyList.f87280a;
            }
            Iterable iterable8 = iterable;
            MenuReorderBuyMoreSaveMoreTag menuReorderBuyMoreSaveMoreTag5 = menuReorderBuyMoreSaveMoreTag;
            menuReorderDietaryType2 = menuReorderDietaryType;
            arrayList = new ArrayList(b0.q(iterable8, 10));
            it = iterable8.iterator();
            while (it.hasNext()) {
                MenuSpecialItemCategoryTags menuSpecialItemCategoryTags4 = (MenuSpecialItemCategoryTags) it.next();
                Iterator it9 = it;
                String text5 = menuSpecialItemCategoryTags4.getText();
                String str112 = str3;
                TextColor textColorC13 = in.swiggy.android.dlsutils.e.c(menuSpecialItemCategoryTags4.getTextColor(), "color_highlight");
                font = menuSpecialItemCategoryTags4.getFont();
                MenuReorderGradientOrientation menuReorderGradientOrientation8 = menuReorderGradientOrientation;
                if (font != null) {
                    textStyleV2L2 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
                } else {
                    textStyleV2L2 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
                }
                arrayList.add(new in.swiggy.android.widget.menu.reorder.compose.z(textColorC13, textStyleV2L2, text5));
                it = it9;
                menuReorderGradientOrientation = menuReorderGradientOrientation8;
                str3 = str112;
            }
            String str23 = str3;
            MenuReorderGradientOrientation menuReorderGradientOrientation9 = menuReorderGradientOrientation;
            List<DishImageBadge> list8 = menuItem.imageBadges;
            list8.getClass();
            dishImageBadge = (DishImageBadge) CollectionsKt.firstOrNull(list8);
            if (dishImageBadge == null) {
                nVar = null;
            } else {
                if (StringsKt.T(dishImageBadge.getImageId())) {
                    dishImageBadge = null;
                }
                if (dishImageBadge != null) {
                    String imageId4 = dishImageBadge.getImageId();
                    width = dishImageBadge.getSize().getWidth();
                    fValueOf = Float.valueOf(width);
                    bottom = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    if (width <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        fValueOf = null;
                    }
                    if (fValueOf != null) {
                        fFloatValue = fValueOf.floatValue();
                    } else {
                        fFloatValue = 0.34862f;
                    }
                    float f8 = fFloatValue;
                    height = dishImageBadge.getSize().getHeight();
                    fValueOf2 = Float.valueOf(height);
                    if (height <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        fValueOf2 = null;
                    }
                    if (fValueOf2 != null) {
                        fFloatValue2 = fValueOf2.floatValue();
                    } else {
                        fFloatValue2 = 1.0f;
                    }
                    float f9 = fFloatValue2;
                    padding = dishImageBadge.getPadding();
                    if (padding != null) {
                        left = padding.getLeft();
                    } else {
                        left = 0.0f;
                    }
                    padding2 = dishImageBadge.getPadding();
                    if (padding2 != null) {
                        top = padding2.getTop();
                    } else {
                        top = 6.0f;
                    }
                    Padding padding7 = dishImageBadge.getPadding();
                    float right4 = padding7 != null ? padding7.getRight() : 6.0f;
                    padding3 = dishImageBadge.getPadding();
                    if (padding3 != null) {
                        bottom = padding3.getBottom();
                    }
                    nVar = new in.swiggy.android.widget.menu.reorder.compose.n(imageId4, f8, f9, left, top, right4, bottom);
                } else {
                    nVar = null;
                }
            }
            str11 = menuItem.offerHeader;
            if (str11 != null) {
                menuReorderDietaryType3 = menuReorderDietaryType2;
                str12 = null;
            } else {
                menuReorderDietaryType3 = menuReorderDietaryType2;
                str12 = null;
            }
            str13 = menuItem.offerSubHeader;
            if (str13 != null) {
                str14 = null;
            } else {
                str14 = null;
            }
            dVar = (in.swiggy.android.dependencyconfig.d) this.f75768i;
            if (com.bumptech.glide.d.h0(dVar.a())) {
                priceComparisonComms2 = menuItem.priceComparisonComms;
                if (priceComparisonComms2 != null) {
                    data = priceComparisonComms2.getData();
                } else {
                    data = null;
                }
                if (data == null) {
                    data = EmptyList.f87280a;
                }
                Iterable iterable9 = data;
                arrayList3 = new ArrayList(b0.q(iterable9, 10));
                it2 = iterable9.iterator();
                while (it2.hasNext()) {
                    PriceComparisonCommsItem priceComparisonCommsItem4 = (PriceComparisonCommsItem) it2.next();
                    textbox = priceComparisonCommsItem4.getTextbox();
                    if (textbox != null) {
                        headerStyling = textbox.getHeaderStyling();
                    } else {
                        headerStyling = null;
                    }
                    assetId = priceComparisonCommsItem4.getAssetId();
                    if (assetId == null) {
                        assetId = "";
                    }
                    assetType = priceComparisonCommsItem4.getAssetType();
                    Iterator it10 = it2;
                    if (assetType == null) {
                        str15 = r23;
                    } else {
                        str15 = assetType;
                    }
                    ArrayList arrayList7 = arrayList;
                    in.swiggy.android.widget.menu.reorder.compose.n nVar6 = nVar;
                    boolean zK4 = StringsKt.K(str15, "LOTTIE", true);
                    textbox2 = priceComparisonCommsItem4.getTextbox();
                    if (textbox2 != null) {
                        text = textbox2.getText();
                    } else {
                        text = null;
                    }
                    if (text == null) {
                        str16 = r23;
                    } else {
                        str16 = text;
                    }
                    if (headerStyling != null) {
                        textColor = headerStyling.getTextColor();
                    } else {
                        textColor = null;
                    }
                    if (textColor == null) {
                        textColor = r23;
                    }
                    TextColor textColorC14 = in.swiggy.android.dlsutils.e.c(textColor, "text_color_high_emphasis");
                    if (headerStyling != null) {
                        textStyleV2L1 = TextStyleV2.OVERLINE_NEUTRAL_REGULAR;
                    } else {
                        textStyleV2L1 = TextStyleV2.OVERLINE_NEUTRAL_REGULAR;
                    }
                    TextStyleV2 textStyleV10 = textStyleV2L1;
                    if (headerStyling != null) {
                        maxLines = headerStyling.getMaxLines();
                    } else {
                        maxLines = 1;
                    }
                    arrayList3.add(new o(assetId, zK4, str16, textColorC14, textStyleV10, maxLines));
                    it2 = it10;
                    arrayList = arrayList7;
                    nVar = nVar6;
                }
                arrayList2 = arrayList;
                nVar2 = nVar;
                list = arrayList3;
            } else {
                arrayList2 = arrayList;
                nVar2 = nVar;
                list = EmptyList.f87280a;
            }
            List list9 = list;
            if (com.bumptech.glide.d.h0(dVar.a())) {
                z5 = false;
            } else {
                z5 = false;
            }
            if (com.bumptech.glide.d.h0(dVar.a())) {
                i4 = in.swiggy.android.apputils.f0.a(iFeatureFlags).f30322a;
            } else {
                i4 = 0;
            }
            return new in.swiggy.android.widget.menu.reorder.compose.j(str17, str18, strF, strG, strH, menuReorderDietaryType3, str2, str23, zBooleanValue2, str6, str7, colors, menuReorderGradientOrientation9, textColorC10, textColorC11, textColorC12, textStyleV2, textStyleV9, z3, z6, str9, zY4, iL4, z10, menuReorderBuyMoreSaveMoreTag5, arrayList2, nVar2, str12, str14, list9, z5, i4, j(menuItemV2Entity, z));
        }
        ratingsPresentationConfig = ratingsPresentationConfig2;
        textStyleV2L0 = TextStyleV2.OVERLINE_NEUTRAL_BOLD;
        if (ratingsPresentationConfig == null) {
            textStyleV2 = textStyleV2L0;
            str8 = null;
            TextStyleV2 textStyleV2L8 = TextStyleV2.OVERLINE_NEUTRAL_BOLD;
        } else {
            textStyleV2 = textStyleV2L0;
            str8 = null;
            TextStyleV2 textStyleV2L9 = TextStyleV2.OVERLINE_NEUTRAL_BOLD;
        }
        if (ratingsPresentationConfig != null) {
            z3 = z2;
        } else {
            z3 = false;
        }
        if (StringsKt.T(str4)) {
            str9 = str4;
        } else {
            str9 = str8;
        }
        boolean zY5 = menuItem.y();
        TextStyleV2 textStyleV11 = textStyleV2L9;
        int iL5 = this.f75764e.a(menuItemV2Entity.getData().getRestaurant().mId).L(menuItem);
        str10 = menuItem.mDescription;
        if (str10 != null) {
            z4 = z2;
        } else {
            z4 = z2;
        }
        boolean z11 = !z4;
        i3 = menuItem.itemLevelDiscount;
        if (i3 == z2) {
            menuReorderBuyMoreSaveMoreTag = MenuReorderBuyMoreSaveMoreTag.B1G1;
        } else if (i3 != 3) {
            menuReorderBuyMoreSaveMoreTag = MenuReorderBuyMoreSaveMoreTag.NONE;
        } else {
            menuReorderBuyMoreSaveMoreTag = MenuReorderBuyMoreSaveMoreTag.B2G1;
        }
        iterable = menuItem.newSpecialCategoryTags;
        if (iterable == null) {
            iterable = EmptyList.f87280a;
        }
        Iterable iterable10 = iterable;
        MenuReorderBuyMoreSaveMoreTag menuReorderBuyMoreSaveMoreTag6 = menuReorderBuyMoreSaveMoreTag;
        menuReorderDietaryType2 = menuReorderDietaryType;
        arrayList = new ArrayList(b0.q(iterable10, 10));
        it = iterable10.iterator();
        while (it.hasNext()) {
            MenuSpecialItemCategoryTags menuSpecialItemCategoryTags5 = (MenuSpecialItemCategoryTags) it.next();
            Iterator it11 = it;
            String text6 = menuSpecialItemCategoryTags5.getText();
            String str113 = str3;
            TextColor textColorC15 = in.swiggy.android.dlsutils.e.c(menuSpecialItemCategoryTags5.getTextColor(), "color_highlight");
            font = menuSpecialItemCategoryTags5.getFont();
            MenuReorderGradientOrientation menuReorderGradientOrientation10 = menuReorderGradientOrientation;
            if (font != null) {
                textStyleV2L2 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
            } else {
                textStyleV2L2 = TextStyleV2.OVERLINE_NEUTRAL_MEDIUM;
            }
            arrayList.add(new in.swiggy.android.widget.menu.reorder.compose.z(textColorC15, textStyleV2L2, text6));
            it = it11;
            menuReorderGradientOrientation = menuReorderGradientOrientation10;
            str3 = str113;
        }
        String str24 = str3;
        MenuReorderGradientOrientation menuReorderGradientOrientation11 = menuReorderGradientOrientation;
        List<DishImageBadge> list10 = menuItem.imageBadges;
        list10.getClass();
        dishImageBadge = (DishImageBadge) CollectionsKt.firstOrNull(list10);
        if (dishImageBadge == null) {
            nVar = null;
        } else {
            if (StringsKt.T(dishImageBadge.getImageId())) {
                dishImageBadge = null;
            }
            if (dishImageBadge != null) {
                String imageId5 = dishImageBadge.getImageId();
                width = dishImageBadge.getSize().getWidth();
                fValueOf = Float.valueOf(width);
                bottom = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                if (width <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    fValueOf = null;
                }
                if (fValueOf != null) {
                    fFloatValue = fValueOf.floatValue();
                } else {
                    fFloatValue = 0.34862f;
                }
                float f10 = fFloatValue;
                height = dishImageBadge.getSize().getHeight();
                fValueOf2 = Float.valueOf(height);
                if (height <= in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    fValueOf2 = null;
                }
                if (fValueOf2 != null) {
                    fFloatValue2 = fValueOf2.floatValue();
                } else {
                    fFloatValue2 = 1.0f;
                }
                float f11 = fFloatValue2;
                padding = dishImageBadge.getPadding();
                if (padding != null) {
                    left = padding.getLeft();
                } else {
                    left = 0.0f;
                }
                padding2 = dishImageBadge.getPadding();
                if (padding2 != null) {
                    top = padding2.getTop();
                } else {
                    top = 6.0f;
                }
                Padding padding8 = dishImageBadge.getPadding();
                float right5 = padding8 != null ? padding8.getRight() : 6.0f;
                padding3 = dishImageBadge.getPadding();
                if (padding3 != null) {
                    bottom = padding3.getBottom();
                }
                nVar = new in.swiggy.android.widget.menu.reorder.compose.n(imageId5, f10, f11, left, top, right5, bottom);
            } else {
                nVar = null;
            }
        }
        str11 = menuItem.offerHeader;
        if (str11 != null) {
            menuReorderDietaryType3 = menuReorderDietaryType2;
            str12 = null;
        } else {
            menuReorderDietaryType3 = menuReorderDietaryType2;
            str12 = null;
        }
        str13 = menuItem.offerSubHeader;
        if (str13 != null) {
            str14 = null;
        } else {
            str14 = null;
        }
        dVar = (in.swiggy.android.dependencyconfig.d) this.f75768i;
        if (com.bumptech.glide.d.h0(dVar.a())) {
            priceComparisonComms2 = menuItem.priceComparisonComms;
            if (priceComparisonComms2 != null) {
                data = priceComparisonComms2.getData();
            } else {
                data = null;
            }
            if (data == null) {
                data = EmptyList.f87280a;
            }
            Iterable iterable11 = data;
            arrayList3 = new ArrayList(b0.q(iterable11, 10));
            it2 = iterable11.iterator();
            while (it2.hasNext()) {
                PriceComparisonCommsItem priceComparisonCommsItem5 = (PriceComparisonCommsItem) it2.next();
                textbox = priceComparisonCommsItem5.getTextbox();
                if (textbox != null) {
                    headerStyling = textbox.getHeaderStyling();
                } else {
                    headerStyling = null;
                }
                assetId = priceComparisonCommsItem5.getAssetId();
                if (assetId == null) {
                    assetId = "";
                }
                assetType = priceComparisonCommsItem5.getAssetType();
                Iterator it12 = it2;
                if (assetType == null) {
                    str15 = r23;
                } else {
                    str15 = assetType;
                }
                ArrayList arrayList8 = arrayList;
                in.swiggy.android.widget.menu.reorder.compose.n nVar7 = nVar;
                boolean zK5 = StringsKt.K(str15, "LOTTIE", true);
                textbox2 = priceComparisonCommsItem5.getTextbox();
                if (textbox2 != null) {
                    text = textbox2.getText();
                } else {
                    text = null;
                }
                if (text == null) {
                    str16 = r23;
                } else {
                    str16 = text;
                }
                if (headerStyling != null) {
                    textColor = headerStyling.getTextColor();
                } else {
                    textColor = null;
                }
                if (textColor == null) {
                    textColor = r23;
                }
                TextColor textColorC16 = in.swiggy.android.dlsutils.e.c(textColor, "text_color_high_emphasis");
                if (headerStyling != null) {
                    textStyleV2L1 = TextStyleV2.OVERLINE_NEUTRAL_REGULAR;
                } else {
                    textStyleV2L1 = TextStyleV2.OVERLINE_NEUTRAL_REGULAR;
                }
                TextStyleV2 textStyleV12 = textStyleV2L1;
                if (headerStyling != null) {
                    maxLines = headerStyling.getMaxLines();
                } else {
                    maxLines = 1;
                }
                arrayList3.add(new o(assetId, zK5, str16, textColorC16, textStyleV12, maxLines));
                it2 = it12;
                arrayList = arrayList8;
                nVar = nVar7;
            }
            arrayList2 = arrayList;
            nVar2 = nVar;
            list = arrayList3;
        } else {
            arrayList2 = arrayList;
            nVar2 = nVar;
            list = EmptyList.f87280a;
        }
        List list11 = list;
        if (com.bumptech.glide.d.h0(dVar.a())) {
            z5 = false;
        } else {
            z5 = false;
        }
        if (com.bumptech.glide.d.h0(dVar.a())) {
            i4 = in.swiggy.android.apputils.f0.a(iFeatureFlags).f30322a;
        } else {
            i4 = 0;
        }
        return new in.swiggy.android.widget.menu.reorder.compose.j(str17, str18, strF, strG, strH, menuReorderDietaryType3, str2, str24, zBooleanValue2, str6, str7, colors, menuReorderGradientOrientation11, textColorC10, textColorC11, textColorC12, textStyleV2, textStyleV11, z3, z6, str9, zY5, iL5, z11, menuReorderBuyMoreSaveMoreTag6, arrayList2, nVar2, str12, str14, list11, z5, i4, j(menuItemV2Entity, z));
    }

    public final in.swiggy.android.widget.menu.reorder.compose.b0 j(MenuItemV2Entity menuItemV2Entity, boolean z) {
        if (!z) {
            return null;
        }
        in.swiggy.dls.componentkit.srp.d dVarY = in.swiggy.android.dish.dishviewmodels.h0.y(menuItemV2Entity.getData().getRestaurant(), menuItemV2Entity.getData().getMenuItem(), f(menuItemV2Entity), this.f75771l, this.f75766g, false);
        if (dVarY == null) {
            return null;
        }
        String str = dVarY.f82102e;
        boolean z2 = dVarY.f82105h;
        String str2 = z2 ? dVarY.f82104g : dVarY.f82103f;
        TextColor textColor = dVarY.f82099a;
        int i2 = dVarY.f82100c;
        k kVar = this.f75767h;
        return new in.swiggy.android.widget.menu.reorder.compose.b0(str, str2, z2, textColor, kVar.a(i2), kVar.a(dVarY.f82101d), ((in.swiggy.android.repositories.saveablecontexts.f) this.f75766g).Q().booleanValue());
    }
}
