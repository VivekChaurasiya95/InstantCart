package in.swiggy.android.instamart_widgets.oos;

import android.content.SharedPreferences;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.ui.f;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.imCart.operations.i;
import in.swiggy.android.imCart.y;
import in.swiggy.android.instamart.repository.g;
import in.swiggy.android.instamart_base.items.ItemWidgetType;
import in.swiggy.android.listingkit.interfaces.w;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.CardGrid;
import in.swiggy.android.tejas.commons.listing.grid.model.ContainerStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.tejas.im.oos.data.OutOfStockEntity;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import in.swiggy.android.widget.instamart.item.grid.viewModel.f0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.imCart.listeners.b, in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.instamart_widgets_kit.pdp.a, w {
    public in.swiggy.android.commonsui.utils.dls.a A;
    public f0 B;
    public final Lazy C;
    public final ObservableField D;
    public final ObservableField E;
    public final ObservableField F;
    public final ObservableInt G;
    public final Lazy H;
    public final a I;
    public final in.swiggy.android.instamart_widgets_kit.utils.b J;
    public final int K;
    public final Lazy L;
    public final ArrayList M;
    public final ObservableField N;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final OutOfStockEntity f54730d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BusinessLine f54731e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f54732f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AnalyticsData f54733g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function0 f54734h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashMap f54735i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final HashMap f54736j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final k f54737k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public j f54738l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f54739m;
    public in.swiggy.android.listingkit.interfaces.k n;
    public y o;
    public SharedPreferences p;
    public in.swiggy.android.analytics.interfaces.a q;
    public g r;
    public in.swiggy.android.widget.instamart.item.kit.dependencies.a s;
    public in.swiggy.android.gridsectionfactory.view.a t;
    public in.swiggy.android.listingkit.handlers.c u;
    public in.swiggy.android.commonsui.lifecycle.a v;
    public dagger.a w;
    public final Lazy x;
    public boolean y;
    public boolean z;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11, types: [in.swiggy.android.instamart_widgets.oos.a] */
    public c(OutOfStockEntity outOfStockEntity, BusinessLine businessLine, String str, AnalyticsData analyticsData, Function0 function0, HashMap map, HashMap map2, k kVar) {
        List items;
        outOfStockEntity.getClass();
        businessLine.getClass();
        str.getClass();
        kVar.getClass();
        this.f54730d = outOfStockEntity;
        this.f54731e = businessLine;
        this.f54732f = str;
        this.f54733g = analyticsData;
        this.f54734h = function0;
        this.f54735i = map;
        this.f54736j = map2;
        this.f54737k = kVar;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.x = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.oos.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List items2;
                String strName;
                Padding padding;
                int i2 = objArr;
                c cVar = this.b;
                ArrayList arrayList = null;
                switch (i2) {
                    case 0:
                        dagger.a aVar = cVar.w;
                        if (aVar == null) {
                            Intrinsics.l("featureFlag");
                            throw null;
                        }
                        Object obj = aVar.get();
                        obj.getClass();
                        String value = ((IFeatureFlags) obj).getValue("im_pdp_ard_changes");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    case 1:
                        in.swiggy.android.gridsectionfactory.view.a aVar2 = cVar.t;
                        if (aVar2 != null) {
                            return new HashMap(aVar2.f51724a);
                        }
                        Intrinsics.l("viewMappingRegistry");
                        throw null;
                    case 2:
                        HashMap map3 = cVar.f54736j;
                        WidgetVariant widgetVariant = map3 != null ? (WidgetVariant) map3.get(q.a(OutOfStockEntity.class)) : null;
                        WidgetVariant widgetVariant2 = WidgetVariant.VARIANT_INSTAMART_SEARCH;
                        k kVar2 = cVar.f54737k;
                        return new ObservableField(Integer.valueOf(widgetVariant == widgetVariant2 ? kVar2.a(f.white) : kVar2.a(in.swiggy.android.dls.g.slate05)));
                    case 3:
                        in.swiggy.android.listingkit.interfaces.k kVar3 = cVar.n;
                        if (kVar3 == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        OutOfStockEntity outOfStockEntity2 = cVar.f54730d;
                        in.swiggy.android.tejas.commons.instamart.grid.models.a items3 = outOfStockEntity2.getData().getItems();
                        if (items3 == null || (items2 = items3.getItems()) == null) {
                            items2 = EmptyList.f87280a;
                        }
                        ItemWidgetType viewType = outOfStockEntity2.getData().getViewType();
                        if (viewType == null) {
                            viewType = ItemWidgetType.VIEW_TYPE_FULL_WIDTH_ITEM_COLLECTION;
                        }
                        int i3 = b.f54729a[viewType.ordinal()];
                        int i4 = 1;
                        int i5 = 4;
                        int i6 = 2;
                        int i7 = (i3 == 1 || !(i3 == 2 || i3 == 3 || i3 == 4 || i3 == 5)) ? 2 : 3;
                        ArrayList arrayList2 = new ArrayList();
                        for (List list : CollectionsKt.M(items2, i7)) {
                            int[] iArr = b.f54729a;
                            int i8 = iArr[viewType.ordinal()];
                            ArrayList arrayList3 = arrayList;
                            float f2 = i8 != i6 ? (i8 == 3 || i8 == i5) ? 8.0f : 0.0f : 14.0f;
                            Padding padding2 = new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            int i9 = iArr[viewType.ordinal()];
                            if (i9 == i4) {
                                padding = new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            } else if (i9 == 3 || i9 == i5) {
                                padding = new Padding(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 16.0f);
                            } else {
                                padding = i9 != 5 ? new Padding(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14.0f, 18.0f) : new Padding(12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 18.0f);
                            }
                            GridLayout gridLayout = new GridLayout(1, i7, false, false, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, padding2, null, new ContainerStyle(padding, null, null, null, null, null, null, null, null, 510, null), null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, 16775808, null);
                            ItemWidgetType viewType2 = outOfStockEntity2.getData().getViewType();
                            if (viewType2 == null) {
                                viewType2 = ItemWidgetType.VIEW_TYPE_FULL_WIDTH_ITEM_COLLECTION;
                            }
                            ItemWidgetType itemWidgetType = viewType2;
                            in.swiggy.android.tejas.commons.instamart.grid.models.a items4 = outOfStockEntity2.getData().getItems();
                            arrayList2.add(new GridEntity(new CardGrid(null, gridLayout, new in.swiggy.android.tejas.commons.instamart.grid.models.a(itemWidgetType, list, items4 != null ? items4.getStyle() : arrayList3, null, null, null, null, 2024), "", null, null, false, null, null, false, false, null, null, null, 16368, null), null, null, null, null, false, null, null, null, 510, null));
                            i4 = 1;
                            i5 = 4;
                            i6 = 2;
                            arrayList = arrayList3;
                        }
                        ArrayList arrayList4 = arrayList;
                        Pair pair = new Pair("INSTAMART_PRODUCT", arrayList2);
                        String title = outOfStockEntity2.getData().getTitle();
                        if (title == null) {
                            title = "";
                        }
                        Pair pair2 = new Pair("INSTAMART_TITLE", title);
                        ItemWidgetType viewType3 = outOfStockEntity2.getData().getViewType();
                        if (viewType3 == null || (strName = viewType3.name()) == null) {
                            strName = "VIEW_TYPE_FULL_WIDTH_ITEM_COLLECTION";
                        }
                        HashMap mapE = p0.e(pair, pair2, new Pair("INSTAMART_WIDGET_TYPE", strName));
                        Function0 function1 = cVar.f54734h;
                        kVar3.r("OPEN_OOS", "", mapE, function1 != null ? (ArrayList) function1.invoke() : arrayList4, cVar.f54735i);
                        cVar.onClick();
                        return Unit.f87273a;
                    default:
                        y yVar = cVar.o;
                        if (yVar == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        in.swiggy.android.listingkit.interfaces.k kVar4 = cVar.n;
                        if (kVar4 == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        SharedPreferences sharedPreferences = cVar.p;
                        if (sharedPreferences != null) {
                            return new in.swiggy.android.imCart.listeners.j(yVar, kVar4, sharedPreferences);
                        }
                        Intrinsics.l("lynxSharedPreferences");
                        throw null;
                }
            }
        });
        final int i2 = 1;
        this.C = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0(this) { // from class: in.swiggy.android.instamart_widgets.oos.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List items2;
                String strName;
                Padding padding;
                int i3 = i2;
                c cVar = this.b;
                ArrayList arrayList = null;
                switch (i3) {
                    case 0:
                        dagger.a aVar = cVar.w;
                        if (aVar == null) {
                            Intrinsics.l("featureFlag");
                            throw null;
                        }
                        Object obj = aVar.get();
                        obj.getClass();
                        String value = ((IFeatureFlags) obj).getValue("im_pdp_ard_changes");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    case 1:
                        in.swiggy.android.gridsectionfactory.view.a aVar2 = cVar.t;
                        if (aVar2 != null) {
                            return new HashMap(aVar2.f51724a);
                        }
                        Intrinsics.l("viewMappingRegistry");
                        throw null;
                    case 2:
                        HashMap map3 = cVar.f54736j;
                        WidgetVariant widgetVariant = map3 != null ? (WidgetVariant) map3.get(q.a(OutOfStockEntity.class)) : null;
                        WidgetVariant widgetVariant2 = WidgetVariant.VARIANT_INSTAMART_SEARCH;
                        k kVar2 = cVar.f54737k;
                        return new ObservableField(Integer.valueOf(widgetVariant == widgetVariant2 ? kVar2.a(f.white) : kVar2.a(in.swiggy.android.dls.g.slate05)));
                    case 3:
                        in.swiggy.android.listingkit.interfaces.k kVar3 = cVar.n;
                        if (kVar3 == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        OutOfStockEntity outOfStockEntity2 = cVar.f54730d;
                        in.swiggy.android.tejas.commons.instamart.grid.models.a items3 = outOfStockEntity2.getData().getItems();
                        if (items3 == null || (items2 = items3.getItems()) == null) {
                            items2 = EmptyList.f87280a;
                        }
                        ItemWidgetType viewType = outOfStockEntity2.getData().getViewType();
                        if (viewType == null) {
                            viewType = ItemWidgetType.VIEW_TYPE_FULL_WIDTH_ITEM_COLLECTION;
                        }
                        int i4 = b.f54729a[viewType.ordinal()];
                        int i5 = 1;
                        int i6 = 4;
                        int i7 = 2;
                        int i8 = (i4 == 1 || !(i4 == 2 || i4 == 3 || i4 == 4 || i4 == 5)) ? 2 : 3;
                        ArrayList arrayList2 = new ArrayList();
                        for (List list : CollectionsKt.M(items2, i8)) {
                            int[] iArr = b.f54729a;
                            int i9 = iArr[viewType.ordinal()];
                            ArrayList arrayList3 = arrayList;
                            float f2 = i9 != i7 ? (i9 == 3 || i9 == i6) ? 8.0f : 0.0f : 14.0f;
                            Padding padding2 = new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            int i10 = iArr[viewType.ordinal()];
                            if (i10 == i5) {
                                padding = new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            } else if (i10 == 3 || i10 == i6) {
                                padding = new Padding(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 16.0f);
                            } else {
                                padding = i10 != 5 ? new Padding(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14.0f, 18.0f) : new Padding(12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 18.0f);
                            }
                            GridLayout gridLayout = new GridLayout(1, i8, false, false, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, padding2, null, new ContainerStyle(padding, null, null, null, null, null, null, null, null, 510, null), null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, 16775808, null);
                            ItemWidgetType viewType2 = outOfStockEntity2.getData().getViewType();
                            if (viewType2 == null) {
                                viewType2 = ItemWidgetType.VIEW_TYPE_FULL_WIDTH_ITEM_COLLECTION;
                            }
                            ItemWidgetType itemWidgetType = viewType2;
                            in.swiggy.android.tejas.commons.instamart.grid.models.a items4 = outOfStockEntity2.getData().getItems();
                            arrayList2.add(new GridEntity(new CardGrid(null, gridLayout, new in.swiggy.android.tejas.commons.instamart.grid.models.a(itemWidgetType, list, items4 != null ? items4.getStyle() : arrayList3, null, null, null, null, 2024), "", null, null, false, null, null, false, false, null, null, null, 16368, null), null, null, null, null, false, null, null, null, 510, null));
                            i5 = 1;
                            i6 = 4;
                            i7 = 2;
                            arrayList = arrayList3;
                        }
                        ArrayList arrayList4 = arrayList;
                        Pair pair = new Pair("INSTAMART_PRODUCT", arrayList2);
                        String title = outOfStockEntity2.getData().getTitle();
                        if (title == null) {
                            title = "";
                        }
                        Pair pair2 = new Pair("INSTAMART_TITLE", title);
                        ItemWidgetType viewType3 = outOfStockEntity2.getData().getViewType();
                        if (viewType3 == null || (strName = viewType3.name()) == null) {
                            strName = "VIEW_TYPE_FULL_WIDTH_ITEM_COLLECTION";
                        }
                        HashMap mapE = p0.e(pair, pair2, new Pair("INSTAMART_WIDGET_TYPE", strName));
                        Function0 function1 = cVar.f54734h;
                        kVar3.r("OPEN_OOS", "", mapE, function1 != null ? (ArrayList) function1.invoke() : arrayList4, cVar.f54735i);
                        cVar.onClick();
                        return Unit.f87273a;
                    default:
                        y yVar = cVar.o;
                        if (yVar == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        in.swiggy.android.listingkit.interfaces.k kVar4 = cVar.n;
                        if (kVar4 == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        SharedPreferences sharedPreferences = cVar.p;
                        if (sharedPreferences != null) {
                            return new in.swiggy.android.imCart.listeners.j(yVar, kVar4, sharedPreferences);
                        }
                        Intrinsics.l("lynxSharedPreferences");
                        throw null;
                }
            }
        });
        this.D = new ObservableField("");
        this.E = new ObservableField("");
        this.F = new ObservableField("");
        this.G = new ObservableInt(0);
        final int i3 = 2;
        this.H = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.oos.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List items2;
                String strName;
                Padding padding;
                int i4 = i3;
                c cVar = this.b;
                ArrayList arrayList = null;
                switch (i4) {
                    case 0:
                        dagger.a aVar = cVar.w;
                        if (aVar == null) {
                            Intrinsics.l("featureFlag");
                            throw null;
                        }
                        Object obj = aVar.get();
                        obj.getClass();
                        String value = ((IFeatureFlags) obj).getValue("im_pdp_ard_changes");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    case 1:
                        in.swiggy.android.gridsectionfactory.view.a aVar2 = cVar.t;
                        if (aVar2 != null) {
                            return new HashMap(aVar2.f51724a);
                        }
                        Intrinsics.l("viewMappingRegistry");
                        throw null;
                    case 2:
                        HashMap map3 = cVar.f54736j;
                        WidgetVariant widgetVariant = map3 != null ? (WidgetVariant) map3.get(q.a(OutOfStockEntity.class)) : null;
                        WidgetVariant widgetVariant2 = WidgetVariant.VARIANT_INSTAMART_SEARCH;
                        k kVar2 = cVar.f54737k;
                        return new ObservableField(Integer.valueOf(widgetVariant == widgetVariant2 ? kVar2.a(f.white) : kVar2.a(in.swiggy.android.dls.g.slate05)));
                    case 3:
                        in.swiggy.android.listingkit.interfaces.k kVar3 = cVar.n;
                        if (kVar3 == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        OutOfStockEntity outOfStockEntity2 = cVar.f54730d;
                        in.swiggy.android.tejas.commons.instamart.grid.models.a items3 = outOfStockEntity2.getData().getItems();
                        if (items3 == null || (items2 = items3.getItems()) == null) {
                            items2 = EmptyList.f87280a;
                        }
                        ItemWidgetType viewType = outOfStockEntity2.getData().getViewType();
                        if (viewType == null) {
                            viewType = ItemWidgetType.VIEW_TYPE_FULL_WIDTH_ITEM_COLLECTION;
                        }
                        int i5 = b.f54729a[viewType.ordinal()];
                        int i6 = 1;
                        int i7 = 4;
                        int i8 = 2;
                        int i9 = (i5 == 1 || !(i5 == 2 || i5 == 3 || i5 == 4 || i5 == 5)) ? 2 : 3;
                        ArrayList arrayList2 = new ArrayList();
                        for (List list : CollectionsKt.M(items2, i9)) {
                            int[] iArr = b.f54729a;
                            int i10 = iArr[viewType.ordinal()];
                            ArrayList arrayList3 = arrayList;
                            float f2 = i10 != i8 ? (i10 == 3 || i10 == i7) ? 8.0f : 0.0f : 14.0f;
                            Padding padding2 = new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            int i11 = iArr[viewType.ordinal()];
                            if (i11 == i6) {
                                padding = new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            } else if (i11 == 3 || i11 == i7) {
                                padding = new Padding(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 16.0f);
                            } else {
                                padding = i11 != 5 ? new Padding(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14.0f, 18.0f) : new Padding(12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 18.0f);
                            }
                            GridLayout gridLayout = new GridLayout(1, i9, false, false, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, padding2, null, new ContainerStyle(padding, null, null, null, null, null, null, null, null, 510, null), null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, 16775808, null);
                            ItemWidgetType viewType2 = outOfStockEntity2.getData().getViewType();
                            if (viewType2 == null) {
                                viewType2 = ItemWidgetType.VIEW_TYPE_FULL_WIDTH_ITEM_COLLECTION;
                            }
                            ItemWidgetType itemWidgetType = viewType2;
                            in.swiggy.android.tejas.commons.instamart.grid.models.a items4 = outOfStockEntity2.getData().getItems();
                            arrayList2.add(new GridEntity(new CardGrid(null, gridLayout, new in.swiggy.android.tejas.commons.instamart.grid.models.a(itemWidgetType, list, items4 != null ? items4.getStyle() : arrayList3, null, null, null, null, 2024), "", null, null, false, null, null, false, false, null, null, null, 16368, null), null, null, null, null, false, null, null, null, 510, null));
                            i6 = 1;
                            i7 = 4;
                            i8 = 2;
                            arrayList = arrayList3;
                        }
                        ArrayList arrayList4 = arrayList;
                        Pair pair = new Pair("INSTAMART_PRODUCT", arrayList2);
                        String title = outOfStockEntity2.getData().getTitle();
                        if (title == null) {
                            title = "";
                        }
                        Pair pair2 = new Pair("INSTAMART_TITLE", title);
                        ItemWidgetType viewType3 = outOfStockEntity2.getData().getViewType();
                        if (viewType3 == null || (strName = viewType3.name()) == null) {
                            strName = "VIEW_TYPE_FULL_WIDTH_ITEM_COLLECTION";
                        }
                        HashMap mapE = p0.e(pair, pair2, new Pair("INSTAMART_WIDGET_TYPE", strName));
                        Function0 function1 = cVar.f54734h;
                        kVar3.r("OPEN_OOS", "", mapE, function1 != null ? (ArrayList) function1.invoke() : arrayList4, cVar.f54735i);
                        cVar.onClick();
                        return Unit.f87273a;
                    default:
                        y yVar = cVar.o;
                        if (yVar == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        in.swiggy.android.listingkit.interfaces.k kVar4 = cVar.n;
                        if (kVar4 == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        SharedPreferences sharedPreferences = cVar.p;
                        if (sharedPreferences != null) {
                            return new in.swiggy.android.imCart.listeners.j(yVar, kVar4, sharedPreferences);
                        }
                        Intrinsics.l("lynxSharedPreferences");
                        throw null;
                }
            }
        });
        final int i4 = 3;
        this.I = new Function0(this) { // from class: in.swiggy.android.instamart_widgets.oos.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List items2;
                String strName;
                Padding padding;
                int i5 = i4;
                c cVar = this.b;
                ArrayList arrayList = null;
                switch (i5) {
                    case 0:
                        dagger.a aVar = cVar.w;
                        if (aVar == null) {
                            Intrinsics.l("featureFlag");
                            throw null;
                        }
                        Object obj = aVar.get();
                        obj.getClass();
                        String value = ((IFeatureFlags) obj).getValue("im_pdp_ard_changes");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    case 1:
                        in.swiggy.android.gridsectionfactory.view.a aVar2 = cVar.t;
                        if (aVar2 != null) {
                            return new HashMap(aVar2.f51724a);
                        }
                        Intrinsics.l("viewMappingRegistry");
                        throw null;
                    case 2:
                        HashMap map3 = cVar.f54736j;
                        WidgetVariant widgetVariant = map3 != null ? (WidgetVariant) map3.get(q.a(OutOfStockEntity.class)) : null;
                        WidgetVariant widgetVariant2 = WidgetVariant.VARIANT_INSTAMART_SEARCH;
                        k kVar2 = cVar.f54737k;
                        return new ObservableField(Integer.valueOf(widgetVariant == widgetVariant2 ? kVar2.a(f.white) : kVar2.a(in.swiggy.android.dls.g.slate05)));
                    case 3:
                        in.swiggy.android.listingkit.interfaces.k kVar3 = cVar.n;
                        if (kVar3 == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        OutOfStockEntity outOfStockEntity2 = cVar.f54730d;
                        in.swiggy.android.tejas.commons.instamart.grid.models.a items3 = outOfStockEntity2.getData().getItems();
                        if (items3 == null || (items2 = items3.getItems()) == null) {
                            items2 = EmptyList.f87280a;
                        }
                        ItemWidgetType viewType = outOfStockEntity2.getData().getViewType();
                        if (viewType == null) {
                            viewType = ItemWidgetType.VIEW_TYPE_FULL_WIDTH_ITEM_COLLECTION;
                        }
                        int i6 = b.f54729a[viewType.ordinal()];
                        int i7 = 1;
                        int i8 = 4;
                        int i9 = 2;
                        int i10 = (i6 == 1 || !(i6 == 2 || i6 == 3 || i6 == 4 || i6 == 5)) ? 2 : 3;
                        ArrayList arrayList2 = new ArrayList();
                        for (List list : CollectionsKt.M(items2, i10)) {
                            int[] iArr = b.f54729a;
                            int i11 = iArr[viewType.ordinal()];
                            ArrayList arrayList3 = arrayList;
                            float f2 = i11 != i9 ? (i11 == 3 || i11 == i8) ? 8.0f : 0.0f : 14.0f;
                            Padding padding2 = new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            int i12 = iArr[viewType.ordinal()];
                            if (i12 == i7) {
                                padding = new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            } else if (i12 == 3 || i12 == i8) {
                                padding = new Padding(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 16.0f);
                            } else {
                                padding = i12 != 5 ? new Padding(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14.0f, 18.0f) : new Padding(12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 18.0f);
                            }
                            GridLayout gridLayout = new GridLayout(1, i10, false, false, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, padding2, null, new ContainerStyle(padding, null, null, null, null, null, null, null, null, 510, null), null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, 16775808, null);
                            ItemWidgetType viewType2 = outOfStockEntity2.getData().getViewType();
                            if (viewType2 == null) {
                                viewType2 = ItemWidgetType.VIEW_TYPE_FULL_WIDTH_ITEM_COLLECTION;
                            }
                            ItemWidgetType itemWidgetType = viewType2;
                            in.swiggy.android.tejas.commons.instamart.grid.models.a items4 = outOfStockEntity2.getData().getItems();
                            arrayList2.add(new GridEntity(new CardGrid(null, gridLayout, new in.swiggy.android.tejas.commons.instamart.grid.models.a(itemWidgetType, list, items4 != null ? items4.getStyle() : arrayList3, null, null, null, null, 2024), "", null, null, false, null, null, false, false, null, null, null, 16368, null), null, null, null, null, false, null, null, null, 510, null));
                            i7 = 1;
                            i8 = 4;
                            i9 = 2;
                            arrayList = arrayList3;
                        }
                        ArrayList arrayList4 = arrayList;
                        Pair pair = new Pair("INSTAMART_PRODUCT", arrayList2);
                        String title = outOfStockEntity2.getData().getTitle();
                        if (title == null) {
                            title = "";
                        }
                        Pair pair2 = new Pair("INSTAMART_TITLE", title);
                        ItemWidgetType viewType3 = outOfStockEntity2.getData().getViewType();
                        if (viewType3 == null || (strName = viewType3.name()) == null) {
                            strName = "VIEW_TYPE_FULL_WIDTH_ITEM_COLLECTION";
                        }
                        HashMap mapE = p0.e(pair, pair2, new Pair("INSTAMART_WIDGET_TYPE", strName));
                        Function0 function1 = cVar.f54734h;
                        kVar3.r("OPEN_OOS", "", mapE, function1 != null ? (ArrayList) function1.invoke() : arrayList4, cVar.f54735i);
                        cVar.onClick();
                        return Unit.f87273a;
                    default:
                        y yVar = cVar.o;
                        if (yVar == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        in.swiggy.android.listingkit.interfaces.k kVar4 = cVar.n;
                        if (kVar4 == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        SharedPreferences sharedPreferences = cVar.p;
                        if (sharedPreferences != null) {
                            return new in.swiggy.android.imCart.listeners.j(yVar, kVar4, sharedPreferences);
                        }
                        Intrinsics.l("lynxSharedPreferences");
                        throw null;
                }
            }
        };
        this.J = new in.swiggy.android.instamart_widgets_kit.utils.b(Integer.valueOf(in.swiggy.android.commonsui.ui.g.dimen_16dp), Integer.valueOf(in.swiggy.android.commonsui.ui.g.dimen_16dp), Integer.valueOf(in.swiggy.android.commonsui.ui.g.dimen_12dp));
        Integer noOfItems = outOfStockEntity.getData().getNoOfItems();
        int iIntValue = noOfItems != null ? noOfItems.intValue() : 0;
        in.swiggy.android.tejas.commons.instamart.grid.models.a items2 = outOfStockEntity.getData().getItems();
        this.K = Math.min(iIntValue, (items2 == null || (items = items2.getItems()) == null) ? 0 : items.size());
        final int i5 = 4;
        this.L = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.instamart_widgets.oos.a
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                List items3;
                String strName;
                Padding padding;
                int i6 = i5;
                c cVar = this.b;
                ArrayList arrayList = null;
                switch (i6) {
                    case 0:
                        dagger.a aVar = cVar.w;
                        if (aVar == null) {
                            Intrinsics.l("featureFlag");
                            throw null;
                        }
                        Object obj = aVar.get();
                        obj.getClass();
                        String value = ((IFeatureFlags) obj).getValue("im_pdp_ard_changes");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    case 1:
                        in.swiggy.android.gridsectionfactory.view.a aVar2 = cVar.t;
                        if (aVar2 != null) {
                            return new HashMap(aVar2.f51724a);
                        }
                        Intrinsics.l("viewMappingRegistry");
                        throw null;
                    case 2:
                        HashMap map3 = cVar.f54736j;
                        WidgetVariant widgetVariant = map3 != null ? (WidgetVariant) map3.get(q.a(OutOfStockEntity.class)) : null;
                        WidgetVariant widgetVariant2 = WidgetVariant.VARIANT_INSTAMART_SEARCH;
                        k kVar2 = cVar.f54737k;
                        return new ObservableField(Integer.valueOf(widgetVariant == widgetVariant2 ? kVar2.a(f.white) : kVar2.a(in.swiggy.android.dls.g.slate05)));
                    case 3:
                        in.swiggy.android.listingkit.interfaces.k kVar3 = cVar.n;
                        if (kVar3 == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        OutOfStockEntity outOfStockEntity2 = cVar.f54730d;
                        in.swiggy.android.tejas.commons.instamart.grid.models.a items4 = outOfStockEntity2.getData().getItems();
                        if (items4 == null || (items3 = items4.getItems()) == null) {
                            items3 = EmptyList.f87280a;
                        }
                        ItemWidgetType viewType = outOfStockEntity2.getData().getViewType();
                        if (viewType == null) {
                            viewType = ItemWidgetType.VIEW_TYPE_FULL_WIDTH_ITEM_COLLECTION;
                        }
                        int i7 = b.f54729a[viewType.ordinal()];
                        int i8 = 1;
                        int i9 = 4;
                        int i10 = 2;
                        int i11 = (i7 == 1 || !(i7 == 2 || i7 == 3 || i7 == 4 || i7 == 5)) ? 2 : 3;
                        ArrayList arrayList2 = new ArrayList();
                        for (List list : CollectionsKt.M(items3, i11)) {
                            int[] iArr = b.f54729a;
                            int i12 = iArr[viewType.ordinal()];
                            ArrayList arrayList3 = arrayList;
                            float f2 = i12 != i10 ? (i12 == 3 || i12 == i9) ? 8.0f : 0.0f : 14.0f;
                            Padding padding2 = new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            int i13 = iArr[viewType.ordinal()];
                            if (i13 == i8) {
                                padding = new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            } else if (i13 == 3 || i13 == i9) {
                                padding = new Padding(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 16.0f, 16.0f);
                            } else {
                                padding = i13 != 5 ? new Padding(16.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 14.0f, 18.0f) : new Padding(12.0f, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 12.0f, 18.0f);
                            }
                            GridLayout gridLayout = new GridLayout(1, i11, false, false, f2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, padding2, null, new ContainerStyle(padding, null, null, null, null, null, null, null, null, 510, null), null, false, null, null, null, null, null, null, null, null, null, null, null, null, null, 16775808, null);
                            ItemWidgetType viewType2 = outOfStockEntity2.getData().getViewType();
                            if (viewType2 == null) {
                                viewType2 = ItemWidgetType.VIEW_TYPE_FULL_WIDTH_ITEM_COLLECTION;
                            }
                            ItemWidgetType itemWidgetType = viewType2;
                            in.swiggy.android.tejas.commons.instamart.grid.models.a items5 = outOfStockEntity2.getData().getItems();
                            arrayList2.add(new GridEntity(new CardGrid(null, gridLayout, new in.swiggy.android.tejas.commons.instamart.grid.models.a(itemWidgetType, list, items5 != null ? items5.getStyle() : arrayList3, null, null, null, null, 2024), "", null, null, false, null, null, false, false, null, null, null, 16368, null), null, null, null, null, false, null, null, null, 510, null));
                            i8 = 1;
                            i9 = 4;
                            i10 = 2;
                            arrayList = arrayList3;
                        }
                        ArrayList arrayList4 = arrayList;
                        Pair pair = new Pair("INSTAMART_PRODUCT", arrayList2);
                        String title = outOfStockEntity2.getData().getTitle();
                        if (title == null) {
                            title = "";
                        }
                        Pair pair2 = new Pair("INSTAMART_TITLE", title);
                        ItemWidgetType viewType3 = outOfStockEntity2.getData().getViewType();
                        if (viewType3 == null || (strName = viewType3.name()) == null) {
                            strName = "VIEW_TYPE_FULL_WIDTH_ITEM_COLLECTION";
                        }
                        HashMap mapE = p0.e(pair, pair2, new Pair("INSTAMART_WIDGET_TYPE", strName));
                        Function0 function1 = cVar.f54734h;
                        kVar3.r("OPEN_OOS", "", mapE, function1 != null ? (ArrayList) function1.invoke() : arrayList4, cVar.f54735i);
                        cVar.onClick();
                        return Unit.f87273a;
                    default:
                        y yVar = cVar.o;
                        if (yVar == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        in.swiggy.android.listingkit.interfaces.k kVar4 = cVar.n;
                        if (kVar4 == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        SharedPreferences sharedPreferences = cVar.p;
                        if (sharedPreferences != null) {
                            return new in.swiggy.android.imCart.listeners.j(yVar, kVar4, sharedPreferences);
                        }
                        Intrinsics.l("lynxSharedPreferences");
                        throw null;
                }
            }
        });
        this.M = new ArrayList();
        this.N = new ObservableField(Boolean.valueOf((map2 != null ? (WidgetVariant) map2.get(q.a(OutOfStockEntity.class)) : null) == WidgetVariant.VARIANT_INSTAMART_SEARCH));
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.gtm.c G1(in.swiggy.android.analytics.gtm.c cVar) {
        Map<String, String> extraData;
        cVar.getClass();
        g gVar = this.r;
        LinkedHashMap linkedHashMap = null;
        linkedHashMap = null;
        if (gVar == null) {
            Intrinsics.l("searchDataRepository");
            throw null;
        }
        String str = gVar.a().f53999a;
        if (str == null) {
            str = "";
        }
        cVar.f30022h = str;
        AnalyticsData analyticsData = this.f54733g;
        if (analyticsData != null && (extraData = analyticsData.getExtraData()) != null) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(extraData);
            HashMap map = this.f54735i;
            if (map != null) {
                linkedHashMap2.putAll(map);
            }
            Function0 function0 = this.f54734h;
            ArrayList arrayList = function0 != null ? (ArrayList) function0.invoke() : null;
            if (arrayList != null) {
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                linkedHashMap2.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(arrayList));
            }
            linkedHashMap = linkedHashMap2;
        }
        cVar.o = linkedHashMap;
        return cVar;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        in.swiggy.android.analytics.interfaces.a aVar = this.q;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        return this.f54733g;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        if (((Boolean) this.x.getF87262a()).booleanValue() && this.z) {
            in.swiggy.android.commonsui.lifecycle.a aVar = this.v;
            if ((aVar != null ? aVar.f32296a : true) && !this.y) {
                this.y = true;
                for (in.swiggy.android.mvvm.base.a aVar2 : this.M) {
                    in.swiggy.android.widget.instamart.item.kit.interfaces.a aVar3 = aVar2 instanceof in.swiggy.android.widget.instamart.item.kit.interfaces.a ? (in.swiggy.android.widget.instamart.item.kit.interfaces.a) aVar2 : null;
                    if (aVar3 != null) {
                        aVar3.q();
                    }
                }
            }
        }
        super.n();
    }

    @Override // in.swiggy.android.imCart.listeners.b
    public final void n1(i iVar) {
        iVar.getClass();
        for (in.swiggy.android.mvvm.base.a aVar : this.M) {
            if (aVar instanceof in.swiggy.android.imCart.listeners.b) {
                ((in.swiggy.android.imCart.listeners.b) aVar).n1(iVar);
            }
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.w
    public final void w1() {
        n();
    }
}
