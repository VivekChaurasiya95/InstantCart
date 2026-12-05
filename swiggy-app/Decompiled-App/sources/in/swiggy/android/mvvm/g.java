package in.swiggy.android.mvvm;

import android.app.ActivityManager;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commonsui.model.AsyncLayoutType;
import in.swiggy.android.gridsectionfactory.prefetch.PreFetchMapKey;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.work.impl.l f57538a;
    public final in.swiggy.android.utils.deviceinfo.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IFeatureFlags f57539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Lazy f57540d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f57541e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f57542f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f57543g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f57544h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f57545i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f57546j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f57547k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f57548l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f57549m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;
    public final Lazy t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public static final int[] x = {4, 3, 2};
    public static final int[] y = {4, 3, 2};
    public static final int[] z = {8, 6, 4};
    public static final int[] A = {8, 6, 4};
    public static final int[] B = {4, 3, 2};
    public static final int[] C = {4, 3, 2};
    public static final int[] D = {10, 5, 3};

    public g(androidx.work.impl.l lVar, in.swiggy.android.utils.deviceinfo.b bVar, IFeatureFlags iFeatureFlags) {
        iFeatureFlags.getClass();
        this.f57538a = lVar;
        this.b = bVar;
        this.f57539c = iFeatureFlags;
        final int i2 = 0;
        this.f57540d = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mvvm.f
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                int[] iArr = g.y;
                g gVar = this.b;
                switch (i3) {
                    case 0:
                        in.swiggy.android.utils.deviceinfo.b bVar2 = gVar.b;
                        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                        Object systemService = bVar2.f68019a.getSystemService("activity");
                        systemService.getClass();
                        ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
                        return new in.swiggy.android.commonapp.prefetch.a(memoryInfo.totalMem);
                    case 1:
                        String value = gVar.f57539c.getValue("android_im_prefetch_oic_v4_grid_items");
                        if (value == null) {
                            value = "true";
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    case 2:
                        HashMap map = new HashMap();
                        map.put(Integer.valueOf(in.swiggy.android.widget_instamart_item.f.grid_full_width_horizontal_item), new in.swiggy.android.commonsui.model.a(0, 3));
                        map.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 3));
                        map.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_lite_list), gVar.a().a(iArr));
                        gVar.b(map, gVar.a().a(g.D));
                        map.put(Integer.valueOf(in.swiggy.android.instamart_widgets.f.inline_banner_layout), new in.swiggy.android.commonsui.model.a(0, 2));
                        map.put(Integer.valueOf(in.swiggy.android.searchcommons.k.im_search_tab_item), new in.swiggy.android.commonsui.model.a(0, 5));
                        map.putAll(gVar.f57538a.c(PreFetchMapKey.IM_SEARCH_PARENT));
                        return map;
                    case 3:
                        HashMap map2 = new HashMap();
                        gVar.b(map2, new in.swiggy.android.commonsui.model.a(4, 0));
                        return map2;
                    case 4:
                        HashMap map3 = new HashMap();
                        map3.putAll(gVar.f57538a.c(PreFetchMapKey.IM_PDP));
                        return map3;
                    case 5:
                        in.swiggy.android.widget.griddishfirst.view.di.a.L();
                        AsyncLayoutType asyncLayoutType = AsyncLayoutType.LAUNCH;
                        HashMap map4 = new HashMap();
                        map4.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), gVar.a().a(g.x));
                        map4.put(Integer.valueOf(in.swiggy.android.clusterwidget.q.item_cluster_widget_layout), new in.swiggy.android.commonsui.model.a(0, 3));
                        map4.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_lite_list), gVar.a().a(iArr));
                        gVar.b(map4, gVar.a().a(g.B));
                        map4.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_image_item), gVar.a().a(g.z));
                        map4.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_image_item_with_text), gVar.a().a(g.A));
                        map4.putAll(gVar.f57538a.c(PreFetchMapKey.IM_HOME_LAUNCH));
                        int i4 = in.swiggy.android.widget_instamart_item.f.grid_open_item_v3;
                        in.swiggy.android.commonsui.model.a aVarA = gVar.a().a(g.C);
                        in.swiggy.android.commonsui.model.a aVar = (in.swiggy.android.commonsui.model.a) map4.get(Integer.valueOf(i4));
                        if (aVar != null) {
                            map4.put(Integer.valueOf(i4), in.swiggy.android.commonsui.model.a.a(aVar, Math.min(aVar.b(), aVarA.b()), Math.min(aVar.c(), aVarA.c())));
                        }
                        return p0.e(new Pair(asyncLayoutType, map4));
                    case 6:
                        AsyncLayoutType asyncLayoutType2 = AsyncLayoutType.LAUNCH;
                        HashMap map5 = new HashMap();
                        map5.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 3));
                        map5.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_lite_list), new in.swiggy.android.commonsui.model.a(0, 3));
                        map5.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_image_item), new in.swiggy.android.commonsui.model.a(0, 3));
                        gVar.b(map5, new in.swiggy.android.commonsui.model.a(0, 3));
                        map5.putAll(gVar.f57538a.c(PreFetchMapKey.IM_MXN_LAUNCH));
                        return p0.e(new Pair(asyncLayoutType2, map5));
                    case 7:
                        AsyncLayoutType asyncLayoutType3 = AsyncLayoutType.LAUNCH;
                        HashMap map6 = new HashMap();
                        map6.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 4));
                        map6.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_lite_list), new in.swiggy.android.commonsui.model.a(0, 4));
                        gVar.b(map6, new in.swiggy.android.commonsui.model.a(0, 3));
                        map6.putAll(gVar.f57538a.c(PreFetchMapKey.IM_COLLECTION_LAUNCH));
                        return p0.e(new Pair(asyncLayoutType3, map6));
                    default:
                        AsyncLayoutType asyncLayoutType4 = AsyncLayoutType.LAUNCH;
                        HashMap map7 = new HashMap();
                        map7.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 4));
                        map7.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_lite_list), new in.swiggy.android.commonsui.model.a(0, 4));
                        gVar.b(map7, new in.swiggy.android.commonsui.model.a(0, 3));
                        map7.putAll(gVar.f57538a.c(PreFetchMapKey.IM_SPLIT_LAUNCH));
                        return p0.e(new Pair(asyncLayoutType4, map7));
                }
            }
        });
        final int i3 = 1;
        this.f57541e = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mvvm.f
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                int[] iArr = g.y;
                g gVar = this.b;
                switch (i4) {
                    case 0:
                        in.swiggy.android.utils.deviceinfo.b bVar2 = gVar.b;
                        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                        Object systemService = bVar2.f68019a.getSystemService("activity");
                        systemService.getClass();
                        ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
                        return new in.swiggy.android.commonapp.prefetch.a(memoryInfo.totalMem);
                    case 1:
                        String value = gVar.f57539c.getValue("android_im_prefetch_oic_v4_grid_items");
                        if (value == null) {
                            value = "true";
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    case 2:
                        HashMap map = new HashMap();
                        map.put(Integer.valueOf(in.swiggy.android.widget_instamart_item.f.grid_full_width_horizontal_item), new in.swiggy.android.commonsui.model.a(0, 3));
                        map.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 3));
                        map.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_lite_list), gVar.a().a(iArr));
                        gVar.b(map, gVar.a().a(g.D));
                        map.put(Integer.valueOf(in.swiggy.android.instamart_widgets.f.inline_banner_layout), new in.swiggy.android.commonsui.model.a(0, 2));
                        map.put(Integer.valueOf(in.swiggy.android.searchcommons.k.im_search_tab_item), new in.swiggy.android.commonsui.model.a(0, 5));
                        map.putAll(gVar.f57538a.c(PreFetchMapKey.IM_SEARCH_PARENT));
                        return map;
                    case 3:
                        HashMap map2 = new HashMap();
                        gVar.b(map2, new in.swiggy.android.commonsui.model.a(4, 0));
                        return map2;
                    case 4:
                        HashMap map3 = new HashMap();
                        map3.putAll(gVar.f57538a.c(PreFetchMapKey.IM_PDP));
                        return map3;
                    case 5:
                        in.swiggy.android.widget.griddishfirst.view.di.a.L();
                        AsyncLayoutType asyncLayoutType = AsyncLayoutType.LAUNCH;
                        HashMap map4 = new HashMap();
                        map4.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), gVar.a().a(g.x));
                        map4.put(Integer.valueOf(in.swiggy.android.clusterwidget.q.item_cluster_widget_layout), new in.swiggy.android.commonsui.model.a(0, 3));
                        map4.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_lite_list), gVar.a().a(iArr));
                        gVar.b(map4, gVar.a().a(g.B));
                        map4.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_image_item), gVar.a().a(g.z));
                        map4.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_image_item_with_text), gVar.a().a(g.A));
                        map4.putAll(gVar.f57538a.c(PreFetchMapKey.IM_HOME_LAUNCH));
                        int i5 = in.swiggy.android.widget_instamart_item.f.grid_open_item_v3;
                        in.swiggy.android.commonsui.model.a aVarA = gVar.a().a(g.C);
                        in.swiggy.android.commonsui.model.a aVar = (in.swiggy.android.commonsui.model.a) map4.get(Integer.valueOf(i5));
                        if (aVar != null) {
                            map4.put(Integer.valueOf(i5), in.swiggy.android.commonsui.model.a.a(aVar, Math.min(aVar.b(), aVarA.b()), Math.min(aVar.c(), aVarA.c())));
                        }
                        return p0.e(new Pair(asyncLayoutType, map4));
                    case 6:
                        AsyncLayoutType asyncLayoutType2 = AsyncLayoutType.LAUNCH;
                        HashMap map5 = new HashMap();
                        map5.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 3));
                        map5.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_lite_list), new in.swiggy.android.commonsui.model.a(0, 3));
                        map5.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_image_item), new in.swiggy.android.commonsui.model.a(0, 3));
                        gVar.b(map5, new in.swiggy.android.commonsui.model.a(0, 3));
                        map5.putAll(gVar.f57538a.c(PreFetchMapKey.IM_MXN_LAUNCH));
                        return p0.e(new Pair(asyncLayoutType2, map5));
                    case 7:
                        AsyncLayoutType asyncLayoutType3 = AsyncLayoutType.LAUNCH;
                        HashMap map6 = new HashMap();
                        map6.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 4));
                        map6.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_lite_list), new in.swiggy.android.commonsui.model.a(0, 4));
                        gVar.b(map6, new in.swiggy.android.commonsui.model.a(0, 3));
                        map6.putAll(gVar.f57538a.c(PreFetchMapKey.IM_COLLECTION_LAUNCH));
                        return p0.e(new Pair(asyncLayoutType3, map6));
                    default:
                        AsyncLayoutType asyncLayoutType4 = AsyncLayoutType.LAUNCH;
                        HashMap map7 = new HashMap();
                        map7.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 4));
                        map7.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_lite_list), new in.swiggy.android.commonsui.model.a(0, 4));
                        gVar.b(map7, new in.swiggy.android.commonsui.model.a(0, 3));
                        map7.putAll(gVar.f57538a.c(PreFetchMapKey.IM_SPLIT_LAUNCH));
                        return p0.e(new Pair(asyncLayoutType4, map7));
                }
            }
        });
        final int i4 = 2;
        this.f57542f = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mvvm.f
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                int[] iArr = g.y;
                g gVar = this.b;
                switch (i5) {
                    case 0:
                        in.swiggy.android.utils.deviceinfo.b bVar2 = gVar.b;
                        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                        Object systemService = bVar2.f68019a.getSystemService("activity");
                        systemService.getClass();
                        ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
                        return new in.swiggy.android.commonapp.prefetch.a(memoryInfo.totalMem);
                    case 1:
                        String value = gVar.f57539c.getValue("android_im_prefetch_oic_v4_grid_items");
                        if (value == null) {
                            value = "true";
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    case 2:
                        HashMap map = new HashMap();
                        map.put(Integer.valueOf(in.swiggy.android.widget_instamart_item.f.grid_full_width_horizontal_item), new in.swiggy.android.commonsui.model.a(0, 3));
                        map.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 3));
                        map.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_lite_list), gVar.a().a(iArr));
                        gVar.b(map, gVar.a().a(g.D));
                        map.put(Integer.valueOf(in.swiggy.android.instamart_widgets.f.inline_banner_layout), new in.swiggy.android.commonsui.model.a(0, 2));
                        map.put(Integer.valueOf(in.swiggy.android.searchcommons.k.im_search_tab_item), new in.swiggy.android.commonsui.model.a(0, 5));
                        map.putAll(gVar.f57538a.c(PreFetchMapKey.IM_SEARCH_PARENT));
                        return map;
                    case 3:
                        HashMap map2 = new HashMap();
                        gVar.b(map2, new in.swiggy.android.commonsui.model.a(4, 0));
                        return map2;
                    case 4:
                        HashMap map3 = new HashMap();
                        map3.putAll(gVar.f57538a.c(PreFetchMapKey.IM_PDP));
                        return map3;
                    case 5:
                        in.swiggy.android.widget.griddishfirst.view.di.a.L();
                        AsyncLayoutType asyncLayoutType = AsyncLayoutType.LAUNCH;
                        HashMap map4 = new HashMap();
                        map4.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), gVar.a().a(g.x));
                        map4.put(Integer.valueOf(in.swiggy.android.clusterwidget.q.item_cluster_widget_layout), new in.swiggy.android.commonsui.model.a(0, 3));
                        map4.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_lite_list), gVar.a().a(iArr));
                        gVar.b(map4, gVar.a().a(g.B));
                        map4.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_image_item), gVar.a().a(g.z));
                        map4.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_image_item_with_text), gVar.a().a(g.A));
                        map4.putAll(gVar.f57538a.c(PreFetchMapKey.IM_HOME_LAUNCH));
                        int i6 = in.swiggy.android.widget_instamart_item.f.grid_open_item_v3;
                        in.swiggy.android.commonsui.model.a aVarA = gVar.a().a(g.C);
                        in.swiggy.android.commonsui.model.a aVar = (in.swiggy.android.commonsui.model.a) map4.get(Integer.valueOf(i6));
                        if (aVar != null) {
                            map4.put(Integer.valueOf(i6), in.swiggy.android.commonsui.model.a.a(aVar, Math.min(aVar.b(), aVarA.b()), Math.min(aVar.c(), aVarA.c())));
                        }
                        return p0.e(new Pair(asyncLayoutType, map4));
                    case 6:
                        AsyncLayoutType asyncLayoutType2 = AsyncLayoutType.LAUNCH;
                        HashMap map5 = new HashMap();
                        map5.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 3));
                        map5.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_lite_list), new in.swiggy.android.commonsui.model.a(0, 3));
                        map5.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_image_item), new in.swiggy.android.commonsui.model.a(0, 3));
                        gVar.b(map5, new in.swiggy.android.commonsui.model.a(0, 3));
                        map5.putAll(gVar.f57538a.c(PreFetchMapKey.IM_MXN_LAUNCH));
                        return p0.e(new Pair(asyncLayoutType2, map5));
                    case 7:
                        AsyncLayoutType asyncLayoutType3 = AsyncLayoutType.LAUNCH;
                        HashMap map6 = new HashMap();
                        map6.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 4));
                        map6.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_lite_list), new in.swiggy.android.commonsui.model.a(0, 4));
                        gVar.b(map6, new in.swiggy.android.commonsui.model.a(0, 3));
                        map6.putAll(gVar.f57538a.c(PreFetchMapKey.IM_COLLECTION_LAUNCH));
                        return p0.e(new Pair(asyncLayoutType3, map6));
                    default:
                        AsyncLayoutType asyncLayoutType4 = AsyncLayoutType.LAUNCH;
                        HashMap map7 = new HashMap();
                        map7.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 4));
                        map7.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_lite_list), new in.swiggy.android.commonsui.model.a(0, 4));
                        gVar.b(map7, new in.swiggy.android.commonsui.model.a(0, 3));
                        map7.putAll(gVar.f57538a.c(PreFetchMapKey.IM_SPLIT_LAUNCH));
                        return p0.e(new Pair(asyncLayoutType4, map7));
                }
            }
        });
        final int i5 = 3;
        this.f57543g = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mvvm.f
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                int[] iArr = g.y;
                g gVar = this.b;
                switch (i6) {
                    case 0:
                        in.swiggy.android.utils.deviceinfo.b bVar2 = gVar.b;
                        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                        Object systemService = bVar2.f68019a.getSystemService("activity");
                        systemService.getClass();
                        ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
                        return new in.swiggy.android.commonapp.prefetch.a(memoryInfo.totalMem);
                    case 1:
                        String value = gVar.f57539c.getValue("android_im_prefetch_oic_v4_grid_items");
                        if (value == null) {
                            value = "true";
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    case 2:
                        HashMap map = new HashMap();
                        map.put(Integer.valueOf(in.swiggy.android.widget_instamart_item.f.grid_full_width_horizontal_item), new in.swiggy.android.commonsui.model.a(0, 3));
                        map.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 3));
                        map.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_lite_list), gVar.a().a(iArr));
                        gVar.b(map, gVar.a().a(g.D));
                        map.put(Integer.valueOf(in.swiggy.android.instamart_widgets.f.inline_banner_layout), new in.swiggy.android.commonsui.model.a(0, 2));
                        map.put(Integer.valueOf(in.swiggy.android.searchcommons.k.im_search_tab_item), new in.swiggy.android.commonsui.model.a(0, 5));
                        map.putAll(gVar.f57538a.c(PreFetchMapKey.IM_SEARCH_PARENT));
                        return map;
                    case 3:
                        HashMap map2 = new HashMap();
                        gVar.b(map2, new in.swiggy.android.commonsui.model.a(4, 0));
                        return map2;
                    case 4:
                        HashMap map3 = new HashMap();
                        map3.putAll(gVar.f57538a.c(PreFetchMapKey.IM_PDP));
                        return map3;
                    case 5:
                        in.swiggy.android.widget.griddishfirst.view.di.a.L();
                        AsyncLayoutType asyncLayoutType = AsyncLayoutType.LAUNCH;
                        HashMap map4 = new HashMap();
                        map4.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), gVar.a().a(g.x));
                        map4.put(Integer.valueOf(in.swiggy.android.clusterwidget.q.item_cluster_widget_layout), new in.swiggy.android.commonsui.model.a(0, 3));
                        map4.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_lite_list), gVar.a().a(iArr));
                        gVar.b(map4, gVar.a().a(g.B));
                        map4.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_image_item), gVar.a().a(g.z));
                        map4.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_image_item_with_text), gVar.a().a(g.A));
                        map4.putAll(gVar.f57538a.c(PreFetchMapKey.IM_HOME_LAUNCH));
                        int i7 = in.swiggy.android.widget_instamart_item.f.grid_open_item_v3;
                        in.swiggy.android.commonsui.model.a aVarA = gVar.a().a(g.C);
                        in.swiggy.android.commonsui.model.a aVar = (in.swiggy.android.commonsui.model.a) map4.get(Integer.valueOf(i7));
                        if (aVar != null) {
                            map4.put(Integer.valueOf(i7), in.swiggy.android.commonsui.model.a.a(aVar, Math.min(aVar.b(), aVarA.b()), Math.min(aVar.c(), aVarA.c())));
                        }
                        return p0.e(new Pair(asyncLayoutType, map4));
                    case 6:
                        AsyncLayoutType asyncLayoutType2 = AsyncLayoutType.LAUNCH;
                        HashMap map5 = new HashMap();
                        map5.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 3));
                        map5.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_lite_list), new in.swiggy.android.commonsui.model.a(0, 3));
                        map5.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_image_item), new in.swiggy.android.commonsui.model.a(0, 3));
                        gVar.b(map5, new in.swiggy.android.commonsui.model.a(0, 3));
                        map5.putAll(gVar.f57538a.c(PreFetchMapKey.IM_MXN_LAUNCH));
                        return p0.e(new Pair(asyncLayoutType2, map5));
                    case 7:
                        AsyncLayoutType asyncLayoutType3 = AsyncLayoutType.LAUNCH;
                        HashMap map6 = new HashMap();
                        map6.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 4));
                        map6.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_lite_list), new in.swiggy.android.commonsui.model.a(0, 4));
                        gVar.b(map6, new in.swiggy.android.commonsui.model.a(0, 3));
                        map6.putAll(gVar.f57538a.c(PreFetchMapKey.IM_COLLECTION_LAUNCH));
                        return p0.e(new Pair(asyncLayoutType3, map6));
                    default:
                        AsyncLayoutType asyncLayoutType4 = AsyncLayoutType.LAUNCH;
                        HashMap map7 = new HashMap();
                        map7.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 4));
                        map7.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_lite_list), new in.swiggy.android.commonsui.model.a(0, 4));
                        gVar.b(map7, new in.swiggy.android.commonsui.model.a(0, 3));
                        map7.putAll(gVar.f57538a.c(PreFetchMapKey.IM_SPLIT_LAUNCH));
                        return p0.e(new Pair(asyncLayoutType4, map7));
                }
            }
        });
        final int i6 = 4;
        this.f57544h = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mvvm.f
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                int[] iArr = g.y;
                g gVar = this.b;
                switch (i7) {
                    case 0:
                        in.swiggy.android.utils.deviceinfo.b bVar2 = gVar.b;
                        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                        Object systemService = bVar2.f68019a.getSystemService("activity");
                        systemService.getClass();
                        ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
                        return new in.swiggy.android.commonapp.prefetch.a(memoryInfo.totalMem);
                    case 1:
                        String value = gVar.f57539c.getValue("android_im_prefetch_oic_v4_grid_items");
                        if (value == null) {
                            value = "true";
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    case 2:
                        HashMap map = new HashMap();
                        map.put(Integer.valueOf(in.swiggy.android.widget_instamart_item.f.grid_full_width_horizontal_item), new in.swiggy.android.commonsui.model.a(0, 3));
                        map.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 3));
                        map.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_lite_list), gVar.a().a(iArr));
                        gVar.b(map, gVar.a().a(g.D));
                        map.put(Integer.valueOf(in.swiggy.android.instamart_widgets.f.inline_banner_layout), new in.swiggy.android.commonsui.model.a(0, 2));
                        map.put(Integer.valueOf(in.swiggy.android.searchcommons.k.im_search_tab_item), new in.swiggy.android.commonsui.model.a(0, 5));
                        map.putAll(gVar.f57538a.c(PreFetchMapKey.IM_SEARCH_PARENT));
                        return map;
                    case 3:
                        HashMap map2 = new HashMap();
                        gVar.b(map2, new in.swiggy.android.commonsui.model.a(4, 0));
                        return map2;
                    case 4:
                        HashMap map3 = new HashMap();
                        map3.putAll(gVar.f57538a.c(PreFetchMapKey.IM_PDP));
                        return map3;
                    case 5:
                        in.swiggy.android.widget.griddishfirst.view.di.a.L();
                        AsyncLayoutType asyncLayoutType = AsyncLayoutType.LAUNCH;
                        HashMap map4 = new HashMap();
                        map4.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), gVar.a().a(g.x));
                        map4.put(Integer.valueOf(in.swiggy.android.clusterwidget.q.item_cluster_widget_layout), new in.swiggy.android.commonsui.model.a(0, 3));
                        map4.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_lite_list), gVar.a().a(iArr));
                        gVar.b(map4, gVar.a().a(g.B));
                        map4.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_image_item), gVar.a().a(g.z));
                        map4.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_image_item_with_text), gVar.a().a(g.A));
                        map4.putAll(gVar.f57538a.c(PreFetchMapKey.IM_HOME_LAUNCH));
                        int i8 = in.swiggy.android.widget_instamart_item.f.grid_open_item_v3;
                        in.swiggy.android.commonsui.model.a aVarA = gVar.a().a(g.C);
                        in.swiggy.android.commonsui.model.a aVar = (in.swiggy.android.commonsui.model.a) map4.get(Integer.valueOf(i8));
                        if (aVar != null) {
                            map4.put(Integer.valueOf(i8), in.swiggy.android.commonsui.model.a.a(aVar, Math.min(aVar.b(), aVarA.b()), Math.min(aVar.c(), aVarA.c())));
                        }
                        return p0.e(new Pair(asyncLayoutType, map4));
                    case 6:
                        AsyncLayoutType asyncLayoutType2 = AsyncLayoutType.LAUNCH;
                        HashMap map5 = new HashMap();
                        map5.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 3));
                        map5.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_lite_list), new in.swiggy.android.commonsui.model.a(0, 3));
                        map5.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_image_item), new in.swiggy.android.commonsui.model.a(0, 3));
                        gVar.b(map5, new in.swiggy.android.commonsui.model.a(0, 3));
                        map5.putAll(gVar.f57538a.c(PreFetchMapKey.IM_MXN_LAUNCH));
                        return p0.e(new Pair(asyncLayoutType2, map5));
                    case 7:
                        AsyncLayoutType asyncLayoutType3 = AsyncLayoutType.LAUNCH;
                        HashMap map6 = new HashMap();
                        map6.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 4));
                        map6.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_lite_list), new in.swiggy.android.commonsui.model.a(0, 4));
                        gVar.b(map6, new in.swiggy.android.commonsui.model.a(0, 3));
                        map6.putAll(gVar.f57538a.c(PreFetchMapKey.IM_COLLECTION_LAUNCH));
                        return p0.e(new Pair(asyncLayoutType3, map6));
                    default:
                        AsyncLayoutType asyncLayoutType4 = AsyncLayoutType.LAUNCH;
                        HashMap map7 = new HashMap();
                        map7.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 4));
                        map7.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_lite_list), new in.swiggy.android.commonsui.model.a(0, 4));
                        gVar.b(map7, new in.swiggy.android.commonsui.model.a(0, 3));
                        map7.putAll(gVar.f57538a.c(PreFetchMapKey.IM_SPLIT_LAUNCH));
                        return p0.e(new Pair(asyncLayoutType4, map7));
                }
            }
        });
        final int i7 = 5;
        this.f57545i = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mvvm.f
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i8 = i7;
                int[] iArr = g.y;
                g gVar = this.b;
                switch (i8) {
                    case 0:
                        in.swiggy.android.utils.deviceinfo.b bVar2 = gVar.b;
                        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                        Object systemService = bVar2.f68019a.getSystemService("activity");
                        systemService.getClass();
                        ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
                        return new in.swiggy.android.commonapp.prefetch.a(memoryInfo.totalMem);
                    case 1:
                        String value = gVar.f57539c.getValue("android_im_prefetch_oic_v4_grid_items");
                        if (value == null) {
                            value = "true";
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    case 2:
                        HashMap map = new HashMap();
                        map.put(Integer.valueOf(in.swiggy.android.widget_instamart_item.f.grid_full_width_horizontal_item), new in.swiggy.android.commonsui.model.a(0, 3));
                        map.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 3));
                        map.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_lite_list), gVar.a().a(iArr));
                        gVar.b(map, gVar.a().a(g.D));
                        map.put(Integer.valueOf(in.swiggy.android.instamart_widgets.f.inline_banner_layout), new in.swiggy.android.commonsui.model.a(0, 2));
                        map.put(Integer.valueOf(in.swiggy.android.searchcommons.k.im_search_tab_item), new in.swiggy.android.commonsui.model.a(0, 5));
                        map.putAll(gVar.f57538a.c(PreFetchMapKey.IM_SEARCH_PARENT));
                        return map;
                    case 3:
                        HashMap map2 = new HashMap();
                        gVar.b(map2, new in.swiggy.android.commonsui.model.a(4, 0));
                        return map2;
                    case 4:
                        HashMap map3 = new HashMap();
                        map3.putAll(gVar.f57538a.c(PreFetchMapKey.IM_PDP));
                        return map3;
                    case 5:
                        in.swiggy.android.widget.griddishfirst.view.di.a.L();
                        AsyncLayoutType asyncLayoutType = AsyncLayoutType.LAUNCH;
                        HashMap map4 = new HashMap();
                        map4.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), gVar.a().a(g.x));
                        map4.put(Integer.valueOf(in.swiggy.android.clusterwidget.q.item_cluster_widget_layout), new in.swiggy.android.commonsui.model.a(0, 3));
                        map4.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_lite_list), gVar.a().a(iArr));
                        gVar.b(map4, gVar.a().a(g.B));
                        map4.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_image_item), gVar.a().a(g.z));
                        map4.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_image_item_with_text), gVar.a().a(g.A));
                        map4.putAll(gVar.f57538a.c(PreFetchMapKey.IM_HOME_LAUNCH));
                        int i9 = in.swiggy.android.widget_instamart_item.f.grid_open_item_v3;
                        in.swiggy.android.commonsui.model.a aVarA = gVar.a().a(g.C);
                        in.swiggy.android.commonsui.model.a aVar = (in.swiggy.android.commonsui.model.a) map4.get(Integer.valueOf(i9));
                        if (aVar != null) {
                            map4.put(Integer.valueOf(i9), in.swiggy.android.commonsui.model.a.a(aVar, Math.min(aVar.b(), aVarA.b()), Math.min(aVar.c(), aVarA.c())));
                        }
                        return p0.e(new Pair(asyncLayoutType, map4));
                    case 6:
                        AsyncLayoutType asyncLayoutType2 = AsyncLayoutType.LAUNCH;
                        HashMap map5 = new HashMap();
                        map5.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 3));
                        map5.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_lite_list), new in.swiggy.android.commonsui.model.a(0, 3));
                        map5.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_image_item), new in.swiggy.android.commonsui.model.a(0, 3));
                        gVar.b(map5, new in.swiggy.android.commonsui.model.a(0, 3));
                        map5.putAll(gVar.f57538a.c(PreFetchMapKey.IM_MXN_LAUNCH));
                        return p0.e(new Pair(asyncLayoutType2, map5));
                    case 7:
                        AsyncLayoutType asyncLayoutType3 = AsyncLayoutType.LAUNCH;
                        HashMap map6 = new HashMap();
                        map6.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 4));
                        map6.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_lite_list), new in.swiggy.android.commonsui.model.a(0, 4));
                        gVar.b(map6, new in.swiggy.android.commonsui.model.a(0, 3));
                        map6.putAll(gVar.f57538a.c(PreFetchMapKey.IM_COLLECTION_LAUNCH));
                        return p0.e(new Pair(asyncLayoutType3, map6));
                    default:
                        AsyncLayoutType asyncLayoutType4 = AsyncLayoutType.LAUNCH;
                        HashMap map7 = new HashMap();
                        map7.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 4));
                        map7.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_lite_list), new in.swiggy.android.commonsui.model.a(0, 4));
                        gVar.b(map7, new in.swiggy.android.commonsui.model.a(0, 3));
                        map7.putAll(gVar.f57538a.c(PreFetchMapKey.IM_SPLIT_LAUNCH));
                        return p0.e(new Pair(asyncLayoutType4, map7));
                }
            }
        });
        final int i8 = 6;
        this.f57546j = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mvvm.f
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i9 = i8;
                int[] iArr = g.y;
                g gVar = this.b;
                switch (i9) {
                    case 0:
                        in.swiggy.android.utils.deviceinfo.b bVar2 = gVar.b;
                        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                        Object systemService = bVar2.f68019a.getSystemService("activity");
                        systemService.getClass();
                        ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
                        return new in.swiggy.android.commonapp.prefetch.a(memoryInfo.totalMem);
                    case 1:
                        String value = gVar.f57539c.getValue("android_im_prefetch_oic_v4_grid_items");
                        if (value == null) {
                            value = "true";
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    case 2:
                        HashMap map = new HashMap();
                        map.put(Integer.valueOf(in.swiggy.android.widget_instamart_item.f.grid_full_width_horizontal_item), new in.swiggy.android.commonsui.model.a(0, 3));
                        map.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 3));
                        map.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_lite_list), gVar.a().a(iArr));
                        gVar.b(map, gVar.a().a(g.D));
                        map.put(Integer.valueOf(in.swiggy.android.instamart_widgets.f.inline_banner_layout), new in.swiggy.android.commonsui.model.a(0, 2));
                        map.put(Integer.valueOf(in.swiggy.android.searchcommons.k.im_search_tab_item), new in.swiggy.android.commonsui.model.a(0, 5));
                        map.putAll(gVar.f57538a.c(PreFetchMapKey.IM_SEARCH_PARENT));
                        return map;
                    case 3:
                        HashMap map2 = new HashMap();
                        gVar.b(map2, new in.swiggy.android.commonsui.model.a(4, 0));
                        return map2;
                    case 4:
                        HashMap map3 = new HashMap();
                        map3.putAll(gVar.f57538a.c(PreFetchMapKey.IM_PDP));
                        return map3;
                    case 5:
                        in.swiggy.android.widget.griddishfirst.view.di.a.L();
                        AsyncLayoutType asyncLayoutType = AsyncLayoutType.LAUNCH;
                        HashMap map4 = new HashMap();
                        map4.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), gVar.a().a(g.x));
                        map4.put(Integer.valueOf(in.swiggy.android.clusterwidget.q.item_cluster_widget_layout), new in.swiggy.android.commonsui.model.a(0, 3));
                        map4.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_lite_list), gVar.a().a(iArr));
                        gVar.b(map4, gVar.a().a(g.B));
                        map4.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_image_item), gVar.a().a(g.z));
                        map4.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_image_item_with_text), gVar.a().a(g.A));
                        map4.putAll(gVar.f57538a.c(PreFetchMapKey.IM_HOME_LAUNCH));
                        int i10 = in.swiggy.android.widget_instamart_item.f.grid_open_item_v3;
                        in.swiggy.android.commonsui.model.a aVarA = gVar.a().a(g.C);
                        in.swiggy.android.commonsui.model.a aVar = (in.swiggy.android.commonsui.model.a) map4.get(Integer.valueOf(i10));
                        if (aVar != null) {
                            map4.put(Integer.valueOf(i10), in.swiggy.android.commonsui.model.a.a(aVar, Math.min(aVar.b(), aVarA.b()), Math.min(aVar.c(), aVarA.c())));
                        }
                        return p0.e(new Pair(asyncLayoutType, map4));
                    case 6:
                        AsyncLayoutType asyncLayoutType2 = AsyncLayoutType.LAUNCH;
                        HashMap map5 = new HashMap();
                        map5.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 3));
                        map5.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_lite_list), new in.swiggy.android.commonsui.model.a(0, 3));
                        map5.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_image_item), new in.swiggy.android.commonsui.model.a(0, 3));
                        gVar.b(map5, new in.swiggy.android.commonsui.model.a(0, 3));
                        map5.putAll(gVar.f57538a.c(PreFetchMapKey.IM_MXN_LAUNCH));
                        return p0.e(new Pair(asyncLayoutType2, map5));
                    case 7:
                        AsyncLayoutType asyncLayoutType3 = AsyncLayoutType.LAUNCH;
                        HashMap map6 = new HashMap();
                        map6.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 4));
                        map6.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_lite_list), new in.swiggy.android.commonsui.model.a(0, 4));
                        gVar.b(map6, new in.swiggy.android.commonsui.model.a(0, 3));
                        map6.putAll(gVar.f57538a.c(PreFetchMapKey.IM_COLLECTION_LAUNCH));
                        return p0.e(new Pair(asyncLayoutType3, map6));
                    default:
                        AsyncLayoutType asyncLayoutType4 = AsyncLayoutType.LAUNCH;
                        HashMap map7 = new HashMap();
                        map7.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 4));
                        map7.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_lite_list), new in.swiggy.android.commonsui.model.a(0, 4));
                        gVar.b(map7, new in.swiggy.android.commonsui.model.a(0, 3));
                        map7.putAll(gVar.f57538a.c(PreFetchMapKey.IM_SPLIT_LAUNCH));
                        return p0.e(new Pair(asyncLayoutType4, map7));
                }
            }
        });
        final int i9 = 7;
        this.f57547k = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mvvm.f
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i10 = i9;
                int[] iArr = g.y;
                g gVar = this.b;
                switch (i10) {
                    case 0:
                        in.swiggy.android.utils.deviceinfo.b bVar2 = gVar.b;
                        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                        Object systemService = bVar2.f68019a.getSystemService("activity");
                        systemService.getClass();
                        ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
                        return new in.swiggy.android.commonapp.prefetch.a(memoryInfo.totalMem);
                    case 1:
                        String value = gVar.f57539c.getValue("android_im_prefetch_oic_v4_grid_items");
                        if (value == null) {
                            value = "true";
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    case 2:
                        HashMap map = new HashMap();
                        map.put(Integer.valueOf(in.swiggy.android.widget_instamart_item.f.grid_full_width_horizontal_item), new in.swiggy.android.commonsui.model.a(0, 3));
                        map.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 3));
                        map.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_lite_list), gVar.a().a(iArr));
                        gVar.b(map, gVar.a().a(g.D));
                        map.put(Integer.valueOf(in.swiggy.android.instamart_widgets.f.inline_banner_layout), new in.swiggy.android.commonsui.model.a(0, 2));
                        map.put(Integer.valueOf(in.swiggy.android.searchcommons.k.im_search_tab_item), new in.swiggy.android.commonsui.model.a(0, 5));
                        map.putAll(gVar.f57538a.c(PreFetchMapKey.IM_SEARCH_PARENT));
                        return map;
                    case 3:
                        HashMap map2 = new HashMap();
                        gVar.b(map2, new in.swiggy.android.commonsui.model.a(4, 0));
                        return map2;
                    case 4:
                        HashMap map3 = new HashMap();
                        map3.putAll(gVar.f57538a.c(PreFetchMapKey.IM_PDP));
                        return map3;
                    case 5:
                        in.swiggy.android.widget.griddishfirst.view.di.a.L();
                        AsyncLayoutType asyncLayoutType = AsyncLayoutType.LAUNCH;
                        HashMap map4 = new HashMap();
                        map4.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), gVar.a().a(g.x));
                        map4.put(Integer.valueOf(in.swiggy.android.clusterwidget.q.item_cluster_widget_layout), new in.swiggy.android.commonsui.model.a(0, 3));
                        map4.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_lite_list), gVar.a().a(iArr));
                        gVar.b(map4, gVar.a().a(g.B));
                        map4.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_image_item), gVar.a().a(g.z));
                        map4.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_image_item_with_text), gVar.a().a(g.A));
                        map4.putAll(gVar.f57538a.c(PreFetchMapKey.IM_HOME_LAUNCH));
                        int i11 = in.swiggy.android.widget_instamart_item.f.grid_open_item_v3;
                        in.swiggy.android.commonsui.model.a aVarA = gVar.a().a(g.C);
                        in.swiggy.android.commonsui.model.a aVar = (in.swiggy.android.commonsui.model.a) map4.get(Integer.valueOf(i11));
                        if (aVar != null) {
                            map4.put(Integer.valueOf(i11), in.swiggy.android.commonsui.model.a.a(aVar, Math.min(aVar.b(), aVarA.b()), Math.min(aVar.c(), aVarA.c())));
                        }
                        return p0.e(new Pair(asyncLayoutType, map4));
                    case 6:
                        AsyncLayoutType asyncLayoutType2 = AsyncLayoutType.LAUNCH;
                        HashMap map5 = new HashMap();
                        map5.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 3));
                        map5.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_lite_list), new in.swiggy.android.commonsui.model.a(0, 3));
                        map5.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_image_item), new in.swiggy.android.commonsui.model.a(0, 3));
                        gVar.b(map5, new in.swiggy.android.commonsui.model.a(0, 3));
                        map5.putAll(gVar.f57538a.c(PreFetchMapKey.IM_MXN_LAUNCH));
                        return p0.e(new Pair(asyncLayoutType2, map5));
                    case 7:
                        AsyncLayoutType asyncLayoutType3 = AsyncLayoutType.LAUNCH;
                        HashMap map6 = new HashMap();
                        map6.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 4));
                        map6.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_lite_list), new in.swiggy.android.commonsui.model.a(0, 4));
                        gVar.b(map6, new in.swiggy.android.commonsui.model.a(0, 3));
                        map6.putAll(gVar.f57538a.c(PreFetchMapKey.IM_COLLECTION_LAUNCH));
                        return p0.e(new Pair(asyncLayoutType3, map6));
                    default:
                        AsyncLayoutType asyncLayoutType4 = AsyncLayoutType.LAUNCH;
                        HashMap map7 = new HashMap();
                        map7.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 4));
                        map7.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_lite_list), new in.swiggy.android.commonsui.model.a(0, 4));
                        gVar.b(map7, new in.swiggy.android.commonsui.model.a(0, 3));
                        map7.putAll(gVar.f57538a.c(PreFetchMapKey.IM_SPLIT_LAUNCH));
                        return p0.e(new Pair(asyncLayoutType4, map7));
                }
            }
        });
        final int i10 = 8;
        this.f57548l = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mvvm.f
            public final /* synthetic */ g b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i11 = i10;
                int[] iArr = g.y;
                g gVar = this.b;
                switch (i11) {
                    case 0:
                        in.swiggy.android.utils.deviceinfo.b bVar2 = gVar.b;
                        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                        Object systemService = bVar2.f68019a.getSystemService("activity");
                        systemService.getClass();
                        ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
                        return new in.swiggy.android.commonapp.prefetch.a(memoryInfo.totalMem);
                    case 1:
                        String value = gVar.f57539c.getValue("android_im_prefetch_oic_v4_grid_items");
                        if (value == null) {
                            value = "true";
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    case 2:
                        HashMap map = new HashMap();
                        map.put(Integer.valueOf(in.swiggy.android.widget_instamart_item.f.grid_full_width_horizontal_item), new in.swiggy.android.commonsui.model.a(0, 3));
                        map.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 3));
                        map.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_lite_list), gVar.a().a(iArr));
                        gVar.b(map, gVar.a().a(g.D));
                        map.put(Integer.valueOf(in.swiggy.android.instamart_widgets.f.inline_banner_layout), new in.swiggy.android.commonsui.model.a(0, 2));
                        map.put(Integer.valueOf(in.swiggy.android.searchcommons.k.im_search_tab_item), new in.swiggy.android.commonsui.model.a(0, 5));
                        map.putAll(gVar.f57538a.c(PreFetchMapKey.IM_SEARCH_PARENT));
                        return map;
                    case 3:
                        HashMap map2 = new HashMap();
                        gVar.b(map2, new in.swiggy.android.commonsui.model.a(4, 0));
                        return map2;
                    case 4:
                        HashMap map3 = new HashMap();
                        map3.putAll(gVar.f57538a.c(PreFetchMapKey.IM_PDP));
                        return map3;
                    case 5:
                        in.swiggy.android.widget.griddishfirst.view.di.a.L();
                        AsyncLayoutType asyncLayoutType = AsyncLayoutType.LAUNCH;
                        HashMap map4 = new HashMap();
                        map4.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), gVar.a().a(g.x));
                        map4.put(Integer.valueOf(in.swiggy.android.clusterwidget.q.item_cluster_widget_layout), new in.swiggy.android.commonsui.model.a(0, 3));
                        map4.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_lite_list), gVar.a().a(iArr));
                        gVar.b(map4, gVar.a().a(g.B));
                        map4.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_image_item), gVar.a().a(g.z));
                        map4.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_image_item_with_text), gVar.a().a(g.A));
                        map4.putAll(gVar.f57538a.c(PreFetchMapKey.IM_HOME_LAUNCH));
                        int i12 = in.swiggy.android.widget_instamart_item.f.grid_open_item_v3;
                        in.swiggy.android.commonsui.model.a aVarA = gVar.a().a(g.C);
                        in.swiggy.android.commonsui.model.a aVar = (in.swiggy.android.commonsui.model.a) map4.get(Integer.valueOf(i12));
                        if (aVar != null) {
                            map4.put(Integer.valueOf(i12), in.swiggy.android.commonsui.model.a.a(aVar, Math.min(aVar.b(), aVarA.b()), Math.min(aVar.c(), aVarA.c())));
                        }
                        return p0.e(new Pair(asyncLayoutType, map4));
                    case 6:
                        AsyncLayoutType asyncLayoutType2 = AsyncLayoutType.LAUNCH;
                        HashMap map5 = new HashMap();
                        map5.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 3));
                        map5.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_lite_list), new in.swiggy.android.commonsui.model.a(0, 3));
                        map5.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_image_item), new in.swiggy.android.commonsui.model.a(0, 3));
                        gVar.b(map5, new in.swiggy.android.commonsui.model.a(0, 3));
                        map5.putAll(gVar.f57538a.c(PreFetchMapKey.IM_MXN_LAUNCH));
                        return p0.e(new Pair(asyncLayoutType2, map5));
                    case 7:
                        AsyncLayoutType asyncLayoutType3 = AsyncLayoutType.LAUNCH;
                        HashMap map6 = new HashMap();
                        map6.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 4));
                        map6.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_lite_list), new in.swiggy.android.commonsui.model.a(0, 4));
                        gVar.b(map6, new in.swiggy.android.commonsui.model.a(0, 3));
                        map6.putAll(gVar.f57538a.c(PreFetchMapKey.IM_COLLECTION_LAUNCH));
                        return p0.e(new Pair(asyncLayoutType3, map6));
                    default:
                        AsyncLayoutType asyncLayoutType4 = AsyncLayoutType.LAUNCH;
                        HashMap map7 = new HashMap();
                        map7.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_dls), new in.swiggy.android.commonsui.model.a(0, 4));
                        map7.put(Integer.valueOf(in.swiggy.android.mxn.l.grid_card_widget_lite_list), new in.swiggy.android.commonsui.model.a(0, 4));
                        gVar.b(map7, new in.swiggy.android.commonsui.model.a(0, 3));
                        map7.putAll(gVar.f57538a.c(PreFetchMapKey.IM_SPLIT_LAUNCH));
                        return p0.e(new Pair(asyncLayoutType4, map7));
                }
            }
        });
        this.f57549m = LazyKt.lazy(new in.swiggy.android.feature.featureFlags.v2.constants.d(11));
        this.n = LazyKt.lazy(new in.swiggy.android.feature.featureFlags.v2.constants.d(12));
        this.o = LazyKt.lazy(new in.swiggy.android.feature.featureFlags.v2.constants.d(i3));
        this.p = LazyKt.lazy(new in.swiggy.android.feature.featureFlags.v2.constants.d(13));
        this.q = LazyKt.lazy(new in.swiggy.android.feature.featureFlags.v2.constants.d(14));
        this.r = LazyKt.lazy(new in.swiggy.android.feature.featureFlags.v2.constants.d(15));
        this.s = LazyKt.lazy(new in.swiggy.android.feature.featureFlags.v2.constants.d(16));
        this.t = LazyKt.lazy(new in.swiggy.android.feature.featureFlags.v2.constants.d(17));
        this.u = LazyKt.lazy(new in.swiggy.android.feature.featureFlags.v2.constants.d(18));
        this.v = LazyKt.lazy(new in.swiggy.android.feature.featureFlags.v2.constants.d(19));
        this.w = LazyKt.lazy(new in.swiggy.android.feature.featureFlags.v2.constants.d(20));
    }

    public final in.swiggy.android.commonapp.prefetch.a a() {
        return (in.swiggy.android.commonapp.prefetch.a) this.f57540d.getF87262a();
    }

    public final void b(HashMap map, in.swiggy.android.commonsui.model.a aVar) {
        if (((Boolean) this.f57541e.getF87262a()).booleanValue()) {
        }
    }
}
