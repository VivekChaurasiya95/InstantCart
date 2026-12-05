package in.swiggy.android.widget.grid.compose.factory;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.swiggy.presentation.food.v2.PageType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.commonsui.utils.ThemeCategories;
import in.swiggy.android.compose.screen.host.od;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.mxn.n;
import in.swiggy.android.perfmetrics.l;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.relevance.model.Relevance;
import in.swiggy.android.tejas.commons.feature.listing.relevance.model.RelevanceType;
import in.swiggy.android.tejas.commons.listing.grid.model.CardGrid;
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
import in.swiggy.android.view.filtergroup.s;
import in.swiggy.android.widget.compose.kit.h;
import in.swiggy.android.widget.compose.kit.h0;
import in.swiggy.android.widget.compose.kit.j0;
import in.swiggy.android.widget.compose.kit.w1;
import in.swiggy.android.widget.list.paging.c0;
import in.swiggy.android.widget.list.paging.g;
import in.swiggy.koordinates.compass.core.dataModels.j;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.ConsumerSingleObserver;
import io.reactivex.schedulers.f;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.f0;
import kotlin.collections.p0;
import kotlin.collections.z;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements in.swiggy.android.mxn.feature.menu.callbacks.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.mxn.feature.menu.a f71575a;
    public final in.swiggy.android.widget.commons.relevance.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.relevance.b f71576c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.b f71577d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ICartServiceProvider f71578e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f71579f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final l f71580g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.analytics.newrelic.b f71581h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final IFeatureFlags f71582i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public w1 f71584k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public od f71585l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f71586m;
    public ConsumerSingleObserver n;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final LinkedHashMap f71583j = new LinkedHashMap();
    public WidgetType o = WidgetType.INVALID;
    public final Lazy p = LazyKt.lazy(new s(this, 14));

    public a(in.swiggy.android.mxn.feature.menu.a aVar, in.swiggy.android.widget.commons.relevance.b bVar, in.swiggy.android.tejas.feature.relevance.b bVar2, in.swiggy.koordinates.compass.core.b bVar3, ICartServiceProvider iCartServiceProvider, k kVar, l lVar, in.swiggy.android.analytics.newrelic.b bVar4, IFeatureFlags iFeatureFlags) {
        this.f71575a = aVar;
        this.b = bVar;
        this.f71576c = bVar2;
        this.f71577d = bVar3;
        this.f71578e = iCartServiceProvider;
        this.f71579f = kVar;
        this.f71580g = lVar;
        this.f71581h = bVar4;
        this.f71582i = iFeatureFlags;
    }

    public final void a() {
        this.f71580g.a("collection", p0.i(new Pair("rendered_widget_type", "INVALID"), new Pair("expected_widget_type", this.o.name())));
    }

    @Override // in.swiggy.android.mxn.feature.menu.callbacks.a
    public final void b(String str) {
        this.f71586m = str;
        LinkedHashMap linkedHashMap = this.f71583j;
        linkedHashMap.clear();
        if (str == null) {
            str = "";
        }
        for (MenuItemInCart menuItemInCart : this.f71578e.getCartService(new CartServiceProviderContext(str, null, 2, null)).getCart().B()) {
            String str2 = menuItemInCart.m().mId;
            str2.getClass();
            linkedHashMap.put(str2, Integer.valueOf(menuItemInCart.p() + ((Number) linkedHashMap.getOrDefault(str2, 0)).intValue()));
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00f0  */
    @Override // in.swiggy.android.mxn.feature.menu.callbacks.a
    public final void c(Restaurant restaurant, e eVar, in.swiggy.android.mxn.feature.menu.model.a aVar) {
        int i2;
        int i3;
        in.swiggy.android.tejas.feature.relevance.model.k kVar;
        in.swiggy.android.widget.commons.relevance.b bVar = this.b;
        int i4 = bVar.b;
        restaurant.getClass();
        w1 w1Var = this.f71584k;
        if (w1Var == null) {
            return;
        }
        String str = w1Var.f69982a;
        od odVar = this.f71585l;
        if (odVar != null) {
            c0 c0Var = (c0) odVar.b;
            String str2 = w1Var.b;
            String str3 = restaurant.mId;
            str3.getClass();
            int i5 = 0;
            if (StringsKt.K(str2, str3, false)) {
                String str4 = restaurant.mId;
                if (str4 == null) {
                    str4 = "";
                }
                in.swiggy.android.repositories.cart.interfaces.cart.a cart = this.f71578e.getCartService(new CartServiceProviderContext(str4, null, 2, null)).getCart();
                cart.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (MenuItemInCart menuItemInCart : cart.B()) {
                    int i6 = i5;
                    String str5 = menuItemInCart.m().mId;
                    str5.getClass();
                    linkedHashMap.put(str5, Integer.valueOf(menuItemInCart.p() + ((Number) linkedHashMap.getOrDefault(str5, Integer.valueOf(i6))).intValue()));
                    i5 = i6;
                }
                int i7 = i5;
                int iS = cart.S();
                LinkedHashMap linkedHashMap2 = this.f71583j;
                boolean zEquals = linkedHashMap.equals(linkedHashMap2);
                LinkedHashSet linkedHashSetT0 = CollectionsKt.t0(linkedHashMap2.keySet(), linkedHashMap.keySet());
                LinkedHashSet linkedHashSetT1 = CollectionsKt.t0(linkedHashMap.keySet(), linkedHashMap2.keySet());
                LinkedHashSet linkedHashSetH0 = CollectionsKt.H0(linkedHashSetT0);
                f0.u(linkedHashSetT1, linkedHashSetH0);
                boolean zIsEmpty = linkedHashSetH0.isEmpty();
                this.o = WidgetType.INVALID;
                str.getClass();
                c0Var.getClass();
                g gVar = c0Var.r;
                if (Intrinsics.e(gVar != null ? gVar.f74678a : null, str)) {
                    String str6 = this.f71586m;
                    String str7 = str6 != null ? str6 : "";
                    if (c0Var.r == null || !Intrinsics.e((String) odVar.f35348a, str7)) {
                        i2 = i7;
                    } else {
                        i2 = 1;
                    }
                } else {
                    i2 = i7;
                }
                if (zEquals || iS == 0) {
                    this.o = WidgetType.WIDGET_TYPE_SIMILAR_RESTAURANTS;
                    c0Var.getClass();
                    g gVar2 = c0Var.r;
                    i3 = (Intrinsics.e(gVar2 != null ? gVar2.f74678a : null, str) ? i2 != 0 : bVar.f69623c >= i4) ? i7 : 1;
                    if (bVar.f69623c >= i4) {
                        c0Var.d();
                    }
                } else {
                    i3 = (zIsEmpty || !((Boolean) this.p.getF87262a()).booleanValue()) ? i7 : 1;
                }
                if (i3 == 0) {
                    return;
                }
                ConsumerSingleObserver consumerSingleObserver = this.n;
                if (consumerSingleObserver != null) {
                    DisposableHelper.dispose(consumerSingleObserver);
                }
                this.n = null;
                ListingCardEntity listingCardEntity = aVar.f59103a;
                if (listingCardEntity != null && this.o == WidgetType.WIDGET_TYPE_SIMILAR_RESTAURANTS) {
                    e(true, aVar);
                    d(listingCardEntity, null, restaurant.mName, w1Var);
                    return;
                }
                if (zEquals || !zIsEmpty) {
                    String str8 = restaurant.mId;
                    str8.getClass();
                    kVar = new in.swiggy.android.tejas.feature.relevance.model.k(str8, null, null, PageType.PAGE_TYPE_COLLECTION.INSTANCE, null, null, w1Var.f69984d, 118);
                } else {
                    kVar = null;
                }
                if (kVar == null) {
                    return;
                }
                this.f71580g.f62135a.f("similar_widget_load_trace");
                in.swiggy.koordinates.core.e eVar2 = ((j) ((in.swiggy.koordinates.compass.impl.c) this.f71577d).f85010f.getValue()).f84864a;
                io.reactivex.internal.operators.single.d dVar = new io.reactivex.internal.operators.single.d(this.f71576c.c(new Relevance(RelevanceType.HYBRID_RESTAURANTS_WIDGET, w1Var.f69983c), eVar2.f85061a, eVar2.b, kVar).e(f.f86927c), io.reactivex.android.schedulers.b.a(), i7);
                ConsumerSingleObserver consumerSingleObserver2 = new ConsumerSingleObserver(new in.swiggy.android.tejas.payment.manager.b(new androidx.compose.animation.core.a(this, odVar, w1Var, aVar, 29), 10), new in.swiggy.android.tejas.payment.manager.b(new in.swiggy.android.widget.dish.compose.factory.j(3, this, odVar, w1Var), 11));
                dVar.c(consumerSingleObserver2);
                this.n = consumerSingleObserver2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:89:0x023e  */
    /* JADX WARN: Code duplicated, block: B:91:0x0242  */
    /* JADX WARN: Code duplicated, block: B:93:0x024a  */
    /* JADX WARN: Code duplicated, block: B:96:0x0251  */
    /* JADX WARN: Code duplicated, block: B:99:0x0260  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void d(ListingCardEntity listingCardEntity, in.swiggy.android.tejas.feature.listing.l lVar, String str, w1 w1Var) {
        CardGrid data;
        GridWidgetItem widgetItem;
        Object[] objArr;
        h0 h0Var;
        String str2;
        h0 h0Var2;
        Object[] objArr2;
        String str3;
        HashMap map;
        String simpleName = null;
        simpleName = null;
        simpleName = null;
        GridEntity gridEntityCopy$default = listingCardEntity instanceof GridEntity ? (GridEntity) listingCardEntity : null;
        CardGrid data2 = gridEntityCopy$default != null ? gridEntityCopy$default.getData() : null;
        if (data2 == null) {
            data2 = null;
        }
        GridWidgetItem widgetItem2 = data2 != null ? data2.getWidgetItem() : null;
        GridSimilarRestaurantSection gridSimilarRestaurantSection = widgetItem2 instanceof GridSimilarRestaurantSection ? (GridSimilarRestaurantSection) widgetItem2 : null;
        if (gridEntityCopy$default == null || gridSimilarRestaurantSection == null) {
            a();
            if (gridEntityCopy$default != null && (data = gridEntityCopy$default.getData()) != null && (widgetItem = data.getWidgetItem()) != null) {
                simpleName = widgetItem.getClass().getSimpleName();
            }
            w.l("ComposeSimilarRestaurantsCoordinator", new IllegalArgumentException(defpackage.w.k("Unsupported HYBRID widget: ", simpleName)));
            return;
        }
        if (lVar == null) {
            String strD = this.f71579f.d(n.because_you_viewed, str);
            GridWidgetItem widgetItem3 = gridEntityCopy$default.getData().getWidgetItem();
            GridSimilarRestaurantSection gridSimilarRestaurantSection2 = widgetItem3 instanceof GridSimilarRestaurantSection ? (GridSimilarRestaurantSection) widgetItem3 : null;
            if (gridSimilarRestaurantSection2 != null) {
                gridSimilarRestaurantSection2.setCached(true);
            }
            HeaderStyling headerStyling = new HeaderStyling(new Padding(16.0f, 20.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10.0f, 4, null), null, "text_color_high_emphasis", null, LabelFont.DlsBody1Bold, null, false, null, null, null, null, null, 4074, null);
            GridHeaderData header = gridEntityCopy$default.getData().getHeader();
            GridHeaderData gridHeaderDataCopy$default = header != null ? GridHeaderData.copy$default(header, strD, null, null, null, headerStyling, null, null, null, null, false, false, null, null, null, false, null, null, null, null, 524270, null) : null;
            CardGrid data3 = gridEntityCopy$default.getData();
            gridEntityCopy$default = GridEntity.copy$default(gridEntityCopy$default, data3.copy((16382 & 1) != 0 ? data3.header : gridHeaderDataCopy$default, (16382 & 2) != 0 ? data3.layout : null, (16382 & 4) != 0 ? data3.widgetItem : null, (16382 & 8) != 0 ? data3.id : null, (16382 & 16) != 0 ? data3.footer : null, (16382 & 32) != 0 ? data3.type : null, (16382 & 64) != 0 ? data3.isMenuVisitable : false, (16382 & 128) != 0 ? data3.analytics : null, (16382 & 256) != 0 ? data3.animationConfig : null, (16382 & 512) != 0 ? data3.shouldUsePercTracker : false, (16382 & 1024) != 0 ? data3.isFrequencyCappingEnabled : false, (16382 & Barcode.FORMAT_PDF417) != 0 ? data3.entityType : null, (16382 & 4096) != 0 ? data3.frequencyCapping : null, (16382 & 8192) != 0 ? data3.entityId : null), null, null, null, null, false, null, null, null, 510, null);
        }
        GridWidgetItem widgetItem4 = gridEntityCopy$default.getData().getWidgetItem();
        widgetItem4.getClass();
        GridSimilarRestaurantSection gridSimilarRestaurantSection3 = (GridSimilarRestaurantSection) widgetItem4;
        gridSimilarRestaurantSection3.setAnchorRestId(this.f71586m);
        String str4 = w1Var.f69984d;
        if (str4 == null) {
            str4 = "";
        }
        gridSimilarRestaurantSection3.setAnchorTheme(str4);
        gridSimilarRestaurantSection3.setWidgetId(gridEntityCopy$default.getWidgetId());
        gridSimilarRestaurantSection3.setRequestId(lVar != null ? lVar.h() : null);
        gridSimilarRestaurantSection3.setExpectedWidgetType(this.o);
        od odVar = this.f71585l;
        if (odVar != null) {
            if (this.f71584k != w1Var) {
                odVar = null;
            }
            if (odVar == null) {
                return;
            }
            String str5 = w1Var.f69982a;
            String str6 = this.f71586m;
            str5.getClass();
            c0 c0Var = (c0) odVar.b;
            c0Var.getClass();
            Iterator it = c0Var.q.iterator();
            int i2 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i2 = -1;
                    break;
                } else if (Intrinsics.e(((h0) it.next()).f69891d, str5)) {
                    break;
                } else {
                    i2++;
                }
            }
            int i3 = i2;
            if (i3 >= 0) {
                Function2 function2 = c0Var.f74651h;
                if (function2 != null) {
                    h0Var = (h0) function2.invoke(gridEntityCopy$default, Integer.valueOf(i3));
                    objArr = true;
                } else {
                    androidx.camera.view.c cVar = c0Var.f74652i;
                    cVar.getClass();
                    List list = (List) ((Map) ((Lazy) cVar.f1980f).getF87262a()).get(q.a(GridEntity.class));
                    if (list != null) {
                        Iterator it2 = list.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                str2 = "compose-similar-restaurants";
                                h0Var2 = null;
                                break;
                            } else {
                                str2 = "compose-similar-restaurants";
                                h0 h0VarC = ((in.swiggy.android.widget.compose.kit.f) it2.next()).c(gridEntityCopy$default, new h(i3, 0, null, cVar.f1976a, (Map) cVar.b, null, null, str2, (j0) ((Function1) cVar.f1977c).invoke("compose-similar-restaurants"), null, (BusinessLine) cVar.f1978d, null, null, false, false, null, null, (ThemeCategories) cVar.f1979e, null, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 33290854));
                                if (h0VarC != null) {
                                    h0Var2 = h0VarC;
                                    break;
                                }
                            }
                        }
                        if (h0Var2 == null) {
                            objArr = true;
                            h0Var = null;
                        } else {
                            objArr = true;
                            h0Var = (h0) CollectionsKt.o0(cVar.j(z.c(androidx.camera.view.c.c(cVar, h0Var2, str2, true, null, 4)), gridEntityCopy$default));
                        }
                    } else {
                        objArr = true;
                        h0Var = null;
                    }
                }
                if (h0Var == null) {
                    c0Var.d();
                } else {
                    g gVar = c0Var.r;
                    if (gVar != null) {
                        h0 h0Var3 = gVar.b;
                        h0 h0Var4 = h0Var3 != h0Var ? h0Var3 : null;
                        if (h0Var4 != null) {
                            h0Var4.v.invoke();
                        }
                    }
                    c0Var.r = new g(h0Var, str5);
                    c0Var.i();
                    c0Var.B.a(new in.swiggy.android.widget.list.paging.a(str5));
                    objArr2 = objArr;
                }
                if (objArr2 != false) {
                    odVar.f35348a = str6;
                }
                if (objArr2 == true) {
                    a();
                    return;
                }
                str3 = this.f71586m;
                in.swiggy.android.widget.commons.relevance.b bVar = this.b;
                map = bVar.f69625e;
                if (str3 != null) {
                    if (map.containsKey(str3)) {
                        return;
                    }
                }
                bVar.f69623c++;
            }
            c0Var.d();
            objArr2 = false;
            if (objArr2 != false) {
                odVar.f35348a = str6;
            }
            if (objArr2 == true) {
                a();
                return;
            }
            str3 = this.f71586m;
            in.swiggy.android.widget.commons.relevance.b bVar2 = this.b;
            map = bVar2.f69625e;
            if (str3 != null) {
                if (map.containsKey(str3)) {
                    return;
                }
            }
            bVar2.f69623c++;
        }
    }

    public final void e(boolean z, in.swiggy.android.mxn.feature.menu.model.a aVar) {
        LinkedHashMap linkedHashMap = aVar.b;
        linkedHashMap.put("screen_name", "collection");
        linkedHashMap.put("is_cached", Boolean.valueOf(z));
        linkedHashMap.put("expected_widget_type", this.o.name());
        this.f71581h.a("impression_similar_rest", linkedHashMap);
    }
}
