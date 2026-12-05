package in.swiggy.android.widget.clustercard;

import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.d1;
import com.payu.threedsui.constants.UIConstant;
import com.swiggy.gandalf.widgets.v2.MediaConfig;
import com.swiggy.gandalf.widgets.v2.MediaType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.video.LifeCycleVideoViewConstants;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.listingkit.utils.InstamartAssetExtensionReporter$AssetType;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarBackgroundDetails;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemThemeConfig;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.home.model.AutoscrollConfig;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.ContainerStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.im.clustercard.data.ClusterCardContainerEntity;
import in.swiggy.android.tejas.im.itemscard.data.ItemsCollectionCardEntity;
import in.swiggy.android.tejas.im.topPicks.data.TopPickMediaType;
import in.swiggy.android.widget.clustercard.itemwidget.ReXClusterWidgetVariant;
import in.swiggy.android.widget.instamart.item.grid.viewModel.m2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes8.dex */
public final class i extends in.swiggy.android.listingkit.widgets.d implements in.swiggy.android.imCart.listeners.b, in.swiggy.android.listingkit.interfaces.g {
    public static final List p1 = a0.j(0L, Long.valueOf(UIConstant.DOUBLE_CLICK_TIME_INTERVAL), 5000L);
    public dagger.a A;
    public final f A0;
    public dagger.a B;
    public dagger.a C;
    public final Handler C0;
    public in.swiggy.android.widget.clustercard.kit.b D;
    public in.swiggy.android.instamart.alerts.b E;
    public in.swiggy.android.listingkit.utils.k F;
    public in.swiggy.android.listingkit.utils.f G;
    public IFeatureFlags H;
    public final Lazy I;
    public final ArrayList J;
    public boolean K;
    public boolean L;
    public final LinkedHashSet M;
    public boolean N;
    public in.swiggy.android.tejas.feature.listing.pagination.model.a O;
    public final ObservableInt P;
    public final ObservableField Q;
    public final float R;
    public final Lazy S;
    public final Lazy T;
    public final Lazy U;
    public final Lazy V;
    public final in.swiggy.android.feature.scenes.viewmodel.a W;
    public q X;
    public final MutableLiveData Y;
    public final Handler Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ClusterCardContainerEntity f69304a;
    public final BusinessLine b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f69305c;
    public WeakReference c0;
    public boolean c1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f69306d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Function0 f69307e;
    public final h e1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f69308f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f69309g;
    public int g1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f69310h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f69311i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f69312j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.j f69313k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ThemeType f69314l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.dynamicwidget.common.theme.d f69315m;
    public in.swiggy.android.analytics.interfaces.a n;
    public in.swiggy.android.commons.utils.contextservice.c o;
    public dagger.a p;
    public ClusterCardContainerViewModel$AutoScrollState p0;
    public in.swiggy.android.listingkit.interfaces.k q;
    public in.swiggy.android.mxn.grid.nativemxn.j r;
    public dagger.b s;
    public in.swiggy.android.widget.instamart.item.kit.dependencies.a t;
    public in.swiggy.android.widget.clustercard.itemwidget.factory.b u;
    public Set v;
    public dagger.a w;
    public SharedPreferences x;
    public final Lazy y;
    public final ObservableArrayList z;

