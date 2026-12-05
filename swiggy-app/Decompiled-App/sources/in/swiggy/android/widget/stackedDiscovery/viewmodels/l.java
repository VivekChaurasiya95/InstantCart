package in.swiggy.android.widget.stackedDiscovery.viewmodels;

import android.content.SharedPreferences;
import android.widget.ImageView;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelKt;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.imCart.c0;
import in.swiggy.android.imCart.e0;
import in.swiggy.android.imCart.y;
import in.swiggy.android.instamart_base.items.ItemWidgetType;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.listingkit.interfaces.t;
import in.swiggy.android.listingkit.interfaces.w;
import in.swiggy.android.mndutils.interfaces.p;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.bottommediasheet.MediaCreativeType;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.ContainerStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata.LottieRepeatMode;
import in.swiggy.android.tejas.commons.oldapi.models.track.cards.carddata.LottieStyle;
import in.swiggy.android.tejas.feature.listing.v;
import in.swiggy.android.tejas.im.stackedDiscovery.data.StackedDiscoveryItemEntity;
import in.swiggy.android.tejas.im.stackedDiscovery.data.StackedDiscoveryTabType;
import in.swiggy.android.tejas.im.stackedDiscovery.data.StackedDiscoveryWidgetEntity;
import in.swiggy.android.widget.instamart.item.grid.viewModel.f0;
import in.swiggy.android.widget.stackedDiscovery.animation.StackedDiscoveryAnimationCommand;
import in.swiggy.dls.im.componentkit.items.CreativeAssetType;
import in.swiggy.dls.im.componentkit.items.CreativeLottieRepeatMode;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.r;
import kotlin.text.StringsKt;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes8.dex */
public final class l extends in.swiggy.android.listingkit.widgets.d implements in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.imCart.listeners.n, in.swiggy.android.imCart.listeners.b, t, in.swiggy.android.listingkit.interfaces.g, in.swiggy.android.instamart_widgets_kit.pdp.a, w {
    public dagger.b A;
    public final ObservableInt A0;
    public final Lazy A1;
    public dagger.a B;
    public in.swiggy.android.listingkit.handlers.c C;
    public final in.swiggy.android.listingkit.rv.b C0;
    public final Lazy C1;
    public in.swiggy.android.widget.stackedDiscovery.utils.c D;
    public in.swiggy.android.commonsui.lifecycle.a E;
    public final HashMap F;
    public f0 G;
    public int H;
    public int I;
    public final Object J;
    public final d K;
    public final boolean L;
    public final boolean M;
    public final boolean N;
    public boolean O;
    public final ObservableField P;
    public final boolean Q;
    public final boolean R;
    public final boolean S;
    public final List T;
    public final Lazy T1;
    public boolean U;
    public final Lazy U1;
    public final String V;
    public final Lazy V1;
    public final ObservableField W;
    public final Lazy W1;
    public final ObservableField X;
    public final Lazy X1;
    public final ObservableArrayList Y;
    public final Lazy Y1;
    public final ObservableField Z;
    public IFeatureFlags Z1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final StackedDiscoveryWidgetEntity f78656a;
    public final Lazy a2;
    public final String b;
    public final LinkedHashSet b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f78657c;
    public final ObservableBoolean c0;
    public boolean c1;
    public final LinkedHashSet c2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f78658d;
    public final Lazy d2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f78659e;
    public final ObservableField e1;
    public boolean e2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final BusinessLine f78660f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p f78661g;
    public final Lazy g1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f78662h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function0 f78663i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final HashMap f78664j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashMap f78665k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.commonsui.utils.dls.j f78666l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.commonsui.utils.dls.i f78667m;
    public dagger.a n;
    public SharedPreferences o;
    public dagger.a p;
    public final ObservableBoolean p0;
    public final Lazy p1;
    public dagger.a q;
    public in.swiggy.android.widget.instamart.item.kit.dependencies.a r;
    public dagger.a s;
    public dagger.a t;
    public in.swiggy.android.instamart.repository.g u;
    public in.swiggy.android.analytics.newrelic.b v;
    public dagger.a w;
    public dagger.b x;
    public final Lazy x1;
    public dagger.b y;
    public final Lazy y1;
    public dagger.b z;

