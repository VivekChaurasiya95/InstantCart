package in.swiggy.android.instamart_widgets.crossitems;

import android.content.SharedPreferences;
import androidx.camera.camera2.internal.l;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.imCart.listeners.n;
import in.swiggy.android.imCart.operations.i;
import in.swiggy.android.imCart.y;
import in.swiggy.android.instamart.repository.g;
import in.swiggy.android.instamart_base.items.ItemWidgetType;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.instamart_widgets.h;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.im.crossitems.data.CrossSellItemsEntity;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import in.swiggy.android.widget.instamart.item.grid.viewModel.f0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.imCart.listeners.b, n, in.swiggy.android.instamart_widgets_kit.pdp.a, in.swiggy.android.instamart_widgets_kit.crossitems.a {
    public final Lazy A;
    public final Lazy B;
    public boolean C;
    public final ObservableArrayList D;
    public final ObservableInt E;
    public final ObservableField F;
    public final ObservableField G;
    public final ObservableField H;
    public final ObservableField I;
    public final ObservableField J;
    public final ObservableField K;
    public final ObservableField L;
    public final ObservableField M;
    public final ObservableField N;
    public final ObservableField O;
    public final ObservableField P;
    public final ObservableField Q;
    public final Lazy R;
    public final ObservableInt S;
    public final Lazy T;
    public final ObservableBoolean U;
    public final ObservableBoolean V;
    public final ObservableField W;
    public final a X;
    public final Lazy Y;
    public boolean Z;
    public in.swiggy.android.widget.instamart.item.kit.interfaces.c c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CrossSellItemsEntity f54509d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BusinessLine f54510e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f54511f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AnalyticsData f54512g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f54513h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public HashMap f54514i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final HashMap f54515j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public y f54516k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.gridsectionfactory.view.a f54517l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f54518m;
    public k n;
    public in.swiggy.android.listingkit.interfaces.k o;
    public dagger.a p;
    public j q;
    public IFeatureFlags r;
    public in.swiggy.android.widget.instamart.item.kit.dependencies.a s;
    public SharedPreferences t;
    public dagger.a u;
    public in.swiggy.android.listingkit.handlers.c v;
    public final ObservableInt w;
    public f0 x;
    public final Lazy y;
    public final Lazy z;

    public b(CrossSellItemsEntity crossSellItemsEntity, BusinessLine businessLine, String str, AnalyticsData analyticsData, Function0 function0, HashMap map, HashMap map2) {
        crossSellItemsEntity.getClass();
        businessLine.getClass();
        str.getClass();
        this.f54509d = crossSellItemsEntity;
        this.f54510e = businessLine;
        this.f54511f = str;
        this.f54512g = analyticsData;
        this.f54513h = function0;
        this.f54514i = map;
        this.f54515j = map2;
        this.w = new ObservableInt();
        this.y = LazyKt.lazy(new a(this, 0));
        this.z = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new a(this, 1 == true ? 1 : 0));
        this.A = LazyKt.lazy(new a(this, 2));
        this.B = LazyKt.lazy(new a(this, 3));
        this.D = new ObservableArrayList();
        this.E = new ObservableInt(-1);
        this.F = new ObservableField("");
        Boolean bool = Boolean.TRUE;
        this.G = new ObservableField(bool);
        this.H = new ObservableField("");
        this.I = new ObservableField(bool);
        this.J = new ObservableField("");
        this.K = new ObservableField(bool);
        this.L = new ObservableField("");
        this.M = new ObservableField(bool);
        this.N = new ObservableField("");
        this.O = new ObservableField(Boolean.FALSE);
        this.P = new ObservableField("");
        this.Q = new ObservableField(Boolean.valueOf((map2 != null ? (WidgetVariant) map2.get(q.a(CrossSellItemsEntity.class)) : null) == WidgetVariant.VARIANT_INSTAMART_SEARCH));
        this.R = LazyKt.lazy(new a(this, 4));
        this.S = new ObservableInt(0);
        this.T = LazyKt.lazy(new a(this, 5));
        this.U = new ObservableBoolean(false);
        this.V = new ObservableBoolean(false);
        this.W = new ObservableField(Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
        this.X = new a(this, 6);
        this.Y = LazyKt.lazy(new a(this, 7));
    }

    @Override // in.swiggy.android.instamart_widgets_kit.crossitems.a
    public final in.swiggy.android.widget.instamart.item.kit.interfaces.c K() {
        return this.c0;
    }

    @Override // in.swiggy.android.instamart_widgets_kit.crossitems.a
    public final void P(boolean z) {
        this.V.f(z);
        W3();
    }

    public final in.swiggy.android.analytics.gtm.c R3(String str) {
        Map mapC;
        String strM;
        String context;
        Integer position;
        String screenName;
        String str2;
        Map<String, String> extraData;
        AnalyticsData analyticsData = this.f54512g;
        if (analyticsData == null || (extraData = analyticsData.getExtraData()) == null) {
            mapC = null;
        } else {
            mapC = new LinkedHashMap(extraData);
            String collectionId = this.f54509d.getData().getCollectionId();
            if (collectionId == null) {
                collectionId = "-";
            }
            mapC.put("collectionId", collectionId);
            HashMap map = this.f54514i;
            if (map != null) {
                mapC.putAll(map);
            }
            Function0 function0 = this.f54513h;
            ArrayList arrayList = function0 != null ? (ArrayList) function0.invoke() : null;
            if (arrayList != null) {
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                mapC.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(arrayList));
            }
        }
        if (mapC == null || (str2 = (String) mapC.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY)) == null || (strM = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.m(str2)) == null) {
            strM = "-";
        }
        in.swiggy.android.analytics.interfaces.a aVar = this.f54518m;
        if (aVar == null) {
            Intrinsics.l("eventHandler");
            throw null;
        }
        AnalyticsData analyticsData2 = this.f54512g;
        String str3 = (analyticsData2 == null || (screenName = analyticsData2.getScreenName()) == null) ? "-" : screenName;
        dagger.a aVar2 = this.p;
        if (aVar2 == null) {
            Intrinsics.l("instamartSearchDataRepository");
            throw null;
        }
        String str4 = ((g) aVar2.get()).a().f53999a;
        String str5 = str4 == null ? strM : str4;
        AnalyticsData analyticsData3 = this.f54512g;
        int iIntValue = (analyticsData3 == null || (position = analyticsData3.getPosition()) == null) ? 9999 : position.intValue();
        AnalyticsData analyticsData4 = this.f54512g;
        String str6 = (analyticsData4 == null || (context = analyticsData4.getContext()) == null) ? "-" : context;
        if (mapC == null) {
            mapC = p0.c();
        }
        return aVar.s(str3, str, str5, iIntValue, str6, mapC);
    }

    public final k S3() {
        k kVar = this.n;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourceService");
        throw null;
    }

    public final void T3() {
        GridItemOrdering itemOrdering;
        String impressionObjectName;
        String imageId;
        in.swiggy.android.tejas.im.crossitems.data.a aVar;
        in.swiggy.android.tejas.im.crossitems.data.a aVar2;
        String imageId2;
        in.swiggy.android.tejas.im.crossitems.data.a aVar3;
        in.swiggy.android.tejas.im.crossitems.data.a aVar4;
        String imageId3;
        in.swiggy.android.tejas.im.crossitems.data.a aVar5;
        in.swiggy.android.tejas.im.crossitems.data.a aVar6;
        Variation variation;
        Map<String, String> extraData;
        Map<String, String> extraData2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        AnalyticsData analyticsData = this.f54512g;
        if (analyticsData != null && (extraData2 = analyticsData.getExtraData()) != null) {
            linkedHashMap.putAll(extraData2);
        }
        HashMap map = this.f54514i;
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        dagger.a aVar7 = this.p;
        if (aVar7 == null) {
            Intrinsics.l("instamartSearchDataRepository");
            throw null;
        }
        String str = ((g) aVar7.get()).a().f53999a;
        if (str != null) {
        }
        dagger.a aVar8 = this.p;
        if (aVar8 == null) {
            Intrinsics.l("instamartSearchDataRepository");
            throw null;
        }
        in.swiggy.android.widget.instamart.item.kit.dependencies.a aVar9 = this.s;
        if (aVar9 == null) {
            Intrinsics.l("instamartDependenciesProvider");
            throw null;
        }
        in.swiggy.android.mxn.feature.floatingwidget.view.a aVar10 = aVar9.f74370a;
        if (aVar9 == null) {
            Intrinsics.l("instamartDependenciesProvider");
            throw null;
        }
        in.swiggy.android.widget.instamart.item.dependencies.a aVar11 = aVar9.b;
        this.f54509d.getData().getClass();
        int iN = U3() ? 0 : V3() ? S3().n(in.swiggy.android.commonsui.ui.g.dimen_101dp) : S3().n(in.swiggy.android.commonsui.ui.g.dimen_128dp);
        List items = this.f54509d.getData().getItems();
        if (items != null) {
            items.size();
        }
        ItemWidgetType viewType = this.f54509d.getData().getViewType();
        String widgetId = this.f54509d.getWidgetId();
        AnalyticsData analyticsData2 = this.f54512g;
        if (analyticsData2 != null && (extraData = analyticsData2.getExtraData()) != null) {
            extraData.get("requestId");
        }
        in.swiggy.android.composer.feature.bundlevalueoffercomms.ui.a aVar12 = new in.swiggy.android.composer.feature.bundlevalueoffercomms.ui.a(2, this, linkedHashMap);
        in.swiggy.android.imCart.listeners.k kVar = (in.swiggy.android.imCart.listeners.k) this.y.getF87262a();
        GridLayout layout = this.f54509d.getData().getLayout();
        int rows = layout != null ? layout.getRows() : 0;
        GridLayout layout2 = this.f54509d.getData().getLayout();
        int columns = layout2 != null ? layout2.getColumns() : 0;
        GridLayout layout3 = this.f54509d.getData().getLayout();
        if (layout3 == null || (itemOrdering = layout3.getItemOrdering()) == null) {
            itemOrdering = GridItemOrdering.ROW_WISE;
        }
        this.x = in.swiggy.android.mxn.feature.floatingwidget.view.a.b(aVar10, linkedHashMap, viewType, iN, 0, 0, this.f54511f, widgetId, aVar12, null, kVar, rows, columns, itemOrdering, this.f54513h, null, aVar11, iN > 0);
        ObservableInt observableInt = new ObservableInt();
        in.swiggy.android.widget.instamart.item.kit.model.a aVar13 = new in.swiggy.android.widget.instamart.item.kit.model.a();
        List items2 = this.f54509d.getData().getItems();
        String str2 = "";
        if (items2 != null) {
            int i2 = 0;
            for (Object obj : items2) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    a0.p();
                    throw null;
                }
                IMProductWithAnalytics iMProductWithAnalytics = (IMProductWithAnalytics) obj;
                aVar13.f74437a = l.o(aVar13.f74437a, iMProductWithAnalytics.getItem().getBrand());
                aVar13.f74438c = aVar13.f74438c || iMProductWithAnalytics.getItem().getInStock();
                String str3 = aVar13.f74439d;
                if (Intrinsics.e(this.f54511f, "store-menu-search-instamart")) {
                    InstamartProduct item = iMProductWithAnalytics.getItem();
                    if (n0.A(item)) {
                        variation = null;
                    } else {
                        Iterator<T> it = item.getVariations().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                variation = item.getVariations().get(0);
                                break;
                            } else {
                                variation = (Variation) it.next();
                                if (variation.isListingVariant()) {
                                }
                            }
                        }
                        if (variation != null || (shortDescription = variation.getShortDescription()) == null) {
                        }
                        aVar13.f74439d = str3.concat(shortDescription);
                        i2 = i3;
                    }
                    if (variation != null) {
                    }
                    aVar13.f74439d = str3.concat(shortDescription);
                    i2 = i3;
                }
                String shortDescription = "";
                aVar13.f74439d = str3.concat(shortDescription);
                i2 = i3;
            }
        }
        List items3 = this.f54509d.getData().getItems();
        if (items3 != null) {
            List list = items3;
            ArrayList arrayList = new ArrayList(b0.q(list, 10));
            int i4 = 0;
            for (Object obj2 : list) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    a0.p();
                    throw null;
                }
                IMProductWithAnalytics iMProductWithAnalytics2 = (IMProductWithAnalytics) obj2;
                f0 f0Var = this.x;
                if (f0Var == null) {
                    Intrinsics.l("genericInstamartItemViewModelFactory");
                    throw null;
                }
                in.swiggy.android.widget.instamart.item.kit.interfaces.a aVarJ = f0Var.j(i4, observableInt, this.f54510e, iMProductWithAnalytics2, aVar13);
                if (aVarJ instanceof in.swiggy.android.widget.instamart.item.kit.c) {
                    aVar13.f74440e = Math.max(aVar13.f74440e, ((in.swiggy.android.widget.instamart.item.kit.c) aVarJ).b());
                }
                arrayList.add(aVarJ);
                i4 = i5;
            }
            this.D.addAll(arrayList);
        }
        String title = this.f54509d.getData().getTitle();
        if (title == null) {
            title = "";
        }
        this.F.f(title);
        List categories = this.f54509d.getData().getCategories();
        String imageId4 = (categories == null || (aVar6 = (in.swiggy.android.tejas.im.crossitems.data.a) CollectionsKt.W(0, categories)) == null) ? null : aVar6.getImageId();
        ObservableField observableField = this.I;
        if (imageId4 == null || imageId4.length() == 0) {
            observableField.f(Boolean.FALSE);
        } else {
            observableField.f(Boolean.TRUE);
            List categories2 = this.f54509d.getData().getCategories();
            if (categories2 == null || (aVar5 = (in.swiggy.android.tejas.im.crossitems.data.a) CollectionsKt.W(0, categories2)) == null || (imageId3 = aVar5.getImageId()) == null) {
                imageId3 = "";
            }
            this.H.f(imageId3);
        }
        List categories3 = this.f54509d.getData().getCategories();
        String imageId5 = (categories3 == null || (aVar4 = (in.swiggy.android.tejas.im.crossitems.data.a) CollectionsKt.W(1, categories3)) == null) ? null : aVar4.getImageId();
        ObservableField observableField2 = this.K;
        if (imageId5 == null || imageId5.length() == 0) {
            observableField2.f(Boolean.FALSE);
        } else {
            observableField2.f(Boolean.TRUE);
            List categories4 = this.f54509d.getData().getCategories();
            if (categories4 == null || (aVar3 = (in.swiggy.android.tejas.im.crossitems.data.a) CollectionsKt.W(1, categories4)) == null || (imageId2 = aVar3.getImageId()) == null) {
                imageId2 = "";
            }
            this.J.f(imageId2);
        }
        List categories5 = this.f54509d.getData().getCategories();
        String imageId6 = (categories5 == null || (aVar2 = (in.swiggy.android.tejas.im.crossitems.data.a) CollectionsKt.W(2, categories5)) == null) ? null : aVar2.getImageId();
        ObservableField observableField3 = this.M;
        if (imageId6 == null || imageId6.length() == 0) {
            observableField3.f(Boolean.FALSE);
        } else {
            observableField3.f(Boolean.TRUE);
            List categories6 = this.f54509d.getData().getCategories();
            if (categories6 == null || (aVar = (in.swiggy.android.tejas.im.crossitems.data.a) CollectionsKt.W(2, categories6)) == null || (imageId = aVar.getImageId()) == null) {
                imageId = "";
            }
            this.L.f(imageId);
        }
        List categories7 = this.f54509d.getData().getCategories();
        int size = categories7 != null ? categories7.size() : 0;
        ObservableField observableField4 = this.O;
        if (size > 3) {
            observableField4.f(Boolean.TRUE);
            this.N.f(S3().d(h.cross_sell_more_text, Integer.valueOf(size - 3)));
        } else {
            observableField4.f(Boolean.FALSE);
        }
        StringBuilder sb = new StringBuilder();
        List categories8 = this.f54509d.getData().getCategories();
        if (categories8 != null) {
            int size2 = categories8.size();
            for (int i6 = 0; i6 < size2 && i6 <= 2; i6++) {
                sb.append(((in.swiggy.android.tejas.im.crossitems.data.a) categories8.get(i6)).getCategory());
                if (i6 == 2 || i6 == categories8.size() - 1) {
                    sb.append(" items");
                } else {
                    sb.append(", ");
                }
            }
        }
        this.P.f(sb.toString());
        W3();
        if (this.C) {
            return;
        }
        this.C = true;
        AnalyticsData analyticsData3 = this.f54512g;
        if (analyticsData3 != null && (impressionObjectName = analyticsData3.getImpressionObjectName()) != null) {
            str2 = impressionObjectName;
        }
        in.swiggy.android.analytics.gtm.c cVarR3 = R3(str2);
        if (cVarR3 != null) {
            in.swiggy.android.analytics.interfaces.a aVar14 = this.f54518m;
            if (aVar14 == null) {
                Intrinsics.l("eventHandler");
                throw null;
            }
            aVar14.a(cVarR3);
        }
    }

    @Override // in.swiggy.android.instamart_widgets_kit.crossitems.a
    public final void U0(boolean z) {
        this.U.f(z);
        W3();
    }

    public final boolean U3() {
        return this.f54509d.getData().getViewType() == ItemWidgetType.VIEW_TYPE_OPEN_ITEM_COLLECTION;
    }

    public final boolean V3() {
        return this.f54509d.getData().getViewType() == ItemWidgetType.VIEW_TYPE_OIC_V4 || this.f54509d.getData().getViewType() == ItemWidgetType.VIEW_TYPE_OIC_V4_PRICE_FIRST;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0036  */
    /* JADX WARN: Code duplicated, block: B:16:0x0038  */
    public final void W3() {
        HashMap map = this.f54515j;
        float f2 = 0.85f;
        if ((map != null ? (WidgetVariant) map.get(q.a(CrossSellItemsEntity.class)) : null) != WidgetVariant.VARIANT_PDP) {
            WidgetVariant widgetVariant = map != null ? (WidgetVariant) map.get(q.a(CrossSellItemsEntity.class)) : null;
            WidgetVariant widgetVariant2 = WidgetVariant.VARIANT_SPLIT_CARD_ITEM;
            ObservableBoolean observableBoolean = this.U;
            if (widgetVariant == widgetVariant2) {
                if (observableBoolean.b) {
                    f2 = 0.15f;
                } else {
                    f2 = 0.75f;
                }
            } else if (Intrinsics.e(this.Q.b, Boolean.TRUE)) {
                if (observableBoolean.b) {
                    f2 = 0.15f;
                } else if (this.V.b) {
                    f2 = 0.5f;
                }
            } else if (observableBoolean.b) {
                f2 = 0.2f;
            } else {
                f2 = 0.75f;
            }
        }
        this.W.f(Float.valueOf(f2));
    }

    @Override // in.swiggy.android.instamart_widgets_kit.crossitems.a
    public final void b2(boolean z) {
        this.Z = z;
    }

    @Override // in.swiggy.android.imCart.listeners.n
    public final void f(boolean z) {
        dagger.a aVar = this.u;
        if (aVar == null) {
            Intrinsics.l("maxSaverStateUpdateHandler");
            throw null;
        }
        ((in.swiggy.android.imCart.listeners.l) aVar.get()).getClass();
        in.swiggy.android.imCart.listeners.l.a(this.D, z);
    }

    @Override // in.swiggy.android.instamart_widgets_kit.crossitems.a
    public final void g3(in.swiggy.android.instamart_widgets_kit.crossitems.a aVar) {
        b bVar = aVar instanceof b ? (b) aVar : null;
        if (bVar == null) {
            return;
        }
        this.Z = bVar.Z;
        this.c0 = bVar.c0;
        CrossSellItemsEntity crossSellItemsEntity = bVar.f54509d;
        AnalyticsData analyticsData = bVar.f54512g;
        HashMap map = bVar.f54514i;
        boolean z = bVar.U.b;
        boolean z2 = bVar.V.b;
        if (crossSellItemsEntity == null || analyticsData == null) {
            return;
        }
        this.f54509d = crossSellItemsEntity;
        this.f54512g = analyticsData;
        this.f54514i = map;
        this.U.f(z);
        this.V.f(z2);
        this.D.clear();
        if (Intrinsics.e(this.G.b, Boolean.FALSE)) {
            this.X.invoke();
        }
        T3();
        Integer intOrNull = StringsKt.toIntOrNull(crossSellItemsEntity.getWidgetId());
        this.E.f(intOrNull != null ? intOrNull.intValue() : 1);
    }

    @Override // in.swiggy.android.imCart.listeners.b
    public final void n1(i iVar) {
        iVar.getClass();
        for (in.swiggy.android.mvvm.base.a aVar : this.D) {
            if (aVar instanceof in.swiggy.android.imCart.listeners.b) {
                ((in.swiggy.android.imCart.listeners.b) aVar).n1(iVar);
            }
        }
    }

    @Override // in.swiggy.android.instamart_widgets_kit.crossitems.a
    public final void q3(in.swiggy.android.widget.instamart.item.kit.interfaces.c cVar) {
        this.c0 = cVar;
    }

    @Override // in.swiggy.android.instamart_widgets_kit.crossitems.a
    public final boolean r2() {
        return this.Z;
    }

    @Override // in.swiggy.android.instamart_widgets_kit.crossitems.a
    public final boolean x3() {
        return false;
    }

    @Override // in.swiggy.android.instamart_widgets_kit.crossitems.a
    public final void d3() {
    }
}