    public i(ClusterCardContainerEntity clusterCardContainerEntity, BusinessLine businessLine, String str, int i2, Function0 function0, HashMap map, HashMap map2, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commons.utils.a aVar, in.swiggy.android.commonsui.utils.dls.i iVar, String str2, in.swiggy.android.commonsui.utils.dls.j jVar, ThemeType themeType) {
        businessLine.getClass();
        str.getClass();
        kVar.getClass();
        aVar.getClass();
        iVar.getClass();
        jVar.getClass();
        themeType.getClass();
        this.f69304a = clusterCardContainerEntity;
        this.b = businessLine;
        this.f69305c = str;
        this.f69306d = i2;
        this.f69307e = function0;
        this.f69308f = map;
        this.f69309g = map2;
        this.f69310h = kVar;
        this.f69311i = iVar;
        this.f69312j = str2;
        this.f69313k = jVar;
        this.f69314l = themeType;
        final int i3 = 0;
        this.y = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.clustercard.d
            public final /* synthetic */ i b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                i iVar2 = this.b;
                switch (i4) {
                    case 0:
                        dagger.a aVar2 = iVar2.w;
                        if (aVar2 == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        Object obj = aVar2.get();
                        obj.getClass();
                        in.swiggy.android.imCart.y yVar = (in.swiggy.android.imCart.y) obj;
                        in.swiggy.android.listingkit.interfaces.k kVar2 = iVar2.q;
                        if (kVar2 == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        SharedPreferences sharedPreferences = iVar2.x;
                        if (sharedPreferences != null) {
                            return new in.swiggy.android.imCart.listeners.j(yVar, kVar2, sharedPreferences);
                        }
                        Intrinsics.l("lynxSharedPreferences");
                        throw null;
                    case 1:
                        IFeatureFlags iFeatureFlags = iVar2.H;
                        if (iFeatureFlags != null) {
                            return Boolean.valueOf(!in.swiggy.android.feature.home.bookinghud.f.q(iFeatureFlags).f69592a);
                        }
                        Intrinsics.l("featureFlags");
                        throw null;
                    case 2:
                        GridLayout gridLayoutX0 = iVar2.X0();
                        ItemStyle itemStyleC = iVar2.f69304a.getData().c();
                        in.swiggy.android.commons.utils.contextservice.c cVar = iVar2.o;
                        if (cVar != null) {
                            return in.swiggy.android.accounts.utils.b.z(gridLayoutX0, itemStyleC, cVar, iVar2.i1());
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 3:
                        BottomBarItemThemeConfig bottomBarItemThemeConfig = in.swiggy.android.widget.clustercard.kit.a.f69459a;
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = iVar2.o;
                        if (cVar2 == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        IFeatureFlags iFeatureFlags2 = iVar2.H;
                        if (iFeatureFlags2 != null) {
                            return Boolean.valueOf(in.swiggy.android.widget.clustercard.kit.a.a(cVar2, com.facebook.appevents.j.O(iFeatureFlags2.getValue("android_im_large_screen_revamp"), true)));
                        }
                        Intrinsics.l("featureFlags");
                        throw null;
                    case 4:
                        GridLayout gridLayoutX1 = iVar2.X0();
                        return new m(iVar2.M0(gridLayoutX1 != null ? gridLayoutX1.getItemSpacing() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
                    default:
                        in.swiggy.android.mxn.grid.nativemxn.j jVar2 = iVar2.r;
                        if (jVar2 == null) {
                            Intrinsics.l("gridWidgetViewProviderV2");
                            throw null;
                        }
                        HashMap map3 = new HashMap(jVar2.a());
                        dagger.a aVar3 = iVar2.p;
                        if (aVar3 == null) {
                            Intrinsics.l("widgetRegistry");
                            throw null;
                        }
                        map3.putAll(((in.swiggy.android.listingkit.widgets.c) aVar3.get()).f55492d);
                        map3.put(r.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, y.layout_cluster_card_shimmer_item));
                        map3.put(l.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, y.layout_cluster_card_failure_item));
                        Set set = iVar2.v;
                        if (set == null) {
                            Intrinsics.l("userPassWidgetViewModelFactories");
                            throw null;
                        }
                        if (((in.swiggy.android.instamart_widgets.userpasswidget.g) CollectionsKt.V(set)) != null) {
                            map3.put(in.swiggy.android.instamart_widgets.userpasswidget.f.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, y.item_pass_cluster_card));
                        }
                        return map3;
                }
            }
        });
        this.z = new ObservableArrayList();
        final int i4 = 1;
        this.I = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.clustercard.d
            public final /* synthetic */ i b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                i iVar2 = this.b;
                switch (i5) {
                    case 0:
                        dagger.a aVar2 = iVar2.w;
                        if (aVar2 == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        Object obj = aVar2.get();
                        obj.getClass();
                        in.swiggy.android.imCart.y yVar = (in.swiggy.android.imCart.y) obj;
                        in.swiggy.android.listingkit.interfaces.k kVar2 = iVar2.q;
                        if (kVar2 == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        SharedPreferences sharedPreferences = iVar2.x;
                        if (sharedPreferences != null) {
                            return new in.swiggy.android.imCart.listeners.j(yVar, kVar2, sharedPreferences);
                        }
                        Intrinsics.l("lynxSharedPreferences");
                        throw null;
                    case 1:
                        IFeatureFlags iFeatureFlags = iVar2.H;
                        if (iFeatureFlags != null) {
                            return Boolean.valueOf(!in.swiggy.android.feature.home.bookinghud.f.q(iFeatureFlags).f69592a);
                        }
                        Intrinsics.l("featureFlags");
                        throw null;
                    case 2:
                        GridLayout gridLayoutX0 = iVar2.X0();
                        ItemStyle itemStyleC = iVar2.f69304a.getData().c();
                        in.swiggy.android.commons.utils.contextservice.c cVar = iVar2.o;
                        if (cVar != null) {
                            return in.swiggy.android.accounts.utils.b.z(gridLayoutX0, itemStyleC, cVar, iVar2.i1());
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 3:
                        BottomBarItemThemeConfig bottomBarItemThemeConfig = in.swiggy.android.widget.clustercard.kit.a.f69459a;
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = iVar2.o;
                        if (cVar2 == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        IFeatureFlags iFeatureFlags2 = iVar2.H;
                        if (iFeatureFlags2 != null) {
                            return Boolean.valueOf(in.swiggy.android.widget.clustercard.kit.a.a(cVar2, com.facebook.appevents.j.O(iFeatureFlags2.getValue("android_im_large_screen_revamp"), true)));
                        }
                        Intrinsics.l("featureFlags");
                        throw null;
                    case 4:
                        GridLayout gridLayoutX1 = iVar2.X0();
                        return new m(iVar2.M0(gridLayoutX1 != null ? gridLayoutX1.getItemSpacing() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
                    default:
                        in.swiggy.android.mxn.grid.nativemxn.j jVar2 = iVar2.r;
                        if (jVar2 == null) {
                            Intrinsics.l("gridWidgetViewProviderV2");
                            throw null;
                        }
                        HashMap map3 = new HashMap(jVar2.a());
                        dagger.a aVar3 = iVar2.p;
                        if (aVar3 == null) {
                            Intrinsics.l("widgetRegistry");
                            throw null;
                        }
                        map3.putAll(((in.swiggy.android.listingkit.widgets.c) aVar3.get()).f55492d);
                        map3.put(r.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, y.layout_cluster_card_shimmer_item));
                        map3.put(l.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, y.layout_cluster_card_failure_item));
                        Set set = iVar2.v;
                        if (set == null) {
                            Intrinsics.l("userPassWidgetViewModelFactories");
                            throw null;
                        }
                        if (((in.swiggy.android.instamart_widgets.userpasswidget.g) CollectionsKt.V(set)) != null) {
                            map3.put(in.swiggy.android.instamart_widgets.userpasswidget.f.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, y.item_pass_cluster_card));
                        }
                        return map3;
                }
            }
        });
        this.J = new ArrayList();
        this.M = new LinkedHashSet();
        this.N = true;
        this.P = new ObservableInt(0);
        this.Q = new ObservableField(Boolean.FALSE);
        this.R = com.bumptech.glide.d.g0(((in.swiggy.android.dependencyconfig.d) aVar).a()) ? 0.15f : 0.2f;
        final int i5 = 2;
        this.S = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.clustercard.d
            public final /* synthetic */ i b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                i iVar2 = this.b;
                switch (i6) {
                    case 0:
                        dagger.a aVar2 = iVar2.w;
                        if (aVar2 == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        Object obj = aVar2.get();
                        obj.getClass();
                        in.swiggy.android.imCart.y yVar = (in.swiggy.android.imCart.y) obj;
                        in.swiggy.android.listingkit.interfaces.k kVar2 = iVar2.q;
                        if (kVar2 == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        SharedPreferences sharedPreferences = iVar2.x;
                        if (sharedPreferences != null) {
                            return new in.swiggy.android.imCart.listeners.j(yVar, kVar2, sharedPreferences);
                        }
                        Intrinsics.l("lynxSharedPreferences");
                        throw null;
                    case 1:
                        IFeatureFlags iFeatureFlags = iVar2.H;
                        if (iFeatureFlags != null) {
                            return Boolean.valueOf(!in.swiggy.android.feature.home.bookinghud.f.q(iFeatureFlags).f69592a);
                        }
                        Intrinsics.l("featureFlags");
                        throw null;
                    case 2:
                        GridLayout gridLayoutX0 = iVar2.X0();
                        ItemStyle itemStyleC = iVar2.f69304a.getData().c();
                        in.swiggy.android.commons.utils.contextservice.c cVar = iVar2.o;
                        if (cVar != null) {
                            return in.swiggy.android.accounts.utils.b.z(gridLayoutX0, itemStyleC, cVar, iVar2.i1());
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 3:
                        BottomBarItemThemeConfig bottomBarItemThemeConfig = in.swiggy.android.widget.clustercard.kit.a.f69459a;
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = iVar2.o;
                        if (cVar2 == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        IFeatureFlags iFeatureFlags2 = iVar2.H;
                        if (iFeatureFlags2 != null) {
                            return Boolean.valueOf(in.swiggy.android.widget.clustercard.kit.a.a(cVar2, com.facebook.appevents.j.O(iFeatureFlags2.getValue("android_im_large_screen_revamp"), true)));
                        }
                        Intrinsics.l("featureFlags");
                        throw null;
                    case 4:
                        GridLayout gridLayoutX1 = iVar2.X0();
                        return new m(iVar2.M0(gridLayoutX1 != null ? gridLayoutX1.getItemSpacing() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
                    default:
                        in.swiggy.android.mxn.grid.nativemxn.j jVar2 = iVar2.r;
                        if (jVar2 == null) {
                            Intrinsics.l("gridWidgetViewProviderV2");
                            throw null;
                        }
                        HashMap map3 = new HashMap(jVar2.a());
                        dagger.a aVar3 = iVar2.p;
                        if (aVar3 == null) {
                            Intrinsics.l("widgetRegistry");
                            throw null;
                        }
                        map3.putAll(((in.swiggy.android.listingkit.widgets.c) aVar3.get()).f55492d);
                        map3.put(r.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, y.layout_cluster_card_shimmer_item));
                        map3.put(l.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, y.layout_cluster_card_failure_item));
                        Set set = iVar2.v;
                        if (set == null) {
                            Intrinsics.l("userPassWidgetViewModelFactories");
                            throw null;
                        }
                        if (((in.swiggy.android.instamart_widgets.userpasswidget.g) CollectionsKt.V(set)) != null) {
                            map3.put(in.swiggy.android.instamart_widgets.userpasswidget.f.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, y.item_pass_cluster_card));
                        }
                        return map3;
                }
            }
        });
        final int i6 = 3;
        this.T = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.clustercard.d
            public final /* synthetic */ i b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                i iVar2 = this.b;
                switch (i7) {
                    case 0:
                        dagger.a aVar2 = iVar2.w;
                        if (aVar2 == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        Object obj = aVar2.get();
                        obj.getClass();
                        in.swiggy.android.imCart.y yVar = (in.swiggy.android.imCart.y) obj;
                        in.swiggy.android.listingkit.interfaces.k kVar2 = iVar2.q;
                        if (kVar2 == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        SharedPreferences sharedPreferences = iVar2.x;
                        if (sharedPreferences != null) {
                            return new in.swiggy.android.imCart.listeners.j(yVar, kVar2, sharedPreferences);
                        }
                        Intrinsics.l("lynxSharedPreferences");
                        throw null;
                    case 1:
                        IFeatureFlags iFeatureFlags = iVar2.H;
                        if (iFeatureFlags != null) {
                            return Boolean.valueOf(!in.swiggy.android.feature.home.bookinghud.f.q(iFeatureFlags).f69592a);
                        }
                        Intrinsics.l("featureFlags");
                        throw null;
                    case 2:
                        GridLayout gridLayoutX0 = iVar2.X0();
                        ItemStyle itemStyleC = iVar2.f69304a.getData().c();
                        in.swiggy.android.commons.utils.contextservice.c cVar = iVar2.o;
                        if (cVar != null) {
                            return in.swiggy.android.accounts.utils.b.z(gridLayoutX0, itemStyleC, cVar, iVar2.i1());
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 3:
                        BottomBarItemThemeConfig bottomBarItemThemeConfig = in.swiggy.android.widget.clustercard.kit.a.f69459a;
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = iVar2.o;
                        if (cVar2 == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        IFeatureFlags iFeatureFlags2 = iVar2.H;
                        if (iFeatureFlags2 != null) {
                            return Boolean.valueOf(in.swiggy.android.widget.clustercard.kit.a.a(cVar2, com.facebook.appevents.j.O(iFeatureFlags2.getValue("android_im_large_screen_revamp"), true)));
                        }
                        Intrinsics.l("featureFlags");
                        throw null;
                    case 4:
                        GridLayout gridLayoutX1 = iVar2.X0();
                        return new m(iVar2.M0(gridLayoutX1 != null ? gridLayoutX1.getItemSpacing() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
                    default:
                        in.swiggy.android.mxn.grid.nativemxn.j jVar2 = iVar2.r;
                        if (jVar2 == null) {
                            Intrinsics.l("gridWidgetViewProviderV2");
                            throw null;
                        }
                        HashMap map3 = new HashMap(jVar2.a());
                        dagger.a aVar3 = iVar2.p;
                        if (aVar3 == null) {
                            Intrinsics.l("widgetRegistry");
                            throw null;
                        }
                        map3.putAll(((in.swiggy.android.listingkit.widgets.c) aVar3.get()).f55492d);
                        map3.put(r.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, y.layout_cluster_card_shimmer_item));
                        map3.put(l.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, y.layout_cluster_card_failure_item));
                        Set set = iVar2.v;
                        if (set == null) {
                            Intrinsics.l("userPassWidgetViewModelFactories");
                            throw null;
                        }
                        if (((in.swiggy.android.instamart_widgets.userpasswidget.g) CollectionsKt.V(set)) != null) {
                            map3.put(in.swiggy.android.instamart_widgets.userpasswidget.f.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, y.item_pass_cluster_card));
                        }
                        return map3;
                }
            }
        });
        final int i7 = 4;
        this.U = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.clustercard.d
            public final /* synthetic */ i b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i8 = i7;
                i iVar2 = this.b;
                switch (i8) {
                    case 0:
                        dagger.a aVar2 = iVar2.w;
                        if (aVar2 == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        Object obj = aVar2.get();
                        obj.getClass();
                        in.swiggy.android.imCart.y yVar = (in.swiggy.android.imCart.y) obj;
                        in.swiggy.android.listingkit.interfaces.k kVar2 = iVar2.q;
                        if (kVar2 == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        SharedPreferences sharedPreferences = iVar2.x;
                        if (sharedPreferences != null) {
                            return new in.swiggy.android.imCart.listeners.j(yVar, kVar2, sharedPreferences);
                        }
                        Intrinsics.l("lynxSharedPreferences");
                        throw null;
                    case 1:
                        IFeatureFlags iFeatureFlags = iVar2.H;
                        if (iFeatureFlags != null) {
                            return Boolean.valueOf(!in.swiggy.android.feature.home.bookinghud.f.q(iFeatureFlags).f69592a);
                        }
                        Intrinsics.l("featureFlags");
                        throw null;
                    case 2:
                        GridLayout gridLayoutX0 = iVar2.X0();
                        ItemStyle itemStyleC = iVar2.f69304a.getData().c();
                        in.swiggy.android.commons.utils.contextservice.c cVar = iVar2.o;
                        if (cVar != null) {
                            return in.swiggy.android.accounts.utils.b.z(gridLayoutX0, itemStyleC, cVar, iVar2.i1());
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 3:
                        BottomBarItemThemeConfig bottomBarItemThemeConfig = in.swiggy.android.widget.clustercard.kit.a.f69459a;
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = iVar2.o;
                        if (cVar2 == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        IFeatureFlags iFeatureFlags2 = iVar2.H;
                        if (iFeatureFlags2 != null) {
                            return Boolean.valueOf(in.swiggy.android.widget.clustercard.kit.a.a(cVar2, com.facebook.appevents.j.O(iFeatureFlags2.getValue("android_im_large_screen_revamp"), true)));
                        }
                        Intrinsics.l("featureFlags");
                        throw null;
                    case 4:
                        GridLayout gridLayoutX1 = iVar2.X0();
                        return new m(iVar2.M0(gridLayoutX1 != null ? gridLayoutX1.getItemSpacing() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
                    default:
                        in.swiggy.android.mxn.grid.nativemxn.j jVar2 = iVar2.r;
                        if (jVar2 == null) {
                            Intrinsics.l("gridWidgetViewProviderV2");
                            throw null;
                        }
                        HashMap map3 = new HashMap(jVar2.a());
                        dagger.a aVar3 = iVar2.p;
                        if (aVar3 == null) {
                            Intrinsics.l("widgetRegistry");
                            throw null;
                        }
                        map3.putAll(((in.swiggy.android.listingkit.widgets.c) aVar3.get()).f55492d);
                        map3.put(r.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, y.layout_cluster_card_shimmer_item));
                        map3.put(l.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, y.layout_cluster_card_failure_item));
                        Set set = iVar2.v;
                        if (set == null) {
                            Intrinsics.l("userPassWidgetViewModelFactories");
                            throw null;
                        }
                        if (((in.swiggy.android.instamart_widgets.userpasswidget.g) CollectionsKt.V(set)) != null) {
                            map3.put(in.swiggy.android.instamart_widgets.userpasswidget.f.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, y.item_pass_cluster_card));
                        }
                        return map3;
                }
            }
        });
        final int i8 = 5;
        this.V = LazyKt.lazy(LazyThreadSafetyMode.NONE, new Function0(this) { // from class: in.swiggy.android.widget.clustercard.d
            public final /* synthetic */ i b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i9 = i8;
                i iVar2 = this.b;
                switch (i9) {
                    case 0:
                        dagger.a aVar2 = iVar2.w;
                        if (aVar2 == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        Object obj = aVar2.get();
                        obj.getClass();
                        in.swiggy.android.imCart.y yVar = (in.swiggy.android.imCart.y) obj;
                        in.swiggy.android.listingkit.interfaces.k kVar2 = iVar2.q;
                        if (kVar2 == null) {
                            Intrinsics.l("clickActionDelegate");
                            throw null;
                        }
                        SharedPreferences sharedPreferences = iVar2.x;
                        if (sharedPreferences != null) {
                            return new in.swiggy.android.imCart.listeners.j(yVar, kVar2, sharedPreferences);
                        }
                        Intrinsics.l("lynxSharedPreferences");
                        throw null;
                    case 1:
                        IFeatureFlags iFeatureFlags = iVar2.H;
                        if (iFeatureFlags != null) {
                            return Boolean.valueOf(!in.swiggy.android.feature.home.bookinghud.f.q(iFeatureFlags).f69592a);
                        }
                        Intrinsics.l("featureFlags");
                        throw null;
                    case 2:
                        GridLayout gridLayoutX0 = iVar2.X0();
                        ItemStyle itemStyleC = iVar2.f69304a.getData().c();
                        in.swiggy.android.commons.utils.contextservice.c cVar = iVar2.o;
                        if (cVar != null) {
                            return in.swiggy.android.accounts.utils.b.z(gridLayoutX0, itemStyleC, cVar, iVar2.i1());
                        }
                        Intrinsics.l("contextService");
                        throw null;
                    case 3:
                        BottomBarItemThemeConfig bottomBarItemThemeConfig = in.swiggy.android.widget.clustercard.kit.a.f69459a;
                        in.swiggy.android.commons.utils.contextservice.c cVar2 = iVar2.o;
                        if (cVar2 == null) {
                            Intrinsics.l("contextService");
                            throw null;
                        }
                        IFeatureFlags iFeatureFlags2 = iVar2.H;
                        if (iFeatureFlags2 != null) {
                            return Boolean.valueOf(in.swiggy.android.widget.clustercard.kit.a.a(cVar2, com.facebook.appevents.j.O(iFeatureFlags2.getValue("android_im_large_screen_revamp"), true)));
                        }
                        Intrinsics.l("featureFlags");
                        throw null;
                    case 4:
                        GridLayout gridLayoutX1 = iVar2.X0();
                        return new m(iVar2.M0(gridLayoutX1 != null ? gridLayoutX1.getItemSpacing() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO));
                    default:
                        in.swiggy.android.mxn.grid.nativemxn.j jVar2 = iVar2.r;
                        if (jVar2 == null) {
                            Intrinsics.l("gridWidgetViewProviderV2");
                            throw null;
                        }
                        HashMap map3 = new HashMap(jVar2.a());
                        dagger.a aVar3 = iVar2.p;
                        if (aVar3 == null) {
                            Intrinsics.l("widgetRegistry");
                            throw null;
                        }
                        map3.putAll(((in.swiggy.android.listingkit.widgets.c) aVar3.get()).f55492d);
                        map3.put(r.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, y.layout_cluster_card_shimmer_item));
                        map3.put(l.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, y.layout_cluster_card_failure_item));
                        Set set = iVar2.v;
                        if (set == null) {
                            Intrinsics.l("userPassWidgetViewModelFactories");
                            throw null;
                        }
                        if (((in.swiggy.android.instamart_widgets.userpasswidget.g) CollectionsKt.V(set)) != null) {
                            map3.put(in.swiggy.android.instamart_widgets.userpasswidget.f.class, new in.swiggy.android.mvvm.recyclerview.adapter.a(225, y.item_pass_cluster_card));
                        }
                        return map3;
                }
            }
        });
        this.W = new in.swiggy.android.feature.scenes.viewmodel.a(i7);
        this.Y = new MutableLiveData(0);
        this.Z = new Handler(Looper.getMainLooper());
        this.p0 = ClusterCardContainerViewModel$AutoScrollState.IDLE;
        this.A0 = new f(this, i3);
        this.C0 = new Handler(Looper.getMainLooper());
        this.e1 = new h(this, i3);
        this.g1 = 100;
    }

    public static Float B1(RecyclerView recyclerView, LinearLayoutManager linearLayoutManager, int i2) {
        int width;
        View viewC = linearLayoutManager.C(i2);
        if (viewC == null || (width = viewC.getWidth()) == 0) {
            return null;
        }
        return Float.valueOf(Math.max(0, Math.min(recyclerView.getWidth(), viewC.getRight()) - Math.max(0, viewC.getLeft())) / width);
    }

    public static final void F0(i iVar, int i2, Function0 function0) {
        LinkedHashSet linkedHashSet = iVar.M;
        if (linkedHashSet.contains(Integer.valueOf(i2))) {
            linkedHashSet.remove(Integer.valueOf(i2));
            function0.invoke();
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0072, code lost:
    
        if (kotlinx.coroutines.n.D(r10, r2, r0) == r1) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00bc, code lost:
    
        if (kotlinx.coroutines.n.D(r11, r2, r0) == r1) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00d5, code lost:
    
        if (kotlinx.coroutines.n.D(r10, r11, r0) == r1) goto L46;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object I0(i iVar, int i2, String str, ContinuationImpl continuationImpl) throws Throwable {
        ClusterCardContainerViewModel$fetchSingleCard$1 clusterCardContainerViewModel$fetchSingleCard$1;
        iVar.getClass();
        if (continuationImpl instanceof ClusterCardContainerViewModel$fetchSingleCard$1) {
            clusterCardContainerViewModel$fetchSingleCard$1 = (ClusterCardContainerViewModel$fetchSingleCard$1) continuationImpl;
            int i3 = clusterCardContainerViewModel$fetchSingleCard$1.f69254d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                clusterCardContainerViewModel$fetchSingleCard$1.f69254d = i3 - Integer.MIN_VALUE;
            } else {
                clusterCardContainerViewModel$fetchSingleCard$1 = new ClusterCardContainerViewModel$fetchSingleCard$1(iVar, continuationImpl);
            }
        } else {
            clusterCardContainerViewModel$fetchSingleCard$1 = new ClusterCardContainerViewModel$fetchSingleCard$1(iVar, continuationImpl);
        }
        Object objP0 = clusterCardContainerViewModel$fetchSingleCard$1.b;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = clusterCardContainerViewModel$fetchSingleCard$1.f69254d;
        if (i4 == 0) {
            kotlin.l.b(objP0);
            clusterCardContainerViewModel$fetchSingleCard$1.f69252a = i2;
            clusterCardContainerViewModel$fetchSingleCard$1.f69254d = 1;
            objP0 = iVar.P0(str, clusterCardContainerViewModel$fetchSingleCard$1);
            if (objP0 != obj) {
            }
            return obj;
        }
        if (i4 != 1) {
            if (i4 == 2) {
                kotlin.l.b(objP0);
                return Unit.f87273a;
            }
            if (i4 == 3) {
                kotlin.l.b(objP0);
                return Unit.f87273a;
            }
            if (i4 == 4) {
                kotlin.l.b(objP0);
                return Unit.f87273a;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i2 = clusterCardContainerViewModel$fetchSingleCard$1.f69252a;
        kotlin.l.b(objP0);
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) objP0;
        if (fVar instanceof in.swiggy.android.tejas.g) {
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            kotlinx.coroutines.android.d dVar = kotlinx.coroutines.internal.m.f88127a;
            ClusterCardContainerViewModel$fetchSingleCard$2 clusterCardContainerViewModel$fetchSingleCard$2 = new ClusterCardContainerViewModel$fetchSingleCard$2(iVar, i2, (in.swiggy.android.tejas.g) fVar, null);
            clusterCardContainerViewModel$fetchSingleCard$1.f69252a = i2;
            clusterCardContainerViewModel$fetchSingleCard$1.f69254d = 2;
        } else if (fVar instanceof in.swiggy.android.tejas.h) {
            List listI = ((in.swiggy.android.tejas.feature.listing.l) ((in.swiggy.android.tejas.h) fVar).c()).i();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : listI) {
                if (obj2 instanceof in.swiggy.android.tejas.im.clustercard.data.h) {
                    arrayList.add(obj2);
                }
            }
            in.swiggy.android.tejas.im.clustercard.data.h hVar = (in.swiggy.android.tejas.im.clustercard.data.h) CollectionsKt.firstOrNull(arrayList);
            kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
            kotlinx.coroutines.android.d dVar2 = kotlinx.coroutines.internal.m.f88127a;
            ClusterCardContainerViewModel$fetchSingleCard$3 clusterCardContainerViewModel$fetchSingleCard$3 = new ClusterCardContainerViewModel$fetchSingleCard$3(iVar, i2, hVar, null);
            clusterCardContainerViewModel$fetchSingleCard$1.f69252a = i2;
            clusterCardContainerViewModel$fetchSingleCard$1.f69254d = 3;
        } else {
            if (fVar != null) {
                androidx.work.impl.model.p.j();
                return null;
            }
            kotlinx.coroutines.scheduling.e eVar3 = o0.f88175a;
            kotlinx.coroutines.android.d dVar3 = kotlinx.coroutines.internal.m.f88127a;
            ClusterCardContainerViewModel$fetchSingleCard$4 clusterCardContainerViewModel$fetchSingleCard$4 = new ClusterCardContainerViewModel$fetchSingleCard$4(iVar, i2, null);
            clusterCardContainerViewModel$fetchSingleCard$1.f69252a = i2;
            clusterCardContainerViewModel$fetchSingleCard$1.f69254d = 4;
        }
        return obj;
    }

    public static void u1(i iVar, int i2) {
        Object objW = CollectionsKt.W(i2, iVar.z);
        in.swiggy.android.widget.clustercard.itemwidget.z zVar = objW instanceof in.swiggy.android.widget.clustercard.itemwidget.z ? (in.swiggy.android.widget.clustercard.itemwidget.z) objW : null;
        if (zVar != null) {
            zVar.s1(null, null);
        }
    }

    public final void A1(RecyclerView recyclerView) {
        d1 layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager == null) {
            return;
        }
        int iB1 = linearLayoutManager.b1();
        int iD1 = linearLayoutManager.d1();
        if (iB1 == -1 || iD1 == -1) {
            return;
        }
        y1(new IntRange(iB1, iD1, 1));
    }

    public final void K0(RecyclerView recyclerView) {
        AutoscrollConfig autoscrollConfig;
        recyclerView.getClass();
        recyclerView.post(new b(recyclerView, this));
        if (i1()) {
            recyclerView.post(new b(3, recyclerView, this));
        }
        GridLayout gridLayoutX0 = X0();
        if (gridLayoutX0 == null || (autoscrollConfig = gridLayoutX0.getAutoscrollConfig()) == null || !autoscrollConfig.isEnabled() || R0() <= 0 || this.p0 != ClusterCardContainerViewModel$AutoScrollState.IDLE) {
            return;
        }
        this.p0 = ClusterCardContainerViewModel$AutoScrollState.RUNNING;
        this.c0 = new WeakReference(recyclerView);
        this.Z.postDelayed(this.A0, R0());
    }

    public final int M0(float f2) {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.o;
        if (cVar != null) {
            return com.google.android.play.core.appupdate.b.Q(f2, ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a);
        }
        Intrinsics.l("contextService");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0069  */
    /* JADX WARN: Code duplicated, block: B:21:0x007b  */
    /* JADX WARN: Code duplicated, block: B:24:0x008f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0097  */
    /* JADX WARN: Code duplicated, block: B:30:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:32:0x011a  */
    /* JADX WARN: Code duplicated, block: B:33:0x011d  */
    /* JADX WARN: Code duplicated, block: B:35:0x0121  */
    /* JADX WARN: Code duplicated, block: B:38:0x012b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0138  */
    /* JADX WARN: Code duplicated, block: B:44:0x0142  */
    /* JADX WARN: Code duplicated, block: B:48:0x015f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0168  */
    /* JADX WARN: Code duplicated, block: B:56:0x0178  */
    /* JADX WARN: Code duplicated, block: B:58:0x017e  */
    /* JADX WARN: Code duplicated, block: B:60:0x0186 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x015f -> B:49:0x0161). Please report as a decompilation issue!!! */
    public final Object P0(String str, ContinuationImpl continuationImpl) throws Throwable {
        ClusterCardContainerViewModel$fetchClusterCards$1 clusterCardContainerViewModel$fetchClusterCards$1;
        int i2;
        Iterator it;
        in.swiggy.android.tejas.f fVar;
        String str2;
        String str3;
        int i3;
        long jLongValue;
        long j2;
        int i4;
        String strS1;
        String strF;
        String strF2;
        dagger.a aVar;
        Throwable th;
        List list;
        Map mapG;
        Object obj;
        Object objS1;
        String str4;
        dagger.a aVar2;
        AnalyticsData analyticsDataQ0;
        String screenName;
        int i5;
        ClusterCardContainerViewModel$fetchClusterCards$1 clusterCardContainerViewModel$fetchClusterCards$2;
        String str5;
        if (continuationImpl instanceof ClusterCardContainerViewModel$fetchClusterCards$1) {
            clusterCardContainerViewModel$fetchClusterCards$1 = (ClusterCardContainerViewModel$fetchClusterCards$1) continuationImpl;
            int i6 = clusterCardContainerViewModel$fetchClusterCards$1.f69241h;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                clusterCardContainerViewModel$fetchClusterCards$1.f69241h = i6 - Integer.MIN_VALUE;
            } else {
                clusterCardContainerViewModel$fetchClusterCards$1 = new ClusterCardContainerViewModel$fetchClusterCards$1(this, continuationImpl);
            }
        } else {
            clusterCardContainerViewModel$fetchClusterCards$1 = new ClusterCardContainerViewModel$fetchClusterCards$1(this, continuationImpl);
        }
        Object objA = clusterCardContainerViewModel$fetchClusterCards$1.f69239f;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i7 = clusterCardContainerViewModel$fetchClusterCards$1.f69241h;
        List list2 = p1;
        int i8 = 1;
        Throwable th2 = null;
        if (i7 == 0) {
            kotlin.l.b(objA);
            i2 = 0;
            it = list2.iterator();
            fVar = null;
            str2 = str;
            if (it.hasNext()) {
                return fVar;
            }
            i3 = i2 + 1;
            jLongValue = ((Number) it.next()).longValue();
            if (jLongValue > 0) {
                clusterCardContainerViewModel$fetchClusterCards$1.f69235a = str2;
                clusterCardContainerViewModel$fetchClusterCards$1.b = it;
                clusterCardContainerViewModel$fetchClusterCards$1.f69236c = i3;
                clusterCardContainerViewModel$fetchClusterCards$1.f69237d = i2;
                clusterCardContainerViewModel$fetchClusterCards$1.f69238e = jLongValue;
                clusterCardContainerViewModel$fetchClusterCards$1.f69241h = i8;
                if (kotlinx.coroutines.n.l(jLongValue, clusterCardContainerViewModel$fetchClusterCards$1) != obj2) {
                    str5 = str2;
                    str3 = str5;
                    j2 = jLongValue;
                    i4 = i3;
                    strS1 = s1();
                    in.swiggy.android.instamart.repository.k kVar = (in.swiggy.android.instamart.repository.k) Y0().get();
                    kVar.getClass();
                    strF = kVar.f(StoreType.PRIMARY);
                    strF2 = ((in.swiggy.android.instamart.repository.k) Y0().get()).f(StoreType.SECONDARY);
                    aVar = this.C;
                    if (aVar == null) {
                        Throwable th3 = th2;
                        Intrinsics.l("locationContext");
                        throw th3;
                    }
                    in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) aVar.get())).f85010f.getValue()).f84864a;
                    th = th2;
                    list = list2;
                    mapG = p0.g(new Pair("lat", String.valueOf(eVar.f85061a)), new Pair("lng", String.valueOf(eVar.b)), new Pair("pod_id", strF), new Pair("sec_pod_id", strF2), new Pair("metainfo", strS1));
                    obj = mapG.get("metainfo");
                    if (obj instanceof String) {
                        objS1 = (String) obj;
                    } else {
                        objS1 = th;
                    }
                    if (objS1 == null) {
                        objS1 = s1();
                    }
                    str4 = objS1;
                    aVar2 = this.A;
                    if (aVar2 == null) {
                        Intrinsics.l("getClusterCardsUseCase");
                        throw th;
                    }
                    in.swiggy.android.widget.clustercard.usecase.a aVar3 = (in.swiggy.android.widget.clustercard.usecase.a) aVar2.get();
                    analyticsDataQ0 = Q0();
                    if (analyticsDataQ0 != null) {
                        screenName = this.f69305c;
                    } else {
                        screenName = this.f69305c;
                    }
                    String str6 = screenName;
                    clusterCardContainerViewModel$fetchClusterCards$1.f69235a = str3;
                    clusterCardContainerViewModel$fetchClusterCards$1.b = it;
                    i5 = i4;
                    clusterCardContainerViewModel$fetchClusterCards$1.f69236c = i5;
                    clusterCardContainerViewModel$fetchClusterCards$1.f69237d = i2;
                    clusterCardContainerViewModel$fetchClusterCards$1.f69238e = j2;
                    clusterCardContainerViewModel$fetchClusterCards$1.f69241h = 2;
                    clusterCardContainerViewModel$fetchClusterCards$2 = clusterCardContainerViewModel$fetchClusterCards$1;
                    objA = aVar3.a(str3, str6, mapG, str4, clusterCardContainerViewModel$fetchClusterCards$2);
                    if (objA != obj2) {
                        clusterCardContainerViewModel$fetchClusterCards$1 = clusterCardContainerViewModel$fetchClusterCards$2;
                    }
                }
            } else {
                str3 = str2;
                j2 = jLongValue;
                i4 = i3;
                strS1 = s1();
                in.swiggy.android.instamart.repository.k kVar2 = (in.swiggy.android.instamart.repository.k) Y0().get();
                kVar2.getClass();
                strF = kVar2.f(StoreType.PRIMARY);
                strF2 = ((in.swiggy.android.instamart.repository.k) Y0().get()).f(StoreType.SECONDARY);
                aVar = this.C;
                if (aVar == null) {
                    Throwable th4 = th2;
                    Intrinsics.l("locationContext");
                    throw th4;
                }
                in.swiggy.koordinates.core.e eVar2 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) aVar.get())).f85010f.getValue()).f84864a;
                th = th2;
                list = list2;
                mapG = p0.g(new Pair("lat", String.valueOf(eVar2.f85061a)), new Pair("lng", String.valueOf(eVar2.b)), new Pair("pod_id", strF), new Pair("sec_pod_id", strF2), new Pair("metainfo", strS1));
                obj = mapG.get("metainfo");
                if (obj instanceof String) {
                    objS1 = (String) obj;
                } else {
                    objS1 = th;
                }
                if (objS1 == null) {
                    objS1 = s1();
                }
                str4 = objS1;
                aVar2 = this.A;
                if (aVar2 == null) {
                    Intrinsics.l("getClusterCardsUseCase");
                    throw th;
                }
                in.swiggy.android.widget.clustercard.usecase.a aVar4 = (in.swiggy.android.widget.clustercard.usecase.a) aVar2.get();
                analyticsDataQ0 = Q0();
                if (analyticsDataQ0 != null) {
                    screenName = this.f69305c;
                } else {
                    screenName = this.f69305c;
                }
                String str7 = screenName;
                clusterCardContainerViewModel$fetchClusterCards$1.f69235a = str3;
                clusterCardContainerViewModel$fetchClusterCards$1.b = it;
                i5 = i4;
                clusterCardContainerViewModel$fetchClusterCards$1.f69236c = i5;
                clusterCardContainerViewModel$fetchClusterCards$1.f69237d = i2;
                clusterCardContainerViewModel$fetchClusterCards$1.f69238e = j2;
                clusterCardContainerViewModel$fetchClusterCards$1.f69241h = 2;
                clusterCardContainerViewModel$fetchClusterCards$2 = clusterCardContainerViewModel$fetchClusterCards$1;
                objA = aVar4.a(str3, str7, mapG, str4, clusterCardContainerViewModel$fetchClusterCards$2);
                if (objA != obj2) {
                    clusterCardContainerViewModel$fetchClusterCards$1 = clusterCardContainerViewModel$fetchClusterCards$2;
                }
            }
            return obj2;
        }
        if (i7 == 1) {
            jLongValue = clusterCardContainerViewModel$fetchClusterCards$1.f69238e;
            i2 = clusterCardContainerViewModel$fetchClusterCards$1.f69237d;
            i3 = clusterCardContainerViewModel$fetchClusterCards$1.f69236c;
            it = clusterCardContainerViewModel$fetchClusterCards$1.b;
            str5 = clusterCardContainerViewModel$fetchClusterCards$1.f69235a;
            kotlin.l.b(objA);
            str3 = str5;
            j2 = jLongValue;
            i4 = i3;
            strS1 = s1();
            in.swiggy.android.instamart.repository.k kVar3 = (in.swiggy.android.instamart.repository.k) Y0().get();
            kVar3.getClass();
            strF = kVar3.f(StoreType.PRIMARY);
            strF2 = ((in.swiggy.android.instamart.repository.k) Y0().get()).f(StoreType.SECONDARY);
            aVar = this.C;
            if (aVar == null) {
                Throwable th5 = th2;
                Intrinsics.l("locationContext");
                throw th5;
            }
            in.swiggy.koordinates.core.e eVar3 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) aVar.get())).f85010f.getValue()).f84864a;
            th = th2;
            list = list2;
            mapG = p0.g(new Pair("lat", String.valueOf(eVar3.f85061a)), new Pair("lng", String.valueOf(eVar3.b)), new Pair("pod_id", strF), new Pair("sec_pod_id", strF2), new Pair("metainfo", strS1));
            obj = mapG.get("metainfo");
            if (obj instanceof String) {
                objS1 = (String) obj;
            } else {
                objS1 = th;
            }
            if (objS1 == null) {
                objS1 = s1();
            }
            str4 = objS1;
            aVar2 = this.A;
            if (aVar2 == null) {
                Intrinsics.l("getClusterCardsUseCase");
                throw th;
            }
            in.swiggy.android.widget.clustercard.usecase.a aVar5 = (in.swiggy.android.widget.clustercard.usecase.a) aVar2.get();
            analyticsDataQ0 = Q0();
            if (analyticsDataQ0 != null || (screenName = analyticsDataQ0.getScreenName()) == null) {
                screenName = this.f69305c;
            }
            String str8 = screenName;
            clusterCardContainerViewModel$fetchClusterCards$1.f69235a = str3;
            clusterCardContainerViewModel$fetchClusterCards$1.b = it;
            i5 = i4;
            clusterCardContainerViewModel$fetchClusterCards$1.f69236c = i5;
            clusterCardContainerViewModel$fetchClusterCards$1.f69237d = i2;
            clusterCardContainerViewModel$fetchClusterCards$1.f69238e = j2;
            clusterCardContainerViewModel$fetchClusterCards$1.f69241h = 2;
            clusterCardContainerViewModel$fetchClusterCards$2 = clusterCardContainerViewModel$fetchClusterCards$1;
            objA = aVar5.a(str3, str8, mapG, str4, clusterCardContainerViewModel$fetchClusterCards$2);
            if (objA != obj2) {
                clusterCardContainerViewModel$fetchClusterCards$1 = clusterCardContainerViewModel$fetchClusterCards$2;
            }
            return obj2;
        }
        if (i7 != 2) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i2 = clusterCardContainerViewModel$fetchClusterCards$1.f69237d;
        int i9 = clusterCardContainerViewModel$fetchClusterCards$1.f69236c;
        Iterator it2 = clusterCardContainerViewModel$fetchClusterCards$1.b;
        String str9 = clusterCardContainerViewModel$fetchClusterCards$1.f69235a;
        kotlin.l.b(objA);
        th = null;
        it = it2;
        str3 = str9;
        list = list2;
        i5 = i9;
        fVar = (in.swiggy.android.tejas.f) objA;
        if (!(fVar instanceof in.swiggy.android.tejas.h) || i2 == a0.i(list)) {
            return fVar;
        }
        i2 = i5;
        list2 = list;
        str2 = str3;
        th2 = th;
        i8 = 1;
        if (it.hasNext()) {
            return fVar;
        }
        i3 = i2 + 1;
        jLongValue = ((Number) it.next()).longValue();
        if (jLongValue > 0) {
            clusterCardContainerViewModel$fetchClusterCards$1.f69235a = str2;
            clusterCardContainerViewModel$fetchClusterCards$1.b = it;
            clusterCardContainerViewModel$fetchClusterCards$1.f69236c = i3;
            clusterCardContainerViewModel$fetchClusterCards$1.f69237d = i2;
            clusterCardContainerViewModel$fetchClusterCards$1.f69238e = jLongValue;
            clusterCardContainerViewModel$fetchClusterCards$1.f69241h = i8;
            if (kotlinx.coroutines.n.l(jLongValue, clusterCardContainerViewModel$fetchClusterCards$1) != obj2) {
                str5 = str2;
                str3 = str5;
                j2 = jLongValue;
                i4 = i3;
                strS1 = s1();
                in.swiggy.android.instamart.repository.k kVar4 = (in.swiggy.android.instamart.repository.k) Y0().get();
                kVar4.getClass();
                strF = kVar4.f(StoreType.PRIMARY);
                strF2 = ((in.swiggy.android.instamart.repository.k) Y0().get()).f(StoreType.SECONDARY);
                aVar = this.C;
                if (aVar == null) {
                    Throwable th6 = th2;
                    Intrinsics.l("locationContext");
                    throw th6;
                }
                in.swiggy.koordinates.core.e eVar4 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) aVar.get())).f85010f.getValue()).f84864a;
                th = th2;
                list = list2;
                mapG = p0.g(new Pair("lat", String.valueOf(eVar4.f85061a)), new Pair("lng", String.valueOf(eVar4.b)), new Pair("pod_id", strF), new Pair("sec_pod_id", strF2), new Pair("metainfo", strS1));
                obj = mapG.get("metainfo");
                if (obj instanceof String) {
                    objS1 = (String) obj;
                } else {
                    objS1 = th;
                }
                if (objS1 == null) {
                    objS1 = s1();
                }
                str4 = objS1;
                aVar2 = this.A;
                if (aVar2 == null) {
                    Intrinsics.l("getClusterCardsUseCase");
                    throw th;
                }
                in.swiggy.android.widget.clustercard.usecase.a aVar6 = (in.swiggy.android.widget.clustercard.usecase.a) aVar2.get();
                analyticsDataQ0 = Q0();
                if (analyticsDataQ0 != null) {
                    screenName = this.f69305c;
                } else {
                    screenName = this.f69305c;
                }
                String str10 = screenName;
                clusterCardContainerViewModel$fetchClusterCards$1.f69235a = str3;
                clusterCardContainerViewModel$fetchClusterCards$1.b = it;
                i5 = i4;
                clusterCardContainerViewModel$fetchClusterCards$1.f69236c = i5;
                clusterCardContainerViewModel$fetchClusterCards$1.f69237d = i2;
                clusterCardContainerViewModel$fetchClusterCards$1.f69238e = j2;
                clusterCardContainerViewModel$fetchClusterCards$1.f69241h = 2;
                clusterCardContainerViewModel$fetchClusterCards$2 = clusterCardContainerViewModel$fetchClusterCards$1;
                objA = aVar6.a(str3, str10, mapG, str4, clusterCardContainerViewModel$fetchClusterCards$2);
                if (objA != obj2) {
                    clusterCardContainerViewModel$fetchClusterCards$1 = clusterCardContainerViewModel$fetchClusterCards$2;
                    fVar = (in.swiggy.android.tejas.f) objA;
                    if (fVar instanceof in.swiggy.android.tejas.h) {
                    }
                    return fVar;
                }
            }
        } else {
            str3 = str2;
            j2 = jLongValue;
            i4 = i3;
            strS1 = s1();
            in.swiggy.android.instamart.repository.k kVar5 = (in.swiggy.android.instamart.repository.k) Y0().get();
            kVar5.getClass();
            strF = kVar5.f(StoreType.PRIMARY);
            strF2 = ((in.swiggy.android.instamart.repository.k) Y0().get()).f(StoreType.SECONDARY);
            aVar = this.C;
            if (aVar == null) {
                Throwable th7 = th2;
                Intrinsics.l("locationContext");
                throw th7;
            }
            in.swiggy.koordinates.core.e eVar5 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) aVar.get())).f85010f.getValue()).f84864a;
            th = th2;
            list = list2;
            mapG = p0.g(new Pair("lat", String.valueOf(eVar5.f85061a)), new Pair("lng", String.valueOf(eVar5.b)), new Pair("pod_id", strF), new Pair("sec_pod_id", strF2), new Pair("metainfo", strS1));
            obj = mapG.get("metainfo");
            if (obj instanceof String) {
                objS1 = (String) obj;
            } else {
                objS1 = th;
            }
            if (objS1 == null) {
                objS1 = s1();
            }
            str4 = objS1;
            aVar2 = this.A;
            if (aVar2 == null) {
                Intrinsics.l("getClusterCardsUseCase");
                throw th;
            }
            in.swiggy.android.widget.clustercard.usecase.a aVar7 = (in.swiggy.android.widget.clustercard.usecase.a) aVar2.get();
            analyticsDataQ0 = Q0();
            if (analyticsDataQ0 != null) {
                screenName = this.f69305c;
            } else {
                screenName = this.f69305c;
            }
            String str11 = screenName;
            clusterCardContainerViewModel$fetchClusterCards$1.f69235a = str3;
            clusterCardContainerViewModel$fetchClusterCards$1.b = it;
            i5 = i4;
            clusterCardContainerViewModel$fetchClusterCards$1.f69236c = i5;
            clusterCardContainerViewModel$fetchClusterCards$1.f69237d = i2;
            clusterCardContainerViewModel$fetchClusterCards$1.f69238e = j2;
            clusterCardContainerViewModel$fetchClusterCards$1.f69241h = 2;
            clusterCardContainerViewModel$fetchClusterCards$2 = clusterCardContainerViewModel$fetchClusterCards$1;
            objA = aVar7.a(str3, str11, mapG, str4, clusterCardContainerViewModel$fetchClusterCards$2);
            if (objA != obj2) {
                clusterCardContainerViewModel$fetchClusterCards$1 = clusterCardContainerViewModel$fetchClusterCards$2;
                fVar = (in.swiggy.android.tejas.f) objA;
                if (fVar instanceof in.swiggy.android.tejas.h) {
                }
                return fVar;
            }
        }
        return obj2;
    }

    public final AnalyticsData Q0() {
        return this.f69304a.getData().a();
    }

    public final long R0() {
        AutoscrollConfig autoscrollConfig;
        GridLayout gridLayoutX0 = X0();
        return ((long) ((gridLayoutX0 == null || (autoscrollConfig = gridLayoutX0.getAutoscrollConfig()) == null) ? 0 : autoscrollConfig.getDurationInSec())) * 1000;
    }

    public final int T0(int i2) {
        BottomBarBackgroundDetails selectedBackgroundDetails;
        String color;
        ThemeInfo defaultMode;
        GridLayout gridLayoutX0 = X0();
        String backgroundColor = null;
        WidgetTheme widgetTheme = gridLayoutX0 != null ? gridLayoutX0.getWidgetTheme() : null;
        if (widgetTheme != null && (defaultMode = widgetTheme.getDefaultMode()) != null) {
            backgroundColor = defaultMode.getBackgroundColor();
        }
        int i3 = this.f69314l == ThemeType.DINEOUT_LIGHT ? 0 : -1;
        if (i1()) {
            return com.facebook.appevents.internal.e.Q("#7AA2F2", i3);
        }
        if (i2 >= 0) {
            ObservableArrayList observableArrayList = this.z;
            if (i2 < observableArrayList.size()) {
                in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) CollectionsKt.W(i2, observableArrayList);
                if (aVar != null && ((aVar instanceof l) || (aVar instanceof r))) {
                    return q1(i3, backgroundColor);
                }
                ArrayList arrayList = this.J;
                if (i2 >= arrayList.size()) {
                    return q1(i3, backgroundColor);
                }
                BottomBarItemThemeConfig bottomBarItemThemeConfigB = ((in.swiggy.android.tejas.im.clustercard.data.h) arrayList.get(i2)).b();
                if (bottomBarItemThemeConfigB != null && (selectedBackgroundDetails = bottomBarItemThemeConfigB.getSelectedBackgroundDetails()) != null && (color = selectedBackgroundDetails.getColor()) != null) {
                    backgroundColor = color;
                }
                return q1(i3, backgroundColor);
            }
        }
        return q1(i3, backgroundColor);
    }

    public final int U0() {
        return ((Number) ((Pair) this.S.getF87262a()).f87263a).intValue();
    }

    public final Padding V0() {
        ContainerStyle containerStyle;
        Padding containerPadding;
        GridLayout gridLayoutX0 = X0();
        return (gridLayoutX0 == null || (containerStyle = gridLayoutX0.getContainerStyle()) == null || (containerPadding = containerStyle.getContainerPadding()) == null) ? new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) : containerPadding;
    }

    public final GridLayout X0() {
        return this.f69304a.getData().d();
    }

    public final dagger.a Y0() {
        dagger.a aVar = this.B;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("storeIdRepository");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void a() {
    }

    public final Padding a1() {
        Padding widgetPadding;
        GridLayout gridLayoutX0 = X0();
        return (gridLayoutX0 == null || (widgetPadding = gridLayoutX0.getWidgetPadding()) == null) ? new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) : widgetPadding;
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void c() {
    }

    public final void d1(in.swiggy.android.mxn.feature.dynamicwidget.e eVar, boolean z) {
        Map<String, String> extraData;
        linkedHashMap = null;
        LinkedHashMap linkedHashMap = null;
        if (!z) {
            if (((Boolean) eVar.X1.getF87262a()).booleanValue()) {
                WeakReference weakReference = eVar.A1;
                in.swiggy.android.mxn.feature.dynamicwidget.e.T0(weakReference != null ? (View) weakReference.get() : null, new in.swiggy.android.menupage.viewmodel.q(21));
            }
            eVar.Y0(false);
            eVar.C1(false);
            return;
        }
        if (((Boolean) eVar.X1.getF87262a()).booleanValue()) {
            WeakReference weakReference2 = eVar.A1;
            in.swiggy.android.mxn.feature.dynamicwidget.e.T0(weakReference2 != null ? (View) weakReference2.get() : null, new in.swiggy.android.menupage.viewmodel.q(20));
        }
        eVar.U0().B.b();
        eVar.Y0(false);
        eVar.C1(false);
        this.C0.post(new f(eVar, 1));
        AnalyticsData analyticsDataQ0 = Q0();
        if (analyticsDataQ0 != null && (extraData = analyticsDataQ0.getExtraData()) != null) {
            linkedHashMap = new LinkedHashMap(extraData);
        }
        if (linkedHashMap != null) {
        }
        eVar.m(linkedHashMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void e(int i2) {
        Integer num;
        Integer num2;
        if (this.g1 == i2) {
            return;
        }
        this.g1 = i2;
        boolean z = this.N;
        this.N = i2 >= 50;
        ObservableArrayList observableArrayList = this.z;
        MutableLiveData mutableLiveData = this.Y;
        if (i2 == 100) {
            IFeatureFlags iFeatureFlags = this.H;
            if (iFeatureFlags == null) {
                Intrinsics.l("featureFlags");
                throw null;
            }
            if (com.facebook.appevents.j.O(iFeatureFlags.getValue("android_cluster_card_container_visibility_lifecycle"), true) && (num2 = (Integer) mutableLiveData.getValue()) != null) {
                in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) CollectionsKt.W(num2.intValue(), observableArrayList);
                if (aVar instanceof in.swiggy.android.mxn.feature.dynamicwidget.e) {
                    d1((in.swiggy.android.mxn.feature.dynamicwidget.e) aVar, true);
                }
            }
        }
        if (z == this.N || (num = (Integer) mutableLiveData.getValue()) == null) {
            return;
        }
        Object objW = CollectionsKt.W(num.intValue(), observableArrayList);
        in.swiggy.android.widget.clustercard.itemwidget.z zVar = objW instanceof in.swiggy.android.widget.clustercard.itemwidget.z ? (in.swiggy.android.widget.clustercard.itemwidget.z) objW : null;
        if (zVar == null) {
            return;
        }
        boolean z2 = this.N;
        zVar.q2 = z2;
        if (z2) {
            zVar.X0();
        } else {
            zVar.Y0();
        }
    }

    public final void f1(ArrayList arrayList) {
        in.swiggy.android.listingkit.utils.f fVar;
        String str;
        Map<String, String> extraData;
        Map<String, String> extraData2;
        Map<String, String> extraData3;
        BusinessLine businessLine = BusinessLine.Instamart;
        BusinessLine businessLine2 = this.b;
        if (businessLine2 != businessLine || (fVar = this.G) == null) {
            return;
        }
        arrayList.getClass();
        businessLine2.getClass();
        if (businessLine2 != businessLine) {
            return;
        }
        ListBuilder listBuilderB = kotlin.collections.z.b();
        Iterator it = arrayList.iterator();
        while (true) {
            String str2 = null;
            if (!it.hasNext()) {
                fVar.f55476a.b(businessLine2, this.f69304a.getWidgetId(), kotlin.collections.z.a(listBuilderB), null);
                return;
            }
            in.swiggy.android.tejas.im.clustercard.data.g gVarA = ((in.swiggy.android.tejas.im.clustercard.data.h) it.next()).a();
            if (gVarA instanceof in.swiggy.android.tejas.im.clustercard.data.c) {
                ListingCardEntity listingCardEntityA = ((in.swiggy.android.tejas.im.clustercard.data.c) gVarA).a();
                ItemsCollectionCardEntity itemsCollectionCardEntity = listingCardEntityA instanceof ItemsCollectionCardEntity ? (ItemsCollectionCardEntity) listingCardEntityA : null;
                if (itemsCollectionCardEntity != null) {
                    AnalyticsData analyticsDataA = itemsCollectionCardEntity.getData().a();
                    if (analyticsDataA != null && (extraData2 = analyticsDataA.getExtraData()) != null) {
                        str2 = extraData2.get("bannerId");
                    }
                    MediaConfig mediaConfigH = itemsCollectionCardEntity.getData().h();
                    if (mediaConfigH != null) {
                        String creative_id = mediaConfigH.getCreative_id();
                        MediaType media_type = mediaConfigH.getMedia_type();
                        listBuilderB.addAll(in.swiggy.android.listingkit.utils.f.c(creative_id, Intrinsics.e(media_type, MediaType.MEDIA_TYPE_LOTTIE.INSTANCE) ? InstamartAssetExtensionReporter$AssetType.LOTTIE : Intrinsics.e(media_type, MediaType.MEDIA_TYPE_VIDEO.INSTANCE) ? InstamartAssetExtensionReporter$AssetType.VIDEO : InstamartAssetExtensionReporter$AssetType.IMAGE, mediaConfigH.getThumbnail_id(), str2));
                    }
                    for (in.swiggy.android.tejas.im.itemscard.data.b bVar : itemsCollectionCardEntity.getData().i()) {
                        AnalyticsData analyticsDataA2 = bVar.a();
                        if (analyticsDataA2 == null || (extraData = analyticsDataA2.getExtraData()) == null || (str = extraData.get("bannerId")) == null) {
                            str = str2;
                        }
                        String strD = bVar.e().d();
                        String strI = bVar.e().i();
                        InstamartAssetExtensionReporter$AssetType instamartAssetExtensionReporter$AssetType = InstamartAssetExtensionReporter$AssetType.IMAGE;
                        listBuilderB.addAll(a0.j(new in.swiggy.android.listingkit.utils.g(strD, instamartAssetExtensionReporter$AssetType, str, "tab_selected_image"), new in.swiggy.android.listingkit.utils.g(strI, instamartAssetExtensionReporter$AssetType, str, "tab_unselected_image")));
                    }
                }
            } else if (gVarA instanceof in.swiggy.android.tejas.im.clustercard.data.e) {
                for (in.swiggy.android.tejas.im.analytics.c cVar : ((in.swiggy.android.tejas.im.clustercard.data.e) gVarA).a().a()) {
                    AnalyticsData analyticsDataA3 = cVar.a();
                    String str3 = (analyticsDataA3 == null || (extraData3 = analyticsDataA3.getExtraData()) == null) ? null : extraData3.get("bannerId");
                    listBuilderB.add(in.swiggy.android.listingkit.utils.f.a(fVar, cVar.b().b(), str3));
                    in.swiggy.android.tejas.im.topPicks.data.a aVarA = cVar.b().a();
                    if (aVarA != null) {
                        String strA = aVarA.a();
                        TopPickMediaType topPickMediaTypeB = aVarA.b();
                        int i2 = topPickMediaTypeB == null ? -1 : in.swiggy.android.listingkit.utils.e.f55475a[topPickMediaTypeB.ordinal()];
                        listBuilderB.addAll(in.swiggy.android.listingkit.utils.f.c(strA, i2 != 1 ? i2 != 2 ? InstamartAssetExtensionReporter$AssetType.IMAGE : InstamartAssetExtensionReporter$AssetType.VIDEO : InstamartAssetExtensionReporter$AssetType.LOTTIE, aVarA.c(), str3));
                    }
                }
            }
        }
    }

    public final boolean h1() {
        return this.p0 == ClusterCardContainerViewModel$AutoScrollState.RUNNING;
    }

    public final boolean i1() {
        return ((Boolean) this.T.getF87262a()).booleanValue();
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        Map<String, String> mapC;
        ArrayList arrayList;
        String screenName;
        String impressionObjectName;
        Integer position;
        if (this.c1) {
            return;
        }
        this.c1 = true;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        AnalyticsData analyticsDataQ0 = Q0();
        if (analyticsDataQ0 == null || (mapC = analyticsDataQ0.getExtraData()) == null) {
            mapC = p0.c();
        }
        linkedHashMap.putAll(mapC);
        linkedHashMap.put("bl", "IM");
        AnalyticsData analyticsDataQ1 = Q0();
        linkedHashMap.put("vposw", String.valueOf((analyticsDataQ1 == null || (position = analyticsDataQ1.getPosition()) == null) ? 0 : position.intValue()));
        linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_HORIZONTAL_POS, String.valueOf(this.f69306d));
        ArrayList arrayList2 = new ArrayList();
        Function0 function0 = this.f69307e;
        if (function0 == null || (arrayList = (ArrayList) function0.invoke()) == null) {
            arrayList = new ArrayList();
        }
        arrayList2.addAll(arrayList);
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
        String strN = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(arrayList2);
        if (StringsKt.T(strN)) {
            strN = null;
        }
        if (strN != null) {
            linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, strN);
        }
        in.swiggy.android.analytics.interfaces.a aVar = this.n;
        if (aVar == null) {
            Intrinsics.l("eventHandler");
            throw null;
        }
        AnalyticsData analyticsDataQ2 = Q0();
        if (analyticsDataQ2 == null || (screenName = analyticsDataQ2.getScreenName()) == null) {
            screenName = this.f69305c;
        }
        AnalyticsData analyticsDataQ3 = Q0();
        if (analyticsDataQ3 == null || (impressionObjectName = analyticsDataQ3.getImpressionObjectName()) == null) {
            impressionObjectName = "-";
        }
        AnalyticsData analyticsDataQ4 = Q0();
        in.swiggy.android.analytics.gtm.c cVarS = aVar.s(screenName, impressionObjectName, "-", this.f69306d, analyticsDataQ4 != null ? analyticsDataQ4.getContext() : null, linkedHashMap);
        in.swiggy.android.analytics.interfaces.a aVar2 = this.n;
        if (aVar2 != null) {
            aVar2.a(cVarS);
        } else {
            Intrinsics.l("eventHandler");
            throw null;
        }
    }

    public final void k1(int i2) {
        in.swiggy.android.tejas.feature.listing.pagination.model.a aVar;
        String nextEndPoint;
        if (i2 == -1) {
            return;
        }
        ArrayList arrayList = this.J;
        if (arrayList.isEmpty() || i2 != arrayList.size() - 1 || this.K || this.L || (aVar = this.O) == null || (nextEndPoint = aVar.getNextEndPoint()) == null) {
            return;
        }
        this.C0.post(new e(this, i2, nextEndPoint));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void l1() {
        Integer num = (Integer) this.Y.getValue();
        Object objW = CollectionsKt.W(num != null ? num.intValue() : -1, this.z);
        in.swiggy.android.widget.clustercard.itemwidget.z zVar = objW instanceof in.swiggy.android.widget.clustercard.itemwidget.z ? (in.swiggy.android.widget.clustercard.itemwidget.z) objW : null;
        if (zVar != null && zVar.o == ReXClusterWidgetVariant.TAB) {
            if (this.p0 == ClusterCardContainerViewModel$AutoScrollState.STOPPED) {
                zVar.d1();
            } else {
                zVar.V0(in.swiggy.android.widget.instamart.item.kit.d.f74369a);
            }
        }
    }

    public final void m1(in.swiggy.android.mvvm.base.a aVar) {
        if (!(aVar instanceof in.swiggy.android.widget.instamart.item.utils.c)) {
            if (aVar instanceof in.swiggy.android.mxn.feature.dynamicwidget.e) {
                d1((in.swiggy.android.mxn.feature.dynamicwidget.e) aVar, false);
                return;
            } else {
                if (aVar instanceof in.swiggy.android.listingkit.interfaces.g) {
                    ((in.swiggy.android.listingkit.interfaces.g) aVar).c();
                    return;
                }
                return;
            }
        }
        m2 m2Var = (m2) ((in.swiggy.android.widget.instamart.item.utils.c) aVar);
        ObservableField observableField = m2Var.T;
        if (m2Var.L && Intrinsics.e(observableField.b, Boolean.TRUE)) {
            observableField.f(Boolean.FALSE);
            m2Var.U.f(LifeCycleVideoViewConstants.ON_HIDDEN);
        }
        if (m2Var.M) {
            ObservableBoolean observableBoolean = m2Var.P;
            if (observableBoolean.b) {
                observableBoolean.f(false);
            }
        }
    }

    @Override // in.swiggy.android.imCart.listeners.b
    public final void n1(in.swiggy.android.imCart.operations.i iVar) {
        iVar.getClass();
        for (in.swiggy.android.mvvm.base.a aVar : CollectionsKt.E0(this.z)) {
            in.swiggy.android.imCart.listeners.b bVar = aVar instanceof in.swiggy.android.imCart.listeners.b ? (in.swiggy.android.imCart.listeners.b) aVar : null;
            if (bVar != null) {
                bVar.n1(iVar);
            }
        }
    }

    @Override // in.swiggy.android.mvvm.lifecycle.a, in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        x1(false);
        this.c0 = null;
        this.M.clear();
        for (in.swiggy.android.mvvm.base.a aVar : CollectionsKt.E0(this.z)) {
            if (aVar instanceof in.swiggy.android.widget.instamart.item.utils.c) {
                m2 m2Var = (m2) ((in.swiggy.android.widget.instamart.item.utils.c) aVar);
                if (m2Var.L) {
                    m2Var.U.f(LifeCycleVideoViewConstants.ON_DISAPPEARED);
                }
            } else {
                aVar.onRelease();
            }
        }
        super.onRelease();
    }

    public final void p1() {
        ObservableArrayList observableArrayList = this.z;
        for (int i2 = a0.i(observableArrayList); -1 < i2; i2--) {
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) CollectionsKt.W(i2, observableArrayList);
            if (aVar != null && ((aVar instanceof l) || (aVar instanceof r))) {
                observableArrayList.remove(i2);
            }
        }
    }

    public final int q1(int i2, String str) {
        int i3;
        if (this.b != BusinessLine.Dineout) {
            return com.facebook.appevents.internal.e.Q(str, i2);
        }
        ThemeType themeType = this.f69314l;
        int i4 = themeType == null ? -1 : in.swiggy.android.dlsutils.g.b[themeType.ordinal()];
        if (i4 == 1) {
            i3 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark;
        } else if (i4 != 2) {
            i3 = i4 != 3 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
        } else {
            i3 = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
        }
        if (in.swiggy.android.dlsutils.e.i(str)) {
            return this.f69310h.t(in.swiggy.android.dlsutils.e.f(str, "button_background_primary"), i3);
        }
        return (str == null || StringsKt.T(str)) ? i2 : com.facebook.appevents.internal.e.Q(str, i2);
    }

    public final String s1() {
        String str = null;
        String str2 = this.f69312j;
        if (str2 != null) {
            if (str2.length() <= 0) {
                str2 = null;
            }
            if (str2 != null) {
                return str2;
            }
        }
        String strC = ((in.swiggy.android.instamart.repository.k) Y0().get()).c();
        if (strC != null && strC.length() > 0) {
            str = strC;
        }
        return str == null ? "" : str;
    }

    public final void x1(boolean z) {
        ClusterCardContainerViewModel$AutoScrollState clusterCardContainerViewModel$AutoScrollState = this.p0;
        ClusterCardContainerViewModel$AutoScrollState clusterCardContainerViewModel$AutoScrollState2 = ClusterCardContainerViewModel$AutoScrollState.STOPPED;
        if (clusterCardContainerViewModel$AutoScrollState == clusterCardContainerViewModel$AutoScrollState2) {
            return;
        }
        this.p0 = clusterCardContainerViewModel$AutoScrollState2;
        this.Z.removeCallbacks(this.A0);
        if (z) {
            l1();
        }
    }

    public final void y1(IntRange intRange) {
        List listE0 = CollectionsKt.E0(this.z);
        int size = listE0.size();
        for (int i2 = 0; i2 < size; i2++) {
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) listE0.get(i2);
            int i3 = intRange.f87487a;
            if (i2 > intRange.b || i3 > i2) {
                aVar.getClass();
                m1(aVar);
            } else {
                aVar.getClass();
                if (aVar instanceof in.swiggy.android.widget.instamart.item.utils.c) {
                    m2 m2Var = (m2) ((in.swiggy.android.widget.instamart.item.utils.c) aVar);
                    if (m2Var.L) {
                        m2Var.T.f(Boolean.TRUE);
                        m2Var.U.f(LifeCycleVideoViewConstants.ON_APPEARED);
                    }
                    if (m2Var.M) {
                        m2Var.P.f(true);
                    }
                    m2Var.q();
                } else if (aVar instanceof in.swiggy.android.mxn.feature.dynamicwidget.e) {
                    d1((in.swiggy.android.mxn.feature.dynamicwidget.e) aVar, true);
                } else if (aVar instanceof in.swiggy.android.listingkit.interfaces.g) {
                    ((in.swiggy.android.listingkit.interfaces.g) aVar).a();
                } else if (aVar instanceof in.swiggy.android.instamart_widgets_kit.userpasswidget.a) {
                    in.swiggy.android.listingkit.interfaces.s sVar = aVar instanceof in.swiggy.android.listingkit.interfaces.s ? (in.swiggy.android.listingkit.interfaces.s) aVar : null;
                    if (sVar != null) {
                        sVar.n();
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z1(int i2) {
        if (i2 < 0 || i2 >= this.z.size()) {
            return;
        }
        MutableLiveData mutableLiveData = this.Y;
        Integer num = (Integer) mutableLiveData.getValue();
        int iIntValue = num != null ? num.intValue() : -1;
        if (i2 == iIntValue) {
            return;
        }
        boolean z = iIntValue != -1;
        mutableLiveData.setValue(Integer.valueOf(i2));
        int iT0 = T0(i2);
        this.Q.f(Boolean.valueOf(z));
        this.P.f(iT0);
    }
}