    public l(StackedDiscoveryWidgetEntity stackedDiscoveryWidgetEntity, String str, int i2, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.mvvm.services.k kVar, BusinessLine businessLine, p pVar, in.swiggy.android.listingkit.interfaces.k kVar2, Function0 function0, HashMap map, HashMap map2) {
        str.getClass();
        aVar.getClass();
        kVar.getClass();
        businessLine.getClass();
        pVar.getClass();
        kVar2.getClass();
        this.f78656a = stackedDiscoveryWidgetEntity;
        this.b = str;
        this.f78657c = i2;
        this.f78658d = aVar;
        this.f78659e = kVar;
        this.f78660f = businessLine;
        this.f78661g = pVar;
        this.f78662h = kVar2;
        this.f78663i = function0;
        this.f78664j = map;
        this.f78665k = map2;
        this.F = new HashMap();
        GridLayout gridLayoutE = stackedDiscoveryWidgetEntity.getData().e();
        final int i3 = 0;
        this.H = gridLayoutE != null ? gridLayoutE.getRows() : 0;
        GridLayout gridLayoutE2 = stackedDiscoveryWidgetEntity.getData().e();
        this.I = gridLayoutE2 != null ? gridLayoutE2.getColumns() : 0;
        this.J = new Object();
        StackedDiscoveryTabType stackedDiscoveryTabTypeF = stackedDiscoveryWidgetEntity.getData().f();
        stackedDiscoveryTabTypeF.getClass();
        final int i4 = 1;
        in.swiggy.android.widget.stackedDiscovery.animation.j jVar = in.swiggy.android.widget.stackedDiscovery.animation.k.f78591a[stackedDiscoveryTabTypeF.ordinal()] == 1 ? in.swiggy.android.widget.stackedDiscovery.animation.j.b : in.swiggy.android.widget.stackedDiscovery.animation.j.f78589c;
        this.K = jVar;
        boolean zA = jVar.a();
        this.L = zA;
        this.M = jVar.c();
        this.N = jVar.b();
        this.P = new ObservableField();
        this.Q = zA;
        boolean z = !zA;
        this.R = z;
        this.S = z;
        this.T = a0.j("#0050FF", "#DD20E3", "#D04D0E");
        String strH = stackedDiscoveryWidgetEntity.getData().h();
        this.V = strH == null ? "" : strH;
        StackedDiscoveryAnimationCommand stackedDiscoveryAnimationCommand = StackedDiscoveryAnimationCommand.IDLE;
        this.W = new ObservableField(stackedDiscoveryAnimationCommand);
        this.X = new ObservableField();
        ObservableArrayList observableArrayList = new ObservableArrayList();
        this.Y = observableArrayList;
        this.Z = new ObservableField();
        this.c0 = new ObservableBoolean(false);
        this.p0 = new ObservableBoolean();
        this.A0 = new ObservableInt(0);
        this.C0 = new in.swiggy.android.listingkit.rv.b(observableArrayList);
        this.e1 = new ObservableField();
        final int i5 = 5;
        this.g1 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.stackedDiscovery.viewmodels.i
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                CreativeAssetType creativeAssetType;
                CreativeLottieRepeatMode creativeLottieRepeatMode;
                in.swiggy.android.widget.stackedDiscovery.models.a aVar2;
                int i6 = i5;
                l lVar = this.b;
                switch (i6) {
                    case 0:
                        in.swiggy.android.commonsui.utils.dls.i iVar = lVar.f78667m;
                        if (iVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar, in.swiggy.dls.im.componentkit.a.im_ck_open_item_bg_color, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                    case 1:
                        StackedDiscoveryWidgetEntity stackedDiscoveryWidgetEntity2 = lVar.f78656a;
                        in.swiggy.android.tejas.im.stackedDiscovery.data.a aVarB = stackedDiscoveryWidgetEntity2.getData().b();
                        if (lVar.f78660f != BusinessLine.Instamart) {
                            return null;
                        }
                        String strA = aVarB != null ? aVarB.a() : null;
                        if (strA == null || StringsKt.T(strA)) {
                            return null;
                        }
                        in.swiggy.android.analytics.newrelic.b bVar = lVar.v;
                        if (bVar != null) {
                            return new in.swiggy.android.analytics.newrelic.c(bVar, "stacked_discovery_lottie", stackedDiscoveryWidgetEntity2.getWidgetId(), lVar.b, aVarB != null ? aVarB.a() : null);
                        }
                        Intrinsics.l("newrelicPerformanceUtils");
                        throw null;
                    case 2:
                        GridLayout gridLayoutE3 = lVar.f78656a.getData().e();
                        Object obj = lVar.R0().get();
                        obj.getClass();
                        return new in.swiggy.android.mxn.grid.nativemxn.c(gridLayoutE3, (in.swiggy.android.commons.utils.contextservice.c) obj);
                    case 3:
                        GridHeaderData gridHeaderDataC = lVar.L ? null : lVar.f78656a.getData().c();
                        Object obj2 = lVar.R0().get();
                        obj2.getClass();
                        return new in.swiggy.android.mxn.grid.nativemxn.b(gridHeaderDataC, (in.swiggy.android.commons.utils.contextservice.c) obj2);
                    case 4:
                        if (lVar.U0().q == null && lVar.U0().r == null) {
                            return null;
                        }
                        return new in.swiggy.android.mxn.f(lVar.U0().q, lVar.U0().r);
                    case 5:
                        return Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) lVar.R0().get())).b.d());
                    case 6:
                        in.swiggy.android.tejas.im.stackedDiscovery.data.a aVarB2 = lVar.f78656a.getData().b();
                        if (aVarB2 == null) {
                            return null;
                        }
                        MediaCreativeType mediaCreativeTypeB = aVarB2.b();
                        int i7 = mediaCreativeTypeB == null ? -1 : in.swiggy.android.mxn.instamart.b.f59748a[mediaCreativeTypeB.ordinal()];
                        if (i7 != 1) {
                            creativeAssetType = i7 != 2 ? CreativeAssetType.INVALID : CreativeAssetType.LOTTIE;
                        } else {
                            creativeAssetType = CreativeAssetType.IMAGE;
                        }
                        CreativeAssetType creativeAssetType2 = creativeAssetType;
                        String strA2 = aVarB2.a();
                        String str2 = "";
                        String str3 = strA2 == null ? "" : strA2;
                        LottieStyle lottieStyleC = aVarB2.c();
                        LottieRepeatMode repeatMode = lottieStyleC != null ? lottieStyleC.getRepeatMode() : null;
                        int i8 = repeatMode != null ? in.swiggy.android.mxn.instamart.b.b[repeatMode.ordinal()] : -1;
                        if (i8 != 1) {
                            creativeLottieRepeatMode = i8 != 2 ? CreativeLottieRepeatMode.LOTTE_REPEAT_MODE_INVALID : CreativeLottieRepeatMode.LOTTE_REPEAT_MODE_REVERSE;
                        } else {
                            creativeLottieRepeatMode = CreativeLottieRepeatMode.LOTTE_REPEAT_MODE_RESTART;
                        }
                        in.swiggy.dls.im.componentkit.items.j jVar2 = new in.swiggy.dls.im.componentkit.items.j(lottieStyleC != null ? lottieStyleC.getRepeatCount() : 0, creativeLottieRepeatMode);
                        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
                        in.swiggy.android.dls.imageloading.h hVar = (in.swiggy.android.dls.imageloading.h) lVar.A1.getF87262a();
                        in.swiggy.android.dls.imageloading.g gVar = (in.swiggy.android.dls.imageloading.g) lVar.C1.getF87262a();
                        try {
                            in.swiggy.android.commons.utils.gson.d dVarA = in.swiggy.android.tejas.commons.utils.a.a();
                            SharedPreferences sharedPreferences = lVar.o;
                            if (sharedPreferences == null) {
                                Intrinsics.l("sharedPreferences");
                                throw null;
                            }
                            aVar2 = (in.swiggy.android.widget.stackedDiscovery.models.a) dVarA.a(sharedPreferences.getString("backup_stacked_discovery_assets", "{\"alternateTopBgAssets\": {\"lottie\":\"https://instamart-media-assets.swiggy.com/swiggy/image/upload/InstamartAssets/Gradient%205.1.json\",\"image\":\"\"}}"), in.swiggy.android.widget.stackedDiscovery.models.a.class);
                            if (aVar2 == null) {
                                aVar2 = new in.swiggy.android.widget.stackedDiscovery.models.a();
                            }
                            in.swiggy.dls.im.componentkit.items.f fVar = aVar2.f78592a;
                            int i9 = k.f78655c[creativeAssetType2.ordinal()];
                            if (i9 == 1) {
                                str2 = fVar.f83825a;
                            } else if (i9 == 2) {
                                str2 = fVar.b;
                            }
                            return new in.swiggy.dls.im.componentkit.items.i(str3, creativeAssetType2, jVar2, hVar, gVar, str2, (in.swiggy.android.commonsui.utils.f) lVar.T1.getF87262a());
                        } catch (Exception unused) {
                            aVar2 = new in.swiggy.android.widget.stackedDiscovery.models.a();
                        }
                        break;
                    case 7:
                        IFeatureFlags iFeatureFlags = lVar.Z1;
                        if (iFeatureFlags == null) {
                            Intrinsics.l("featureFlag");
                            throw null;
                        }
                        String value = iFeatureFlags.getValue("im_pdp_ard_changes");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    case 8:
                        String str4 = lVar.b;
                        Object obj3 = lVar.R0().get();
                        obj3.getClass();
                        in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) obj3;
                        IFeatureFlags iFeatureFlags2 = lVar.Z1;
                        if (iFeatureFlags2 == null) {
                            Intrinsics.l("featureFlag");
                            throw null;
                        }
                        in.swiggy.android.instamart.repository.g gVar2 = lVar.u;
                        if (gVar2 != null) {
                            return Float.valueOf(androidx.transition.h.P(str4, cVar, iFeatureFlags2, gVar2, false));
                        }
                        Intrinsics.l("instamartSearchDataRepository");
                        throw null;
                    case 9:
                        IFeatureFlags iFeatureFlags3 = lVar.Z1;
                        if (iFeatureFlags3 != null) {
                            return Boolean.valueOf(!in.swiggy.android.feature.home.bookinghud.f.q(iFeatureFlags3).f69592a);
                        }
                        Intrinsics.l("featureFlag");
                        throw null;
                    case 10:
                        dagger.a aVar3 = lVar.n;
                        if (aVar3 == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        Object obj4 = aVar3.get();
                        obj4.getClass();
                        y yVar = (y) obj4;
                        in.swiggy.android.listingkit.interfaces.k kVar3 = lVar.f78662h;
                        dagger.a aVar4 = lVar.q;
                        if (aVar4 == null) {
                            Intrinsics.l("lynxSharedPreferences");
                            throw null;
                        }
                        Object obj5 = aVar4.get();
                        obj5.getClass();
                        return new in.swiggy.android.imCart.listeners.j(yVar, kVar3, (SharedPreferences) obj5);
                    default:
                        in.swiggy.android.commonsui.utils.dls.j jVar3 = lVar.f78666l;
                        if (jVar3 != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar3, BusinessLine.Instamart, null, null, false, false, 1006);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                }
            }
        });
        final int i6 = 3;
        Lazy lazy = LazyKt.lazy(new in.swiggy.android.widget.stackedDiscovery.utils.b(3));
        this.p1 = lazy;
        final int i7 = 9;
        this.x1 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.stackedDiscovery.viewmodels.i
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                CreativeAssetType creativeAssetType;
                CreativeLottieRepeatMode creativeLottieRepeatMode;
                in.swiggy.android.widget.stackedDiscovery.models.a aVar2;
                int i8 = i7;
                l lVar = this.b;
                switch (i8) {
                    case 0:
                        in.swiggy.android.commonsui.utils.dls.i iVar = lVar.f78667m;
                        if (iVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar, in.swiggy.dls.im.componentkit.a.im_ck_open_item_bg_color, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                    case 1:
                        StackedDiscoveryWidgetEntity stackedDiscoveryWidgetEntity2 = lVar.f78656a;
                        in.swiggy.android.tejas.im.stackedDiscovery.data.a aVarB = stackedDiscoveryWidgetEntity2.getData().b();
                        if (lVar.f78660f != BusinessLine.Instamart) {
                            return null;
                        }
                        String strA = aVarB != null ? aVarB.a() : null;
                        if (strA == null || StringsKt.T(strA)) {
                            return null;
                        }
                        in.swiggy.android.analytics.newrelic.b bVar = lVar.v;
                        if (bVar != null) {
                            return new in.swiggy.android.analytics.newrelic.c(bVar, "stacked_discovery_lottie", stackedDiscoveryWidgetEntity2.getWidgetId(), lVar.b, aVarB != null ? aVarB.a() : null);
                        }
                        Intrinsics.l("newrelicPerformanceUtils");
                        throw null;
                    case 2:
                        GridLayout gridLayoutE3 = lVar.f78656a.getData().e();
                        Object obj = lVar.R0().get();
                        obj.getClass();
                        return new in.swiggy.android.mxn.grid.nativemxn.c(gridLayoutE3, (in.swiggy.android.commons.utils.contextservice.c) obj);
                    case 3:
                        GridHeaderData gridHeaderDataC = lVar.L ? null : lVar.f78656a.getData().c();
                        Object obj2 = lVar.R0().get();
                        obj2.getClass();
                        return new in.swiggy.android.mxn.grid.nativemxn.b(gridHeaderDataC, (in.swiggy.android.commons.utils.contextservice.c) obj2);
                    case 4:
                        if (lVar.U0().q == null && lVar.U0().r == null) {
                            return null;
                        }
                        return new in.swiggy.android.mxn.f(lVar.U0().q, lVar.U0().r);
                    case 5:
                        return Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) lVar.R0().get())).b.d());
                    case 6:
                        in.swiggy.android.tejas.im.stackedDiscovery.data.a aVarB2 = lVar.f78656a.getData().b();
                        if (aVarB2 == null) {
                            return null;
                        }
                        MediaCreativeType mediaCreativeTypeB = aVarB2.b();
                        int i9 = mediaCreativeTypeB == null ? -1 : in.swiggy.android.mxn.instamart.b.f59748a[mediaCreativeTypeB.ordinal()];
                        if (i9 != 1) {
                            creativeAssetType = i9 != 2 ? CreativeAssetType.INVALID : CreativeAssetType.LOTTIE;
                        } else {
                            creativeAssetType = CreativeAssetType.IMAGE;
                        }
                        CreativeAssetType creativeAssetType2 = creativeAssetType;
                        String strA2 = aVarB2.a();
                        String str2 = "";
                        String str3 = strA2 == null ? "" : strA2;
                        LottieStyle lottieStyleC = aVarB2.c();
                        LottieRepeatMode repeatMode = lottieStyleC != null ? lottieStyleC.getRepeatMode() : null;
                        int i10 = repeatMode != null ? in.swiggy.android.mxn.instamart.b.b[repeatMode.ordinal()] : -1;
                        if (i10 != 1) {
                            creativeLottieRepeatMode = i10 != 2 ? CreativeLottieRepeatMode.LOTTE_REPEAT_MODE_INVALID : CreativeLottieRepeatMode.LOTTE_REPEAT_MODE_REVERSE;
                        } else {
                            creativeLottieRepeatMode = CreativeLottieRepeatMode.LOTTE_REPEAT_MODE_RESTART;
                        }
                        in.swiggy.dls.im.componentkit.items.j jVar2 = new in.swiggy.dls.im.componentkit.items.j(lottieStyleC != null ? lottieStyleC.getRepeatCount() : 0, creativeLottieRepeatMode);
                        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
                        in.swiggy.android.dls.imageloading.h hVar = (in.swiggy.android.dls.imageloading.h) lVar.A1.getF87262a();
                        in.swiggy.android.dls.imageloading.g gVar = (in.swiggy.android.dls.imageloading.g) lVar.C1.getF87262a();
                        try {
                            in.swiggy.android.commons.utils.gson.d dVarA = in.swiggy.android.tejas.commons.utils.a.a();
                            SharedPreferences sharedPreferences = lVar.o;
                            if (sharedPreferences == null) {
                                Intrinsics.l("sharedPreferences");
                                throw null;
                            }
                            aVar2 = (in.swiggy.android.widget.stackedDiscovery.models.a) dVarA.a(sharedPreferences.getString("backup_stacked_discovery_assets", "{\"alternateTopBgAssets\": {\"lottie\":\"https://instamart-media-assets.swiggy.com/swiggy/image/upload/InstamartAssets/Gradient%205.1.json\",\"image\":\"\"}}"), in.swiggy.android.widget.stackedDiscovery.models.a.class);
                            if (aVar2 == null) {
                                aVar2 = new in.swiggy.android.widget.stackedDiscovery.models.a();
                            }
                            in.swiggy.dls.im.componentkit.items.f fVar = aVar2.f78592a;
                            int i11 = k.f78655c[creativeAssetType2.ordinal()];
                            if (i11 == 1) {
                                str2 = fVar.f83825a;
                            } else if (i11 == 2) {
                                str2 = fVar.b;
                            }
                            return new in.swiggy.dls.im.componentkit.items.i(str3, creativeAssetType2, jVar2, hVar, gVar, str2, (in.swiggy.android.commonsui.utils.f) lVar.T1.getF87262a());
                        } catch (Exception unused) {
                            aVar2 = new in.swiggy.android.widget.stackedDiscovery.models.a();
                        }
                        break;
                    case 7:
                        IFeatureFlags iFeatureFlags = lVar.Z1;
                        if (iFeatureFlags == null) {
                            Intrinsics.l("featureFlag");
                            throw null;
                        }
                        String value = iFeatureFlags.getValue("im_pdp_ard_changes");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    case 8:
                        String str4 = lVar.b;
                        Object obj3 = lVar.R0().get();
                        obj3.getClass();
                        in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) obj3;
                        IFeatureFlags iFeatureFlags2 = lVar.Z1;
                        if (iFeatureFlags2 == null) {
                            Intrinsics.l("featureFlag");
                            throw null;
                        }
                        in.swiggy.android.instamart.repository.g gVar2 = lVar.u;
                        if (gVar2 != null) {
                            return Float.valueOf(androidx.transition.h.P(str4, cVar, iFeatureFlags2, gVar2, false));
                        }
                        Intrinsics.l("instamartSearchDataRepository");
                        throw null;
                    case 9:
                        IFeatureFlags iFeatureFlags3 = lVar.Z1;
                        if (iFeatureFlags3 != null) {
                            return Boolean.valueOf(!in.swiggy.android.feature.home.bookinghud.f.q(iFeatureFlags3).f69592a);
                        }
                        Intrinsics.l("featureFlag");
                        throw null;
                    case 10:
                        dagger.a aVar3 = lVar.n;
                        if (aVar3 == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        Object obj4 = aVar3.get();
                        obj4.getClass();
                        y yVar = (y) obj4;
                        in.swiggy.android.listingkit.interfaces.k kVar3 = lVar.f78662h;
                        dagger.a aVar4 = lVar.q;
                        if (aVar4 == null) {
                            Intrinsics.l("lynxSharedPreferences");
                            throw null;
                        }
                        Object obj5 = aVar4.get();
                        obj5.getClass();
                        return new in.swiggy.android.imCart.listeners.j(yVar, kVar3, (SharedPreferences) obj5);
                    default:
                        in.swiggy.android.commonsui.utils.dls.j jVar3 = lVar.f78666l;
                        if (jVar3 != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar3, BusinessLine.Instamart, null, null, false, false, 1006);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                }
            }
        });
        final int i8 = 10;
        this.y1 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.stackedDiscovery.viewmodels.i
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                CreativeAssetType creativeAssetType;
                CreativeLottieRepeatMode creativeLottieRepeatMode;
                in.swiggy.android.widget.stackedDiscovery.models.a aVar2;
                int i9 = i8;
                l lVar = this.b;
                switch (i9) {
                    case 0:
                        in.swiggy.android.commonsui.utils.dls.i iVar = lVar.f78667m;
                        if (iVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar, in.swiggy.dls.im.componentkit.a.im_ck_open_item_bg_color, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                    case 1:
                        StackedDiscoveryWidgetEntity stackedDiscoveryWidgetEntity2 = lVar.f78656a;
                        in.swiggy.android.tejas.im.stackedDiscovery.data.a aVarB = stackedDiscoveryWidgetEntity2.getData().b();
                        if (lVar.f78660f != BusinessLine.Instamart) {
                            return null;
                        }
                        String strA = aVarB != null ? aVarB.a() : null;
                        if (strA == null || StringsKt.T(strA)) {
                            return null;
                        }
                        in.swiggy.android.analytics.newrelic.b bVar = lVar.v;
                        if (bVar != null) {
                            return new in.swiggy.android.analytics.newrelic.c(bVar, "stacked_discovery_lottie", stackedDiscoveryWidgetEntity2.getWidgetId(), lVar.b, aVarB != null ? aVarB.a() : null);
                        }
                        Intrinsics.l("newrelicPerformanceUtils");
                        throw null;
                    case 2:
                        GridLayout gridLayoutE3 = lVar.f78656a.getData().e();
                        Object obj = lVar.R0().get();
                        obj.getClass();
                        return new in.swiggy.android.mxn.grid.nativemxn.c(gridLayoutE3, (in.swiggy.android.commons.utils.contextservice.c) obj);
                    case 3:
                        GridHeaderData gridHeaderDataC = lVar.L ? null : lVar.f78656a.getData().c();
                        Object obj2 = lVar.R0().get();
                        obj2.getClass();
                        return new in.swiggy.android.mxn.grid.nativemxn.b(gridHeaderDataC, (in.swiggy.android.commons.utils.contextservice.c) obj2);
                    case 4:
                        if (lVar.U0().q == null && lVar.U0().r == null) {
                            return null;
                        }
                        return new in.swiggy.android.mxn.f(lVar.U0().q, lVar.U0().r);
                    case 5:
                        return Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) lVar.R0().get())).b.d());
                    case 6:
                        in.swiggy.android.tejas.im.stackedDiscovery.data.a aVarB2 = lVar.f78656a.getData().b();
                        if (aVarB2 == null) {
                            return null;
                        }
                        MediaCreativeType mediaCreativeTypeB = aVarB2.b();
                        int i10 = mediaCreativeTypeB == null ? -1 : in.swiggy.android.mxn.instamart.b.f59748a[mediaCreativeTypeB.ordinal()];
                        if (i10 != 1) {
                            creativeAssetType = i10 != 2 ? CreativeAssetType.INVALID : CreativeAssetType.LOTTIE;
                        } else {
                            creativeAssetType = CreativeAssetType.IMAGE;
                        }
                        CreativeAssetType creativeAssetType2 = creativeAssetType;
                        String strA2 = aVarB2.a();
                        String str2 = "";
                        String str3 = strA2 == null ? "" : strA2;
                        LottieStyle lottieStyleC = aVarB2.c();
                        LottieRepeatMode repeatMode = lottieStyleC != null ? lottieStyleC.getRepeatMode() : null;
                        int i11 = repeatMode != null ? in.swiggy.android.mxn.instamart.b.b[repeatMode.ordinal()] : -1;
                        if (i11 != 1) {
                            creativeLottieRepeatMode = i11 != 2 ? CreativeLottieRepeatMode.LOTTE_REPEAT_MODE_INVALID : CreativeLottieRepeatMode.LOTTE_REPEAT_MODE_REVERSE;
                        } else {
                            creativeLottieRepeatMode = CreativeLottieRepeatMode.LOTTE_REPEAT_MODE_RESTART;
                        }
                        in.swiggy.dls.im.componentkit.items.j jVar2 = new in.swiggy.dls.im.componentkit.items.j(lottieStyleC != null ? lottieStyleC.getRepeatCount() : 0, creativeLottieRepeatMode);
                        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
                        in.swiggy.android.dls.imageloading.h hVar = (in.swiggy.android.dls.imageloading.h) lVar.A1.getF87262a();
                        in.swiggy.android.dls.imageloading.g gVar = (in.swiggy.android.dls.imageloading.g) lVar.C1.getF87262a();
                        try {
                            in.swiggy.android.commons.utils.gson.d dVarA = in.swiggy.android.tejas.commons.utils.a.a();
                            SharedPreferences sharedPreferences = lVar.o;
                            if (sharedPreferences == null) {
                                Intrinsics.l("sharedPreferences");
                                throw null;
                            }
                            aVar2 = (in.swiggy.android.widget.stackedDiscovery.models.a) dVarA.a(sharedPreferences.getString("backup_stacked_discovery_assets", "{\"alternateTopBgAssets\": {\"lottie\":\"https://instamart-media-assets.swiggy.com/swiggy/image/upload/InstamartAssets/Gradient%205.1.json\",\"image\":\"\"}}"), in.swiggy.android.widget.stackedDiscovery.models.a.class);
                            if (aVar2 == null) {
                                aVar2 = new in.swiggy.android.widget.stackedDiscovery.models.a();
                            }
                            in.swiggy.dls.im.componentkit.items.f fVar = aVar2.f78592a;
                            int i12 = k.f78655c[creativeAssetType2.ordinal()];
                            if (i12 == 1) {
                                str2 = fVar.f83825a;
                            } else if (i12 == 2) {
                                str2 = fVar.b;
                            }
                            return new in.swiggy.dls.im.componentkit.items.i(str3, creativeAssetType2, jVar2, hVar, gVar, str2, (in.swiggy.android.commonsui.utils.f) lVar.T1.getF87262a());
                        } catch (Exception unused) {
                            aVar2 = new in.swiggy.android.widget.stackedDiscovery.models.a();
                        }
                        break;
                    case 7:
                        IFeatureFlags iFeatureFlags = lVar.Z1;
                        if (iFeatureFlags == null) {
                            Intrinsics.l("featureFlag");
                            throw null;
                        }
                        String value = iFeatureFlags.getValue("im_pdp_ard_changes");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    case 8:
                        String str4 = lVar.b;
                        Object obj3 = lVar.R0().get();
                        obj3.getClass();
                        in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) obj3;
                        IFeatureFlags iFeatureFlags2 = lVar.Z1;
                        if (iFeatureFlags2 == null) {
                            Intrinsics.l("featureFlag");
                            throw null;
                        }
                        in.swiggy.android.instamart.repository.g gVar2 = lVar.u;
                        if (gVar2 != null) {
                            return Float.valueOf(androidx.transition.h.P(str4, cVar, iFeatureFlags2, gVar2, false));
                        }
                        Intrinsics.l("instamartSearchDataRepository");
                        throw null;
                    case 9:
                        IFeatureFlags iFeatureFlags3 = lVar.Z1;
                        if (iFeatureFlags3 != null) {
                            return Boolean.valueOf(!in.swiggy.android.feature.home.bookinghud.f.q(iFeatureFlags3).f69592a);
                        }
                        Intrinsics.l("featureFlag");
                        throw null;
                    case 10:
                        dagger.a aVar3 = lVar.n;
                        if (aVar3 == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        Object obj4 = aVar3.get();
                        obj4.getClass();
                        y yVar = (y) obj4;
                        in.swiggy.android.listingkit.interfaces.k kVar3 = lVar.f78662h;
                        dagger.a aVar4 = lVar.q;
                        if (aVar4 == null) {
                            Intrinsics.l("lynxSharedPreferences");
                            throw null;
                        }
                        Object obj5 = aVar4.get();
                        obj5.getClass();
                        return new in.swiggy.android.imCart.listeners.j(yVar, kVar3, (SharedPreferences) obj5);
                    default:
                        in.swiggy.android.commonsui.utils.dls.j jVar3 = lVar.f78666l;
                        if (jVar3 != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar3, BusinessLine.Instamart, null, null, false, false, 1006);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                }
            }
        });
        final int i9 = 11;
        this.A1 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.stackedDiscovery.viewmodels.i
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                CreativeAssetType creativeAssetType;
                CreativeLottieRepeatMode creativeLottieRepeatMode;
                in.swiggy.android.widget.stackedDiscovery.models.a aVar2;
                int i10 = i9;
                l lVar = this.b;
                switch (i10) {
                    case 0:
                        in.swiggy.android.commonsui.utils.dls.i iVar = lVar.f78667m;
                        if (iVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar, in.swiggy.dls.im.componentkit.a.im_ck_open_item_bg_color, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                    case 1:
                        StackedDiscoveryWidgetEntity stackedDiscoveryWidgetEntity2 = lVar.f78656a;
                        in.swiggy.android.tejas.im.stackedDiscovery.data.a aVarB = stackedDiscoveryWidgetEntity2.getData().b();
                        if (lVar.f78660f != BusinessLine.Instamart) {
                            return null;
                        }
                        String strA = aVarB != null ? aVarB.a() : null;
                        if (strA == null || StringsKt.T(strA)) {
                            return null;
                        }
                        in.swiggy.android.analytics.newrelic.b bVar = lVar.v;
                        if (bVar != null) {
                            return new in.swiggy.android.analytics.newrelic.c(bVar, "stacked_discovery_lottie", stackedDiscoveryWidgetEntity2.getWidgetId(), lVar.b, aVarB != null ? aVarB.a() : null);
                        }
                        Intrinsics.l("newrelicPerformanceUtils");
                        throw null;
                    case 2:
                        GridLayout gridLayoutE3 = lVar.f78656a.getData().e();
                        Object obj = lVar.R0().get();
                        obj.getClass();
                        return new in.swiggy.android.mxn.grid.nativemxn.c(gridLayoutE3, (in.swiggy.android.commons.utils.contextservice.c) obj);
                    case 3:
                        GridHeaderData gridHeaderDataC = lVar.L ? null : lVar.f78656a.getData().c();
                        Object obj2 = lVar.R0().get();
                        obj2.getClass();
                        return new in.swiggy.android.mxn.grid.nativemxn.b(gridHeaderDataC, (in.swiggy.android.commons.utils.contextservice.c) obj2);
                    case 4:
                        if (lVar.U0().q == null && lVar.U0().r == null) {
                            return null;
                        }
                        return new in.swiggy.android.mxn.f(lVar.U0().q, lVar.U0().r);
                    case 5:
                        return Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) lVar.R0().get())).b.d());
                    case 6:
                        in.swiggy.android.tejas.im.stackedDiscovery.data.a aVarB2 = lVar.f78656a.getData().b();
                        if (aVarB2 == null) {
                            return null;
                        }
                        MediaCreativeType mediaCreativeTypeB = aVarB2.b();
                        int i11 = mediaCreativeTypeB == null ? -1 : in.swiggy.android.mxn.instamart.b.f59748a[mediaCreativeTypeB.ordinal()];
                        if (i11 != 1) {
                            creativeAssetType = i11 != 2 ? CreativeAssetType.INVALID : CreativeAssetType.LOTTIE;
                        } else {
                            creativeAssetType = CreativeAssetType.IMAGE;
                        }
                        CreativeAssetType creativeAssetType2 = creativeAssetType;
                        String strA2 = aVarB2.a();
                        String str2 = "";
                        String str3 = strA2 == null ? "" : strA2;
                        LottieStyle lottieStyleC = aVarB2.c();
                        LottieRepeatMode repeatMode = lottieStyleC != null ? lottieStyleC.getRepeatMode() : null;
                        int i12 = repeatMode != null ? in.swiggy.android.mxn.instamart.b.b[repeatMode.ordinal()] : -1;
                        if (i12 != 1) {
                            creativeLottieRepeatMode = i12 != 2 ? CreativeLottieRepeatMode.LOTTE_REPEAT_MODE_INVALID : CreativeLottieRepeatMode.LOTTE_REPEAT_MODE_REVERSE;
                        } else {
                            creativeLottieRepeatMode = CreativeLottieRepeatMode.LOTTE_REPEAT_MODE_RESTART;
                        }
                        in.swiggy.dls.im.componentkit.items.j jVar2 = new in.swiggy.dls.im.componentkit.items.j(lottieStyleC != null ? lottieStyleC.getRepeatCount() : 0, creativeLottieRepeatMode);
                        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
                        in.swiggy.android.dls.imageloading.h hVar = (in.swiggy.android.dls.imageloading.h) lVar.A1.getF87262a();
                        in.swiggy.android.dls.imageloading.g gVar = (in.swiggy.android.dls.imageloading.g) lVar.C1.getF87262a();
                        try {
                            in.swiggy.android.commons.utils.gson.d dVarA = in.swiggy.android.tejas.commons.utils.a.a();
                            SharedPreferences sharedPreferences = lVar.o;
                            if (sharedPreferences == null) {
                                Intrinsics.l("sharedPreferences");
                                throw null;
                            }
                            aVar2 = (in.swiggy.android.widget.stackedDiscovery.models.a) dVarA.a(sharedPreferences.getString("backup_stacked_discovery_assets", "{\"alternateTopBgAssets\": {\"lottie\":\"https://instamart-media-assets.swiggy.com/swiggy/image/upload/InstamartAssets/Gradient%205.1.json\",\"image\":\"\"}}"), in.swiggy.android.widget.stackedDiscovery.models.a.class);
                            if (aVar2 == null) {
                                aVar2 = new in.swiggy.android.widget.stackedDiscovery.models.a();
                            }
                            in.swiggy.dls.im.componentkit.items.f fVar = aVar2.f78592a;
                            int i13 = k.f78655c[creativeAssetType2.ordinal()];
                            if (i13 == 1) {
                                str2 = fVar.f83825a;
                            } else if (i13 == 2) {
                                str2 = fVar.b;
                            }
                            return new in.swiggy.dls.im.componentkit.items.i(str3, creativeAssetType2, jVar2, hVar, gVar, str2, (in.swiggy.android.commonsui.utils.f) lVar.T1.getF87262a());
                        } catch (Exception unused) {
                            aVar2 = new in.swiggy.android.widget.stackedDiscovery.models.a();
                        }
                        break;
                    case 7:
                        IFeatureFlags iFeatureFlags = lVar.Z1;
                        if (iFeatureFlags == null) {
                            Intrinsics.l("featureFlag");
                            throw null;
                        }
                        String value = iFeatureFlags.getValue("im_pdp_ard_changes");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    case 8:
                        String str4 = lVar.b;
                        Object obj3 = lVar.R0().get();
                        obj3.getClass();
                        in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) obj3;
                        IFeatureFlags iFeatureFlags2 = lVar.Z1;
                        if (iFeatureFlags2 == null) {
                            Intrinsics.l("featureFlag");
                            throw null;
                        }
                        in.swiggy.android.instamart.repository.g gVar2 = lVar.u;
                        if (gVar2 != null) {
                            return Float.valueOf(androidx.transition.h.P(str4, cVar, iFeatureFlags2, gVar2, false));
                        }
                        Intrinsics.l("instamartSearchDataRepository");
                        throw null;
                    case 9:
                        IFeatureFlags iFeatureFlags3 = lVar.Z1;
                        if (iFeatureFlags3 != null) {
                            return Boolean.valueOf(!in.swiggy.android.feature.home.bookinghud.f.q(iFeatureFlags3).f69592a);
                        }
                        Intrinsics.l("featureFlag");
                        throw null;
                    case 10:
                        dagger.a aVar3 = lVar.n;
                        if (aVar3 == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        Object obj4 = aVar3.get();
                        obj4.getClass();
                        y yVar = (y) obj4;
                        in.swiggy.android.listingkit.interfaces.k kVar3 = lVar.f78662h;
                        dagger.a aVar4 = lVar.q;
                        if (aVar4 == null) {
                            Intrinsics.l("lynxSharedPreferences");
                            throw null;
                        }
                        Object obj5 = aVar4.get();
                        obj5.getClass();
                        return new in.swiggy.android.imCart.listeners.j(yVar, kVar3, (SharedPreferences) obj5);
                    default:
                        in.swiggy.android.commonsui.utils.dls.j jVar3 = lVar.f78666l;
                        if (jVar3 != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar3, BusinessLine.Instamart, null, null, false, false, 1006);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                }
            }
        });
        this.C1 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.stackedDiscovery.viewmodels.i
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                CreativeAssetType creativeAssetType;
                CreativeLottieRepeatMode creativeLottieRepeatMode;
                in.swiggy.android.widget.stackedDiscovery.models.a aVar2;
                int i10 = i3;
                l lVar = this.b;
                switch (i10) {
                    case 0:
                        in.swiggy.android.commonsui.utils.dls.i iVar = lVar.f78667m;
                        if (iVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar, in.swiggy.dls.im.componentkit.a.im_ck_open_item_bg_color, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                    case 1:
                        StackedDiscoveryWidgetEntity stackedDiscoveryWidgetEntity2 = lVar.f78656a;
                        in.swiggy.android.tejas.im.stackedDiscovery.data.a aVarB = stackedDiscoveryWidgetEntity2.getData().b();
                        if (lVar.f78660f != BusinessLine.Instamart) {
                            return null;
                        }
                        String strA = aVarB != null ? aVarB.a() : null;
                        if (strA == null || StringsKt.T(strA)) {
                            return null;
                        }
                        in.swiggy.android.analytics.newrelic.b bVar = lVar.v;
                        if (bVar != null) {
                            return new in.swiggy.android.analytics.newrelic.c(bVar, "stacked_discovery_lottie", stackedDiscoveryWidgetEntity2.getWidgetId(), lVar.b, aVarB != null ? aVarB.a() : null);
                        }
                        Intrinsics.l("newrelicPerformanceUtils");
                        throw null;
                    case 2:
                        GridLayout gridLayoutE3 = lVar.f78656a.getData().e();
                        Object obj = lVar.R0().get();
                        obj.getClass();
                        return new in.swiggy.android.mxn.grid.nativemxn.c(gridLayoutE3, (in.swiggy.android.commons.utils.contextservice.c) obj);
                    case 3:
                        GridHeaderData gridHeaderDataC = lVar.L ? null : lVar.f78656a.getData().c();
                        Object obj2 = lVar.R0().get();
                        obj2.getClass();
                        return new in.swiggy.android.mxn.grid.nativemxn.b(gridHeaderDataC, (in.swiggy.android.commons.utils.contextservice.c) obj2);
                    case 4:
                        if (lVar.U0().q == null && lVar.U0().r == null) {
                            return null;
                        }
                        return new in.swiggy.android.mxn.f(lVar.U0().q, lVar.U0().r);
                    case 5:
                        return Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) lVar.R0().get())).b.d());
                    case 6:
                        in.swiggy.android.tejas.im.stackedDiscovery.data.a aVarB2 = lVar.f78656a.getData().b();
                        if (aVarB2 == null) {
                            return null;
                        }
                        MediaCreativeType mediaCreativeTypeB = aVarB2.b();
                        int i11 = mediaCreativeTypeB == null ? -1 : in.swiggy.android.mxn.instamart.b.f59748a[mediaCreativeTypeB.ordinal()];
                        if (i11 != 1) {
                            creativeAssetType = i11 != 2 ? CreativeAssetType.INVALID : CreativeAssetType.LOTTIE;
                        } else {
                            creativeAssetType = CreativeAssetType.IMAGE;
                        }
                        CreativeAssetType creativeAssetType2 = creativeAssetType;
                        String strA2 = aVarB2.a();
                        String str2 = "";
                        String str3 = strA2 == null ? "" : strA2;
                        LottieStyle lottieStyleC = aVarB2.c();
                        LottieRepeatMode repeatMode = lottieStyleC != null ? lottieStyleC.getRepeatMode() : null;
                        int i12 = repeatMode != null ? in.swiggy.android.mxn.instamart.b.b[repeatMode.ordinal()] : -1;
                        if (i12 != 1) {
                            creativeLottieRepeatMode = i12 != 2 ? CreativeLottieRepeatMode.LOTTE_REPEAT_MODE_INVALID : CreativeLottieRepeatMode.LOTTE_REPEAT_MODE_REVERSE;
                        } else {
                            creativeLottieRepeatMode = CreativeLottieRepeatMode.LOTTE_REPEAT_MODE_RESTART;
                        }
                        in.swiggy.dls.im.componentkit.items.j jVar2 = new in.swiggy.dls.im.componentkit.items.j(lottieStyleC != null ? lottieStyleC.getRepeatCount() : 0, creativeLottieRepeatMode);
                        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
                        in.swiggy.android.dls.imageloading.h hVar = (in.swiggy.android.dls.imageloading.h) lVar.A1.getF87262a();
                        in.swiggy.android.dls.imageloading.g gVar = (in.swiggy.android.dls.imageloading.g) lVar.C1.getF87262a();
                        try {
                            in.swiggy.android.commons.utils.gson.d dVarA = in.swiggy.android.tejas.commons.utils.a.a();
                            SharedPreferences sharedPreferences = lVar.o;
                            if (sharedPreferences == null) {
                                Intrinsics.l("sharedPreferences");
                                throw null;
                            }
                            aVar2 = (in.swiggy.android.widget.stackedDiscovery.models.a) dVarA.a(sharedPreferences.getString("backup_stacked_discovery_assets", "{\"alternateTopBgAssets\": {\"lottie\":\"https://instamart-media-assets.swiggy.com/swiggy/image/upload/InstamartAssets/Gradient%205.1.json\",\"image\":\"\"}}"), in.swiggy.android.widget.stackedDiscovery.models.a.class);
                            if (aVar2 == null) {
                                aVar2 = new in.swiggy.android.widget.stackedDiscovery.models.a();
                            }
                            in.swiggy.dls.im.componentkit.items.f fVar = aVar2.f78592a;
                            int i13 = k.f78655c[creativeAssetType2.ordinal()];
                            if (i13 == 1) {
                                str2 = fVar.f83825a;
                            } else if (i13 == 2) {
                                str2 = fVar.b;
                            }
                            return new in.swiggy.dls.im.componentkit.items.i(str3, creativeAssetType2, jVar2, hVar, gVar, str2, (in.swiggy.android.commonsui.utils.f) lVar.T1.getF87262a());
                        } catch (Exception unused) {
                            aVar2 = new in.swiggy.android.widget.stackedDiscovery.models.a();
                        }
                        break;
                    case 7:
                        IFeatureFlags iFeatureFlags = lVar.Z1;
                        if (iFeatureFlags == null) {
                            Intrinsics.l("featureFlag");
                            throw null;
                        }
                        String value = iFeatureFlags.getValue("im_pdp_ard_changes");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    case 8:
                        String str4 = lVar.b;
                        Object obj3 = lVar.R0().get();
                        obj3.getClass();
                        in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) obj3;
                        IFeatureFlags iFeatureFlags2 = lVar.Z1;
                        if (iFeatureFlags2 == null) {
                            Intrinsics.l("featureFlag");
                            throw null;
                        }
                        in.swiggy.android.instamart.repository.g gVar2 = lVar.u;
                        if (gVar2 != null) {
                            return Float.valueOf(androidx.transition.h.P(str4, cVar, iFeatureFlags2, gVar2, false));
                        }
                        Intrinsics.l("instamartSearchDataRepository");
                        throw null;
                    case 9:
                        IFeatureFlags iFeatureFlags3 = lVar.Z1;
                        if (iFeatureFlags3 != null) {
                            return Boolean.valueOf(!in.swiggy.android.feature.home.bookinghud.f.q(iFeatureFlags3).f69592a);
                        }
                        Intrinsics.l("featureFlag");
                        throw null;
                    case 10:
                        dagger.a aVar3 = lVar.n;
                        if (aVar3 == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        Object obj4 = aVar3.get();
                        obj4.getClass();
                        y yVar = (y) obj4;
                        in.swiggy.android.listingkit.interfaces.k kVar3 = lVar.f78662h;
                        dagger.a aVar4 = lVar.q;
                        if (aVar4 == null) {
                            Intrinsics.l("lynxSharedPreferences");
                            throw null;
                        }
                        Object obj5 = aVar4.get();
                        obj5.getClass();
                        return new in.swiggy.android.imCart.listeners.j(yVar, kVar3, (SharedPreferences) obj5);
                    default:
                        in.swiggy.android.commonsui.utils.dls.j jVar3 = lVar.f78666l;
                        if (jVar3 != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar3, BusinessLine.Instamart, null, null, false, false, 1006);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                }
            }
        });
        this.T1 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.stackedDiscovery.viewmodels.i
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                CreativeAssetType creativeAssetType;
                CreativeLottieRepeatMode creativeLottieRepeatMode;
                in.swiggy.android.widget.stackedDiscovery.models.a aVar2;
                int i10 = i4;
                l lVar = this.b;
                switch (i10) {
                    case 0:
                        in.swiggy.android.commonsui.utils.dls.i iVar = lVar.f78667m;
                        if (iVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar, in.swiggy.dls.im.componentkit.a.im_ck_open_item_bg_color, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                    case 1:
                        StackedDiscoveryWidgetEntity stackedDiscoveryWidgetEntity2 = lVar.f78656a;
                        in.swiggy.android.tejas.im.stackedDiscovery.data.a aVarB = stackedDiscoveryWidgetEntity2.getData().b();
                        if (lVar.f78660f != BusinessLine.Instamart) {
                            return null;
                        }
                        String strA = aVarB != null ? aVarB.a() : null;
                        if (strA == null || StringsKt.T(strA)) {
                            return null;
                        }
                        in.swiggy.android.analytics.newrelic.b bVar = lVar.v;
                        if (bVar != null) {
                            return new in.swiggy.android.analytics.newrelic.c(bVar, "stacked_discovery_lottie", stackedDiscoveryWidgetEntity2.getWidgetId(), lVar.b, aVarB != null ? aVarB.a() : null);
                        }
                        Intrinsics.l("newrelicPerformanceUtils");
                        throw null;
                    case 2:
                        GridLayout gridLayoutE3 = lVar.f78656a.getData().e();
                        Object obj = lVar.R0().get();
                        obj.getClass();
                        return new in.swiggy.android.mxn.grid.nativemxn.c(gridLayoutE3, (in.swiggy.android.commons.utils.contextservice.c) obj);
                    case 3:
                        GridHeaderData gridHeaderDataC = lVar.L ? null : lVar.f78656a.getData().c();
                        Object obj2 = lVar.R0().get();
                        obj2.getClass();
                        return new in.swiggy.android.mxn.grid.nativemxn.b(gridHeaderDataC, (in.swiggy.android.commons.utils.contextservice.c) obj2);
                    case 4:
                        if (lVar.U0().q == null && lVar.U0().r == null) {
                            return null;
                        }
                        return new in.swiggy.android.mxn.f(lVar.U0().q, lVar.U0().r);
                    case 5:
                        return Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) lVar.R0().get())).b.d());
                    case 6:
                        in.swiggy.android.tejas.im.stackedDiscovery.data.a aVarB2 = lVar.f78656a.getData().b();
                        if (aVarB2 == null) {
                            return null;
                        }
                        MediaCreativeType mediaCreativeTypeB = aVarB2.b();
                        int i11 = mediaCreativeTypeB == null ? -1 : in.swiggy.android.mxn.instamart.b.f59748a[mediaCreativeTypeB.ordinal()];
                        if (i11 != 1) {
                            creativeAssetType = i11 != 2 ? CreativeAssetType.INVALID : CreativeAssetType.LOTTIE;
                        } else {
                            creativeAssetType = CreativeAssetType.IMAGE;
                        }
                        CreativeAssetType creativeAssetType2 = creativeAssetType;
                        String strA2 = aVarB2.a();
                        String str2 = "";
                        String str3 = strA2 == null ? "" : strA2;
                        LottieStyle lottieStyleC = aVarB2.c();
                        LottieRepeatMode repeatMode = lottieStyleC != null ? lottieStyleC.getRepeatMode() : null;
                        int i12 = repeatMode != null ? in.swiggy.android.mxn.instamart.b.b[repeatMode.ordinal()] : -1;
                        if (i12 != 1) {
                            creativeLottieRepeatMode = i12 != 2 ? CreativeLottieRepeatMode.LOTTE_REPEAT_MODE_INVALID : CreativeLottieRepeatMode.LOTTE_REPEAT_MODE_REVERSE;
                        } else {
                            creativeLottieRepeatMode = CreativeLottieRepeatMode.LOTTE_REPEAT_MODE_RESTART;
                        }
                        in.swiggy.dls.im.componentkit.items.j jVar2 = new in.swiggy.dls.im.componentkit.items.j(lottieStyleC != null ? lottieStyleC.getRepeatCount() : 0, creativeLottieRepeatMode);
                        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
                        in.swiggy.android.dls.imageloading.h hVar = (in.swiggy.android.dls.imageloading.h) lVar.A1.getF87262a();
                        in.swiggy.android.dls.imageloading.g gVar = (in.swiggy.android.dls.imageloading.g) lVar.C1.getF87262a();
                        try {
                            in.swiggy.android.commons.utils.gson.d dVarA = in.swiggy.android.tejas.commons.utils.a.a();
                            SharedPreferences sharedPreferences = lVar.o;
                            if (sharedPreferences == null) {
                                Intrinsics.l("sharedPreferences");
                                throw null;
                            }
                            aVar2 = (in.swiggy.android.widget.stackedDiscovery.models.a) dVarA.a(sharedPreferences.getString("backup_stacked_discovery_assets", "{\"alternateTopBgAssets\": {\"lottie\":\"https://instamart-media-assets.swiggy.com/swiggy/image/upload/InstamartAssets/Gradient%205.1.json\",\"image\":\"\"}}"), in.swiggy.android.widget.stackedDiscovery.models.a.class);
                            if (aVar2 == null) {
                                aVar2 = new in.swiggy.android.widget.stackedDiscovery.models.a();
                            }
                            in.swiggy.dls.im.componentkit.items.f fVar = aVar2.f78592a;
                            int i13 = k.f78655c[creativeAssetType2.ordinal()];
                            if (i13 == 1) {
                                str2 = fVar.f83825a;
                            } else if (i13 == 2) {
                                str2 = fVar.b;
                            }
                            return new in.swiggy.dls.im.componentkit.items.i(str3, creativeAssetType2, jVar2, hVar, gVar, str2, (in.swiggy.android.commonsui.utils.f) lVar.T1.getF87262a());
                        } catch (Exception unused) {
                            aVar2 = new in.swiggy.android.widget.stackedDiscovery.models.a();
                        }
                        break;
                    case 7:
                        IFeatureFlags iFeatureFlags = lVar.Z1;
                        if (iFeatureFlags == null) {
                            Intrinsics.l("featureFlag");
                            throw null;
                        }
                        String value = iFeatureFlags.getValue("im_pdp_ard_changes");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    case 8:
                        String str4 = lVar.b;
                        Object obj3 = lVar.R0().get();
                        obj3.getClass();
                        in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) obj3;
                        IFeatureFlags iFeatureFlags2 = lVar.Z1;
                        if (iFeatureFlags2 == null) {
                            Intrinsics.l("featureFlag");
                            throw null;
                        }
                        in.swiggy.android.instamart.repository.g gVar2 = lVar.u;
                        if (gVar2 != null) {
                            return Float.valueOf(androidx.transition.h.P(str4, cVar, iFeatureFlags2, gVar2, false));
                        }
                        Intrinsics.l("instamartSearchDataRepository");
                        throw null;
                    case 9:
                        IFeatureFlags iFeatureFlags3 = lVar.Z1;
                        if (iFeatureFlags3 != null) {
                            return Boolean.valueOf(!in.swiggy.android.feature.home.bookinghud.f.q(iFeatureFlags3).f69592a);
                        }
                        Intrinsics.l("featureFlag");
                        throw null;
                    case 10:
                        dagger.a aVar3 = lVar.n;
                        if (aVar3 == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        Object obj4 = aVar3.get();
                        obj4.getClass();
                        y yVar = (y) obj4;
                        in.swiggy.android.listingkit.interfaces.k kVar3 = lVar.f78662h;
                        dagger.a aVar4 = lVar.q;
                        if (aVar4 == null) {
                            Intrinsics.l("lynxSharedPreferences");
                            throw null;
                        }
                        Object obj5 = aVar4.get();
                        obj5.getClass();
                        return new in.swiggy.android.imCart.listeners.j(yVar, kVar3, (SharedPreferences) obj5);
                    default:
                        in.swiggy.android.commonsui.utils.dls.j jVar3 = lVar.f78666l;
                        if (jVar3 != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar3, BusinessLine.Instamart, null, null, false, false, 1006);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                }
            }
        });
        final int i10 = 2;
        this.U1 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.stackedDiscovery.viewmodels.i
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                CreativeAssetType creativeAssetType;
                CreativeLottieRepeatMode creativeLottieRepeatMode;
                in.swiggy.android.widget.stackedDiscovery.models.a aVar2;
                int i11 = i10;
                l lVar = this.b;
                switch (i11) {
                    case 0:
                        in.swiggy.android.commonsui.utils.dls.i iVar = lVar.f78667m;
                        if (iVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar, in.swiggy.dls.im.componentkit.a.im_ck_open_item_bg_color, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                    case 1:
                        StackedDiscoveryWidgetEntity stackedDiscoveryWidgetEntity2 = lVar.f78656a;
                        in.swiggy.android.tejas.im.stackedDiscovery.data.a aVarB = stackedDiscoveryWidgetEntity2.getData().b();
                        if (lVar.f78660f != BusinessLine.Instamart) {
                            return null;
                        }
                        String strA = aVarB != null ? aVarB.a() : null;
                        if (strA == null || StringsKt.T(strA)) {
                            return null;
                        }
                        in.swiggy.android.analytics.newrelic.b bVar = lVar.v;
                        if (bVar != null) {
                            return new in.swiggy.android.analytics.newrelic.c(bVar, "stacked_discovery_lottie", stackedDiscoveryWidgetEntity2.getWidgetId(), lVar.b, aVarB != null ? aVarB.a() : null);
                        }
                        Intrinsics.l("newrelicPerformanceUtils");
                        throw null;
                    case 2:
                        GridLayout gridLayoutE3 = lVar.f78656a.getData().e();
                        Object obj = lVar.R0().get();
                        obj.getClass();
                        return new in.swiggy.android.mxn.grid.nativemxn.c(gridLayoutE3, (in.swiggy.android.commons.utils.contextservice.c) obj);
                    case 3:
                        GridHeaderData gridHeaderDataC = lVar.L ? null : lVar.f78656a.getData().c();
                        Object obj2 = lVar.R0().get();
                        obj2.getClass();
                        return new in.swiggy.android.mxn.grid.nativemxn.b(gridHeaderDataC, (in.swiggy.android.commons.utils.contextservice.c) obj2);
                    case 4:
                        if (lVar.U0().q == null && lVar.U0().r == null) {
                            return null;
                        }
                        return new in.swiggy.android.mxn.f(lVar.U0().q, lVar.U0().r);
                    case 5:
                        return Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) lVar.R0().get())).b.d());
                    case 6:
                        in.swiggy.android.tejas.im.stackedDiscovery.data.a aVarB2 = lVar.f78656a.getData().b();
                        if (aVarB2 == null) {
                            return null;
                        }
                        MediaCreativeType mediaCreativeTypeB = aVarB2.b();
                        int i12 = mediaCreativeTypeB == null ? -1 : in.swiggy.android.mxn.instamart.b.f59748a[mediaCreativeTypeB.ordinal()];
                        if (i12 != 1) {
                            creativeAssetType = i12 != 2 ? CreativeAssetType.INVALID : CreativeAssetType.LOTTIE;
                        } else {
                            creativeAssetType = CreativeAssetType.IMAGE;
                        }
                        CreativeAssetType creativeAssetType2 = creativeAssetType;
                        String strA2 = aVarB2.a();
                        String str2 = "";
                        String str3 = strA2 == null ? "" : strA2;
                        LottieStyle lottieStyleC = aVarB2.c();
                        LottieRepeatMode repeatMode = lottieStyleC != null ? lottieStyleC.getRepeatMode() : null;
                        int i13 = repeatMode != null ? in.swiggy.android.mxn.instamart.b.b[repeatMode.ordinal()] : -1;
                        if (i13 != 1) {
                            creativeLottieRepeatMode = i13 != 2 ? CreativeLottieRepeatMode.LOTTE_REPEAT_MODE_INVALID : CreativeLottieRepeatMode.LOTTE_REPEAT_MODE_REVERSE;
                        } else {
                            creativeLottieRepeatMode = CreativeLottieRepeatMode.LOTTE_REPEAT_MODE_RESTART;
                        }
                        in.swiggy.dls.im.componentkit.items.j jVar2 = new in.swiggy.dls.im.componentkit.items.j(lottieStyleC != null ? lottieStyleC.getRepeatCount() : 0, creativeLottieRepeatMode);
                        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
                        in.swiggy.android.dls.imageloading.h hVar = (in.swiggy.android.dls.imageloading.h) lVar.A1.getF87262a();
                        in.swiggy.android.dls.imageloading.g gVar = (in.swiggy.android.dls.imageloading.g) lVar.C1.getF87262a();
                        try {
                            in.swiggy.android.commons.utils.gson.d dVarA = in.swiggy.android.tejas.commons.utils.a.a();
                            SharedPreferences sharedPreferences = lVar.o;
                            if (sharedPreferences == null) {
                                Intrinsics.l("sharedPreferences");
                                throw null;
                            }
                            aVar2 = (in.swiggy.android.widget.stackedDiscovery.models.a) dVarA.a(sharedPreferences.getString("backup_stacked_discovery_assets", "{\"alternateTopBgAssets\": {\"lottie\":\"https://instamart-media-assets.swiggy.com/swiggy/image/upload/InstamartAssets/Gradient%205.1.json\",\"image\":\"\"}}"), in.swiggy.android.widget.stackedDiscovery.models.a.class);
                            if (aVar2 == null) {
                                aVar2 = new in.swiggy.android.widget.stackedDiscovery.models.a();
                            }
                            in.swiggy.dls.im.componentkit.items.f fVar = aVar2.f78592a;
                            int i14 = k.f78655c[creativeAssetType2.ordinal()];
                            if (i14 == 1) {
                                str2 = fVar.f83825a;
                            } else if (i14 == 2) {
                                str2 = fVar.b;
                            }
                            return new in.swiggy.dls.im.componentkit.items.i(str3, creativeAssetType2, jVar2, hVar, gVar, str2, (in.swiggy.android.commonsui.utils.f) lVar.T1.getF87262a());
                        } catch (Exception unused) {
                            aVar2 = new in.swiggy.android.widget.stackedDiscovery.models.a();
                        }
                        break;
                    case 7:
                        IFeatureFlags iFeatureFlags = lVar.Z1;
                        if (iFeatureFlags == null) {
                            Intrinsics.l("featureFlag");
                            throw null;
                        }
                        String value = iFeatureFlags.getValue("im_pdp_ard_changes");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    case 8:
                        String str4 = lVar.b;
                        Object obj3 = lVar.R0().get();
                        obj3.getClass();
                        in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) obj3;
                        IFeatureFlags iFeatureFlags2 = lVar.Z1;
                        if (iFeatureFlags2 == null) {
                            Intrinsics.l("featureFlag");
                            throw null;
                        }
                        in.swiggy.android.instamart.repository.g gVar2 = lVar.u;
                        if (gVar2 != null) {
                            return Float.valueOf(androidx.transition.h.P(str4, cVar, iFeatureFlags2, gVar2, false));
                        }
                        Intrinsics.l("instamartSearchDataRepository");
                        throw null;
                    case 9:
                        IFeatureFlags iFeatureFlags3 = lVar.Z1;
                        if (iFeatureFlags3 != null) {
                            return Boolean.valueOf(!in.swiggy.android.feature.home.bookinghud.f.q(iFeatureFlags3).f69592a);
                        }
                        Intrinsics.l("featureFlag");
                        throw null;
                    case 10:
                        dagger.a aVar3 = lVar.n;
                        if (aVar3 == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        Object obj4 = aVar3.get();
                        obj4.getClass();
                        y yVar = (y) obj4;
                        in.swiggy.android.listingkit.interfaces.k kVar3 = lVar.f78662h;
                        dagger.a aVar4 = lVar.q;
                        if (aVar4 == null) {
                            Intrinsics.l("lynxSharedPreferences");
                            throw null;
                        }
                        Object obj5 = aVar4.get();
                        obj5.getClass();
                        return new in.swiggy.android.imCart.listeners.j(yVar, kVar3, (SharedPreferences) obj5);
                    default:
                        in.swiggy.android.commonsui.utils.dls.j jVar3 = lVar.f78666l;
                        if (jVar3 != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar3, BusinessLine.Instamart, null, null, false, false, 1006);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                }
            }
        });
        this.V1 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.stackedDiscovery.viewmodels.i
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                CreativeAssetType creativeAssetType;
                CreativeLottieRepeatMode creativeLottieRepeatMode;
                in.swiggy.android.widget.stackedDiscovery.models.a aVar2;
                int i11 = i6;
                l lVar = this.b;
                switch (i11) {
                    case 0:
                        in.swiggy.android.commonsui.utils.dls.i iVar = lVar.f78667m;
                        if (iVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar, in.swiggy.dls.im.componentkit.a.im_ck_open_item_bg_color, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                    case 1:
                        StackedDiscoveryWidgetEntity stackedDiscoveryWidgetEntity2 = lVar.f78656a;
                        in.swiggy.android.tejas.im.stackedDiscovery.data.a aVarB = stackedDiscoveryWidgetEntity2.getData().b();
                        if (lVar.f78660f != BusinessLine.Instamart) {
                            return null;
                        }
                        String strA = aVarB != null ? aVarB.a() : null;
                        if (strA == null || StringsKt.T(strA)) {
                            return null;
                        }
                        in.swiggy.android.analytics.newrelic.b bVar = lVar.v;
                        if (bVar != null) {
                            return new in.swiggy.android.analytics.newrelic.c(bVar, "stacked_discovery_lottie", stackedDiscoveryWidgetEntity2.getWidgetId(), lVar.b, aVarB != null ? aVarB.a() : null);
                        }
                        Intrinsics.l("newrelicPerformanceUtils");
                        throw null;
                    case 2:
                        GridLayout gridLayoutE3 = lVar.f78656a.getData().e();
                        Object obj = lVar.R0().get();
                        obj.getClass();
                        return new in.swiggy.android.mxn.grid.nativemxn.c(gridLayoutE3, (in.swiggy.android.commons.utils.contextservice.c) obj);
                    case 3:
                        GridHeaderData gridHeaderDataC = lVar.L ? null : lVar.f78656a.getData().c();
                        Object obj2 = lVar.R0().get();
                        obj2.getClass();
                        return new in.swiggy.android.mxn.grid.nativemxn.b(gridHeaderDataC, (in.swiggy.android.commons.utils.contextservice.c) obj2);
                    case 4:
                        if (lVar.U0().q == null && lVar.U0().r == null) {
                            return null;
                        }
                        return new in.swiggy.android.mxn.f(lVar.U0().q, lVar.U0().r);
                    case 5:
                        return Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) lVar.R0().get())).b.d());
                    case 6:
                        in.swiggy.android.tejas.im.stackedDiscovery.data.a aVarB2 = lVar.f78656a.getData().b();
                        if (aVarB2 == null) {
                            return null;
                        }
                        MediaCreativeType mediaCreativeTypeB = aVarB2.b();
                        int i12 = mediaCreativeTypeB == null ? -1 : in.swiggy.android.mxn.instamart.b.f59748a[mediaCreativeTypeB.ordinal()];
                        if (i12 != 1) {
                            creativeAssetType = i12 != 2 ? CreativeAssetType.INVALID : CreativeAssetType.LOTTIE;
                        } else {
                            creativeAssetType = CreativeAssetType.IMAGE;
                        }
                        CreativeAssetType creativeAssetType2 = creativeAssetType;
                        String strA2 = aVarB2.a();
                        String str2 = "";
                        String str3 = strA2 == null ? "" : strA2;
                        LottieStyle lottieStyleC = aVarB2.c();
                        LottieRepeatMode repeatMode = lottieStyleC != null ? lottieStyleC.getRepeatMode() : null;
                        int i13 = repeatMode != null ? in.swiggy.android.mxn.instamart.b.b[repeatMode.ordinal()] : -1;
                        if (i13 != 1) {
                            creativeLottieRepeatMode = i13 != 2 ? CreativeLottieRepeatMode.LOTTE_REPEAT_MODE_INVALID : CreativeLottieRepeatMode.LOTTE_REPEAT_MODE_REVERSE;
                        } else {
                            creativeLottieRepeatMode = CreativeLottieRepeatMode.LOTTE_REPEAT_MODE_RESTART;
                        }
                        in.swiggy.dls.im.componentkit.items.j jVar2 = new in.swiggy.dls.im.componentkit.items.j(lottieStyleC != null ? lottieStyleC.getRepeatCount() : 0, creativeLottieRepeatMode);
                        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
                        in.swiggy.android.dls.imageloading.h hVar = (in.swiggy.android.dls.imageloading.h) lVar.A1.getF87262a();
                        in.swiggy.android.dls.imageloading.g gVar = (in.swiggy.android.dls.imageloading.g) lVar.C1.getF87262a();
                        try {
                            in.swiggy.android.commons.utils.gson.d dVarA = in.swiggy.android.tejas.commons.utils.a.a();
                            SharedPreferences sharedPreferences = lVar.o;
                            if (sharedPreferences == null) {
                                Intrinsics.l("sharedPreferences");
                                throw null;
                            }
                            aVar2 = (in.swiggy.android.widget.stackedDiscovery.models.a) dVarA.a(sharedPreferences.getString("backup_stacked_discovery_assets", "{\"alternateTopBgAssets\": {\"lottie\":\"https://instamart-media-assets.swiggy.com/swiggy/image/upload/InstamartAssets/Gradient%205.1.json\",\"image\":\"\"}}"), in.swiggy.android.widget.stackedDiscovery.models.a.class);
                            if (aVar2 == null) {
                                aVar2 = new in.swiggy.android.widget.stackedDiscovery.models.a();
                            }
                            in.swiggy.dls.im.componentkit.items.f fVar = aVar2.f78592a;
                            int i14 = k.f78655c[creativeAssetType2.ordinal()];
                            if (i14 == 1) {
                                str2 = fVar.f83825a;
                            } else if (i14 == 2) {
                                str2 = fVar.b;
                            }
                            return new in.swiggy.dls.im.componentkit.items.i(str3, creativeAssetType2, jVar2, hVar, gVar, str2, (in.swiggy.android.commonsui.utils.f) lVar.T1.getF87262a());
                        } catch (Exception unused) {
                            aVar2 = new in.swiggy.android.widget.stackedDiscovery.models.a();
                        }
                        break;
                    case 7:
                        IFeatureFlags iFeatureFlags = lVar.Z1;
                        if (iFeatureFlags == null) {
                            Intrinsics.l("featureFlag");
                            throw null;
                        }
                        String value = iFeatureFlags.getValue("im_pdp_ard_changes");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    case 8:
                        String str4 = lVar.b;
                        Object obj3 = lVar.R0().get();
                        obj3.getClass();
                        in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) obj3;
                        IFeatureFlags iFeatureFlags2 = lVar.Z1;
                        if (iFeatureFlags2 == null) {
                            Intrinsics.l("featureFlag");
                            throw null;
                        }
                        in.swiggy.android.instamart.repository.g gVar2 = lVar.u;
                        if (gVar2 != null) {
                            return Float.valueOf(androidx.transition.h.P(str4, cVar, iFeatureFlags2, gVar2, false));
                        }
                        Intrinsics.l("instamartSearchDataRepository");
                        throw null;
                    case 9:
                        IFeatureFlags iFeatureFlags3 = lVar.Z1;
                        if (iFeatureFlags3 != null) {
                            return Boolean.valueOf(!in.swiggy.android.feature.home.bookinghud.f.q(iFeatureFlags3).f69592a);
                        }
                        Intrinsics.l("featureFlag");
                        throw null;
                    case 10:
                        dagger.a aVar3 = lVar.n;
                        if (aVar3 == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        Object obj4 = aVar3.get();
                        obj4.getClass();
                        y yVar = (y) obj4;
                        in.swiggy.android.listingkit.interfaces.k kVar3 = lVar.f78662h;
                        dagger.a aVar4 = lVar.q;
                        if (aVar4 == null) {
                            Intrinsics.l("lynxSharedPreferences");
                            throw null;
                        }
                        Object obj5 = aVar4.get();
                        obj5.getClass();
                        return new in.swiggy.android.imCart.listeners.j(yVar, kVar3, (SharedPreferences) obj5);
                    default:
                        in.swiggy.android.commonsui.utils.dls.j jVar3 = lVar.f78666l;
                        if (jVar3 != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar3, BusinessLine.Instamart, null, null, false, false, 1006);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                }
            }
        });
        final int i11 = 4;
        this.W1 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.stackedDiscovery.viewmodels.i
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                CreativeAssetType creativeAssetType;
                CreativeLottieRepeatMode creativeLottieRepeatMode;
                in.swiggy.android.widget.stackedDiscovery.models.a aVar2;
                int i12 = i11;
                l lVar = this.b;
                switch (i12) {
                    case 0:
                        in.swiggy.android.commonsui.utils.dls.i iVar = lVar.f78667m;
                        if (iVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar, in.swiggy.dls.im.componentkit.a.im_ck_open_item_bg_color, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                    case 1:
                        StackedDiscoveryWidgetEntity stackedDiscoveryWidgetEntity2 = lVar.f78656a;
                        in.swiggy.android.tejas.im.stackedDiscovery.data.a aVarB = stackedDiscoveryWidgetEntity2.getData().b();
                        if (lVar.f78660f != BusinessLine.Instamart) {
                            return null;
                        }
                        String strA = aVarB != null ? aVarB.a() : null;
                        if (strA == null || StringsKt.T(strA)) {
                            return null;
                        }
                        in.swiggy.android.analytics.newrelic.b bVar = lVar.v;
                        if (bVar != null) {
                            return new in.swiggy.android.analytics.newrelic.c(bVar, "stacked_discovery_lottie", stackedDiscoveryWidgetEntity2.getWidgetId(), lVar.b, aVarB != null ? aVarB.a() : null);
                        }
                        Intrinsics.l("newrelicPerformanceUtils");
                        throw null;
                    case 2:
                        GridLayout gridLayoutE3 = lVar.f78656a.getData().e();
                        Object obj = lVar.R0().get();
                        obj.getClass();
                        return new in.swiggy.android.mxn.grid.nativemxn.c(gridLayoutE3, (in.swiggy.android.commons.utils.contextservice.c) obj);
                    case 3:
                        GridHeaderData gridHeaderDataC = lVar.L ? null : lVar.f78656a.getData().c();
                        Object obj2 = lVar.R0().get();
                        obj2.getClass();
                        return new in.swiggy.android.mxn.grid.nativemxn.b(gridHeaderDataC, (in.swiggy.android.commons.utils.contextservice.c) obj2);
                    case 4:
                        if (lVar.U0().q == null && lVar.U0().r == null) {
                            return null;
                        }
                        return new in.swiggy.android.mxn.f(lVar.U0().q, lVar.U0().r);
                    case 5:
                        return Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) lVar.R0().get())).b.d());
                    case 6:
                        in.swiggy.android.tejas.im.stackedDiscovery.data.a aVarB2 = lVar.f78656a.getData().b();
                        if (aVarB2 == null) {
                            return null;
                        }
                        MediaCreativeType mediaCreativeTypeB = aVarB2.b();
                        int i13 = mediaCreativeTypeB == null ? -1 : in.swiggy.android.mxn.instamart.b.f59748a[mediaCreativeTypeB.ordinal()];
                        if (i13 != 1) {
                            creativeAssetType = i13 != 2 ? CreativeAssetType.INVALID : CreativeAssetType.LOTTIE;
                        } else {
                            creativeAssetType = CreativeAssetType.IMAGE;
                        }
                        CreativeAssetType creativeAssetType2 = creativeAssetType;
                        String strA2 = aVarB2.a();
                        String str2 = "";
                        String str3 = strA2 == null ? "" : strA2;
                        LottieStyle lottieStyleC = aVarB2.c();
                        LottieRepeatMode repeatMode = lottieStyleC != null ? lottieStyleC.getRepeatMode() : null;
                        int i14 = repeatMode != null ? in.swiggy.android.mxn.instamart.b.b[repeatMode.ordinal()] : -1;
                        if (i14 != 1) {
                            creativeLottieRepeatMode = i14 != 2 ? CreativeLottieRepeatMode.LOTTE_REPEAT_MODE_INVALID : CreativeLottieRepeatMode.LOTTE_REPEAT_MODE_REVERSE;
                        } else {
                            creativeLottieRepeatMode = CreativeLottieRepeatMode.LOTTE_REPEAT_MODE_RESTART;
                        }
                        in.swiggy.dls.im.componentkit.items.j jVar2 = new in.swiggy.dls.im.componentkit.items.j(lottieStyleC != null ? lottieStyleC.getRepeatCount() : 0, creativeLottieRepeatMode);
                        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
                        in.swiggy.android.dls.imageloading.h hVar = (in.swiggy.android.dls.imageloading.h) lVar.A1.getF87262a();
                        in.swiggy.android.dls.imageloading.g gVar = (in.swiggy.android.dls.imageloading.g) lVar.C1.getF87262a();
                        try {
                            in.swiggy.android.commons.utils.gson.d dVarA = in.swiggy.android.tejas.commons.utils.a.a();
                            SharedPreferences sharedPreferences = lVar.o;
                            if (sharedPreferences == null) {
                                Intrinsics.l("sharedPreferences");
                                throw null;
                            }
                            aVar2 = (in.swiggy.android.widget.stackedDiscovery.models.a) dVarA.a(sharedPreferences.getString("backup_stacked_discovery_assets", "{\"alternateTopBgAssets\": {\"lottie\":\"https://instamart-media-assets.swiggy.com/swiggy/image/upload/InstamartAssets/Gradient%205.1.json\",\"image\":\"\"}}"), in.swiggy.android.widget.stackedDiscovery.models.a.class);
                            if (aVar2 == null) {
                                aVar2 = new in.swiggy.android.widget.stackedDiscovery.models.a();
                            }
                            in.swiggy.dls.im.componentkit.items.f fVar = aVar2.f78592a;
                            int i15 = k.f78655c[creativeAssetType2.ordinal()];
                            if (i15 == 1) {
                                str2 = fVar.f83825a;
                            } else if (i15 == 2) {
                                str2 = fVar.b;
                            }
                            return new in.swiggy.dls.im.componentkit.items.i(str3, creativeAssetType2, jVar2, hVar, gVar, str2, (in.swiggy.android.commonsui.utils.f) lVar.T1.getF87262a());
                        } catch (Exception unused) {
                            aVar2 = new in.swiggy.android.widget.stackedDiscovery.models.a();
                        }
                        break;
                    case 7:
                        IFeatureFlags iFeatureFlags = lVar.Z1;
                        if (iFeatureFlags == null) {
                            Intrinsics.l("featureFlag");
                            throw null;
                        }
                        String value = iFeatureFlags.getValue("im_pdp_ard_changes");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    case 8:
                        String str4 = lVar.b;
                        Object obj3 = lVar.R0().get();
                        obj3.getClass();
                        in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) obj3;
                        IFeatureFlags iFeatureFlags2 = lVar.Z1;
                        if (iFeatureFlags2 == null) {
                            Intrinsics.l("featureFlag");
                            throw null;
                        }
                        in.swiggy.android.instamart.repository.g gVar2 = lVar.u;
                        if (gVar2 != null) {
                            return Float.valueOf(androidx.transition.h.P(str4, cVar, iFeatureFlags2, gVar2, false));
                        }
                        Intrinsics.l("instamartSearchDataRepository");
                        throw null;
                    case 9:
                        IFeatureFlags iFeatureFlags3 = lVar.Z1;
                        if (iFeatureFlags3 != null) {
                            return Boolean.valueOf(!in.swiggy.android.feature.home.bookinghud.f.q(iFeatureFlags3).f69592a);
                        }
                        Intrinsics.l("featureFlag");
                        throw null;
                    case 10:
                        dagger.a aVar3 = lVar.n;
                        if (aVar3 == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        Object obj4 = aVar3.get();
                        obj4.getClass();
                        y yVar = (y) obj4;
                        in.swiggy.android.listingkit.interfaces.k kVar3 = lVar.f78662h;
                        dagger.a aVar4 = lVar.q;
                        if (aVar4 == null) {
                            Intrinsics.l("lynxSharedPreferences");
                            throw null;
                        }
                        Object obj5 = aVar4.get();
                        obj5.getClass();
                        return new in.swiggy.android.imCart.listeners.j(yVar, kVar3, (SharedPreferences) obj5);
                    default:
                        in.swiggy.android.commonsui.utils.dls.j jVar3 = lVar.f78666l;
                        if (jVar3 != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar3, BusinessLine.Instamart, null, null, false, false, 1006);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                }
            }
        });
        this.X1 = LazyKt.lazy(new in.swiggy.android.widget.stackedDiscovery.utils.b(2));
        final int i12 = 6;
        this.Y1 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.stackedDiscovery.viewmodels.i
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                CreativeAssetType creativeAssetType;
                CreativeLottieRepeatMode creativeLottieRepeatMode;
                in.swiggy.android.widget.stackedDiscovery.models.a aVar2;
                int i13 = i12;
                l lVar = this.b;
                switch (i13) {
                    case 0:
                        in.swiggy.android.commonsui.utils.dls.i iVar = lVar.f78667m;
                        if (iVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar, in.swiggy.dls.im.componentkit.a.im_ck_open_item_bg_color, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                    case 1:
                        StackedDiscoveryWidgetEntity stackedDiscoveryWidgetEntity2 = lVar.f78656a;
                        in.swiggy.android.tejas.im.stackedDiscovery.data.a aVarB = stackedDiscoveryWidgetEntity2.getData().b();
                        if (lVar.f78660f != BusinessLine.Instamart) {
                            return null;
                        }
                        String strA = aVarB != null ? aVarB.a() : null;
                        if (strA == null || StringsKt.T(strA)) {
                            return null;
                        }
                        in.swiggy.android.analytics.newrelic.b bVar = lVar.v;
                        if (bVar != null) {
                            return new in.swiggy.android.analytics.newrelic.c(bVar, "stacked_discovery_lottie", stackedDiscoveryWidgetEntity2.getWidgetId(), lVar.b, aVarB != null ? aVarB.a() : null);
                        }
                        Intrinsics.l("newrelicPerformanceUtils");
                        throw null;
                    case 2:
                        GridLayout gridLayoutE3 = lVar.f78656a.getData().e();
                        Object obj = lVar.R0().get();
                        obj.getClass();
                        return new in.swiggy.android.mxn.grid.nativemxn.c(gridLayoutE3, (in.swiggy.android.commons.utils.contextservice.c) obj);
                    case 3:
                        GridHeaderData gridHeaderDataC = lVar.L ? null : lVar.f78656a.getData().c();
                        Object obj2 = lVar.R0().get();
                        obj2.getClass();
                        return new in.swiggy.android.mxn.grid.nativemxn.b(gridHeaderDataC, (in.swiggy.android.commons.utils.contextservice.c) obj2);
                    case 4:
                        if (lVar.U0().q == null && lVar.U0().r == null) {
                            return null;
                        }
                        return new in.swiggy.android.mxn.f(lVar.U0().q, lVar.U0().r);
                    case 5:
                        return Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) lVar.R0().get())).b.d());
                    case 6:
                        in.swiggy.android.tejas.im.stackedDiscovery.data.a aVarB2 = lVar.f78656a.getData().b();
                        if (aVarB2 == null) {
                            return null;
                        }
                        MediaCreativeType mediaCreativeTypeB = aVarB2.b();
                        int i14 = mediaCreativeTypeB == null ? -1 : in.swiggy.android.mxn.instamart.b.f59748a[mediaCreativeTypeB.ordinal()];
                        if (i14 != 1) {
                            creativeAssetType = i14 != 2 ? CreativeAssetType.INVALID : CreativeAssetType.LOTTIE;
                        } else {
                            creativeAssetType = CreativeAssetType.IMAGE;
                        }
                        CreativeAssetType creativeAssetType2 = creativeAssetType;
                        String strA2 = aVarB2.a();
                        String str2 = "";
                        String str3 = strA2 == null ? "" : strA2;
                        LottieStyle lottieStyleC = aVarB2.c();
                        LottieRepeatMode repeatMode = lottieStyleC != null ? lottieStyleC.getRepeatMode() : null;
                        int i15 = repeatMode != null ? in.swiggy.android.mxn.instamart.b.b[repeatMode.ordinal()] : -1;
                        if (i15 != 1) {
                            creativeLottieRepeatMode = i15 != 2 ? CreativeLottieRepeatMode.LOTTE_REPEAT_MODE_INVALID : CreativeLottieRepeatMode.LOTTE_REPEAT_MODE_REVERSE;
                        } else {
                            creativeLottieRepeatMode = CreativeLottieRepeatMode.LOTTE_REPEAT_MODE_RESTART;
                        }
                        in.swiggy.dls.im.componentkit.items.j jVar2 = new in.swiggy.dls.im.componentkit.items.j(lottieStyleC != null ? lottieStyleC.getRepeatCount() : 0, creativeLottieRepeatMode);
                        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
                        in.swiggy.android.dls.imageloading.h hVar = (in.swiggy.android.dls.imageloading.h) lVar.A1.getF87262a();
                        in.swiggy.android.dls.imageloading.g gVar = (in.swiggy.android.dls.imageloading.g) lVar.C1.getF87262a();
                        try {
                            in.swiggy.android.commons.utils.gson.d dVarA = in.swiggy.android.tejas.commons.utils.a.a();
                            SharedPreferences sharedPreferences = lVar.o;
                            if (sharedPreferences == null) {
                                Intrinsics.l("sharedPreferences");
                                throw null;
                            }
                            aVar2 = (in.swiggy.android.widget.stackedDiscovery.models.a) dVarA.a(sharedPreferences.getString("backup_stacked_discovery_assets", "{\"alternateTopBgAssets\": {\"lottie\":\"https://instamart-media-assets.swiggy.com/swiggy/image/upload/InstamartAssets/Gradient%205.1.json\",\"image\":\"\"}}"), in.swiggy.android.widget.stackedDiscovery.models.a.class);
                            if (aVar2 == null) {
                                aVar2 = new in.swiggy.android.widget.stackedDiscovery.models.a();
                            }
                            in.swiggy.dls.im.componentkit.items.f fVar = aVar2.f78592a;
                            int i16 = k.f78655c[creativeAssetType2.ordinal()];
                            if (i16 == 1) {
                                str2 = fVar.f83825a;
                            } else if (i16 == 2) {
                                str2 = fVar.b;
                            }
                            return new in.swiggy.dls.im.componentkit.items.i(str3, creativeAssetType2, jVar2, hVar, gVar, str2, (in.swiggy.android.commonsui.utils.f) lVar.T1.getF87262a());
                        } catch (Exception unused) {
                            aVar2 = new in.swiggy.android.widget.stackedDiscovery.models.a();
                        }
                        break;
                    case 7:
                        IFeatureFlags iFeatureFlags = lVar.Z1;
                        if (iFeatureFlags == null) {
                            Intrinsics.l("featureFlag");
                            throw null;
                        }
                        String value = iFeatureFlags.getValue("im_pdp_ard_changes");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    case 8:
                        String str4 = lVar.b;
                        Object obj3 = lVar.R0().get();
                        obj3.getClass();
                        in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) obj3;
                        IFeatureFlags iFeatureFlags2 = lVar.Z1;
                        if (iFeatureFlags2 == null) {
                            Intrinsics.l("featureFlag");
                            throw null;
                        }
                        in.swiggy.android.instamart.repository.g gVar2 = lVar.u;
                        if (gVar2 != null) {
                            return Float.valueOf(androidx.transition.h.P(str4, cVar, iFeatureFlags2, gVar2, false));
                        }
                        Intrinsics.l("instamartSearchDataRepository");
                        throw null;
                    case 9:
                        IFeatureFlags iFeatureFlags3 = lVar.Z1;
                        if (iFeatureFlags3 != null) {
                            return Boolean.valueOf(!in.swiggy.android.feature.home.bookinghud.f.q(iFeatureFlags3).f69592a);
                        }
                        Intrinsics.l("featureFlag");
                        throw null;
                    case 10:
                        dagger.a aVar3 = lVar.n;
                        if (aVar3 == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        Object obj4 = aVar3.get();
                        obj4.getClass();
                        y yVar = (y) obj4;
                        in.swiggy.android.listingkit.interfaces.k kVar3 = lVar.f78662h;
                        dagger.a aVar4 = lVar.q;
                        if (aVar4 == null) {
                            Intrinsics.l("lynxSharedPreferences");
                            throw null;
                        }
                        Object obj5 = aVar4.get();
                        obj5.getClass();
                        return new in.swiggy.android.imCart.listeners.j(yVar, kVar3, (SharedPreferences) obj5);
                    default:
                        in.swiggy.android.commonsui.utils.dls.j jVar3 = lVar.f78666l;
                        if (jVar3 != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar3, BusinessLine.Instamart, null, null, false, false, 1006);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                }
            }
        });
        K0(stackedDiscoveryAnimationCommand);
        if (!zA || !stackedDiscoveryWidgetEntity.getData().i() || ((Boolean) lazy.getF87262a()).booleanValue()) {
            this.U = true;
            P0();
        }
        final int i13 = 7;
        this.a2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.stackedDiscovery.viewmodels.i
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                CreativeAssetType creativeAssetType;
                CreativeLottieRepeatMode creativeLottieRepeatMode;
                in.swiggy.android.widget.stackedDiscovery.models.a aVar2;
                int i14 = i13;
                l lVar = this.b;
                switch (i14) {
                    case 0:
                        in.swiggy.android.commonsui.utils.dls.i iVar = lVar.f78667m;
                        if (iVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar, in.swiggy.dls.im.componentkit.a.im_ck_open_item_bg_color, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                    case 1:
                        StackedDiscoveryWidgetEntity stackedDiscoveryWidgetEntity2 = lVar.f78656a;
                        in.swiggy.android.tejas.im.stackedDiscovery.data.a aVarB = stackedDiscoveryWidgetEntity2.getData().b();
                        if (lVar.f78660f != BusinessLine.Instamart) {
                            return null;
                        }
                        String strA = aVarB != null ? aVarB.a() : null;
                        if (strA == null || StringsKt.T(strA)) {
                            return null;
                        }
                        in.swiggy.android.analytics.newrelic.b bVar = lVar.v;
                        if (bVar != null) {
                            return new in.swiggy.android.analytics.newrelic.c(bVar, "stacked_discovery_lottie", stackedDiscoveryWidgetEntity2.getWidgetId(), lVar.b, aVarB != null ? aVarB.a() : null);
                        }
                        Intrinsics.l("newrelicPerformanceUtils");
                        throw null;
                    case 2:
                        GridLayout gridLayoutE3 = lVar.f78656a.getData().e();
                        Object obj = lVar.R0().get();
                        obj.getClass();
                        return new in.swiggy.android.mxn.grid.nativemxn.c(gridLayoutE3, (in.swiggy.android.commons.utils.contextservice.c) obj);
                    case 3:
                        GridHeaderData gridHeaderDataC = lVar.L ? null : lVar.f78656a.getData().c();
                        Object obj2 = lVar.R0().get();
                        obj2.getClass();
                        return new in.swiggy.android.mxn.grid.nativemxn.b(gridHeaderDataC, (in.swiggy.android.commons.utils.contextservice.c) obj2);
                    case 4:
                        if (lVar.U0().q == null && lVar.U0().r == null) {
                            return null;
                        }
                        return new in.swiggy.android.mxn.f(lVar.U0().q, lVar.U0().r);
                    case 5:
                        return Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) lVar.R0().get())).b.d());
                    case 6:
                        in.swiggy.android.tejas.im.stackedDiscovery.data.a aVarB2 = lVar.f78656a.getData().b();
                        if (aVarB2 == null) {
                            return null;
                        }
                        MediaCreativeType mediaCreativeTypeB = aVarB2.b();
                        int i15 = mediaCreativeTypeB == null ? -1 : in.swiggy.android.mxn.instamart.b.f59748a[mediaCreativeTypeB.ordinal()];
                        if (i15 != 1) {
                            creativeAssetType = i15 != 2 ? CreativeAssetType.INVALID : CreativeAssetType.LOTTIE;
                        } else {
                            creativeAssetType = CreativeAssetType.IMAGE;
                        }
                        CreativeAssetType creativeAssetType2 = creativeAssetType;
                        String strA2 = aVarB2.a();
                        String str2 = "";
                        String str3 = strA2 == null ? "" : strA2;
                        LottieStyle lottieStyleC = aVarB2.c();
                        LottieRepeatMode repeatMode = lottieStyleC != null ? lottieStyleC.getRepeatMode() : null;
                        int i16 = repeatMode != null ? in.swiggy.android.mxn.instamart.b.b[repeatMode.ordinal()] : -1;
                        if (i16 != 1) {
                            creativeLottieRepeatMode = i16 != 2 ? CreativeLottieRepeatMode.LOTTE_REPEAT_MODE_INVALID : CreativeLottieRepeatMode.LOTTE_REPEAT_MODE_REVERSE;
                        } else {
                            creativeLottieRepeatMode = CreativeLottieRepeatMode.LOTTE_REPEAT_MODE_RESTART;
                        }
                        in.swiggy.dls.im.componentkit.items.j jVar2 = new in.swiggy.dls.im.componentkit.items.j(lottieStyleC != null ? lottieStyleC.getRepeatCount() : 0, creativeLottieRepeatMode);
                        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
                        in.swiggy.android.dls.imageloading.h hVar = (in.swiggy.android.dls.imageloading.h) lVar.A1.getF87262a();
                        in.swiggy.android.dls.imageloading.g gVar = (in.swiggy.android.dls.imageloading.g) lVar.C1.getF87262a();
                        try {
                            in.swiggy.android.commons.utils.gson.d dVarA = in.swiggy.android.tejas.commons.utils.a.a();
                            SharedPreferences sharedPreferences = lVar.o;
                            if (sharedPreferences == null) {
                                Intrinsics.l("sharedPreferences");
                                throw null;
                            }
                            aVar2 = (in.swiggy.android.widget.stackedDiscovery.models.a) dVarA.a(sharedPreferences.getString("backup_stacked_discovery_assets", "{\"alternateTopBgAssets\": {\"lottie\":\"https://instamart-media-assets.swiggy.com/swiggy/image/upload/InstamartAssets/Gradient%205.1.json\",\"image\":\"\"}}"), in.swiggy.android.widget.stackedDiscovery.models.a.class);
                            if (aVar2 == null) {
                                aVar2 = new in.swiggy.android.widget.stackedDiscovery.models.a();
                            }
                            in.swiggy.dls.im.componentkit.items.f fVar = aVar2.f78592a;
                            int i17 = k.f78655c[creativeAssetType2.ordinal()];
                            if (i17 == 1) {
                                str2 = fVar.f83825a;
                            } else if (i17 == 2) {
                                str2 = fVar.b;
                            }
                            return new in.swiggy.dls.im.componentkit.items.i(str3, creativeAssetType2, jVar2, hVar, gVar, str2, (in.swiggy.android.commonsui.utils.f) lVar.T1.getF87262a());
                        } catch (Exception unused) {
                            aVar2 = new in.swiggy.android.widget.stackedDiscovery.models.a();
                        }
                        break;
                    case 7:
                        IFeatureFlags iFeatureFlags = lVar.Z1;
                        if (iFeatureFlags == null) {
                            Intrinsics.l("featureFlag");
                            throw null;
                        }
                        String value = iFeatureFlags.getValue("im_pdp_ard_changes");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    case 8:
                        String str4 = lVar.b;
                        Object obj3 = lVar.R0().get();
                        obj3.getClass();
                        in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) obj3;
                        IFeatureFlags iFeatureFlags2 = lVar.Z1;
                        if (iFeatureFlags2 == null) {
                            Intrinsics.l("featureFlag");
                            throw null;
                        }
                        in.swiggy.android.instamart.repository.g gVar2 = lVar.u;
                        if (gVar2 != null) {
                            return Float.valueOf(androidx.transition.h.P(str4, cVar, iFeatureFlags2, gVar2, false));
                        }
                        Intrinsics.l("instamartSearchDataRepository");
                        throw null;
                    case 9:
                        IFeatureFlags iFeatureFlags3 = lVar.Z1;
                        if (iFeatureFlags3 != null) {
                            return Boolean.valueOf(!in.swiggy.android.feature.home.bookinghud.f.q(iFeatureFlags3).f69592a);
                        }
                        Intrinsics.l("featureFlag");
                        throw null;
                    case 10:
                        dagger.a aVar3 = lVar.n;
                        if (aVar3 == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        Object obj4 = aVar3.get();
                        obj4.getClass();
                        y yVar = (y) obj4;
                        in.swiggy.android.listingkit.interfaces.k kVar3 = lVar.f78662h;
                        dagger.a aVar4 = lVar.q;
                        if (aVar4 == null) {
                            Intrinsics.l("lynxSharedPreferences");
                            throw null;
                        }
                        Object obj5 = aVar4.get();
                        obj5.getClass();
                        return new in.swiggy.android.imCart.listeners.j(yVar, kVar3, (SharedPreferences) obj5);
                    default:
                        in.swiggy.android.commonsui.utils.dls.j jVar3 = lVar.f78666l;
                        if (jVar3 != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar3, BusinessLine.Instamart, null, null, false, false, 1006);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                }
            }
        });
        this.b2 = new LinkedHashSet();
        this.c2 = new LinkedHashSet();
        final int i14 = 8;
        this.d2 = LazyKt.lazy(new Function0(this) { // from class: in.swiggy.android.widget.stackedDiscovery.viewmodels.i
            public final /* synthetic */ l b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                CreativeAssetType creativeAssetType;
                CreativeLottieRepeatMode creativeLottieRepeatMode;
                in.swiggy.android.widget.stackedDiscovery.models.a aVar2;
                int i15 = i14;
                l lVar = this.b;
                switch (i15) {
                    case 0:
                        in.swiggy.android.commonsui.utils.dls.i iVar = lVar.f78667m;
                        if (iVar != null) {
                            return in.swiggy.android.commonsui.utils.dls.i.c(iVar, in.swiggy.dls.im.componentkit.a.im_ck_open_item_bg_color, false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 24);
                        }
                        Intrinsics.l("dlsImageLoader");
                        throw null;
                    case 1:
                        StackedDiscoveryWidgetEntity stackedDiscoveryWidgetEntity2 = lVar.f78656a;
                        in.swiggy.android.tejas.im.stackedDiscovery.data.a aVarB = stackedDiscoveryWidgetEntity2.getData().b();
                        if (lVar.f78660f != BusinessLine.Instamart) {
                            return null;
                        }
                        String strA = aVarB != null ? aVarB.a() : null;
                        if (strA == null || StringsKt.T(strA)) {
                            return null;
                        }
                        in.swiggy.android.analytics.newrelic.b bVar = lVar.v;
                        if (bVar != null) {
                            return new in.swiggy.android.analytics.newrelic.c(bVar, "stacked_discovery_lottie", stackedDiscoveryWidgetEntity2.getWidgetId(), lVar.b, aVarB != null ? aVarB.a() : null);
                        }
                        Intrinsics.l("newrelicPerformanceUtils");
                        throw null;
                    case 2:
                        GridLayout gridLayoutE3 = lVar.f78656a.getData().e();
                        Object obj = lVar.R0().get();
                        obj.getClass();
                        return new in.swiggy.android.mxn.grid.nativemxn.c(gridLayoutE3, (in.swiggy.android.commons.utils.contextservice.c) obj);
                    case 3:
                        GridHeaderData gridHeaderDataC = lVar.L ? null : lVar.f78656a.getData().c();
                        Object obj2 = lVar.R0().get();
                        obj2.getClass();
                        return new in.swiggy.android.mxn.grid.nativemxn.b(gridHeaderDataC, (in.swiggy.android.commons.utils.contextservice.c) obj2);
                    case 4:
                        if (lVar.U0().q == null && lVar.U0().r == null) {
                            return null;
                        }
                        return new in.swiggy.android.mxn.f(lVar.U0().q, lVar.U0().r);
                    case 5:
                        return Integer.valueOf(((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) lVar.R0().get())).b.d());
                    case 6:
                        in.swiggy.android.tejas.im.stackedDiscovery.data.a aVarB2 = lVar.f78656a.getData().b();
                        if (aVarB2 == null) {
                            return null;
                        }
                        MediaCreativeType mediaCreativeTypeB = aVarB2.b();
                        int i16 = mediaCreativeTypeB == null ? -1 : in.swiggy.android.mxn.instamart.b.f59748a[mediaCreativeTypeB.ordinal()];
                        if (i16 != 1) {
                            creativeAssetType = i16 != 2 ? CreativeAssetType.INVALID : CreativeAssetType.LOTTIE;
                        } else {
                            creativeAssetType = CreativeAssetType.IMAGE;
                        }
                        CreativeAssetType creativeAssetType2 = creativeAssetType;
                        String strA2 = aVarB2.a();
                        String str2 = "";
                        String str3 = strA2 == null ? "" : strA2;
                        LottieStyle lottieStyleC = aVarB2.c();
                        LottieRepeatMode repeatMode = lottieStyleC != null ? lottieStyleC.getRepeatMode() : null;
                        int i17 = repeatMode != null ? in.swiggy.android.mxn.instamart.b.b[repeatMode.ordinal()] : -1;
                        if (i17 != 1) {
                            creativeLottieRepeatMode = i17 != 2 ? CreativeLottieRepeatMode.LOTTE_REPEAT_MODE_INVALID : CreativeLottieRepeatMode.LOTTE_REPEAT_MODE_REVERSE;
                        } else {
                            creativeLottieRepeatMode = CreativeLottieRepeatMode.LOTTE_REPEAT_MODE_RESTART;
                        }
                        in.swiggy.dls.im.componentkit.items.j jVar2 = new in.swiggy.dls.im.componentkit.items.j(lottieStyleC != null ? lottieStyleC.getRepeatCount() : 0, creativeLottieRepeatMode);
                        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
                        in.swiggy.android.dls.imageloading.h hVar = (in.swiggy.android.dls.imageloading.h) lVar.A1.getF87262a();
                        in.swiggy.android.dls.imageloading.g gVar = (in.swiggy.android.dls.imageloading.g) lVar.C1.getF87262a();
                        try {
                            in.swiggy.android.commons.utils.gson.d dVarA = in.swiggy.android.tejas.commons.utils.a.a();
                            SharedPreferences sharedPreferences = lVar.o;
                            if (sharedPreferences == null) {
                                Intrinsics.l("sharedPreferences");
                                throw null;
                            }
                            aVar2 = (in.swiggy.android.widget.stackedDiscovery.models.a) dVarA.a(sharedPreferences.getString("backup_stacked_discovery_assets", "{\"alternateTopBgAssets\": {\"lottie\":\"https://instamart-media-assets.swiggy.com/swiggy/image/upload/InstamartAssets/Gradient%205.1.json\",\"image\":\"\"}}"), in.swiggy.android.widget.stackedDiscovery.models.a.class);
                            if (aVar2 == null) {
                                aVar2 = new in.swiggy.android.widget.stackedDiscovery.models.a();
                            }
                            in.swiggy.dls.im.componentkit.items.f fVar = aVar2.f78592a;
                            int i18 = k.f78655c[creativeAssetType2.ordinal()];
                            if (i18 == 1) {
                                str2 = fVar.f83825a;
                            } else if (i18 == 2) {
                                str2 = fVar.b;
                            }
                            return new in.swiggy.dls.im.componentkit.items.i(str3, creativeAssetType2, jVar2, hVar, gVar, str2, (in.swiggy.android.commonsui.utils.f) lVar.T1.getF87262a());
                        } catch (Exception unused) {
                            aVar2 = new in.swiggy.android.widget.stackedDiscovery.models.a();
                        }
                        break;
                    case 7:
                        IFeatureFlags iFeatureFlags = lVar.Z1;
                        if (iFeatureFlags == null) {
                            Intrinsics.l("featureFlag");
                            throw null;
                        }
                        String value = iFeatureFlags.getValue("im_pdp_ard_changes");
                        if (value == null) {
                            value = v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT;
                        }
                        return Boolean.valueOf(com.facebook.appevents.j.O(value, false));
                    case 8:
                        String str4 = lVar.b;
                        Object obj3 = lVar.R0().get();
                        obj3.getClass();
                        in.swiggy.android.commons.utils.contextservice.c cVar = (in.swiggy.android.commons.utils.contextservice.c) obj3;
                        IFeatureFlags iFeatureFlags2 = lVar.Z1;
                        if (iFeatureFlags2 == null) {
                            Intrinsics.l("featureFlag");
                            throw null;
                        }
                        in.swiggy.android.instamart.repository.g gVar2 = lVar.u;
                        if (gVar2 != null) {
                            return Float.valueOf(androidx.transition.h.P(str4, cVar, iFeatureFlags2, gVar2, false));
                        }
                        Intrinsics.l("instamartSearchDataRepository");
                        throw null;
                    case 9:
                        IFeatureFlags iFeatureFlags3 = lVar.Z1;
                        if (iFeatureFlags3 != null) {
                            return Boolean.valueOf(!in.swiggy.android.feature.home.bookinghud.f.q(iFeatureFlags3).f69592a);
                        }
                        Intrinsics.l("featureFlag");
                        throw null;
                    case 10:
                        dagger.a aVar3 = lVar.n;
                        if (aVar3 == null) {
                            Intrinsics.l("imCart");
                            throw null;
                        }
                        Object obj4 = aVar3.get();
                        obj4.getClass();
                        y yVar = (y) obj4;
                        in.swiggy.android.listingkit.interfaces.k kVar3 = lVar.f78662h;
                        dagger.a aVar4 = lVar.q;
                        if (aVar4 == null) {
                            Intrinsics.l("lynxSharedPreferences");
                            throw null;
                        }
                        Object obj5 = aVar4.get();
                        obj5.getClass();
                        return new in.swiggy.android.imCart.listeners.j(yVar, kVar3, (SharedPreferences) obj5);
                    default:
                        in.swiggy.android.commonsui.utils.dls.j jVar3 = lVar.f78666l;
                        if (jVar3 != null) {
                            return in.swiggy.android.commonsui.utils.dls.j.a(jVar3, BusinessLine.Instamart, null, null, false, false, 1006);
                        }
                        Intrinsics.l("dlsImageUrlBuilder");
                        throw null;
                }
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0107, code lost:
    
        if (a1(r16, "collection_items_null", r14, r12, 4) == r7) goto L57;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object F0(l lVar, int i2, List list, ContinuationImpl continuationImpl) throws Throwable {
        StackedDiscoveryViewModel$handleSuccessfulResponse$1 stackedDiscoveryViewModel$handleSuccessfulResponse$1;
        Iterator it;
        int i3;
        int i4;
        String itemId;
        String str;
        int i5;
        int i6;
        StackedDiscoveryItemEntity stackedDiscoveryItemEntity;
        in.swiggy.android.tejas.commons.instamart.grid.models.a collectionItems;
        Object next;
        StackedDiscoveryItemEntity stackedDiscoveryItemEntity2;
        if (continuationImpl instanceof StackedDiscoveryViewModel$handleSuccessfulResponse$1) {
            stackedDiscoveryViewModel$handleSuccessfulResponse$1 = (StackedDiscoveryViewModel$handleSuccessfulResponse$1) continuationImpl;
            int i7 = stackedDiscoveryViewModel$handleSuccessfulResponse$1.f78610h;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                stackedDiscoveryViewModel$handleSuccessfulResponse$1.f78610h = i7 - Integer.MIN_VALUE;
            } else {
                stackedDiscoveryViewModel$handleSuccessfulResponse$1 = new StackedDiscoveryViewModel$handleSuccessfulResponse$1(lVar, continuationImpl);
            }
        } else {
            stackedDiscoveryViewModel$handleSuccessfulResponse$1 = new StackedDiscoveryViewModel$handleSuccessfulResponse$1(lVar, continuationImpl);
        }
        Object obj = stackedDiscoveryViewModel$handleSuccessfulResponse$1.f78608f;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i8 = stackedDiscoveryViewModel$handleSuccessfulResponse$1.f78610h;
        int i9 = 0;
        if (i8 != 0) {
            if (i8 == 1) {
                i9 = stackedDiscoveryViewModel$handleSuccessfulResponse$1.f78605c;
                i6 = stackedDiscoveryViewModel$handleSuccessfulResponse$1.b;
                i5 = stackedDiscoveryViewModel$handleSuccessfulResponse$1.f78604a;
                str = stackedDiscoveryViewModel$handleSuccessfulResponse$1.f78607e;
                kotlin.l.b(obj);
                if (((j) obj) == null) {
                    stackedDiscoveryViewModel$handleSuccessfulResponse$1 = stackedDiscoveryViewModel$handleSuccessfulResponse$1;
                    i3 = i6;
                    i4 = i5;
                    itemId = str;
                    stackedDiscoveryViewModel$handleSuccessfulResponse$1.f78606d = null;
                    stackedDiscoveryViewModel$handleSuccessfulResponse$1.f78607e = null;
                    stackedDiscoveryViewModel$handleSuccessfulResponse$1.f78604a = i4;
                    stackedDiscoveryViewModel$handleSuccessfulResponse$1.b = i3;
                    stackedDiscoveryViewModel$handleSuccessfulResponse$1.f78605c = i9;
                    stackedDiscoveryViewModel$handleSuccessfulResponse$1.f78610h = 2;
                }
            } else if (i8 == 2) {
                kotlin.l.b(obj);
            } else {
                if (i8 != 3) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                int i10 = stackedDiscoveryViewModel$handleSuccessfulResponse$1.b;
                int i11 = stackedDiscoveryViewModel$handleSuccessfulResponse$1.f78604a;
                it = stackedDiscoveryViewModel$handleSuccessfulResponse$1.f78606d;
                kotlin.l.b(obj);
                i3 = i10;
                i4 = i11;
            }
            return Unit.f87273a;
        }
        kotlin.l.b(obj);
        it = list.iterator();
        i3 = 0;
        i4 = i2;
        while (it.hasNext()) {
            ListingCardEntity listingCardEntity = (ListingCardEntity) it.next();
            if (listingCardEntity instanceof StackedDiscoveryWidgetEntity) {
                List listD = lVar.f78656a.getData().d();
                itemId = (listD == null || (stackedDiscoveryItemEntity2 = (StackedDiscoveryItemEntity) CollectionsKt.W(i4, listD)) == null) ? null : stackedDiscoveryItemEntity2.getItemId();
                StackedDiscoveryWidgetEntity stackedDiscoveryWidgetEntity = (StackedDiscoveryWidgetEntity) listingCardEntity;
                List listD2 = stackedDiscoveryWidgetEntity.getData().d();
                if (listD2 != null) {
                    Iterator it2 = listD2.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!Intrinsics.e(((StackedDiscoveryItemEntity) next).getItemId(), itemId));
                    stackedDiscoveryItemEntity = (StackedDiscoveryItemEntity) next;
                } else {
                    stackedDiscoveryItemEntity = null;
                }
                if (stackedDiscoveryItemEntity == null || (collectionItems = stackedDiscoveryItemEntity.getCollectionItems()) == null) {
                    stackedDiscoveryViewModel$handleSuccessfulResponse$1.f78606d = null;
                    stackedDiscoveryViewModel$handleSuccessfulResponse$1.f78607e = null;
                    stackedDiscoveryViewModel$handleSuccessfulResponse$1.f78604a = i4;
                    stackedDiscoveryViewModel$handleSuccessfulResponse$1.b = i3;
                    stackedDiscoveryViewModel$handleSuccessfulResponse$1.f78605c = i9;
                    stackedDiscoveryViewModel$handleSuccessfulResponse$1.f78610h = 2;
                } else {
                    kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                    kotlinx.coroutines.android.d dVar = kotlinx.coroutines.internal.m.f88127a;
                    int i12 = i4;
                    StackedDiscoveryViewModel$handleSuccessfulResponse$2$1$1 stackedDiscoveryViewModel$handleSuccessfulResponse$2$1$1 = new StackedDiscoveryViewModel$handleSuccessfulResponse$2$1$1(stackedDiscoveryWidgetEntity, lVar, collectionItems, i12, stackedDiscoveryItemEntity, null);
                    stackedDiscoveryViewModel$handleSuccessfulResponse$1.f78606d = null;
                    stackedDiscoveryViewModel$handleSuccessfulResponse$1.f78607e = itemId;
                    stackedDiscoveryViewModel$handleSuccessfulResponse$1.f78604a = i12;
                    stackedDiscoveryViewModel$handleSuccessfulResponse$1.b = i3;
                    stackedDiscoveryViewModel$handleSuccessfulResponse$1.f78605c = 0;
                    stackedDiscoveryViewModel$handleSuccessfulResponse$1.f78610h = 1;
                    Object objD = kotlinx.coroutines.n.D(dVar, stackedDiscoveryViewModel$handleSuccessfulResponse$2$1$1, stackedDiscoveryViewModel$handleSuccessfulResponse$1);
                    if (objD != coroutineSingletons) {
                        i5 = i12;
                        obj = objD;
                        stackedDiscoveryViewModel$handleSuccessfulResponse$1 = stackedDiscoveryViewModel$handleSuccessfulResponse$1;
                        i6 = i3;
                        str = itemId;
                        if (((j) obj) == null) {
                            stackedDiscoveryViewModel$handleSuccessfulResponse$1 = stackedDiscoveryViewModel$handleSuccessfulResponse$1;
                            i3 = i6;
                            i4 = i5;
                            itemId = str;
                            stackedDiscoveryViewModel$handleSuccessfulResponse$1.f78606d = null;
                            stackedDiscoveryViewModel$handleSuccessfulResponse$1.f78607e = null;
                            stackedDiscoveryViewModel$handleSuccessfulResponse$1.f78604a = i4;
                            stackedDiscoveryViewModel$handleSuccessfulResponse$1.b = i3;
                            stackedDiscoveryViewModel$handleSuccessfulResponse$1.f78605c = i9;
                            stackedDiscoveryViewModel$handleSuccessfulResponse$1.f78610h = 2;
                        }
                        return Unit.f87273a;
                    }
                }
            } else {
                stackedDiscoveryViewModel$handleSuccessfulResponse$1.f78606d = it;
                stackedDiscoveryViewModel$handleSuccessfulResponse$1.f78604a = i4;
                stackedDiscoveryViewModel$handleSuccessfulResponse$1.b = i3;
                stackedDiscoveryViewModel$handleSuccessfulResponse$1.f78605c = 0;
                stackedDiscoveryViewModel$handleSuccessfulResponse$1.f78610h = 3;
                if (a1(lVar, "unexpected_card_type", null, stackedDiscoveryViewModel$handleSuccessfulResponse$1, 6) == coroutineSingletons) {
                }
            }
            return coroutineSingletons;
        }
        return Unit.f87273a;
    }

    public static int T0(List list) {
        Iterator it = list.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            if (((StackedDiscoveryItemEntity) it.next()).getCollectionItems() != null) {
                break;
            }
            i2++;
        }
        Integer numValueOf = Integer.valueOf(i2);
        if (i2 == -1) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    public static String V0(HashMap map) {
        String str;
        String str2 = map != null ? (String) map.get("tabId") : null;
        if (str2 == null || StringsKt.T(str2)) {
            return (map == null || (str = (String) map.get("searchString")) == null) ? "" : str;
        }
        if (map != null) {
            return (String) map.get("tabId");
        }
        return null;
    }

    public static /* synthetic */ Object a1(l lVar, String str, String str2, ContinuationImpl continuationImpl, int i2) {
        if ((i2 & 2) != 0) {
            str2 = null;
        }
        return lVar.Y0(str, str2, null, continuationImpl);
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void D(in.swiggy.android.commonsui.model.e eVar) {
        synchronized (this.J) {
            try {
                int iC = ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) R0().get())).b.c();
                if (!this.L || this.U || (!this.c1 && d1())) {
                    P0();
                } else if (this.c1 && eVar != null && eVar.b <= ((double) iC) * 0.92d) {
                    I0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void I0() {
        String str;
        if (!this.L || this.p0.b || d1()) {
            return;
        }
        in.swiggy.android.instamart.repository.g gVar = this.u;
        if (gVar == null) {
            Intrinsics.l("instamartSearchDataRepository");
            throw null;
        }
        in.swiggy.android.instamart.models.h hVar = gVar.f54076a;
        if (hVar != null && (str = hVar.f53999a) != null) {
            gVar.b.add(str);
        }
        K0(StackedDiscoveryAnimationCommand.PLAY);
    }

    public final void K0(StackedDiscoveryAnimationCommand stackedDiscoveryAnimationCommand) {
        if (this.L && !this.O) {
            ObservableField observableField = this.P;
            if (((in.swiggy.android.widget.stackedDiscovery.animation.g) observableField.b) == null) {
                StackedDiscoveryTabType stackedDiscoveryTabTypeF = this.f78656a.getData().f();
                stackedDiscoveryTabTypeF.getClass();
                in.swiggy.android.widget.stackedDiscovery.animation.g gVar = in.swiggy.android.widget.stackedDiscovery.animation.k.f78591a[stackedDiscoveryTabTypeF.ordinal()] == 1 ? new in.swiggy.android.widget.stackedDiscovery.animation.g() : null;
                if (gVar != null) {
                    gVar.f78580a = new in.swiggy.android.discovery.dagger.a(new WeakReference(this), 2);
                    observableField.f(gVar);
                }
            }
        }
        ObservableField observableField2 = this.W;
        observableField2.f(stackedDiscoveryAnimationCommand);
        observableField2.b();
    }

    public final void M0(int i2, StackedDiscoveryItemEntity stackedDiscoveryItemEntity) {
        LifecycleOwner lifecycleOwner;
        LifecycleCoroutineScope lifecycleScope;
        ObservableArrayList observableArrayList = this.Y;
        observableArrayList.clear();
        observableArrayList.add(new e(((Boolean) this.x1.getF87262a()).booleanValue()));
        ObservableBoolean observableBoolean = this.c0;
        observableBoolean.f(true);
        observableBoolean.b();
        b bVar = (b) this.Z.b;
        if (bVar != null) {
            bVar.n.f(true);
            bVar.o.f(false);
        }
        j jVar = (j) this.F.get(Integer.valueOf(i2));
        if (jVar != null) {
            m1(jVar.f78653c);
            observableArrayList.clear();
            observableArrayList.addAll(jVar.f78652a);
            observableBoolean.f(true);
            observableBoolean.b();
            i1(jVar.b);
            return;
        }
        WeakReference<LifecycleOwner> lifecycleOwner2 = getLifecycleOwner();
        if (lifecycleOwner2 == null || (lifecycleOwner = lifecycleOwner2.get()) == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) == null) {
            return;
        }
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        kotlinx.coroutines.n.w(lifecycleScope, kotlinx.coroutines.scheduling.d.f88225a, null, new StackedDiscoveryViewModel$fetchSelectedCategoryItems$2$1(this, stackedDiscoveryItemEntity, i2, null), 2);
    }

    public final void P0() {
        if (this.L) {
            K0(StackedDiscoveryAnimationCommand.APPLY_END_STATE);
            k1();
        } else {
            this.U = true;
            K0(StackedDiscoveryAnimationCommand.APPLY_END_STATE);
            k1();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List Q0(in.swiggy.android.tejas.commons.instamart.grid.models.a aVar, int i2, GridLayout gridLayout) {
        float left;
        float itemSpacing;
        int iE;
        boolean z;
        String str;
        boolean z2;
        String strF;
        Variation variation;
        String shortDescription;
        Map<String, String> extraData;
        ContainerStyle containerStyle;
        Padding containerPadding;
        ContainerStyle containerStyle2;
        Padding containerPadding2;
        ArrayList arrayList = new ArrayList();
        m1(gridLayout);
        in.swiggy.android.widget.instamart.item.kit.dependencies.a aVar2 = this.r;
        Dimension width = null;
        if (aVar2 == null) {
            Intrinsics.l("instamartDependenciesProvider");
            throw null;
        }
        in.swiggy.android.mxn.feature.floatingwidget.view.a aVar3 = aVar2.f74370a;
        if (aVar2 == null) {
            Intrinsics.l("instamartDependenciesProvider");
            throw null;
        }
        in.swiggy.android.widget.instamart.item.dependencies.a aVar4 = aVar2.b;
        ItemWidgetType itemWidgetTypeK = aVar.k();
        float right = 12.0f;
        float f2 = 8.0f;
        if (gridLayout == null || (containerStyle2 = gridLayout.getContainerStyle()) == null || (containerPadding2 = containerStyle2.getContainerPadding()) == null) {
            int i3 = k.b[itemWidgetTypeK.ordinal()];
            left = (i3 == 1 || i3 == 2) ? 12.0f : 8.0f;
        } else {
            left = containerPadding2.getLeft();
        }
        if (gridLayout == null || (containerStyle = gridLayout.getContainerStyle()) == null || (containerPadding = containerStyle.getContainerPadding()) == null) {
            int i4 = k.b[itemWidgetTypeK.ordinal()];
            if (i4 != 1 && i4 != 2) {
                right = 8.0f;
            }
        } else {
            right = containerPadding.getRight();
        }
        if (gridLayout != null) {
            itemSpacing = gridLayout.getItemSpacing();
        } else {
            int i5 = k.b[itemWidgetTypeK.ordinal()];
            if (i5 != 1 && i5 != 2) {
                f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            itemSpacing = f2;
        }
        this.e1.f(new in.swiggy.android.commonsui.rv.d(left, right, itemSpacing));
        AnalyticsData analyticsDataL = l();
        Map<String, String> extraData2 = analyticsDataL != null ? analyticsDataL.getExtraData() : null;
        ItemWidgetType itemWidgetTypeK2 = aVar.k();
        if (gridLayout == null) {
            iE = 445;
        } else {
            ItemStyle style = aVar.getStyle();
            if (style != null) {
                in.swiggy.swiggy.mxn_kit.common.d dVar = new in.swiggy.swiggy.mxn_kit.common.d(gridLayout, style.getWidth(), style.getHeight(), ((Number) this.d2.getF87262a()).floatValue(), 8);
                dagger.b bVar = this.x;
                if (bVar == null) {
                    Intrinsics.l("dimensionHelperMemberInjector");
                    throw null;
                }
                bVar.injectMembers(dVar);
                iE = dVar.e();
            } else {
                iE = 0;
            }
        }
        int i6 = this.f78657c + 1;
        StackedDiscoveryWidgetEntity stackedDiscoveryWidgetEntity = this.f78656a;
        String widgetId = stackedDiscoveryWidgetEntity.getWidgetId();
        AnalyticsData analyticsDataL2 = l();
        if (analyticsDataL2 != null && (extraData = analyticsDataL2.getExtraData()) != null) {
            extraData.get("requestId");
        }
        in.swiggy.address.formV2.ui.buildingPhoto.e eVar = new in.swiggy.address.formV2.ui.buildingPhoto.e(this, 16);
        in.swiggy.android.widget.menu.header.compose.a0 a0Var = new in.swiggy.android.widget.menu.header.compose.a0(this, 19);
        in.swiggy.android.imCart.listeners.k kVar = (in.swiggy.android.imCart.listeners.k) this.y1.getF87262a();
        int i7 = this.H;
        int i8 = this.I;
        GridItemOrdering gridItemOrdering = GridItemOrdering.ROW_WISE;
        ItemStyle style2 = aVar.getStyle();
        if (style2 != null) {
            width = style2.getWidth();
        }
        this.G = in.swiggy.android.mxn.feature.floatingwidget.view.a.b(aVar3, extraData2, itemWidgetTypeK2, iE, 0, i6, this.b, widgetId, eVar, a0Var, kVar, i7, i8, gridItemOrdering, this.f78663i, this.f78665k, aVar4, in.swiggy.android.instamart.utils.b.b(width, aVar.getItems().size()));
        in.swiggy.android.widget.instamart.item.kit.model.a aVar5 = new in.swiggy.android.widget.instamart.item.kit.model.a();
        List items = aVar.getItems();
        if ((items instanceof Collection) && items.isEmpty()) {
            z = false;
            break;
        }
        Iterator it = items.iterator();
        loop4: while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            List<Variation> variations = ((IMProductWithAnalytics) it.next()).getItem().getVariations();
            if (!(variations instanceof Collection) || !variations.isEmpty()) {
                Iterator<T> it2 = variations.iterator();
                while (it2.hasNext()) {
                    String quantityLeftText = ((Variation) it2.next()).getQuantityLeftText();
                    if (quantityLeftText != null && quantityLeftText.length() > 0) {
                        z = true;
                        break loop4;
                    }
                }
            }
        }
        aVar5.f74441f = z;
        Iterator it3 = aVar.getItems().iterator();
        while (true) {
            boolean zHasNext = it3.hasNext();
            str = this.b;
            if (!zHasNext) {
                break;
            }
            IMProductWithAnalytics iMProductWithAnalytics = (IMProductWithAnalytics) it3.next();
            aVar5.f74437a = androidx.camera.camera2.internal.l.o(aVar5.f74437a, iMProductWithAnalytics.getItem().getBrand());
            aVar5.f74438c = aVar5.f74438c || iMProductWithAnalytics.getItem().getInStock();
            String str2 = aVar5.f74439d;
            boolean zE = Intrinsics.e(str, "store-menu-search-instamart");
            String str3 = "";
            if (zE) {
                InstamartProduct item = iMProductWithAnalytics.getItem();
                if (!n0.A(item)) {
                    Iterator<T> it4 = item.getVariations().iterator();
                    do {
                        if (!it4.hasNext()) {
                            variation = item.getVariations().get(0);
                            break;
                        }
                        variation = (Variation) it4.next();
                    } while (!variation.isListingVariant());
                } else {
                    variation = null;
                }
                if (variation != null && (shortDescription = variation.getShortDescription()) != null) {
                    str3 = shortDescription;
                }
            }
            aVar5.f74439d = str2.concat(str3);
        }
        ObservableInt observableInt = new ObservableInt();
        int i9 = 0;
        for (Object obj : aVar.getItems()) {
            int i10 = i9 + 1;
            if (i9 < 0) {
                a0.p();
                throw width;
            }
            IMProductWithAnalytics iMProductWithAnalytics2 = (IMProductWithAnalytics) obj;
            f0 f0Var = this.G;
            if (f0Var != null) {
                in.swiggy.android.widget.instamart.item.kit.interfaces.a aVarJ = f0Var.j(i9, observableInt, this.f78660f, iMProductWithAnalytics2, aVar5);
                if (aVarJ instanceof in.swiggy.android.widget.instamart.item.kit.c) {
                    aVar5.f74440e = Math.max(aVar5.f74440e, ((in.swiggy.android.widget.instamart.item.kit.c) aVarJ).b());
                }
                arrayList.add(aVarJ);
            }
            i9 = i10;
        }
        h1(i2, arrayList);
        if (this.w != null) {
            BusinessLine businessLine = BusinessLine.Instamart;
            BusinessLine businessLine2 = this.f78660f;
            if (businessLine2 != businessLine || this.t != null) {
                List listD = stackedDiscoveryWidgetEntity.getData().d();
                StackedDiscoveryItemEntity stackedDiscoveryItemEntity = listD != null ? (StackedDiscoveryItemEntity) CollectionsKt.W(i2, listD) : width;
                dagger.a aVar6 = this.w;
                if (aVar6 == null) {
                    Intrinsics.l("instamartStackedWidgetFailureReporter");
                    throw width;
                }
                in.swiggy.android.listingkit.utils.i iVar = (in.swiggy.android.listingkit.utils.i) aVar6.get();
                String itemId = stackedDiscoveryItemEntity != 0 ? stackedDiscoveryItemEntity.getItemId() : width;
                String title = stackedDiscoveryItemEntity != 0 ? stackedDiscoveryItemEntity.getTitle() : width;
                String strV0 = Intrinsics.e(str, "store-menu-search-instamart") ? V0(this.f78664j) : width;
                int size = aVar.getItems().size();
                List items2 = aVar.getItems();
                if (!(items2 instanceof Collection) || !items2.isEmpty()) {
                    Iterator it5 = items2.iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            z2 = true;
                            break;
                        }
                        IMProductWithAnalytics iMProductWithAnalytics3 = (IMProductWithAnalytics) it5.next();
                        if (iMProductWithAnalytics3.getItem().isAvailable() && iMProductWithAnalytics3.getItem().getInStock()) {
                            z2 = false;
                            break;
                        }
                    }
                } else {
                    z2 = true;
                    break;
                }
                String widgetId2 = stackedDiscoveryWidgetEntity.getWidgetId();
                if (businessLine2 == BusinessLine.Instamart) {
                    Object obj2 = X0().get();
                    obj2.getClass();
                    strF = ((in.swiggy.android.instamart.repository.k) obj2).f(StoreType.PRIMARY);
                } else {
                    strF = width;
                }
                iVar.getClass();
                businessLine2.getClass();
                iVar.a("contextual_discovery_item_empty", itemId, title, strV0, size, z2, businessLine2, widgetId2, this.b, strF, this.c2, true);
            }
        }
        return CollectionsKt.E0(arrayList);
    }

    public final dagger.a R0() {
        dagger.a aVar = this.B;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("contextService");
        throw null;
    }

    public final in.swiggy.android.mxn.grid.nativemxn.c U0() {
        return (in.swiggy.android.mxn.grid.nativemxn.c) this.U1.getF87262a();
    }

    public final dagger.a X0() {
        dagger.a aVar = this.t;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("storeIdRepository");
        throw null;
    }

    public final Object Y0(String str, String str2, Integer num, ContinuationImpl continuationImpl) {
        BusinessLine businessLine;
        BusinessLine businessLine2;
        String strF;
        dagger.a aVar = this.w;
        if (aVar != null && ((businessLine2 = this.f78660f) != (businessLine = BusinessLine.Instamart) || this.t != null)) {
            if (aVar == null) {
                Intrinsics.l("instamartStackedWidgetFailureReporter");
                throw null;
            }
            in.swiggy.android.listingkit.utils.i iVar = (in.swiggy.android.listingkit.utils.i) aVar.get();
            String widgetId = this.f78656a.getWidgetId();
            if (businessLine2 == businessLine) {
                Object obj = X0().get();
                obj.getClass();
                strF = ((in.swiggy.android.instamart.repository.k) obj).f(StoreType.PRIMARY);
            } else {
                strF = null;
            }
            String strV0 = Intrinsics.e(this.b, "store-menu-search-instamart") ? V0(this.f78664j) : null;
            iVar.getClass();
            businessLine2.getClass();
            iVar.b("contextual_discovery_fetch_failed", widgetId, str2, this.b, strF, str, num, businessLine2, strV0);
        }
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        return kotlinx.coroutines.n.D(kotlinx.coroutines.internal.m.f88127a, new StackedDiscoveryViewModel$handleFailedResponse$2(this, null), continuationImpl);
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void a() {
        if (this.p0.b) {
            for (in.swiggy.android.mvvm.base.a aVar : this.Y) {
                in.swiggy.android.listingkit.interfaces.g gVar = aVar instanceof in.swiggy.android.listingkit.interfaces.g ? (in.swiggy.android.listingkit.interfaces.g) aVar : null;
                if (gVar != null) {
                    gVar.a();
                    gVar.e(100);
                }
            }
        }
        this.c1 = true;
    }

    @Override // in.swiggy.android.listingkit.interfaces.t
    public final void a0() {
        this.C0.n(true);
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void c() {
        if (this.p0.b) {
            for (in.swiggy.android.mvvm.base.a aVar : this.Y) {
                in.swiggy.android.listingkit.interfaces.g gVar = aVar instanceof in.swiggy.android.listingkit.interfaces.g ? (in.swiggy.android.listingkit.interfaces.g) aVar : null;
                if (gVar != null) {
                    gVar.c();
                    gVar.e(0);
                }
            }
        }
        this.c1 = false;
    }

    public final boolean d1() {
        return this.W.e() == StackedDiscoveryAnimationCommand.PLAY;
    }

    @Override // in.swiggy.android.listingkit.interfaces.g
    public final void e(int i2) {
        List list;
        if (this.p0.b) {
            for (in.swiggy.android.mvvm.base.a aVar : this.Y) {
                in.swiggy.android.listingkit.interfaces.g gVar = aVar instanceof in.swiggy.android.listingkit.interfaces.g ? (in.swiggy.android.listingkit.interfaces.g) aVar : null;
                if (gVar != null) {
                    gVar.e(i2);
                }
            }
        } else if (this.L) {
            dagger.a aVar2 = this.n;
            if (aVar2 == null) {
                Intrinsics.l("imCart");
                throw null;
            }
            e0 cart = ((y) aVar2.get()).getCart();
            c0 c0Var = cart instanceof c0 ? (c0) cart : null;
            if (c0Var != null && (list = c0Var.f52017a.b) != null && list.isEmpty() && i2 > 90 && !d1()) {
                I0();
            }
        }
        this.c1 = i2 > 0;
    }

    @Override // in.swiggy.android.imCart.listeners.n
    public final void f(boolean z) {
        for (Map.Entry entry : this.F.entrySet()) {
            dagger.a aVar = this.p;
            if (aVar == null) {
                Intrinsics.l("maxSaverStateUpdateHandler");
                throw null;
            }
            in.swiggy.android.imCart.listeners.l lVar = (in.swiggy.android.imCart.listeners.l) aVar.get();
            List list = ((j) entry.getValue()).f78652a;
            lVar.getClass();
            in.swiggy.android.imCart.listeners.l.a(list, z);
        }
    }

    public final void f1(boolean z) {
        ObservableBoolean observableBoolean;
        b bVar = (b) this.Z.e();
        if (bVar == null || (observableBoolean = bVar.p) == null) {
            return;
        }
        observableBoolean.f(z);
    }

    public final void h1(int i2, List list) {
        LinkedHashSet linkedHashSet = this.b2;
        if (((Boolean) this.a2.getF87262a()).booleanValue()) {
            in.swiggy.android.commonsui.lifecycle.a aVar = this.E;
            if (!(aVar != null ? aVar.f32296a : true) || linkedHashSet.contains(Integer.valueOf(i2))) {
                return;
            }
        }
        if (((Boolean) this.a2.getF87262a()).booleanValue()) {
            linkedHashSet.add(Integer.valueOf(i2));
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) it.next();
            in.swiggy.android.widget.instamart.item.kit.interfaces.a aVar3 = aVar2 instanceof in.swiggy.android.widget.instamart.item.kit.interfaces.a ? (in.swiggy.android.widget.instamart.item.kit.interfaces.a) aVar2 : null;
            if (aVar3 != null) {
                aVar3.q();
            }
        }
    }

    public final void i1(CTA cta) {
        if (cta == null) {
            f1(true);
            return;
        }
        ObservableField observableField = this.Z;
        in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) observableField.b;
        if (aVar != null) {
            ((b) aVar).R3(cta);
        } else {
            b bVar = new b(cta, this.f78660f, this.f78661g, this.f78663i);
            dagger.b bVar2 = this.A;
            if (bVar2 == null) {
                Intrinsics.l("itemDiscoveryFooterMemberInjector");
                throw null;
            }
            bVar2.injectMembers(bVar);
            bVar.init();
            observableField.f(bVar);
        }
        f1(!this.p0.b);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x01cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:13:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:58:0x0198  */
    /* JADX WARN: Code duplicated, block: B:60:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:93:0x0249  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // in.swiggy.android.mvvm.base.a
    public final void init() throws Throwable {
        StackedDiscoveryWidgetEntity stackedDiscoveryWidgetEntity;
        Throwable th;
        boolean z;
        String str;
        List listD;
        Integer numValueOf;
        int i2;
        StackedDiscoveryItemEntity stackedDiscoveryItemEntity;
        in.swiggy.android.mvvm.base.a fVar;
        in.swiggy.android.mvvm.base.a nVar;
        dagger.b bVar;
        in.swiggy.android.tejas.commons.instamart.grid.models.a collectionItems;
        StackedDiscoveryWidgetEntity stackedDiscoveryWidgetEntity2 = this.f78656a;
        in.swiggy.android.tejas.im.stackedDiscovery.data.b data = stackedDiscoveryWidgetEntity2.getData();
        ObservableField observableField = this.X;
        Object obj = observableField.b;
        boolean z2 = this.L;
        int i3 = 1;
        if (obj != null || (listD = data.d()) == null) {
            stackedDiscoveryWidgetEntity = stackedDiscoveryWidgetEntity2;
            th = null;
        } else {
            ArrayList arrayList = new ArrayList();
            Lazy lazy = this.X1;
            h hVar = new h(arrayList, this.K, new in.swiggy.android.instamart_widgets_kit.utils.a((in.swiggy.android.instamart_widgets_kit.utils.b) lazy.getF87262a()), this.E, !z2);
            in.swiggy.android.widget.dish.compose.factory.j jVar = new in.swiggy.android.widget.dish.compose.factory.j(this, listD, hVar);
            ObservableInt observableInt = hVar.f78646i;
            hVar.J3(observableInt, jVar);
            dagger.b bVar2 = this.z;
            if (bVar2 == null) {
                Intrinsics.l("stackedDiscoveryTabsGridMemberInjector");
                throw null;
            }
            bVar2.injectMembers(hVar);
            StackedDiscoveryTabType stackedDiscoveryTabTypeF = stackedDiscoveryWidgetEntity2.getData().f();
            List listD2 = stackedDiscoveryWidgetEntity2.getData().d();
            in.swiggy.android.mvvm.services.k kVar = this.f78659e;
            if (listD2 != null) {
                int size = listD2.size();
                if (stackedDiscoveryTabTypeF == StackedDiscoveryTabType.TAB_STYLE_IMAGE_ABOVE_TEXT) {
                    numValueOf = Integer.valueOf(r.d((((((((Number) this.g1.getF87262a()).intValue() - U0().b) - U0().f59439d) - kVar.n(((in.swiggy.android.instamart_widgets_kit.utils.b) lazy.getF87262a()).b.intValue())) - kVar.n(((in.swiggy.android.instamart_widgets_kit.utils.b) lazy.getF87262a()).f55053a.intValue())) - ((size - 1) * kVar.n(((in.swiggy.android.instamart_widgets_kit.utils.b) lazy.getF87262a()).f55054c.intValue()))) / size, kVar.n(in.swiggy.android.commonsui.ui.g.dimen_71dp), kVar.n(in.swiggy.android.commonsui.ui.g.dimen_101dp)));
                } else {
                    numValueOf = null;
                }
            } else {
                numValueOf = null;
            }
            int i4 = 0;
            for (Object obj2 : listD) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    a0.p();
                    throw null;
                }
                StackedDiscoveryItemEntity stackedDiscoveryItemEntity2 = (StackedDiscoveryItemEntity) obj2;
                int i6 = k.f78654a[stackedDiscoveryWidgetEntity2.getData().f().ordinal()];
                ObservableInt observableInt2 = hVar.f78646i;
                if (i6 != i3) {
                    if (i6 == 2) {
                        i2 = i4;
                        stackedDiscoveryItemEntity = stackedDiscoveryItemEntity2;
                        String title = stackedDiscoveryItemEntity.getTitle();
                        if (title == null) {
                            title = "";
                        }
                        String assetId = stackedDiscoveryItemEntity.getAssetId();
                        fVar = new m(title, assetId == null ? "" : assetId, observableInt2, i2, this.f78660f, p1(i2, stackedDiscoveryItemEntity), numValueOf != null ? numValueOf.intValue() : kVar.n(in.swiggy.android.commonsui.ui.g.dimen_71dp));
                    } else {
                        if (i6 != 3) {
                            androidx.work.impl.model.p.j();
                            return;
                        }
                        String title2 = stackedDiscoveryItemEntity2.getTitle();
                        if (title2 == null) {
                            title2 = "";
                        }
                        String assetId2 = stackedDiscoveryItemEntity2.getAssetId();
                        if (assetId2 == null) {
                            assetId2 = "";
                        }
                        stackedDiscoveryWidgetEntity2 = stackedDiscoveryWidgetEntity2;
                        int i7 = i4;
                        stackedDiscoveryItemEntity = stackedDiscoveryItemEntity2;
                        nVar = new n(title2, assetId2, observableInt2, i7, this.f78660f, p1(i4, stackedDiscoveryItemEntity2));
                        i2 = i7;
                    }
                    bVar = this.y;
                    if (bVar != null) {
                        Intrinsics.l("stackedDiscoveryItemMemberInjector");
                        throw null;
                    }
                    bVar.injectMembers(nVar);
                    nVar.init();
                    arrayList.add(nVar);
                    collectionItems = stackedDiscoveryItemEntity.getCollectionItems();
                    if (collectionItems != null) {
                        this.F.put(Integer.valueOf(i2), new j(Q0(collectionItems, i2, stackedDiscoveryWidgetEntity2.getData().e()), stackedDiscoveryItemEntity.getCta(), stackedDiscoveryWidgetEntity2.getData().e()));
                    }
                    i4 = i5;
                    stackedDiscoveryWidgetEntity2 = stackedDiscoveryWidgetEntity2;
                    i3 = 1;
                } else {
                    i2 = i4;
                    stackedDiscoveryItemEntity = stackedDiscoveryItemEntity2;
                    String title3 = stackedDiscoveryItemEntity.getTitle();
                    if (title3 == null) {
                        title3 = "";
                    }
                    String assetId3 = stackedDiscoveryItemEntity.getAssetId();
                    fVar = new f(title3, assetId3 == null ? "" : assetId3, observableInt2, i2, this.f78660f, p1(i2, stackedDiscoveryItemEntity));
                }
                nVar = fVar;
                bVar = this.y;
                if (bVar != null) {
                    Intrinsics.l("stackedDiscoveryItemMemberInjector");
                    throw null;
                }
                bVar.injectMembers(nVar);
                nVar.init();
                arrayList.add(nVar);
                collectionItems = stackedDiscoveryItemEntity.getCollectionItems();
                if (collectionItems != null) {
                    this.F.put(Integer.valueOf(i2), new j(Q0(collectionItems, i2, stackedDiscoveryWidgetEntity2.getData().e()), stackedDiscoveryItemEntity.getCta(), stackedDiscoveryWidgetEntity2.getData().e()));
                }
                i4 = i5;
                stackedDiscoveryWidgetEntity2 = stackedDiscoveryWidgetEntity2;
                i3 = 1;
            }
            stackedDiscoveryWidgetEntity = stackedDiscoveryWidgetEntity2;
            th = null;
            observableField.f(hVar);
            observableInt.f(T0(listD));
            hVar.init();
        }
        if (z2) {
            if (!stackedDiscoveryWidgetEntity.getData().i() || ((Boolean) this.p1.getF87262a()).booleanValue()) {
                z = true;
            } else {
                in.swiggy.android.instamart.repository.g gVar = this.u;
                if (gVar == null) {
                    Intrinsics.l("instamartSearchDataRepository");
                    throw th;
                }
                in.swiggy.android.instamart.models.h hVar2 = gVar.f54076a;
                if (((hVar2 == null || (str = hVar2.f53999a) == null) ? false : gVar.b.contains(str)) || d1() || this.c1) {
                    z = true;
                } else {
                    z = false;
                }
            }
            this.U = z;
            K0(StackedDiscoveryAnimationCommand.IDLE);
            if (this.U) {
                P0();
            }
        } else {
            this.U = true;
            k1();
        }
        l1();
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final in.swiggy.android.analytics.interfaces.a k() {
        return this.f78658d;
    }

    public final void k1() {
        ObservableBoolean observableBoolean = this.p0;
        if (observableBoolean.b) {
            return;
        }
        observableBoolean.f(true);
        h hVar = (h) this.X.b;
        if (hVar != null) {
            if (this.N) {
                boolean z = !this.U;
                if (hVar.f78642e.b()) {
                    hVar.p.f(z);
                    kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(hVar), null, null, new StackedDiscoveryTabsGridViewModel$playItemAnimation$1(hVar, z, null), 3);
                }
            }
            j jVar = (j) this.F.get(Integer.valueOf(hVar.f78646i.b));
            f1((jVar != null ? jVar.b : null) == null);
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.a
    public final AnalyticsData l() {
        Map<String, String> extraData;
        ArrayList arrayList;
        StackedDiscoveryWidgetEntity stackedDiscoveryWidgetEntity = this.f78656a;
        AnalyticsData analyticsDataA = stackedDiscoveryWidgetEntity.getData().a();
        LinkedHashMap linkedHashMap = null;
        if (analyticsDataA == null) {
            return null;
        }
        Integer numValueOf = Integer.valueOf(this.f78657c + 1);
        AnalyticsData analyticsDataA2 = stackedDiscoveryWidgetEntity.getData().a();
        if (analyticsDataA2 != null && (extraData = analyticsDataA2.getExtraData()) != null) {
            linkedHashMap = new LinkedHashMap(extraData);
            linkedHashMap.put("bl", "IM");
            Object obj = X0().get();
            obj.getClass();
            String strF = ((in.swiggy.android.instamart.repository.k) obj).f(StoreType.PRIMARY);
            if (strF == null) {
                strF = "-";
            }
            linkedHashMap.put("storeId", strF);
            Function0 function0 = this.f78663i;
            if (function0 != null && (arrayList = (ArrayList) function0.invoke()) != null) {
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
                linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(arrayList));
            }
        }
        return AnalyticsData.copy$default(analyticsDataA, null, null, null, null, null, numValueOf, null, linkedHashMap, 95, null);
    }

    public final void l1() {
        StackedDiscoveryItemEntity stackedDiscoveryItemEntity;
        h hVar = (h) this.X.b;
        if (hVar != null) {
            int i2 = hVar.f78646i.b;
            List listD = this.f78656a.getData().d();
            if (listD == null || (stackedDiscoveryItemEntity = (StackedDiscoveryItemEntity) CollectionsKt.W(i2, listD)) == null) {
                return;
            }
            M0(i2, stackedDiscoveryItemEntity);
        }
    }

    public final void m1(GridLayout gridLayout) {
        this.H = gridLayout != null ? gridLayout.getRows() : 0;
        this.I = gridLayout != null ? gridLayout.getColumns() : 0;
    }

    @Override // in.swiggy.android.listingkit.interfaces.a, in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        if (!((Boolean) this.a2.getF87262a()).booleanValue()) {
            super.n();
            return;
        }
        in.swiggy.android.commonsui.lifecycle.a aVar = this.E;
        if ((aVar != null ? aVar.f32296a : true) && !this.e2) {
            this.e2 = true;
            super.n();
        }
        List listD = this.f78656a.getData().d();
        HashMap map = this.F;
        if (listD != null) {
            int iT0 = T0(listD);
            if (((Boolean) this.a2.getF87262a()).booleanValue()) {
                j jVar = (j) map.get(Integer.valueOf(iT0));
                if ((jVar != null ? jVar.f78652a : null) != null) {
                    in.swiggy.android.commonsui.lifecycle.a aVar2 = this.E;
                    if (!(aVar2 != null ? aVar2.f32296a : true) || this.b2.contains(Integer.valueOf(iT0))) {
                        return;
                    }
                    j jVar2 = (j) map.get(Integer.valueOf(iT0));
                    List list = jVar2 != null ? jVar2.f78652a : null;
                    if (list == null) {
                        list = EmptyList.f87280a;
                    }
                    h1(iT0, list);
                }
            }
        }
    }

    @Override // in.swiggy.android.imCart.listeners.b
    public final void n1(in.swiggy.android.imCart.operations.i iVar) {
        iVar.getClass();
        Iterator it = this.F.entrySet().iterator();
        while (it.hasNext()) {
            for (in.swiggy.android.mvvm.base.a aVar : ((j) ((Map.Entry) it.next()).getValue()).f78652a) {
                if (aVar instanceof in.swiggy.android.imCart.listeners.b) {
                    ((in.swiggy.android.imCart.listeners.b) aVar).n1(iVar);
                }
            }
        }
    }

    @Override // in.swiggy.android.mvvm.lifecycle.a, in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        this.O = true;
        ObservableField observableField = this.P;
        in.swiggy.android.widget.stackedDiscovery.animation.g gVar = (in.swiggy.android.widget.stackedDiscovery.animation.g) observableField.e();
        if (gVar != null) {
            gVar.f78580a = new in.swiggy.android.widget.stackedDiscovery.utils.b(1);
            gVar.d();
        }
        observableField.f(null);
        super.onRelease();
    }

    public final AnalyticsData p1(int i2, StackedDiscoveryItemEntity stackedDiscoveryItemEntity) {
        ArrayList arrayList;
        Map<String, String> extraData;
        int i3 = i2 + 1;
        Pair pair = new Pair("bl", "IM");
        Object obj = X0().get();
        obj.getClass();
        String strF = ((in.swiggy.android.instamart.repository.k) obj).f(StoreType.PRIMARY);
        if (strF == null) {
            strF = "-";
        }
        Pair pair2 = new Pair("storeId", strF);
        String title = stackedDiscoveryItemEntity.getTitle();
        LinkedHashMap linkedHashMapI = p0.i(pair, pair2, new Pair("tabVal", title != null ? title : "-"), new Pair(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_ITEM_POS, String.valueOf(i3)));
        AnalyticsData analyticsData = stackedDiscoveryItemEntity.getAnalyticsData();
        if (analyticsData != null && (extraData = analyticsData.getExtraData()) != null) {
            linkedHashMapI.putAll(extraData);
        }
        Function0 function0 = this.f78663i;
        if (function0 != null && (arrayList = (ArrayList) function0.invoke()) != null) {
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
            linkedHashMapI.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(arrayList));
        }
        AnalyticsData analyticsData2 = stackedDiscoveryItemEntity.getAnalyticsData();
        if (analyticsData2 != null) {
            return new AnalyticsData(analyticsData2.getScreenName(), analyticsData2.getValue(), analyticsData2.getContext(), analyticsData2.getImpressionObjectName(), analyticsData2.getClickObjectName(), Integer.valueOf(i3), analyticsData2.getAttributionContext(), linkedHashMapI);
        }
        return null;
    }

    @Override // in.swiggy.android.listingkit.interfaces.w
    public final void w1() {
        n();
        h hVar = (h) this.X.b;
        if (hVar != null) {
            hVar.w1();
        }
    }

    @Override // in.swiggy.android.listingkit.interfaces.t
    public final void z0() {
        this.C0.n(false);
    }
}
