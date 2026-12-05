package in.swiggy.android.mxn.grid.basevm;

import android.content.SharedPreferences;
import androidx.camera.camera2.internal.f2;
import com.google.android.exoplayer2.util.r;
import in.swiggy.android.apputils.d0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.ThemeCategories;
import in.swiggy.android.commonsui.utils.dls.i;
import in.swiggy.android.commonsui.utils.dls.j;
import in.swiggy.android.commonsui.utils.w;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.imCart.y;
import in.swiggy.android.listingkit.interfaces.k;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.mvvm.h;
import in.swiggy.android.mxn.grid.viewmodels.m;
import in.swiggy.android.mxn.grid.viewmodels.n;
import in.swiggy.android.mxn.grid.viewmodels.o;
import in.swiggy.android.mxn.grid.viewmodels.t;
import in.swiggy.android.mxn.grid.viewmodels.v;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.AnimatedMediaCardsSection;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.MediaCardDetailsDataModel;
import in.swiggy.android.tejas.commons.feature.discovery.guidedshopping.model.ItemCollectionModel;
import in.swiggy.android.tejas.commons.feature.events.grid.model.GridEntityTile;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import in.swiggy.android.tejas.commons.feature.listing.clusterwidget.datamodel.CardListStyle;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.HighPriorityMetaData;
import in.swiggy.android.tejas.commons.feature.menu.swiggyone.SwiggyOneInfo;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.CardGrid;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionReference;
import in.swiggy.android.tejas.commons.listing.grid.model.DimensionType;
import in.swiggy.android.tejas.commons.listing.grid.model.GridCollectionDiscoveryCardSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageItem;
import in.swiggy.android.tejas.commons.listing.grid.model.GridImageSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.GridMediaSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridStoryDiscoveryCardSection;
import in.swiggy.android.tejas.commons.listing.grid.model.GridWidgetItem;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.FeaturedSection;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.builders.MapBuilder;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.q;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class f {
    public dagger.b A;
    public dagger.b B;
    public dagger.b C;
    public dagger.b D;
    public dagger.b E;
    public dagger.b F;
    public dagger.b G;
    public dagger.b H;
    public dagger.b I;
    public dagger.b J;
    public SharedPreferences K;
    public in.swiggy.android.analytics.newrelic.b L;
    public j M;
    public i N;
    public h O;
    public in.swiggy.android.repositories.interfaces.b P;
    public dagger.b Q;
    public dagger.a R;
    public in.swiggy.android.track.v4.viewmodels.j S;
    public final Lazy T;
    public dagger.b U;
    public dagger.b V;
    public k W;
    public SharedPreferences X;
    public IFeatureFlags Y;
    public dagger.b Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.mvvm.e f59364a;
    public in.swiggy.android.instamart.repository.g a0;
    public final in.swiggy.android.commons.utils.contextservice.c b;
    public final Lazy b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f59365c;
    public final Lazy c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f59366d;
    public final Lazy d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f59367e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p f59368f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final io.reactivex.internal.disposables.a f59369g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final WidgetVariant f59370h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final BusinessLine f59371i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Function1 f59372j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Function0 f59373k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Map f59374l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Map f59375m;
    public final Function0 n;
    public final HashMap o;
    public final HashMap p;
    public final ThemeInfo q;
    public final in.swiggy.android.mxn.grid.helpers.h r;
    public final HighPriorityMetaData s;
    public final Function0 t;
    public final ThemeCategories u;
    public in.swiggy.android.gridsectionfactory.b v;
    public d0 w;
    public in.swiggy.android.listingkit.handlers.c x;
    public dagger.b y;
    public dagger.b z;

    public f(in.swiggy.android.mvvm.e eVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.analytics.interfaces.a aVar, String str, p pVar, io.reactivex.internal.disposables.a aVar2, WidgetVariant widgetVariant, BusinessLine businessLine, Function1 function1, Function0 function0, Map map, Map map2, Function0 function2, HashMap map3, HashMap map4, ThemeInfo themeInfo, in.swiggy.android.mxn.grid.helpers.h hVar, HighPriorityMetaData highPriorityMetaData, Function0 function3, ThemeCategories themeCategories) {
        eVar.getClass();
        cVar.getClass();
        kVar.getClass();
        aVar.getClass();
        str.getClass();
        pVar.getClass();
        aVar2.getClass();
        businessLine.getClass();
        themeCategories.getClass();
        this.f59364a = eVar;
        this.b = cVar;
        this.f59365c = kVar;
        this.f59366d = aVar;
        this.f59367e = str;
        this.f59368f = pVar;
        this.f59369g = aVar2;
        this.f59370h = widgetVariant;
        this.f59371i = businessLine;
        this.f59372j = function1;
        this.f59373k = function0;
        this.f59374l = map;
        this.f59375m = map2;
        this.n = function2;
        this.o = map3;
        this.p = map4;
        this.q = themeInfo;
        this.r = hVar;
        this.s = highPriorityMetaData;
        this.t = function3;
        this.u = themeCategories;
        final int i2 = 0;
        this.T = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.grid.basevm.e
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                in.swiggy.android.imCart.listeners.k kVar2;
                float fP;
                int i3 = i2;
                f fVar = this.b;
                switch (i3) {
                    case 0:
                        in.swiggy.android.track.v4.viewmodels.j jVar = fVar.S;
                        if (jVar != null && (kVar2 = (in.swiggy.android.imCart.listeners.k) jVar.get()) != null) {
                            return kVar2;
                        }
                        dagger.a aVar3 = fVar.R;
                        if (aVar3 == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        Object obj = aVar3.get();
                        obj.getClass();
                        y yVar = (y) obj;
                        k kVarA = fVar.a();
                        SharedPreferences sharedPreferences = fVar.X;
                        if (sharedPreferences != null) {
                            return new in.swiggy.android.imCart.listeners.j(yVar, kVarA, sharedPreferences);
                        }
                        Intrinsics.l("lynxSharedPreferences");
                        throw null;
                    case 1:
                        in.swiggy.android.instamart.repository.g gVar = fVar.a0;
                        if (gVar == null) {
                            fP = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        } else {
                            String str2 = fVar.f59367e;
                            in.swiggy.android.commons.utils.contextservice.c cVar2 = fVar.b;
                            IFeatureFlags iFeatureFlagsB = fVar.b();
                            HashMap map5 = fVar.o;
                            boolean z = false;
                            if (map5 != null && map5.containsKey(q.a(in.swiggy.android.widget.instamart.item.kit.marker.d.class))) {
                                z = true;
                            }
                            fP = androidx.transition.h.P(str2, cVar2, iFeatureFlagsB, gVar, z);
                        }
                        return Float.valueOf(fP);
                    case 2:
                        in.swiggy.android.mxn.instamart.a aVar4 = new in.swiggy.android.mxn.instamart.a((in.swiggy.android.imCart.listeners.k) fVar.T.getF87262a(), fVar.a());
                        dagger.b bVar = fVar.U;
                        if (bVar != null) {
                            bVar.injectMembers(aVar4);
                            return aVar4;
                        }
                        Intrinsics.l("imViewModelFactoryMembersInjector");
                        throw null;
                    default:
                        in.swiggy.android.mxn.gifting.grid.viewmodel.c cVar3 = new in.swiggy.android.mxn.gifting.grid.viewmodel.c();
                        dagger.b bVar2 = fVar.V;
                        if (bVar2 != null) {
                            bVar2.injectMembers(cVar3);
                            return cVar3;
                        }
                        Intrinsics.l("giftingViewModelFactoryMembersInjector");
                        throw null;
                }
            }
        });
        final int i3 = 1;
        this.b0 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.grid.basevm.e
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                in.swiggy.android.imCart.listeners.k kVar2;
                float fP;
                int i4 = i3;
                f fVar = this.b;
                switch (i4) {
                    case 0:
                        in.swiggy.android.track.v4.viewmodels.j jVar = fVar.S;
                        if (jVar != null && (kVar2 = (in.swiggy.android.imCart.listeners.k) jVar.get()) != null) {
                            return kVar2;
                        }
                        dagger.a aVar3 = fVar.R;
                        if (aVar3 == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        Object obj = aVar3.get();
                        obj.getClass();
                        y yVar = (y) obj;
                        k kVarA = fVar.a();
                        SharedPreferences sharedPreferences = fVar.X;
                        if (sharedPreferences != null) {
                            return new in.swiggy.android.imCart.listeners.j(yVar, kVarA, sharedPreferences);
                        }
                        Intrinsics.l("lynxSharedPreferences");
                        throw null;
                    case 1:
                        in.swiggy.android.instamart.repository.g gVar = fVar.a0;
                        if (gVar == null) {
                            fP = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        } else {
                            String str2 = fVar.f59367e;
                            in.swiggy.android.commons.utils.contextservice.c cVar2 = fVar.b;
                            IFeatureFlags iFeatureFlagsB = fVar.b();
                            HashMap map5 = fVar.o;
                            boolean z = false;
                            if (map5 != null && map5.containsKey(q.a(in.swiggy.android.widget.instamart.item.kit.marker.d.class))) {
                                z = true;
                            }
                            fP = androidx.transition.h.P(str2, cVar2, iFeatureFlagsB, gVar, z);
                        }
                        return Float.valueOf(fP);
                    case 2:
                        in.swiggy.android.mxn.instamart.a aVar4 = new in.swiggy.android.mxn.instamart.a((in.swiggy.android.imCart.listeners.k) fVar.T.getF87262a(), fVar.a());
                        dagger.b bVar = fVar.U;
                        if (bVar != null) {
                            bVar.injectMembers(aVar4);
                            return aVar4;
                        }
                        Intrinsics.l("imViewModelFactoryMembersInjector");
                        throw null;
                    default:
                        in.swiggy.android.mxn.gifting.grid.viewmodel.c cVar3 = new in.swiggy.android.mxn.gifting.grid.viewmodel.c();
                        dagger.b bVar2 = fVar.V;
                        if (bVar2 != null) {
                            bVar2.injectMembers(cVar3);
                            return cVar3;
                        }
                        Intrinsics.l("giftingViewModelFactoryMembersInjector");
                        throw null;
                }
            }
        });
        final int i4 = 2;
        this.c0 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.grid.basevm.e
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                in.swiggy.android.imCart.listeners.k kVar2;
                float fP;
                int i5 = i4;
                f fVar = this.b;
                switch (i5) {
                    case 0:
                        in.swiggy.android.track.v4.viewmodels.j jVar = fVar.S;
                        if (jVar != null && (kVar2 = (in.swiggy.android.imCart.listeners.k) jVar.get()) != null) {
                            return kVar2;
                        }
                        dagger.a aVar3 = fVar.R;
                        if (aVar3 == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        Object obj = aVar3.get();
                        obj.getClass();
                        y yVar = (y) obj;
                        k kVarA = fVar.a();
                        SharedPreferences sharedPreferences = fVar.X;
                        if (sharedPreferences != null) {
                            return new in.swiggy.android.imCart.listeners.j(yVar, kVarA, sharedPreferences);
                        }
                        Intrinsics.l("lynxSharedPreferences");
                        throw null;
                    case 1:
                        in.swiggy.android.instamart.repository.g gVar = fVar.a0;
                        if (gVar == null) {
                            fP = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        } else {
                            String str2 = fVar.f59367e;
                            in.swiggy.android.commons.utils.contextservice.c cVar2 = fVar.b;
                            IFeatureFlags iFeatureFlagsB = fVar.b();
                            HashMap map5 = fVar.o;
                            boolean z = false;
                            if (map5 != null && map5.containsKey(q.a(in.swiggy.android.widget.instamart.item.kit.marker.d.class))) {
                                z = true;
                            }
                            fP = androidx.transition.h.P(str2, cVar2, iFeatureFlagsB, gVar, z);
                        }
                        return Float.valueOf(fP);
                    case 2:
                        in.swiggy.android.mxn.instamart.a aVar4 = new in.swiggy.android.mxn.instamart.a((in.swiggy.android.imCart.listeners.k) fVar.T.getF87262a(), fVar.a());
                        dagger.b bVar = fVar.U;
                        if (bVar != null) {
                            bVar.injectMembers(aVar4);
                            return aVar4;
                        }
                        Intrinsics.l("imViewModelFactoryMembersInjector");
                        throw null;
                    default:
                        in.swiggy.android.mxn.gifting.grid.viewmodel.c cVar3 = new in.swiggy.android.mxn.gifting.grid.viewmodel.c();
                        dagger.b bVar2 = fVar.V;
                        if (bVar2 != null) {
                            bVar2.injectMembers(cVar3);
                            return cVar3;
                        }
                        Intrinsics.l("giftingViewModelFactoryMembersInjector");
                        throw null;
                }
            }
        });
        final int i5 = 3;
        this.d0 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.mxn.grid.basevm.e
            public final /* synthetic */ f b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                in.swiggy.android.imCart.listeners.k kVar2;
                float fP;
                int i6 = i5;
                f fVar = this.b;
                switch (i6) {
                    case 0:
                        in.swiggy.android.track.v4.viewmodels.j jVar = fVar.S;
                        if (jVar != null && (kVar2 = (in.swiggy.android.imCart.listeners.k) jVar.get()) != null) {
                            return kVar2;
                        }
                        dagger.a aVar3 = fVar.R;
                        if (aVar3 == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        Object obj = aVar3.get();
                        obj.getClass();
                        y yVar = (y) obj;
                        k kVarA = fVar.a();
                        SharedPreferences sharedPreferences = fVar.X;
                        if (sharedPreferences != null) {
                            return new in.swiggy.android.imCart.listeners.j(yVar, kVarA, sharedPreferences);
                        }
                        Intrinsics.l("lynxSharedPreferences");
                        throw null;
                    case 1:
                        in.swiggy.android.instamart.repository.g gVar = fVar.a0;
                        if (gVar == null) {
                            fP = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        } else {
                            String str2 = fVar.f59367e;
                            in.swiggy.android.commons.utils.contextservice.c cVar2 = fVar.b;
                            IFeatureFlags iFeatureFlagsB = fVar.b();
                            HashMap map5 = fVar.o;
                            boolean z = false;
                            if (map5 != null && map5.containsKey(q.a(in.swiggy.android.widget.instamart.item.kit.marker.d.class))) {
                                z = true;
                            }
                            fP = androidx.transition.h.P(str2, cVar2, iFeatureFlagsB, gVar, z);
                        }
                        return Float.valueOf(fP);
                    case 2:
                        in.swiggy.android.mxn.instamart.a aVar4 = new in.swiggy.android.mxn.instamart.a((in.swiggy.android.imCart.listeners.k) fVar.T.getF87262a(), fVar.a());
                        dagger.b bVar = fVar.U;
                        if (bVar != null) {
                            bVar.injectMembers(aVar4);
                            return aVar4;
                        }
                        Intrinsics.l("imViewModelFactoryMembersInjector");
                        throw null;
                    default:
                        in.swiggy.android.mxn.gifting.grid.viewmodel.c cVar3 = new in.swiggy.android.mxn.gifting.grid.viewmodel.c();
                        dagger.b bVar2 = fVar.V;
                        if (bVar2 != null) {
                            bVar2.injectMembers(cVar3);
                            return cVar3;
                        }
                        Intrinsics.l("giftingViewModelFactoryMembersInjector");
                        throw null;
                }
            }
        });
    }

    public static float c(CardListStyle cardListStyle) {
        float right = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (cardListStyle == null) {
            return in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        Padding padding = cardListStyle.getPadding();
        float left = padding != null ? padding.getLeft() : 0.0f;
        Padding padding2 = cardListStyle.getPadding();
        if (padding2 != null) {
            right = padding2.getRight();
        }
        return left + right;
    }

    public final k a() {
        k kVar = this.W;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("clickActionDelegate");
        throw null;
    }

    public final IFeatureFlags b() {
        IFeatureFlags iFeatureFlags = this.Y;
        if (iFeatureFlags != null) {
            return iFeatureFlags;
        }
        Intrinsics.l("featureFlags");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:282:0x098d  */
    /* JADX WARN: Code duplicated, block: B:289:0x099c  */
    /* JADX WARN: Code duplicated, block: B:292:0x09a9  */
    /* JADX WARN: Code duplicated, block: B:294:0x09b4  */
    /* JADX WARN: Code duplicated, block: B:297:0x09fc  */
    /* JADX WARN: Code duplicated, block: B:299:0x0a00  */
    /* JADX WARN: Code duplicated, block: B:301:0x0a04  */
    /* JADX WARN: Code duplicated, block: B:303:0x0a08  */
    /* JADX WARN: Code duplicated, block: B:305:0x0a0c  */
    /* JADX WARN: Code duplicated, block: B:307:0x0a55  */
    /* JADX WARN: Code duplicated, block: B:614:0x0a78 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:615:0x0a74 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:616:0x0a70 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:617:0x0a6c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:618:0x0a68 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:619:0x0a64 A[SYNTHETIC] */
    public final in.swiggy.android.widget.commons.grid.a d(CardGrid cardGrid, String str, int i2, int i3, int i4, GridLayout gridLayout, boolean z, String str2, String str3, AnalyticsData analyticsData, Map map, c cVar, in.swiggy.address.formV2.ui.buildingPhoto.e eVar, a aVar, CardListStyle cardListStyle) {
        String screenName;
        Integer position;
        String str4;
        AnalyticsData analyticsData2;
        AnalyticsData analyticsData3;
        AnalyticsData analyticsData4;
        int iE;
        int iD;
        String strA;
        in.swiggy.android.analytics.interfaces.a aVar2;
        in.swiggy.android.mvvm.services.k kVar;
        in.swiggy.android.analytics.newrelic.b bVar;
        SharedPreferences sharedPreferences;
        in.swiggy.android.mxn.grid.viewmodels.remotelottie.e eVar2;
        dagger.b bVar2;
        int iE2;
        int i5;
        in.swiggy.android.widget.commons.d dVar;
        String exclusiveOfferMessage;
        String exclusiveOfferMessage2;
        GridImageSection gridImageSection;
        in.swiggy.android.mxn.grid.viewmodels.k nVar;
        int i6;
        ArrayList arrayList;
        Object next;
        int iIntValue;
        String str5;
        String title;
        Map mapB = map;
        cardGrid.getClass();
        str.getClass();
        gridLayout.getClass();
        in.swiggy.android.gridsectionfactory.b bVar3 = this.v;
        Lazy lazy = this.b0;
        in.swiggy.android.mvvm.e eVar3 = this.f59364a;
        if (bVar3 != null) {
            WidgetTheme widgetTheme = cardGrid.getLayout().getWidgetTheme();
            ThemeInfo defaultMode = widgetTheme != null ? widgetTheme.getDefaultMode() : null;
            Map map2 = this.f59374l;
            if (map2 != null && !map2.isEmpty()) {
                MapBuilder mapBuilder = new MapBuilder();
                if (mapB != null) {
                    mapBuilder.putAll(mapB);
                }
                mapBuilder.putAll(map2);
                mapB = mapBuilder.b();
            }
            in.swiggy.android.gridsectionfactory.models.a aVar3 = new in.swiggy.android.gridsectionfactory.models.a(str, gridLayout, i2, i4, i3, this.f59367e, str2, this.f59371i, cVar, eVar, this.f59375m, this.n, this.p, this.o, analyticsData, str3, z, defaultMode, null, null, mapB, this.s, this.t, ((Number) lazy.getF87262a()).floatValue() + c(cardListStyle), 786432);
            MapBuilder mapBuilder2 = new MapBuilder();
            mapBuilder2.put("MXN_TYPE", "SECTION_TYPE");
            GridHeaderData header = cardGrid.getHeader();
            if (header != null && (title = header.getTitle()) != null) {
                mapBuilder2.put("MXN_CARD_HEADER_TITLE", title);
            }
            mapBuilder2.put("INSTAMART_ACTION_EVENT", aVar);
            mapBuilder2.put("INSTAMART_CART_UPDATE_MANAGER", (in.swiggy.android.imCart.listeners.k) this.T.getF87262a());
            mapBuilder2.put("INSTAMART_CLICK_ACTION_DELEGATE", a());
            mapBuilder2.put("MXN_INJECT_SERVICE", eVar3);
            h hVar = this.O;
            if (hVar == null) {
                Intrinsics.l("instamartWidgetInjectService");
                throw null;
            }
            mapBuilder2.put("INSTAMART_INJECT_SERVICE", hVar);
            in.swiggy.android.listingkit.handlers.c cVar2 = this.x;
            if (cVar2 != null) {
                mapBuilder2.put("INSTAMART_RECYCLER_ACTION_HANDLER", cVar2);
            }
            MapBuilder mapBuilderB = mapBuilder2.b();
            GridWidgetItem widgetItem = cardGrid.getWidgetItem();
            widgetItem.getClass();
            in.swiggy.android.gridsectionfactory.interfaces.a aVar4 = (in.swiggy.android.gridsectionfactory.interfaces.a) bVar3.f51706a.get(widgetItem.getClass());
            in.swiggy.android.widget.commons.grid.a aVarA = aVar4 != null ? aVar4.a(widgetItem, aVar3, mapBuilderB) : null;
            if (aVarA != null) {
                return aVarA;
            }
        }
        WidgetTheme widgetTheme2 = cardGrid.getLayout().getWidgetTheme();
        ThemeInfo defaultMode2 = widgetTheme2 != null ? widgetTheme2.getDefaultMode() : null;
        GridWidgetItem widgetItem2 = cardGrid.getWidgetItem();
        boolean z2 = widgetItem2 instanceof GridImageSection;
        String str6 = "true";
        in.swiggy.android.commons.utils.contextservice.c cVar3 = this.b;
        HashMap map3 = this.o;
        in.swiggy.android.mvvm.services.k kVar2 = this.f59365c;
        if (z2) {
            int iQ = com.google.android.play.core.appupdate.b.Q(((Number) lazy.getF87262a()).floatValue(), ((in.swiggy.android.commons.utils.contextservice.b) cVar3).f31949a) + ((map3 != null ? (WidgetVariant) map3.get(q.a(in.swiggy.android.mxn.grid.viewmodels.q.class)) : null) == WidgetVariant.VARIANT_SPLIT_CARD_ITEM ? kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_8dp) + (kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_34dp) * 2) : 0);
            GridImageSection gridImageSection2 = (GridImageSection) widgetItem2;
            IFeatureFlags iFeatureFlagsB = b();
            k kVarA = a();
            in.swiggy.android.listingkit.handlers.c cVar4 = this.x;
            dagger.b bVar4 = this.Z;
            if (bVar4 == null) {
                Intrinsics.l("adsPlaceholderMembersInjector");
                throw null;
            }
            o oVar = new o(gridImageSection2, str, i3, i2, i4, gridLayout, this.b, this.f59365c, this.f59366d, cVar, this.f59367e, this.f59364a, this.f59371i, z, str2, str3, this.f59375m, this.n, eVar, iFeatureFlagsB, kVarA, iQ, defaultMode2, cVar4, bVar4, this.r, c(cardListStyle), this.u, cardGrid.getAnalytics());
            dagger.b bVar5 = this.F;
            if (bVar5 == null) {
                Intrinsics.l("gridImageSectionViewModelMembersInjector");
                throw null;
            }
            bVar5.injectMembers(oVar);
            in.swiggy.android.mvvm.e eVar4 = oVar.o;
            eVar4.g(oVar.E);
            ArrayList arrayList2 = new ArrayList();
            GridImageSection gridImageSection3 = oVar.f59652e;
            int i7 = 0;
            for (Object obj : gridImageSection3.getInfo()) {
                int i8 = i7 + 1;
                if (i7 < 0) {
                    a0.p();
                    throw null;
                }
                GridImageItem gridImageItem = (GridImageItem) obj;
                boolean zIsValidGoogleAd = gridImageItem.isValidGoogleAd();
                GridLayout gridLayout2 = oVar.f59657j;
                if (zIsValidGoogleAd) {
                    String adUnitId = gridImageItem.getAdUnitId();
                    gridImageSection = gridImageSection3;
                    in.swiggy.android.mxn.grid.viewmodels.a aVar5 = new in.swiggy.android.mxn.grid.viewmodels.a(oVar.o, gridImageItem, adUnitId == null ? "" : adUnitId, oVar.f59653f, oVar.f59654g, i7, oVar.g(), oVar.h(), oVar.f59655h, oVar.f59656i, oVar.f59658k, oVar.f59659l, oVar.f59660m, oVar.v, oVar.n, oVar.r, oVar.s, oVar.p, oVar.t, gridLayout2.getItemOrdering(), oVar.u, oVar.w, oVar.y);
                    oVar.A.injectMembers(aVar5);
                    arrayList2.add(aVar5);
                } else {
                    gridImageSection = gridImageSection3;
                    if (gridImageItem.getSlaDetails() == null && !oVar.I && gridImageItem.getOverlayIcon() == null) {
                        int iG = oVar.g();
                        int iH = oVar.h();
                        Function0 function0 = oVar.u;
                        if (function0 != null && (arrayList = (ArrayList) function0.invoke()) != null && !arrayList.isEmpty()) {
                            Iterator it = arrayList.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (Intrinsics.e(((HashMap) it.next()).get(CollectionLinkProcessor.QUERY_PARAM_USE_MIN_HEIGHT_FOR_MASTHEAD), "true")) {
                                        Iterator it2 = arrayList.iterator();
                                        do {
                                            if (!it2.hasNext()) {
                                                next = null;
                                                break;
                                            }
                                            next = it2.next();
                                        } while (!((HashMap) next).containsKey("min_height_for_masthead"));
                                        HashMap map4 = (HashMap) next;
                                        Integer intOrNull = (map4 == null || (str5 = (String) map4.get("min_height_for_masthead")) == null) ? null : StringsKt.toIntOrNull(str5);
                                        if (intOrNull != null && iH < (iIntValue = intOrNull.intValue())) {
                                            i6 = iIntValue;
                                            break;
                                        }
                                        break;
                                    }
                                }
                                i6 = iH;
                                break;
                            }
                        }
                        i6 = iH;
                        break;
                        nVar = new in.swiggy.android.mxn.grid.viewmodels.k(gridImageItem, oVar.f59653f, oVar.f59654g, i7, iG, i6, oVar.f59655h, oVar.f59656i, oVar.f59658k, oVar.f59659l, oVar.G, oVar.f59660m, oVar.v, oVar.n, coil3.svg.internal.a.A(new in.swiggy.android.listingkit.utils.d(gridImageItem.getEntityType(), gridImageItem.getFrequencyCappingEnabled(), gridImageItem.getId(), oVar.n, oVar.f59653f)), oVar.p, null, oVar.H, oVar.q, oVar.r, oVar.s, oVar.t, gridLayout2.getItemOrdering(), null, null, null, oVar.u, oVar.w, oVar.y, oVar.B, null, oVar.C, oVar.D, 1132527616, 0);
                    } else {
                        nVar = (gridImageItem.getSlaDetails() == null && gridImageItem.getOverlayIcon() == null) ? new n(gridImageItem, oVar.f59653f, oVar.f59654g, i7, oVar.g(), oVar.h(), oVar.f59655h, oVar.f59656i, oVar.f59658k, oVar.f59659l, oVar.G, oVar.f59660m, oVar.v, oVar.n, coil3.svg.internal.a.A(new in.swiggy.android.listingkit.utils.d(gridImageItem.getEntityType(), gridImageItem.getFrequencyCappingEnabled(), gridImageItem.getId(), oVar.n, oVar.f59653f)), oVar.H, oVar.r, oVar.s, oVar.p, gridImageSection.getType(), oVar.t, gridLayout2.getItemOrdering(), oVar.w, oVar.u, oVar.y, oVar.z, new v(oVar, 1)) : new m(gridImageItem, oVar.f59653f, oVar.f59654g, i7, oVar.g(), oVar.h(), oVar.f59655h, oVar.f59656i, oVar.f59658k, oVar.f59659l, oVar.G, oVar.f59660m, oVar.v, oVar.n, coil3.svg.internal.a.A(new in.swiggy.android.listingkit.utils.d(gridImageItem.getEntityType(), gridImageItem.getFrequencyCappingEnabled(), gridImageItem.getId(), oVar.n, oVar.f59653f)), oVar.H, oVar.r, oVar.s, oVar.p, gridLayout2.getItemOrdering(), oVar.u, oVar.w, oVar.x, oVar.y);
                    }
                    in.swiggy.android.mxn.grid.viewmodels.k kVar3 = nVar;
                    eVar4.d(kVar3);
                    arrayList2.add(kVar3);
                }
                i7 = i8;
                gridImageSection3 = gridImageSection;
            }
            oVar.F.addAll(oVar.a(arrayList2, oVar.h(), oVar.g()));
            return oVar;
        }
        ThemeInfo themeInfo = defaultMode2;
        if (widgetItem2 instanceof in.swiggy.android.tejas.feature.home.grid.model.stores.c) {
            return new in.swiggy.android.mxn.feature.home.stores.b(((in.swiggy.android.tejas.feature.home.grid.model.stores.c) widgetItem2).getInfo(), str, i2, i4, this.f59364a, cVar, this.f59367e, str2);
        }
        if (!(widgetItem2 instanceof in.swiggy.android.tejas.feature.menu.offer.model.a)) {
            if (widgetItem2 instanceof in.swiggy.android.tejas.feature.discovery.a) {
                in.swiggy.android.mvvm.e eVar5 = this.f59364a;
                String str7 = this.f59367e;
                in.swiggy.android.commons.utils.contextservice.c cVar5 = this.b;
                int i9 = 0;
                in.swiggy.android.mxn.grid.viewmodels.itemcollection.a aVar6 = new in.swiggy.android.mxn.grid.viewmodels.itemcollection.a((in.swiggy.android.tejas.feature.discovery.a) widgetItem2, gridLayout, i2, i4, eVar5, cVar, str2, str7, cVar5);
                dagger.b bVar6 = this.J;
                if (bVar6 == null) {
                    Intrinsics.l("gridItemsectionViewModelMembersInjector");
                    throw null;
                }
                bVar6.injectMembers(aVar6);
                in.swiggy.swiggy.mxn_kit.common.d dVar2 = aVar6.f59625h;
                eVar5.g(dVar2);
                ArrayList arrayList3 = new ArrayList();
                List list = aVar6.f59627j;
                if (list.size() == 1) {
                    float fD = ((in.swiggy.android.commons.utils.contextservice.b) cVar5).b.d();
                    Padding padding = aVar6.f59626i;
                    iE2 = kotlin.math.c.b(fD - in.swiggy.android.utils.k.d(padding.getRight() + padding.getLeft(), cVar5));
                } else {
                    iE2 = dVar2.e();
                }
                int i10 = 0;
                for (Object obj2 : list) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        a0.p();
                        throw null;
                    }
                    ItemCollectionModel itemCollectionModel = (ItemCollectionModel) obj2;
                    Restaurant restaurant = itemCollectionModel.getRestaurant();
                    in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar7 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                    String widgetId = itemCollectionModel.getWidgetId();
                    aVar7.getClass();
                    String str8 = aVar6.f59620c;
                    HashMap mapC = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(str8, widgetId);
                    String str9 = itemCollectionModel.getRestaurant().campaignId;
                    FeaturedSection featuredSection = itemCollectionModel.getRestaurant().featuredSectionInfo;
                    in.swiggy.android.mxn.grid.viewmodels.itemcollection.f fVar = new in.swiggy.android.mxn.grid.viewmodels.itemcollection.f(itemCollectionModel, i10, str8, iE2, kotlin.math.c.b(in.swiggy.android.utils.k.d(aVar6.a(), cVar5)), true, 0, in.swiggy.android.listingkit.providers.a.a(restaurant, null, aVar6.f59621d, "", Integer.valueOf(i9), mapC, str9, featuredSection != null ? featuredSection.getSectionTitle() : null));
                    dagger.b bVar7 = aVar6.f59622e;
                    if (bVar7 == null) {
                        Intrinsics.l("quicksItemViewModelInjector");
                        throw null;
                    }
                    bVar7.injectMembers(fVar);
                    arrayList3.add(fVar);
                    i10 = i11;
                    i9 = 0;
                }
                ArrayList arrayList4 = aVar6.f59624g;
                arrayList4.addAll(arrayList3);
                int iA = aVar6.a();
                if (aVar6.b != 1 || (dVar = (in.swiggy.android.widget.commons.d) CollectionsKt.firstOrNull(arrayList4)) == null) {
                    i5 = iA * aVar6.f59619a;
                } else {
                    in.swiggy.android.mxn.grid.viewmodels.itemcollection.f fVar2 = dVar instanceof in.swiggy.android.mxn.grid.viewmodels.itemcollection.f ? (in.swiggy.android.mxn.grid.viewmodels.itemcollection.f) dVar : null;
                    i5 = fVar2 != null ? fVar2.f59638e : 0;
                }
                aVar6.f59623f = i5;
                return aVar6;
            }
            int i12 = 1;
            if (widgetItem2 instanceof in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a) {
                String string = e().getString("enable_remote_lottie_mxn_widget", "true");
                if (!com.facebook.appevents.j.O(string != null ? string : "", true)) {
                    return null;
                }
                in.swiggy.android.mxn.grid.viewmodels.remotelottie.g gVar = new in.swiggy.android.mxn.grid.viewmodels.remotelottie.g((in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a) widgetItem2, gridLayout, cVar, str, this.f59367e, this.f59364a, str2, i2, i4, this.b, str3, i3, this.f59371i, this.f59375m, this.n, eVar, analyticsData, this.q);
                dagger.b bVar8 = this.D;
                if (bVar8 == null) {
                    Intrinsics.l("gridRemoteLottieSectionViewModelMembersInjector");
                    throw null;
                }
                bVar8.injectMembers(gVar);
                in.swiggy.android.mvvm.e eVar6 = gVar.f59701i;
                in.swiggy.swiggy.mxn_kit.common.d dVar3 = gVar.H;
                eVar6.g(dVar3);
                ArrayList arrayList5 = new ArrayList();
                gVar.D = dVar3.e();
                gVar.E = dVar3.d();
                in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a aVar8 = gVar.f59697e;
                int i13 = 0;
                for (Object obj3 : aVar8.getInfo()) {
                    int i14 = i13 + 1;
                    if (i13 < 0) {
                        a0.p();
                        throw null;
                    }
                    RemoteLottieEntity remoteLottieEntity = (RemoteLottieEntity) obj3;
                    boolean zD = in.swiggy.android.rive.o.d(remoteLottieEntity.getData().getLottieUrl());
                    GridLayout gridLayout3 = gVar.f59698f;
                    if (zD) {
                        in.swiggy.android.tejas.feature.home.grid.model.remoterive.a aVarB = in.swiggy.android.rive.o.b(remoteLottieEntity);
                        int iE3 = dVar3.e();
                        int iD2 = dVar3.d();
                        String strA2 = coil3.svg.internal.a.A(new in.swiggy.android.listingkit.utils.d(aVarB.a().getEntityType(), aVarB.a().isFrequencyCappingEnabled(), aVarB.a().getId(), gVar.f59700h, gVar.f59699g));
                        in.swiggy.android.analytics.interfaces.a aVar9 = gVar.u;
                        if (aVar9 == null) {
                            Intrinsics.l("eventHandler");
                            throw null;
                        }
                        in.swiggy.android.mvvm.services.k kVar4 = gVar.v;
                        if (kVar4 == null) {
                            Intrinsics.l("resourceService");
                            throw null;
                        }
                        in.swiggy.android.repositories.interfaces.b bVar9 = gVar.y;
                        if (bVar9 == null) {
                            Intrinsics.l("xpExperimentContext");
                            throw null;
                        }
                        str4 = str6;
                        in.swiggy.android.rive.e eVar7 = new in.swiggy.android.rive.e(aVarB, iE3, iD2, gVar.r, gVar.f59699g, strA2, i13, gVar.f59700h, aVar9, kVar4, gVar.f59702j, bVar9, gVar.f59705m, gVar.o, gVar.f59704l, gVar.f59703k, gVar.p, gridLayout3.getItemOrdering(), gVar.q, aVarB.getAnalyticsData());
                        dagger.b bVar10 = gVar.A;
                        if (bVar10 == null) {
                            Intrinsics.l("gridItemRemoteRiveViewModelMembersInjector");
                            throw null;
                        }
                        bVar10.injectMembers(eVar7);
                        arrayList5.add(eVar7);
                    } else {
                        str4 = str6;
                        in.swiggy.android.mxn.utils.h hVar2 = gVar.B;
                        if (hVar2 == null) {
                            Intrinsics.l("visibilityControlledLottieUtils");
                            throw null;
                        }
                        if (hVar2.a()) {
                            in.swiggy.android.mxn.utils.h hVar3 = gVar.B;
                            if (hVar3 == null) {
                                Intrinsics.l("visibilityControlledLottieUtils");
                                throw null;
                            }
                            String value = hVar3.f60108a.getValue("enable_lottie_viewport_optimisation_v3");
                            if (value == null) {
                                value = str4;
                            }
                            if (Boolean.parseBoolean(value)) {
                                w wVar = gVar.C;
                                if (wVar == null) {
                                    Intrinsics.l("lowEndDeviceLottieFallbackUtils");
                                    throw null;
                                }
                                if (wVar.a()) {
                                    analyticsData2 = gVar.s;
                                    if (analyticsData2 != null) {
                                        remoteLottieEntity.setAnalyticsData(analyticsData2);
                                    }
                                    if (remoteLottieEntity.getData().getAnalytics() != null) {
                                        analyticsData3 = remoteLottieEntity.getData().getAnalytics();
                                    } else {
                                        analyticsData3 = remoteLottieEntity.getAnalyticsData();
                                    }
                                    analyticsData4 = analyticsData3;
                                    iE = dVar3.e();
                                    iD = dVar3.d();
                                    strA = coil3.svg.internal.a.A(new in.swiggy.android.listingkit.utils.d(remoteLottieEntity.getData().getEntityType(), remoteLottieEntity.getData().isFrequencyCappingEnabled(), remoteLottieEntity.getData().getId(), gVar.f59700h, gVar.f59699g));
                                    aVar2 = gVar.u;
                                    if (aVar2 == null) {
                                        Intrinsics.l("eventHandler");
                                        throw null;
                                    }
                                    kVar = gVar.v;
                                    if (kVar == null) {
                                        Intrinsics.l("resourceService");
                                        throw null;
                                    }
                                    bVar = gVar.w;
                                    if (bVar == null) {
                                        Intrinsics.l("newrelic");
                                        throw null;
                                    }
                                    sharedPreferences = gVar.x;
                                    if (sharedPreferences == null) {
                                        Intrinsics.l("sharedPreferences");
                                        throw null;
                                    }
                                    if (gVar.y == null) {
                                        Intrinsics.l("xpExperimentContext");
                                        throw null;
                                    }
                                    eVar2 = new in.swiggy.android.mxn.grid.viewmodels.remotelottie.e(remoteLottieEntity, iE, iD, gVar.r, gVar.f59699g, strA, i13, gVar.f59700h, aVar2, kVar, bVar, sharedPreferences, gVar.f59702j, gVar.f59705m, gVar.n, gVar.o, gVar.f59704l, gVar.f59703k, gVar.p, gridLayout3.getItemOrdering(), gVar.q, analyticsData4, aVar8.getItemStyle().getCornerRadius());
                                    bVar2 = gVar.z;
                                    if (bVar2 == null) {
                                        Intrinsics.l("gridItemRemoteLottieViewModelMembersInjector");
                                        throw null;
                                    }
                                    bVar2.injectMembers(eVar2);
                                } else {
                                    int iE4 = dVar3.e();
                                    int iD3 = dVar3.d();
                                    String strA3 = coil3.svg.internal.a.A(new in.swiggy.android.listingkit.utils.d(remoteLottieEntity.getData().getEntityType(), remoteLottieEntity.getData().isFrequencyCappingEnabled(), remoteLottieEntity.getData().getId(), gVar.f59700h, gVar.f59699g));
                                    in.swiggy.android.analytics.interfaces.a aVar10 = gVar.u;
                                    if (aVar10 == null) {
                                        Intrinsics.l("eventHandler");
                                        throw null;
                                    }
                                    in.swiggy.android.mvvm.services.k kVar5 = gVar.v;
                                    if (kVar5 == null) {
                                        Intrinsics.l("resourceService");
                                        throw null;
                                    }
                                    in.swiggy.android.analytics.newrelic.b bVar11 = gVar.w;
                                    if (bVar11 == null) {
                                        Intrinsics.l("newrelic");
                                        throw null;
                                    }
                                    SharedPreferences sharedPreferences2 = gVar.x;
                                    if (sharedPreferences2 == null) {
                                        Intrinsics.l("sharedPreferences");
                                        throw null;
                                    }
                                    IFeatureFlags iFeatureFlags = gVar.F;
                                    if (iFeatureFlags == null) {
                                        Intrinsics.l("featureFlags");
                                        throw null;
                                    }
                                    in.swiggy.android.repositories.interfaces.b bVar12 = gVar.y;
                                    if (bVar12 == null) {
                                        Intrinsics.l("xpExperimentContext");
                                        throw null;
                                    }
                                    eVar2 = new in.swiggy.android.mxn.grid.viewmodels.remotelottie.f(remoteLottieEntity, iE4, iD3, gVar.r, gVar.f59699g, strA3, i13, gVar.f59700h, aVar10, kVar5, bVar11, sharedPreferences2, iFeatureFlags, gVar.f59702j, bVar12, gVar.f59705m, gVar.n, gVar.o, gVar.f59704l, gVar.f59703k, gVar.p, gridLayout3.getItemOrdering(), gVar.q, gVar.t, aVar8.getItemStyle().getCornerRadius());
                                    dagger.b bVar13 = gVar.z;
                                    if (bVar13 == null) {
                                        Intrinsics.l("gridItemRemoteLottieViewModelMembersInjector");
                                        throw null;
                                    }
                                    bVar13.injectMembers(eVar2);
                                }
                            } else {
                                analyticsData2 = gVar.s;
                                if (analyticsData2 != null) {
                                    remoteLottieEntity.setAnalyticsData(analyticsData2);
                                }
                                if (remoteLottieEntity.getData().getAnalytics() != null) {
                                    analyticsData3 = remoteLottieEntity.getData().getAnalytics();
                                } else {
                                    analyticsData3 = remoteLottieEntity.getAnalyticsData();
                                }
                                analyticsData4 = analyticsData3;
                                iE = dVar3.e();
                                iD = dVar3.d();
                                strA = coil3.svg.internal.a.A(new in.swiggy.android.listingkit.utils.d(remoteLottieEntity.getData().getEntityType(), remoteLottieEntity.getData().isFrequencyCappingEnabled(), remoteLottieEntity.getData().getId(), gVar.f59700h, gVar.f59699g));
                                aVar2 = gVar.u;
                                if (aVar2 == null) {
                                    Intrinsics.l("eventHandler");
                                    throw null;
                                }
                                kVar = gVar.v;
                                if (kVar == null) {
                                    Intrinsics.l("resourceService");
                                    throw null;
                                }
                                bVar = gVar.w;
                                if (bVar == null) {
                                    Intrinsics.l("newrelic");
                                    throw null;
                                }
                                sharedPreferences = gVar.x;
                                if (sharedPreferences == null) {
                                    Intrinsics.l("sharedPreferences");
                                    throw null;
                                }
                                if (gVar.y == null) {
                                    Intrinsics.l("xpExperimentContext");
                                    throw null;
                                }
                                eVar2 = new in.swiggy.android.mxn.grid.viewmodels.remotelottie.e(remoteLottieEntity, iE, iD, gVar.r, gVar.f59699g, strA, i13, gVar.f59700h, aVar2, kVar, bVar, sharedPreferences, gVar.f59702j, gVar.f59705m, gVar.n, gVar.o, gVar.f59704l, gVar.f59703k, gVar.p, gridLayout3.getItemOrdering(), gVar.q, analyticsData4, aVar8.getItemStyle().getCornerRadius());
                                bVar2 = gVar.z;
                                if (bVar2 == null) {
                                    Intrinsics.l("gridItemRemoteLottieViewModelMembersInjector");
                                    throw null;
                                }
                                bVar2.injectMembers(eVar2);
                            }
                        } else {
                            analyticsData2 = gVar.s;
                            if (analyticsData2 != null) {
                                remoteLottieEntity.setAnalyticsData(analyticsData2);
                            }
                            if (remoteLottieEntity.getData().getAnalytics() != null) {
                                analyticsData3 = remoteLottieEntity.getData().getAnalytics();
                            } else {
                                analyticsData3 = remoteLottieEntity.getAnalyticsData();
                            }
                            analyticsData4 = analyticsData3;
                            iE = dVar3.e();
                            iD = dVar3.d();
                            strA = coil3.svg.internal.a.A(new in.swiggy.android.listingkit.utils.d(remoteLottieEntity.getData().getEntityType(), remoteLottieEntity.getData().isFrequencyCappingEnabled(), remoteLottieEntity.getData().getId(), gVar.f59700h, gVar.f59699g));
                            aVar2 = gVar.u;
                            if (aVar2 == null) {
                                Intrinsics.l("eventHandler");
                                throw null;
                            }
                            kVar = gVar.v;
                            if (kVar == null) {
                                Intrinsics.l("resourceService");
                                throw null;
                            }
                            bVar = gVar.w;
                            if (bVar == null) {
                                Intrinsics.l("newrelic");
                                throw null;
                            }
                            sharedPreferences = gVar.x;
                            if (sharedPreferences == null) {
                                Intrinsics.l("sharedPreferences");
                                throw null;
                            }
                            if (gVar.y == null) {
                                Intrinsics.l("xpExperimentContext");
                                throw null;
                            }
                            eVar2 = new in.swiggy.android.mxn.grid.viewmodels.remotelottie.e(remoteLottieEntity, iE, iD, gVar.r, gVar.f59699g, strA, i13, gVar.f59700h, aVar2, kVar, bVar, sharedPreferences, gVar.f59702j, gVar.f59705m, gVar.n, gVar.o, gVar.f59704l, gVar.f59703k, gVar.p, gridLayout3.getItemOrdering(), gVar.q, analyticsData4, aVar8.getItemStyle().getCornerRadius());
                            bVar2 = gVar.z;
                            if (bVar2 == null) {
                                Intrinsics.l("gridItemRemoteLottieViewModelMembersInjector");
                                throw null;
                            }
                            bVar2.injectMembers(eVar2);
                        }
                        eVar2.init();
                        arrayList5.add(eVar2);
                    }
                    str6 = str4;
                    i13 = i14;
                }
                gVar.G.addAll(gVar.a(arrayList5, gVar.E, gVar.D));
                return gVar;
            }
            if (widgetItem2 instanceof in.swiggy.android.tejas.feature.home.grid.model.timeboundoffer.model.a) {
                in.swiggy.android.tejas.feature.home.grid.model.timeboundoffer.model.a aVar11 = (in.swiggy.android.tejas.feature.home.grid.model.timeboundoffer.model.a) widgetItem2;
                in.swiggy.android.mxn.feature.home.timebound.c cVar6 = new in.swiggy.android.mxn.feature.home.timebound.c(aVar11, str, i2, gridLayout, this.b, this.f59365c, this.f59366d, this.f59367e, this.f59368f, str2);
                dagger.b bVar14 = this.C;
                if (bVar14 == null) {
                    Intrinsics.l("gridTimeBoundOfferSectionViewModelMembersInjector");
                    throw null;
                }
                bVar14.injectMembers(cVar6);
                in.swiggy.android.mvvm.e eVar8 = cVar6.f59060h;
                if (eVar8 == null) {
                    Intrinsics.l("injectService");
                    throw null;
                }
                in.swiggy.swiggy.mxn_kit.common.d dVar4 = cVar6.f59065m;
                eVar8.g(dVar4);
                Dimension width = aVar11.getStyle().getWidth();
                if (width.getType() == DimensionType.TYPE_RELATIVE && width.getReference() == DimensionReference.RELATIVE_DIMENSION_REFERENCE_HEIGHT) {
                    cVar6.f59063k = dVar4.d();
                    cVar6.f59062j = dVar4.e();
                } else {
                    cVar6.f59062j = dVar4.e();
                    cVar6.f59063k = dVar4.d();
                }
                int i15 = 0;
                for (Object obj4 : aVar11.getInfo()) {
                    int i16 = i15 + 1;
                    if (i15 < 0) {
                        a0.p();
                        throw null;
                    }
                    in.swiggy.android.tejas.feature.home.grid.model.timeboundoffer.model.c cVar7 = (in.swiggy.android.tejas.feature.home.grid.model.timeboundoffer.model.c) obj4;
                    int i17 = in.swiggy.android.mxn.feature.home.timebound.b.f59053a[cVar7.b().ordinal()];
                    Lazy lazy2 = cVar6.n;
                    ArrayList arrayList6 = cVar6.f59064l;
                    if (i17 == i12) {
                        in.swiggy.android.mxn.feature.home.timebound.d dVar5 = new in.swiggy.android.mxn.feature.home.timebound.d(cVar6.f59056d, cVar6.f59062j, cVar6.f59063k, cVar7, in.swiggy.android.mxn.feature.home.timebound.c.a(cVar7), cVar6.f59055c, cVar6.f59057e, cVar6.f59058f, (Map) lazy2.getF87262a());
                        in.swiggy.android.mvvm.e eVar9 = cVar6.f59060h;
                        if (eVar9 == null) {
                            Intrinsics.l("injectService");
                            throw null;
                        }
                        eVar9.f57536a.getClass();
                        arrayList6.add(dVar5);
                    } else if (i17 != 2) {
                        continue;
                    } else {
                        in.swiggy.android.mxn.feature.home.timebound.a aVar12 = new in.swiggy.android.mxn.feature.home.timebound.a(cVar6.f59056d, cVar6.f59062j, cVar6.f59063k, cVar7, in.swiggy.android.mxn.feature.home.timebound.c.a(cVar7), cVar6.f59055c, cVar6.f59057e, cVar6.f59058f, (Map) lazy2.getF87262a());
                        in.swiggy.android.mvvm.e eVar10 = cVar6.f59060h;
                        if (eVar10 == null) {
                            Intrinsics.l("injectService");
                            throw null;
                        }
                        eVar10.f57536a.getClass();
                        arrayList6.add(aVar12);
                    }
                    i15 = i16;
                    i12 = 1;
                }
                cVar6.f59061i = cVar6.f59063k * cVar6.b;
                return cVar6;
            }
            boolean z3 = widgetItem2 instanceof in.swiggy.android.tejas.feature.listing.grid.transformer.v2.textbox.d;
            in.swiggy.android.analytics.interfaces.a aVar13 = this.f59366d;
            String str10 = this.f59367e;
            if (z3) {
                return new r((in.swiggy.android.tejas.feature.listing.grid.transformer.v2.textbox.d) widgetItem2, aVar13, str10, i3);
            }
            if (widgetItem2 instanceof in.swiggy.android.tejas.feature.listing.grid.transformer.v2.textbox.a) {
                in.swiggy.android.tejas.feature.listing.grid.transformer.v2.textbox.a aVar14 = (in.swiggy.android.tejas.feature.listing.grid.transformer.v2.textbox.a) widgetItem2;
                BusinessLine businessLine = BusinessLine.Dineout;
                BusinessLine businessLine2 = this.f59371i;
                ThemeType themeTypeE = businessLine2 == businessLine ? g().e(businessLine2, null, str10) : null;
                aVar13.getClass();
                str10.getClass();
                cVar3.getClass();
                f2 f2Var = new f2();
                f2Var.f1067a = aVar13;
                f2Var.b = str10;
                f2Var.f1068c = cVar3;
                f2Var.f1069d = themeInfo;
                f2Var.f1070e = themeTypeE;
                f2Var.f1071f = new ArrayList();
                Iterator it3 = aVar14.getInfo().iterator();
                while (it3.hasNext()) {
                    ((ArrayList) f2Var.f1071f).add(new in.swiggy.android.mxn.feature.home.textbox.a((in.swiggy.android.analytics.interfaces.a) f2Var.f1067a, (in.swiggy.android.tejas.feature.listing.grid.transformer.v2.textbox.f) it3.next(), (String) f2Var.b, (in.swiggy.android.commons.utils.contextservice.c) f2Var.f1068c, (ThemeInfo) f2Var.f1069d, (ThemeType) f2Var.f1070e));
                }
                return f2Var;
            }
            boolean z4 = widgetItem2 instanceof GridStoryDiscoveryCardSection;
            Function1 function1 = this.f59372j;
            if (z4) {
                GridStoryDiscoveryCardSection gridStoryDiscoveryCardSection = (GridStoryDiscoveryCardSection) widgetItem2;
                in.swiggy.android.analytics.newrelic.b bVar15 = this.L;
                if (bVar15 == null) {
                    Intrinsics.l("newRelic");
                    throw null;
                }
                SharedPreferences sharedPreferencesE = e();
                in.swiggy.android.repositories.interfaces.b bVar16 = this.P;
                if (bVar16 == null) {
                    Intrinsics.l("xpExperimentContext");
                    throw null;
                }
                t tVar = new t(gridStoryDiscoveryCardSection, str, gridLayout, cVar, this.f59367e, this.f59364a, this.b, this.f59365c, this.f59366d, bVar15, sharedPreferencesE, str2, bVar16, function1, this.f59371i, themeInfo, b());
                dagger.b bVar17 = this.G;
                if (bVar17 == null) {
                    Intrinsics.l("gridStoryDiscoveryCardSectionViewModelMembersInjector");
                    throw null;
                }
                bVar17.injectMembers(tVar);
                tVar.b();
                return tVar;
            }
            if (widgetItem2 instanceof GridCollectionDiscoveryCardSection) {
                GridCollectionDiscoveryCardSection gridCollectionDiscoveryCardSection = (GridCollectionDiscoveryCardSection) widgetItem2;
                in.swiggy.android.analytics.newrelic.b bVar18 = this.L;
                if (bVar18 == null) {
                    Intrinsics.l("newRelic");
                    throw null;
                }
                SharedPreferences sharedPreferencesE2 = e();
                in.swiggy.android.repositories.interfaces.b bVar19 = this.P;
                if (bVar19 == null) {
                    Intrinsics.l("xpExperimentContext");
                    throw null;
                }
                in.swiggy.android.mxn.grid.viewmodels.h hVar4 = new in.swiggy.android.mxn.grid.viewmodels.h(gridCollectionDiscoveryCardSection, str, gridLayout, cVar, this.f59367e, this.f59364a, this.b, this.f59365c, this.f59366d, bVar18, sharedPreferencesE2, str2, bVar19, this.f59371i, this.f59373k, this.f59374l, function1, eVar, this.n, b(), themeInfo);
                dagger.b bVar20 = this.H;
                if (bVar20 == null) {
                    Intrinsics.l("gridCollectionDiscoveryCardSectionViewModelMembersInjector");
                    throw null;
                }
                bVar20.injectMembers(hVar4);
                hVar4.b();
                return hVar4;
            }
            if (widgetItem2 instanceof GridMediaSection) {
                int iQ2 = com.google.android.play.core.appupdate.b.Q(((Number) lazy.getF87262a()).floatValue(), ((in.swiggy.android.commons.utils.contextservice.b) cVar3).f31949a) + ((map3 != null ? (WidgetVariant) map3.get(q.a(in.swiggy.android.mxn.grid.viewmodels.q.class)) : null) == WidgetVariant.VARIANT_SPLIT_CARD_ITEM ? (kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_34dp) * 2) + kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_8dp) : 0);
                GridMediaSection gridMediaSection = (GridMediaSection) widgetItem2;
                in.swiggy.android.analytics.newrelic.b bVar21 = this.L;
                if (bVar21 == null) {
                    Intrinsics.l("newRelic");
                    throw null;
                }
                SharedPreferences sharedPreferencesE3 = e();
                in.swiggy.android.repositories.interfaces.b bVar22 = this.P;
                if (bVar22 == null) {
                    Intrinsics.l("xpExperimentContext");
                    throw null;
                }
                in.swiggy.android.mxn.grid.viewmodels.q qVar = new in.swiggy.android.mxn.grid.viewmodels.q(gridMediaSection, str, i2, i4, gridLayout, cVar, this.f59367e, this.f59364a, this.b, this.f59365c, this.f59366d, bVar21, sharedPreferencesE3, str2, bVar22, z, str3, i3, this.f59371i, eVar, analyticsData != null ? analyticsData.getExtraData() : null, this.n, b(), a(), iQ2, this.x, this.q, this.r, c(cardListStyle));
                dagger.b bVar23 = this.E;
                if (bVar23 == null) {
                    Intrinsics.l("gridMediaSectionViewModelMembersInjector");
                    throw null;
                }
                bVar23.injectMembers(qVar);
                if (cardGrid.getLayout().getGridGyroConfig() != null) {
                    cardGrid.getLayout().getGridGyroConfig();
                }
                qVar.e();
                return qVar;
            }
            if (widgetItem2 instanceof in.swiggy.android.tejas.feature.home.grid.model.fliptext.c) {
                in.swiggy.android.tejas.feature.home.grid.model.fliptext.c cVar8 = (in.swiggy.android.tejas.feature.home.grid.model.fliptext.c) widgetItem2;
                String str11 = this.f59367e;
                in.swiggy.android.mvvm.e eVar11 = this.f59364a;
                in.swiggy.android.mxn.feature.home.fliptext.d dVar6 = new in.swiggy.android.mxn.feature.home.fliptext.d(cVar8, gridLayout, cVar, str, str11, eVar11, str2, i3);
                eVar3.b(dVar6);
                in.swiggy.swiggy.mxn_kit.common.d dVar7 = dVar6.o;
                eVar11.g(dVar7);
                Iterator it4 = cVar8.getInfo().iterator();
                int i18 = 0;
                while (it4.hasNext()) {
                    Object next2 = it4.next();
                    int i19 = i18 + 1;
                    if (i18 < 0) {
                        a0.p();
                        throw null;
                    }
                    in.swiggy.android.tejas.feature.home.grid.model.fliptext.a aVar15 = (in.swiggy.android.tejas.feature.home.grid.model.fliptext.a) next2;
                    int iE5 = dVar7.e();
                    int iD4 = dVar7.d();
                    in.swiggy.android.analytics.interfaces.a aVar16 = dVar6.f58970g;
                    if (aVar16 == null) {
                        Intrinsics.l("eventHandler");
                        throw null;
                    }
                    in.swiggy.android.mvvm.services.k kVar6 = dVar6.f58971h;
                    if (kVar6 == null) {
                        Intrinsics.l("resourceService");
                        throw null;
                    }
                    in.swiggy.android.commons.utils.contextservice.c cVar9 = dVar6.f58973j;
                    if (cVar9 == null) {
                        Intrinsics.l("contextService");
                        throw null;
                    }
                    in.swiggy.android.commonsui.view.fonts.d dVar8 = dVar6.f58972i;
                    if (dVar8 == null) {
                        Intrinsics.l("fontService");
                        throw null;
                    }
                    w wVar2 = dVar6.f58974k;
                    if (wVar2 == null) {
                        Intrinsics.l("lowEndDeviceLottieFallbackUtils");
                        throw null;
                    }
                    in.swiggy.android.commonsui.utils.p pVar = dVar6.f58975l;
                    if (pVar == null) {
                        Intrinsics.l("lottieThumbnailUtils");
                        throw null;
                    }
                    in.swiggy.android.analytics.newrelic.b bVar24 = dVar6.f58976m;
                    if (bVar24 == null) {
                        Intrinsics.l("newrelic");
                        throw null;
                    }
                    dVar6.n.add(new in.swiggy.android.mxn.feature.home.fliptext.c(aVar15, iE5, iD4, dVar6.b, dVar6.f58966c, i18, dVar6.f58967d, aVar16, kVar6, cVar9, dVar8, dVar6.f58968e, wVar2, pVar, dVar6.f58969f, bVar24));
                    it4 = it4;
                    i18 = i19;
                }
                return dVar6;
            }
            if (widgetItem2 instanceof AnimatedMediaCardsSection) {
                AnimatedMediaCardsSection animatedMediaCardsSection = (AnimatedMediaCardsSection) widgetItem2;
                BusinessLine businessLine3 = this.f59371i;
                in.swiggy.android.analytics.interfaces.a aVar17 = this.f59366d;
                String str12 = this.f59367e;
                int i20 = 2;
                in.swiggy.android.mvvm.e eVar12 = this.f59364a;
                in.swiggy.android.mxn.feature.dineout.promoMediaCards.viewModel.a aVar18 = new in.swiggy.android.mxn.feature.dineout.promoMediaCards.viewModel.a(animatedMediaCardsSection, gridLayout, cVar, str12, eVar12, businessLine3, aVar17);
                dagger.b bVar25 = this.B;
                if (bVar25 == null) {
                    Intrinsics.l("animatedMediaCardsSectionViewModelMembersInjector");
                    throw null;
                }
                bVar25.injectMembers(aVar18);
                in.swiggy.swiggy.mxn_kit.common.d dVar9 = aVar18.f58634i;
                eVar12.g(dVar9);
                ArrayList arrayList7 = aVar18.f58633h;
                arrayList7.clear();
                List<Object> cards = animatedMediaCardsSection.getCards();
                if (cards != null) {
                    int iIntValue2 = 0;
                    for (Object obj5 : cards) {
                        int i21 = iIntValue2 + 1;
                        if (iIntValue2 < 0) {
                            a0.p();
                            throw null;
                        }
                        if (obj5 instanceof MediaCardDetailsDataModel) {
                            MediaCardDetailsDataModel mediaCardDetailsDataModel = (MediaCardDetailsDataModel) obj5;
                            int iE6 = dVar9.e();
                            int iD5 = dVar9.d();
                            in.swiggy.android.commons.utils.contextservice.c cVar10 = aVar18.f58632g;
                            if (cVar10 == null) {
                                Intrinsics.l("contextService");
                                throw null;
                            }
                            AnalyticsData analyticsData5 = mediaCardDetailsDataModel.getAnalyticsData();
                            if (analyticsData5 == null || (screenName = analyticsData5.getScreenName()) == null) {
                                screenName = aVar18.f58629d;
                            }
                            AnalyticsData analyticsData6 = mediaCardDetailsDataModel.getAnalyticsData();
                            if (analyticsData6 != null && (position = analyticsData6.getPosition()) != null) {
                                iIntValue2 = position.intValue();
                            }
                            arrayList7.add(new in.swiggy.android.mxn.feature.dineout.promoMediaCards.viewModel.b(mediaCardDetailsDataModel, iE6, iD5, cVar10, aVar18.f58630e, aVar18.f58631f, screenName, Integer.valueOf(iIntValue2), new in.swiggy.android.mvvm.viewmodels.address.e(aVar18, i20)));
                        }
                        iIntValue2 = i21;
                        i20 = 2;
                    }
                }
                return aVar18;
            }
            if (widgetItem2 instanceof in.swiggy.android.tejas.feature.home.grid.model.swiggyonenba.c) {
                in.swiggy.android.mxn.feature.home.swiggyonenba.f fVar3 = new in.swiggy.android.mxn.feature.home.swiggyonenba.f((in.swiggy.android.tejas.feature.home.grid.model.swiggyonenba.c) widgetItem2, gridLayout, cVar, str, this.f59367e, this.f59364a, str2);
                eVar3.c(fVar3);
                fVar3.a();
                return fVar3;
            }
            if (widgetItem2 instanceof in.swiggy.android.tejas.commons.reminderWidgetV2.models.e) {
                in.swiggy.android.mxn.feature.dineout.viewModels.genericsection.b bVar26 = new in.swiggy.android.mxn.feature.dineout.viewModels.genericsection.b((in.swiggy.android.tejas.commons.reminderWidgetV2.models.e) widgetItem2, this.f59367e, this.f59371i, i4, gridLayout, this.f59364a);
                dagger.b bVar27 = this.y;
                if (bVar27 == null) {
                    Intrinsics.l("reminderNudgeWidgetListWithStyleSectionViewModelMembersInjector");
                    throw null;
                }
                bVar27.injectMembers(bVar26);
                bVar26.a();
                return bVar26;
            }
            if (widgetItem2 instanceof in.swiggy.android.tejas.feature.listing.grid.a) {
                in.swiggy.android.mxn.feature.dineout.viewModels.genericsection.c cVar11 = new in.swiggy.android.mxn.feature.dineout.viewModels.genericsection.c((in.swiggy.android.tejas.feature.listing.grid.a) widgetItem2, gridLayout, this.f59371i, this.f59367e, this.f59364a);
                dagger.b bVar28 = this.z;
                if (bVar28 == null) {
                    Intrinsics.l("searchSuggestionSectionViewModelDineoutMembersInjector");
                    throw null;
                }
                bVar28.injectMembers(cVar11);
                cVar11.a();
                return cVar11;
            }
            if (widgetItem2 instanceof GridEntityTile) {
                in.swiggy.android.mxn.feature.dineout.entityTile.b bVar29 = new in.swiggy.android.mxn.feature.dineout.entityTile.b((GridEntityTile) widgetItem2, gridLayout, this.f59371i, this.f59364a, this.f59367e);
                dagger.b bVar30 = this.A;
                if (bVar30 == null) {
                    Intrinsics.l("entityTileSectionViewModelMembersInjector");
                    throw null;
                }
                bVar30.injectMembers(bVar29);
                bVar29.a();
                return bVar29;
            }
            if (widgetItem2 instanceof in.swiggy.android.mxn.grid.viewmodels.browsabililty.data.b) {
                in.swiggy.android.mxn.grid.viewmodels.browsabililty.data.b bVar31 = (in.swiggy.android.mxn.grid.viewmodels.browsabililty.data.b) widgetItem2;
                j jVar = this.M;
                if (jVar == null) {
                    Intrinsics.l("dlsImageUrlBuilder");
                    throw null;
                }
                i iVar = this.N;
                if (iVar == null) {
                    Intrinsics.l("dlsImageLoader");
                    throw null;
                }
                in.swiggy.android.mxn.grid.viewmodels.browsabililty.a aVar19 = new in.swiggy.android.mxn.grid.viewmodels.browsabililty.a(bVar31, gridLayout, this.f59364a, this.b, this.f59365c, jVar, iVar, this.f59366d, this.f59367e);
                dagger.b bVar32 = this.I;
                if (bVar32 == null) {
                    Intrinsics.l("gridBrowsabilitySectionViewModelMembersInjector");
                    throw null;
                }
                bVar32.injectMembers(aVar19);
                aVar19.c();
                return aVar19;
            }
            Lazy lazy3 = this.c0;
            in.swiggy.android.mxn.instamart.a aVar20 = (in.swiggy.android.mxn.instamart.a) lazy3.getF87262a();
            aVar20.getClass();
            widgetItem2.getClass();
            boolean zN = CollectionsKt.N(aVar20.f59747a, q.a(widgetItem2.getClass()));
            HashMap map5 = this.p;
            Map map6 = this.f59375m;
            if (!zN) {
                Lazy lazy4 = this.d0;
                in.swiggy.android.mxn.gifting.grid.viewmodel.c cVar12 = (in.swiggy.android.mxn.gifting.grid.viewmodel.c) lazy4.getF87262a();
                cVar12.getClass();
                if (!CollectionsKt.N(cVar12.f59324a, q.a(widgetItem2.getClass()))) {
                    return null;
                }
                HashMap mapS = map6 != null ? p0.s(map6) : null;
                if (map5 != null) {
                    if (mapS == null) {
                        mapS = new HashMap();
                    }
                    mapS.putAll(map5);
                }
                return ((in.swiggy.android.mxn.gifting.grid.viewmodel.c) lazy4.getF87262a()).a(widgetItem2, i2, i4, gridLayout, eVar, this.f59367e, i3, this.f59364a);
            }
            HashMap mapS2 = map6 != null ? p0.s(map6) : null;
            if (map5 != null) {
                if (mapS2 == null) {
                    mapS2 = new HashMap();
                }
                mapS2.putAll(map5);
            }
            HashMap map7 = mapS2;
            in.swiggy.android.mxn.instamart.a aVar21 = (in.swiggy.android.mxn.instamart.a) lazy3.getF87262a();
            h hVar5 = this.O;
            if (hVar5 != null) {
                return aVar21.a(widgetItem2, analyticsData, gridLayout, eVar, this.f59367e, i3, str, this.f59364a, hVar5, this.f59371i, map7, this.n, this.o);
            }
            Intrinsics.l("instamartWidgetInjectService");
            throw null;
        }
        in.swiggy.android.tejas.feature.menu.offer.model.a aVar22 = (in.swiggy.android.tejas.feature.menu.offer.model.a) widgetItem2;
        List info = aVar22.getInfo();
        SwiggyOneInfo swiggyOneInfoB = aVar22.b();
        BusinessLine businessLine4 = this.f59371i;
        Function0 function2 = this.n;
        in.swiggy.android.commons.utils.contextservice.c cVar13 = this.b;
        in.swiggy.android.mvvm.services.k kVar7 = this.f59365c;
        in.swiggy.android.mxn.feature.home.offer.b bVar33 = new in.swiggy.android.mxn.feature.home.offer.b(info, swiggyOneInfoB, str, i2, i4, cVar13, kVar7, this.f59368f, this.f59366d, this.f59367e, this.f59369g, this.f59370h, str2, businessLine4, function2);
        dagger.b bVar34 = this.Q;
        if (bVar34 == null) {
            Intrinsics.l("gridLoudOfferSectionViewModelMembersInjector");
            throw null;
        }
        bVar34.injectMembers(bVar33);
        Iterator it5 = info.iterator();
        int i22 = 0;
        while (true) {
            boolean zHasNext = it5.hasNext();
            int i23 = bVar33.f58979d;
            if (!zHasNext) {
                int iN = kVar7.n(in.swiggy.android.commonsui.ui.g.dimen_84dp);
                bVar33.n = iN;
                bVar33.o = iN * i23;
                return bVar33;
            }
            Object next3 = it5.next();
            int i24 = i22 + 1;
            if (i22 < 0) {
                a0.p();
                throw null;
            }
            in.swiggy.android.tejas.feature.menu.offer.model.c cVar14 = (in.swiggy.android.tejas.feature.menu.offer.model.c) next3;
            SwiggyOneInfo swiggyOneInfo = bVar33.b;
            Iterator it6 = it5;
            in.swiggy.android.mxn.feature.home.offer.d dVar10 = new in.swiggy.android.mxn.feature.home.offer.d(bVar33.f58982g, bVar33.f58981f, 0, cVar14, kVar7.n((swiggyOneInfo == null || (exclusiveOfferMessage2 = swiggyOneInfo.getExclusiveOfferMessage()) == null || exclusiveOfferMessage2.length() == 0) ? in.swiggy.android.commonsui.ui.g.dimen_12dp : in.swiggy.android.commonsui.ui.g.dimen_16dp), kVar7.n((swiggyOneInfo == null || (exclusiveOfferMessage = swiggyOneInfo.getExclusiveOfferMessage()) == null || exclusiveOfferMessage.length() == 0) ? in.swiggy.android.commonsui.ui.g.dimen_12dp : in.swiggy.android.commonsui.ui.g.dimen_8dp), 0, bVar33.f58983h, bVar33.f58984i, bVar33.f58985j, bVar33.f58978c, bVar33.f58986k, bVar33.f58987l, new in.swiggy.android.widget.instamart.item.kit.b(i23, bVar33.f58980e, 0, -1), GridItemOrdering.ROW_WISE, bVar33.f58988m);
            dagger.b bVar35 = bVar33.p;
            if (bVar35 == null) {
                Intrinsics.l("gridLoudOfferViewModelMemberInjector");
                throw null;
            }
            bVar35.injectMembers(dVar10);
            bVar33.q.add(dVar10);
            dVar10.T0();
            it5 = it6;
            i22 = i24;
        }
    }

    public final SharedPreferences e() {
        SharedPreferences sharedPreferences = this.K;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.l("sharedPreferences");
        throw null;
    }

    public final in.swiggy.android.widget.commons.grid.a f(GridWidgetItem gridWidgetItem, String str, String str2, String str3, int i2, int i3, GridLayout gridLayout, kotlin.jvm.functions.c cVar, String str4, int i4, boolean z, String str5, kotlin.jvm.functions.d dVar) {
        HashMap map;
        gridWidgetItem.getClass();
        str.getClass();
        gridLayout.getClass();
        in.swiggy.android.menupage.service.a aVar = new in.swiggy.android.menupage.service.a(this, 12);
        in.swiggy.android.gridsectionfactory.b bVar = this.v;
        HashMap map2 = null;
        if (bVar != null) {
            in.swiggy.android.gridsectionfactory.models.a aVar2 = new in.swiggy.android.gridsectionfactory.models.a(str, gridLayout, i2, i3, i4, this.f59367e, str4, this.f59371i, cVar, dVar, this.f59375m, this.n, this.p, this.o, null, str5, z, null, str2, str3, this.f59374l, null, this.t, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 10485760);
            MapBuilder mapBuilder = new MapBuilder();
            mapBuilder.put("MXN_TYPE", "STAGGERED_TYPE");
            mapBuilder.put("INSTAMART_ACTION_EVENT", aVar);
            mapBuilder.put("INSTAMART_CART_UPDATE_MANAGER", (in.swiggy.android.imCart.listeners.k) this.T.getF87262a());
            mapBuilder.put("INSTAMART_CLICK_ACTION_DELEGATE", a());
            mapBuilder.put("MXN_INJECT_SERVICE", this.f59364a);
            h hVar = this.O;
            if (hVar == null) {
                Intrinsics.l("instamartWidgetInjectService");
                throw null;
            }
            mapBuilder.put("INSTAMART_INJECT_SERVICE", hVar);
            in.swiggy.android.listingkit.handlers.c cVar2 = this.x;
            if (cVar2 != null) {
                mapBuilder.put("INSTAMART_RECYCLER_ACTION_HANDLER", cVar2);
            }
            MapBuilder mapBuilderB = mapBuilder.b();
            in.swiggy.android.gridsectionfactory.interfaces.a aVar3 = (in.swiggy.android.gridsectionfactory.interfaces.a) bVar.f51706a.get(gridWidgetItem.getClass());
            in.swiggy.android.widget.commons.grid.a aVarA = aVar3 != null ? aVar3.a(gridWidgetItem, aVar2, mapBuilderB) : null;
            if (aVarA != null) {
                return aVarA;
            }
        }
        if (gridWidgetItem instanceof GridEntityTile) {
            in.swiggy.android.mxn.feature.dineout.entityTile.b bVar2 = new in.swiggy.android.mxn.feature.dineout.entityTile.b((GridEntityTile) gridWidgetItem, gridLayout, this.f59371i, this.f59364a, this.f59367e);
            dagger.b bVar3 = this.A;
            if (bVar3 == null) {
                Intrinsics.l("entityTileSectionViewModelMembersInjector");
                throw null;
            }
            bVar3.injectMembers(bVar2);
            bVar2.a();
            return bVar2;
        }
        if (gridWidgetItem instanceof GridMediaSection) {
            GridMediaSection gridMediaSection = (GridMediaSection) gridWidgetItem;
            in.swiggy.android.analytics.newrelic.b bVar4 = this.L;
            if (bVar4 == null) {
                Intrinsics.l("newRelic");
                throw null;
            }
            SharedPreferences sharedPreferencesE = e();
            in.swiggy.android.repositories.interfaces.b bVar5 = this.P;
            if (bVar5 == null) {
                Intrinsics.l("xpExperimentContext");
                throw null;
            }
            in.swiggy.android.mxn.grid.viewmodels.q qVar = new in.swiggy.android.mxn.grid.viewmodels.q(gridMediaSection, str, i2, i3, gridLayout, cVar, this.f59367e, this.f59364a, this.b, this.f59365c, this.f59366d, bVar4, sharedPreferencesE, str4, bVar5, z, str5, i4, this.f59371i, dVar, this.f59375m, this.n, b(), a(), 0, this.x, this.q, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            dagger.b bVar6 = this.E;
            if (bVar6 == null) {
                Intrinsics.l("gridMediaSectionViewModelMembersInjector");
                throw null;
            }
            bVar6.injectMembers(qVar);
            qVar.U.f(this.b);
            qVar.e();
            return qVar;
        }
        Lazy lazy = this.c0;
        in.swiggy.android.mxn.instamart.a aVar4 = (in.swiggy.android.mxn.instamart.a) lazy.getF87262a();
        aVar4.getClass();
        boolean zN = CollectionsKt.N(aVar4.f59747a, q.a(gridWidgetItem.getClass()));
        HashMap map3 = this.p;
        Map map4 = this.f59375m;
        if (!zN) {
            Lazy lazy2 = this.d0;
            in.swiggy.android.mxn.gifting.grid.viewmodel.c cVar3 = (in.swiggy.android.mxn.gifting.grid.viewmodel.c) lazy2.getF87262a();
            cVar3.getClass();
            if (!CollectionsKt.N(cVar3.f59324a, q.a(gridWidgetItem.getClass()))) {
                return null;
            }
            if (map4 != null) {
                map2 = new LinkedHashMap(map4);
                map2.put("tabId", str2 == null ? "" : str2);
                map2.put("tabName", str3 != null ? str3 : "");
            }
            if (map3 != null) {
                if (map2 == null) {
                    map2 = new HashMap();
                }
                map2.putAll(map3);
            }
            return ((in.swiggy.android.mxn.gifting.grid.viewmodel.c) lazy2.getF87262a()).a(gridWidgetItem, i2, i3, gridLayout, dVar, this.f59367e, i4, this.f59364a);
        }
        if (map4 != null) {
            map = new LinkedHashMap(map4);
            map.put("tabId", str2 == null ? "" : str2);
            map.put("tabName", str3 != null ? str3 : "");
        } else {
            map = null;
        }
        if (map3 != null) {
            if (map == null) {
                map = new HashMap();
            }
            map.putAll(map3);
        }
        HashMap map5 = map;
        in.swiggy.android.mxn.instamart.a aVar5 = (in.swiggy.android.mxn.instamart.a) lazy.getF87262a();
        h hVar2 = this.O;
        if (hVar2 != null) {
            return aVar5.a(gridWidgetItem, null, gridLayout, dVar, this.f59367e, i4, str, this.f59364a, hVar2, this.f59371i, map5, this.n, this.o);
        }
        Intrinsics.l("instamartWidgetInjectService");
        throw null;
    }

    public final d0 g() {
        d0 d0Var = this.w;
        if (d0Var != null) {
            return d0Var;
        }
        Intrinsics.l("themeManager");
        throw null;
    }
}
