package in.swiggy.android.mxn.relevance;

import android.util.ArrayMap;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.swiggy.presentation.food.v2.PageType;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mxn.bindingadapters.x;
import in.swiggy.android.mxn.grid.nativemxn.i;
import in.swiggy.android.mxn.n;
import in.swiggy.android.perfmetrics.l;
import in.swiggy.android.repositories.cart.services.CartServiceProviderExtensionsKt;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.relevance.model.Relevance;
import in.swiggy.android.tejas.commons.feature.listing.relevance.model.RelevanceType;
import in.swiggy.android.tejas.commons.listing.grid.model.CardGrid;
import in.swiggy.android.tejas.commons.listing.grid.model.GridDishFirstSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridSimilarRestaurantSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.HeaderStyling;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetType;
import in.swiggy.android.tejas.commons.model.LabelFont;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.e;
import in.swiggy.koordinates.compass.core.dataModels.j;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import io.reactivex.schedulers.f;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.f0;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements in.swiggy.android.mxn.feature.menu.callbacks.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.mvvm.base.a f60026a;
    public final Relevance b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.apputils.relevance.interfaces.b f60027c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f60028d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final PageType f60029e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f60030f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.mxn.feature.menu.a f60031g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.widget.commons.relevance.b f60032h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.tejas.feature.relevance.b f60033i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.koordinates.compass.core.b f60034j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public IMroCartService f60035k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public k f60036l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public l f60037m;
    public in.swiggy.android.analytics.newrelic.b n;
    public dagger.a o;
    public String p;
    public boolean q;
    public boolean r;
    public int s;
    public final ArrayMap t;
    public WidgetType u;
    public WidgetType v;
    public final Lazy w;
    public final Lazy x;

    public a(in.swiggy.android.mvvm.base.a aVar, Relevance relevance, in.swiggy.android.apputils.relevance.interfaces.b bVar, String str, PageType pageType, String str2) {
        aVar.getClass();
        relevance.getClass();
        bVar.getClass();
        this.f60026a = aVar;
        this.b = relevance;
        this.f60027c = bVar;
        this.f60028d = str;
        this.f60029e = pageType;
        this.f60030f = str2;
        this.t = new ArrayMap();
        WidgetType widgetType = WidgetType.INVALID;
        this.u = widgetType;
        this.v = widgetType;
        this.w = LazyKt.lazy(new x(this, 23));
        this.x = LazyKt.lazy(new i(11));
    }

    public final void a(in.swiggy.android.mvvm.base.a aVar, WidgetType widgetType) {
        in.swiggy.android.apputils.relevance.interfaces.b.f(this.f60027c, d(), widgetType, 1);
        RelevanceType relevanceTypeD = d();
        String str = this.p;
        if (str == null) {
            str = "";
        }
        this.f60027c.j(this.f60026a, aVar, relevanceTypeD, widgetType, str);
    }

    @Override // in.swiggy.android.mxn.feature.menu.callbacks.a
    public final void b(String str) {
        this.p = str;
        ArrayMap arrayMap = this.t;
        arrayMap.clear();
        IMroCartService iMroCartService = this.f60035k;
        if (iMroCartService == null) {
            Intrinsics.l("cartServiceProvider");
            throw null;
        }
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = CartServiceProviderExtensionsKt.getCartServiceForRestaurant(iMroCartService, str).getCart();
        cart.getClass();
        for (MenuItemInCart menuItemInCart : cart.B()) {
            Integer num = (Integer) arrayMap.get(menuItemInCart.m().mId);
            arrayMap.put(menuItemInCart.m().mId, Integer.valueOf(menuItemInCart.p() + (num != null ? num.intValue() : 0)));
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0100  */
    /* JADX WARN: Code duplicated, block: B:38:0x0102  */
    @Override // in.swiggy.android.mxn.feature.menu.callbacks.a
    public final void c(Restaurant restaurant, e eVar, in.swiggy.android.mxn.feature.menu.model.a aVar) {
        boolean z;
        restaurant.getClass();
        String str = restaurant.mId;
        str.getClass();
        int i2 = 0;
        if (StringsKt.K(this.f60028d, str, false)) {
            String str2 = restaurant.mId;
            this.p = str2;
            WidgetType widgetType = WidgetType.INVALID;
            this.v = widgetType;
            this.u = widgetType;
            IMroCartService iMroCartService = this.f60035k;
            if (iMroCartService == null) {
                Intrinsics.l("cartServiceProvider");
                throw null;
            }
            in.swiggy.android.repositories.cart.interfaces.cart.a cart = CartServiceProviderExtensionsKt.getCartServiceForRestaurant(iMroCartService, str2).getCart();
            cart.getClass();
            this.s = cart.S();
            ArrayMap arrayMap = new ArrayMap();
            for (MenuItemInCart menuItemInCart : cart.B()) {
                Integer num = (Integer) arrayMap.get(menuItemInCart.m().mId);
                arrayMap.put(menuItemInCart.m().mId, Integer.valueOf(menuItemInCart.p() + (num != null ? num.intValue() : 0)));
            }
            ArrayMap arrayMap2 = this.t;
            this.q = arrayMap.equals(arrayMap2);
            Set setKeySet = arrayMap2.keySet();
            setKeySet.getClass();
            Set setKeySet2 = arrayMap.keySet();
            setKeySet2.getClass();
            LinkedHashSet linkedHashSetT0 = CollectionsKt.t0(setKeySet, setKeySet2);
            Set setKeySet3 = arrayMap.keySet();
            setKeySet3.getClass();
            Set setKeySet4 = arrayMap2.keySet();
            setKeySet4.getClass();
            LinkedHashSet linkedHashSetT1 = CollectionsKt.t0(setKeySet3, setKeySet4);
            LinkedHashSet linkedHashSetH0 = CollectionsKt.H0(linkedHashSetT0);
            f0.u(linkedHashSetT1, linkedHashSetH0);
            boolean zIsEmpty = linkedHashSetH0.isEmpty();
            this.r = !zIsEmpty;
            boolean z2 = this.q;
            in.swiggy.android.apputils.relevance.interfaces.b bVar = this.f60027c;
            if (z2 || this.s == 0) {
                boolean zG = bVar.g(this.f60026a);
                String str3 = this.p;
                if (str3 == null) {
                    str3 = "";
                }
                boolean zE = bVar.e(str3);
                if (!zG) {
                    in.swiggy.android.widget.commons.relevance.b bVarE = e();
                    int i3 = bVarE.f69623c;
                    int i4 = bVarE.b;
                    if (i3 >= i4 && bVarE.f69624d >= i4) {
                        z = false;
                    } else {
                        z = true;
                    }
                } else if (zE) {
                    z = false;
                } else {
                    z = true;
                }
                WidgetType widgetType2 = WidgetType.WIDGET_TYPE_SIMILAR_RESTAURANTS;
                this.u = widgetType2;
                in.swiggy.android.widget.commons.relevance.b bVarE2 = e();
                int i5 = bVarE2.f69623c;
                int i6 = bVarE2.b;
                if (i5 >= i6 && bVarE2.f69624d >= i6) {
                    in.swiggy.android.apputils.relevance.interfaces.b.f(bVar, d(), widgetType2, 1);
                }
            } else {
                z = !zIsEmpty && ((Boolean) this.w.getF87262a()).booleanValue();
            }
            if (z) {
                bVar.m();
                ListingCardEntity listingCardEntity = aVar.f59103a;
                if (listingCardEntity != null && this.u == WidgetType.WIDGET_TYPE_SIMILAR_RESTAURANTS) {
                    g(true, aVar);
                    f(listingCardEntity, null, restaurant.mName);
                    return;
                }
                in.swiggy.koordinates.compass.core.b bVar2 = this.f60034j;
                if (bVar2 == null) {
                    Intrinsics.l("locationContext");
                    throw null;
                }
                in.swiggy.koordinates.core.e eVar2 = ((j) ((in.swiggy.koordinates.compass.impl.c) bVar2).f85010f.getValue()).f84864a;
                double d2 = eVar2.f85061a;
                double d3 = eVar2.b;
                boolean z3 = this.q;
                boolean z4 = this.r;
                String str4 = restaurant.mId;
                str4.getClass();
                in.swiggy.android.tejas.feature.relevance.model.k kVar = (z3 || z4) ? new in.swiggy.android.tejas.feature.relevance.model.k(str4, null, null, this.f60029e, null, null, this.f60030f, 118) : null;
                if (kVar == null) {
                    return;
                }
                l lVar = this.f60037m;
                if (lVar == null) {
                    Intrinsics.l("swiggyWidgetInstrumentation");
                    throw null;
                }
                b.a(this, this.f60029e);
                lVar.f62135a.f("similar_widget_load_trace");
                in.swiggy.android.tejas.feature.relevance.b bVar3 = this.f60033i;
                if (bVar3 == null) {
                    Intrinsics.l("relevanceManager");
                    throw null;
                }
                io.reactivex.internal.operators.single.d dVarE = new io.reactivex.internal.operators.single.d(bVar3.c(this.b, d2, d3, kVar), io.reactivex.android.schedulers.b.a(), i2).e(f.f86927c);
                ConsumerSingleObserver consumerSingleObserver = new ConsumerSingleObserver(new in.swiggy.android.menupage.provider.c(new in.swiggy.android.dls.span.d(27, this, aVar), 15), new in.swiggy.android.menupage.provider.c(new in.swiggy.android.menupage.service.a(this, 22), 16));
                dVarE.c(consumerSingleObserver);
                bVar.n(consumerSingleObserver);
            }
        }
    }

    public final RelevanceType d() {
        return (RelevanceType) this.x.getF87262a();
    }

    public final in.swiggy.android.widget.commons.relevance.b e() {
        in.swiggy.android.widget.commons.relevance.b bVar = this.f60032h;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("similarRestaurantsDriver");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:86:0x01c4  */
    public final void f(ListingCardEntity listingCardEntity, in.swiggy.android.tejas.feature.listing.l lVar, String str) {
        String name;
        String theme;
        String widgetId;
        CardGrid data;
        ListingCardEntity listingCardEntityCopy$default = listingCardEntity;
        Object data2 = listingCardEntityCopy$default.getData();
        CardGrid cardGrid = data2 instanceof CardGrid ? (CardGrid) data2 : null;
        GridWidgetItem widgetItem = cardGrid != null ? cardGrid.getWidgetItem() : null;
        boolean z = widgetItem instanceof GridSimilarRestaurantSection;
        PageType pageType = this.f60029e;
        in.swiggy.android.apputils.relevance.interfaces.b bVar = this.f60027c;
        in.swiggy.android.mvvm.base.a aVar = this.f60026a;
        if (!z) {
            if (!(widgetItem instanceof GridDishFirstSection)) {
                l lVar2 = this.f60037m;
                if (lVar2 == null) {
                    Intrinsics.l("swiggyWidgetInstrumentation");
                    throw null;
                }
                lVar2.a(b.a(this, pageType), p0.i(new Pair("rendered_widget_type", "INVALID"), new Pair("expected_widget_type", this.u.name())));
                if (a.class.isAnonymousClass()) {
                    name = a.class.getName();
                    if (name.length() > 23) {
                        name = name.substring(name.length() - 23, name.length());
                    }
                } else {
                    name = a.class.getSimpleName();
                    if (name.length() > 23) {
                        name = name.substring(0, 23);
                    }
                }
                w.l(name, new Throwable(widgetItem + " not supported"));
                return;
            }
            GridDishFirstSection gridDishFirstSection = (GridDishFirstSection) widgetItem;
            in.swiggy.android.widget.commons.relevance.b bVarE = e();
            if (bVarE.f69624d < bVarE.b) {
                WidgetType widgetType = this.v;
                if (widgetType != WidgetType.INVALID) {
                    in.swiggy.android.apputils.relevance.interfaces.b.f(bVar, d(), widgetType, 1);
                }
                bVar.h(aVar);
                WidgetType widgetType2 = gridDishFirstSection.getWidgetType();
                in.swiggy.android.mvvm.base.a aVarK = bVar.k(bVar.i(aVar), listingCardEntityCopy$default);
                if (aVarK == null) {
                    return;
                }
                in.swiggy.android.mxn.grid.basevm.d dVar = aVarK instanceof in.swiggy.android.mxn.grid.basevm.d ? (in.swiggy.android.mxn.grid.basevm.d) aVarK : null;
                if (dVar != null) {
                    dVar.J2 = true;
                    in.swiggy.android.widget.commons.grid.a aVar2 = dVar.I2;
                    in.swiggy.android.widget.commons.relevance.a aVar3 = aVar2 instanceof in.swiggy.android.widget.commons.relevance.a ? (in.swiggy.android.widget.commons.relevance.a) aVar2 : null;
                    if (aVar3 != null) {
                        ((in.swiggy.android.widget.griddishfirst.e) aVar3).n = true;
                    }
                }
                a(aVarK, widgetType2);
                in.swiggy.android.widget.commons.relevance.b bVarE2 = e();
                String str2 = this.p;
                HashMap map = bVarE2.f69626f;
                if (str2 == null) {
                    bVarE2.f69624d++;
                } else if (!map.containsKey(str2)) {
                    map.put(str2, Boolean.TRUE);
                    bVarE2.f69624d++;
                }
                bVar.c(widgetType2);
                return;
            }
            return;
        }
        ListingCardEntity listingCardEntity2 = lVar != null ? listingCardEntityCopy$default : null;
        if (listingCardEntity2 == null) {
            k kVar = this.f60036l;
            if (kVar == null) {
                Intrinsics.l("resourcesService");
                throw null;
            }
            String strD = kVar.d(n.because_you_viewed, str);
            strD.getClass();
            GridEntity gridEntity = listingCardEntityCopy$default instanceof GridEntity ? (GridEntity) listingCardEntityCopy$default : null;
            if (gridEntity != null) {
                CardGrid data3 = gridEntity.getData();
                GridWidgetItem widgetItem2 = data3.getWidgetItem();
                GridSimilarRestaurantSection gridSimilarRestaurantSection = widgetItem2 instanceof GridSimilarRestaurantSection ? (GridSimilarRestaurantSection) widgetItem2 : null;
                if (gridSimilarRestaurantSection != null) {
                    gridSimilarRestaurantSection.setCached(true);
                }
                HeaderStyling headerStyling = new HeaderStyling(new Padding(16.0f, 20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10.0f, 4, null), null, "text_color_high_emphasis", null, LabelFont.DlsBody1Bold, null, false, null, null, null, null, null, 4074, null);
                GridHeaderData header = data3.getHeader();
                listingCardEntityCopy$default = GridEntity.copy$default(gridEntity, data3.copy((16382 & 1) != 0 ? data3.header : header != null ? GridHeaderData.copy$default(header, strD, null, null, null, headerStyling, null, null, null, null, false, false, null, null, null, false, null, null, null, null, 524270, null) : null, (16382 & 2) != 0 ? data3.layout : null, (16382 & 4) != 0 ? data3.widgetItem : null, (16382 & 8) != 0 ? data3.id : null, (16382 & 16) != 0 ? data3.footer : null, (16382 & 32) != 0 ? data3.type : null, (16382 & 64) != 0 ? data3.isMenuVisitable : false, (16382 & 128) != 0 ? data3.analytics : null, (16382 & 256) != 0 ? data3.animationConfig : null, (16382 & 512) != 0 ? data3.shouldUsePercTracker : false, (16382 & 1024) != 0 ? data3.isFrequencyCappingEnabled : false, (16382 & Barcode.FORMAT_PDF417) != 0 ? data3.entityType : null, (16382 & 4096) != 0 ? data3.frequencyCapping : null, (16382 & 8192) != 0 ? data3.entityId : null), null, null, null, null, false, null, null, null, 510, null);
            }
            listingCardEntity2 = listingCardEntityCopy$default;
        }
        boolean z2 = this.u == WidgetType.WIDGET_TYPE_RECOMMENDED_CARTS || !bVar.g(aVar);
        WidgetType widgetType3 = this.v;
        if (widgetType3 != WidgetType.INVALID) {
            in.swiggy.android.apputils.relevance.interfaces.b.f(bVar, d(), widgetType3, 1);
        }
        if (z2) {
            in.swiggy.android.widget.commons.relevance.b bVarE3 = e();
            if (bVarE3.f69623c >= bVarE3.b) {
                l lVar3 = this.f60037m;
                if (lVar3 != null) {
                    lVar3.a(b.a(this, pageType), p0.i(new Pair("is_widget_discarded", Boolean.TRUE), new Pair("expected_widget_type", this.u.name())));
                    return;
                } else {
                    Intrinsics.l("swiggyWidgetInstrumentation");
                    throw null;
                }
            }
        }
        bVar.h(aVar);
        boolean z3 = listingCardEntity2 instanceof GridEntity;
        GridEntity gridEntity2 = z3 ? (GridEntity) listingCardEntity2 : null;
        GridWidgetItem widgetItem3 = (gridEntity2 == null || (data = gridEntity2.getData()) == null) ? null : data.getWidgetItem();
        GridSimilarRestaurantSection gridSimilarRestaurantSection2 = widgetItem3 instanceof GridSimilarRestaurantSection ? (GridSimilarRestaurantSection) widgetItem3 : null;
        if (gridSimilarRestaurantSection2 != null) {
            gridSimilarRestaurantSection2.setAnchorRestId(this.p);
            String str3 = "";
            if ((bVar instanceof in.swiggy.android.mxn.renderer.b) && bVar.getClass().getSimpleName().equals("b")) {
                theme = "";
            } else if (aVar instanceof in.swiggy.android.mxn.grid.basevm.d) {
                GridWidgetItem widgetItem4 = ((in.swiggy.android.mxn.grid.basevm.d) aVar).G.getWidgetItem();
                if (widgetItem4 instanceof GridSimilarRestaurantSection) {
                    theme = ((GridSimilarRestaurantSection) widgetItem4).getTheme();
                } else if (widgetItem4 instanceof in.swiggy.android.tejas.feature.home.grid.model.favourite.b) {
                    theme = ((in.swiggy.android.tejas.feature.home.grid.model.favourite.b) widgetItem4).getTheme();
                } else if (widgetItem4 instanceof in.swiggy.android.tejas.feature.home.grid.model.restaurants.a) {
                    theme = ((in.swiggy.android.tejas.feature.home.grid.model.restaurants.a) widgetItem4).getTheme();
                } else {
                    theme = "";
                }
            } else if (aVar instanceof in.swiggy.android.widget.rxcards.viewmodels.a) {
                theme = ((in.swiggy.android.widget.rxcards.viewmodels.a) aVar).C2;
            } else {
                theme = "";
            }
            gridSimilarRestaurantSection2.setAnchorTheme(theme);
            GridEntity gridEntity3 = z3 ? (GridEntity) listingCardEntity2 : null;
            if (gridEntity3 != null && (widgetId = gridEntity3.getWidgetId()) != null) {
                str3 = widgetId;
            }
            gridSimilarRestaurantSection2.setWidgetId(str3);
            gridSimilarRestaurantSection2.setRequestId(lVar != null ? lVar.h() : null);
            gridSimilarRestaurantSection2.setExpectedWidgetType(this.u);
        }
        in.swiggy.android.mvvm.base.a aVarK2 = bVar.k(bVar.i(aVar), listingCardEntity2);
        if (aVarK2 != null) {
            WidgetType widgetType4 = WidgetType.WIDGET_TYPE_SIMILAR_RESTAURANTS;
            a(aVarK2, widgetType4);
            in.swiggy.android.widget.commons.relevance.b bVarE4 = e();
            String str4 = this.p;
            HashMap map2 = bVarE4.f69625e;
            if (str4 == null) {
                bVarE4.f69623c++;
            } else if (!map2.containsKey(str4)) {
                bVarE4.f69623c++;
            }
            bVar.c(widgetType4);
        }
    }

    public final void g(boolean z, in.swiggy.android.mxn.feature.menu.model.a aVar) {
        LinkedHashMap linkedHashMap = aVar.b;
        linkedHashMap.put("screen_name", b.a(this, this.f60029e));
        linkedHashMap.put("is_cached", Boolean.valueOf(z));
        linkedHashMap.put("expected_widget_type", this.u.name());
        in.swiggy.android.analytics.newrelic.b bVar = this.n;
        if (bVar != null) {
            bVar.a("impression_similar_rest", linkedHashMap);
        } else {
            Intrinsics.l("iNewrelicPerformanceUtils");
            throw null;
        }
    }
}
