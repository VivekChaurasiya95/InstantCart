package in.swiggy.android.menupage.viewmodel;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.util.DisplayMetrics;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.recyclerview.widget.i1;
import com.appsflyer.AFInAppEventParameterName;
import com.appsflyer.AFInAppEventType;
import com.google.android.gms.maps.model.LatLng;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.newrelic.agent.android.instrumentation.JSONArrayInstrumentation;
import com.payu.threedsbase.constants.APIConstants;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commons.utils.e0;
import in.swiggy.android.compose.screen.host.o6;
import in.swiggy.android.dagger.w1;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.discovery.usecases.x0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.feature.menuprogressbar.MenuProgressBarState;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.instamart.discovery.landing.compose.screen.r1;
import in.swiggy.android.lottieloader.ScreenName;
import in.swiggy.android.menu.header.h0;
import in.swiggy.android.menu.header.l0;
import in.swiggy.android.menucommons.datamodel.f1;
import in.swiggy.android.menucommons.datamodel.h1;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.PopupInfo;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.menu.header.model.FasterOutletBanner;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.OrderabilityCommunication;
import in.swiggy.android.tejas.commons.feature.menu.orderability.model.TextMessage;
import in.swiggy.android.tejas.commons.gradient.LinearGradientWithOrientation;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridSimilarRestaurantSection;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.FastestOutletViewType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.ExpectationNotifier;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.GroupUserType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.IconData;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MenuOfferNudge;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MovComputationType;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantAvailability;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantBackgroundOverlay;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantBundle;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.RestaurantSla;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import in.swiggy.android.tejas.feature.menu.PostableMenuRequest;
import in.swiggy.android.tejas.oldapi.models.cart.m0;
import in.swiggy.swiggylytics.core.utils.BoundedSchedulers;
import io.reactivex.BackpressureStrategy;
import io.reactivex.internal.operators.flowable.n0;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Timer;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.p0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.random.Random;
import kotlin.text.StringsKt;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes6.dex */
public final class s extends in.swiggy.android.mvvm.viewmodels.e implements in.swiggy.android.repositories.cart.interfaces.a {
    public static final /* synthetic */ int Y4 = 0;
    public in.swiggy.android.repositories.interfaces.b A0;
    public in.swiggy.android.tejas.feature.menu.usecase.impl.a A1;
    public List A2;
    public Integer A3;
    public final ObservableBoolean A4;
    public final ObservableBoolean B2;
    public final Lazy B3;
    public final ObservableBoolean B4;
    public in.swiggy.android.discovery.timetracker.a C0;
    public in.swiggy.android.discovery.backToTop.c C1;
    public final ObservableBoolean C2;
    public final Lazy C3;
    public final Lazy C4;
    public final ObservableBoolean D2;
    public boolean D3;
    public final f D4;
    public final ObservableBoolean E2;
    public String E3;
    public final f E4;
    public final in.swiggy.android.menupage.service.b F;
    public final ObservableBoolean F2;
    public FasterOutletBanner F3;
    public f F4;
    public final com.google.android.play.core.integrity.d G;
    public final ObservableInt G2;
    public boolean G3;
    public final i G4;
    public final in.swiggy.android.tejas.feature.relevance.b H;
    public final ObservableInt H2;
    public long H3;
    public final v H4;
    public final in.swiggy.grouporder.data.usecase.b I;
    public final ObservableInt I2;
    public u1 I3;
    public final i I4;
    public final in.swiggy.grouporder.data.usecase.a J;
    public final ObservableInt J2;
    public LambdaSubscriber J3;
    public final Lazy J4;
    public final in.swiggy.grouporder.data.usecase.a K;
    public final ObservableBoolean K2;
    public boolean K3;
    public final Lazy K4;
    public final in.swiggy.grouporder.m L;
    public final in.swiggy.guidedshopping.utils.b L2;
    public boolean L3;
    public final z L4;
    public final in.swiggy.grouporder.a M;
    public final ObservableBoolean M2;
    public Restaurant M3;
    public final d M4;
    public final in.swiggy.android.repositories.interfaces.a N;
    public boolean N2;
    public String N3;
    public final Lazy N4;
    public final FlowContext O;
    public final ObservableBoolean O2;
    public String O3;
    public final Lazy O4;
    public final in.swiggy.android.mvvm.e P;
    public in.swiggy.android.menu.header.j P2;
    public final ObservableField P3;
    public final Lazy P4;
    public final com.airbnb.lottie.network.f Q;
    public final ObservableBoolean Q2;
    public final ObservableInt Q3;
    public final in.swiggy.android.menupage.factories.d Q4;
    public final in.swiggy.android.menupage.usecase.d R;
    public boolean R2;
    public final ObservableField R3;
    public final in.swiggy.android.viewmodelfactoryutils.error.l R4;
    public final ICartServiceProvider S;
    public final ObservableBoolean S2;
    public final ObservableField S3;
    public final g S4;
    public in.swiggy.android.tejas.feature.menu.swiggydirect.usecase.a T;
    public final ObservableField T1;
    public final ObservableBoolean T2;
    public final ObservableBoolean T3;
    public final Lazy T4;
    public in.swiggy.android.commonsui.utils.dls.j U;
    public boolean U1;
    public final ObservableField U2;
    public boolean U3;
    public LatLng U4;
    public io.reactivex.internal.disposables.a V;
    public boolean V1;
    public boolean V2;
    public boolean V3;
    public final f V4;
    public in.swiggy.android.cappingsdk.b W;
    public in.swiggy.android.widget.restaurant.commons.services.i W1;
    public final Lazy W2;
    public final Lazy W3;
    public final f W4;
    public dagger.android.b X;
    public in.swiggy.android.dish.impl.c X1;
    public o X2;
    public boolean X3;
    public final i X4;
    public in.swiggy.koordinates.compass.core.b Y;
    public SharedPreferences Y1;
    public final i Y2;
    public final Lazy Y3;
    public h1 Z;
    public in.swiggy.android.menu.impl.a Z1;
    public final Lazy Z2;
    public final Lazy Z3;
    public in.swiggy.android.dish.impl.a a2;
    public final Lazy a3;
    public GridEntity a4;
    public dagger.b b2;
    public final Lazy b3;
    public Boolean b4;
    public ICartService c0;
    public in.swiggy.android.dish.browsability.a c1;
    public dagger.b c2;
    public final Lazy c3;
    public int c4;
    public io.reactivex.processors.b d2;
    public final Lazy d3;
    public int d4;
    public IFeatureFlags e1;
    public in.swiggy.android.discovery.shimmercomms.d e2;
    public int e3;
    public boolean e4;
    public in.swiggy.grouporder.analytics.a f2;
    public final Lazy f3;
    public final Lazy f4;
    public in.swiggy.android.tejas.feature.menu.usecase.interfaces.a g1;
    public c0 g2;
    public String[] g3;
    public final o g4;
    public in.swiggy.android.apputils.usecase.a h2;
    public final io.reactivex.s h3;
    public final ObservableBoolean h4;
    public dagger.a i2;
    public final io.reactivex.android.schedulers.e i3;
    public final ObservableBoolean i4;
    public dagger.a j2;
    public final MutableLiveData j3;
    public boolean j4;
    public dagger.a k2;
    public final MutableLiveData k3;
    public final ObservableArrayList k4;
    public dagger.a l2;
    public final MutableLiveData l3;
    public String l4;
    public FilterUiType m2;
    public String m3;
    public final in.swiggy.android.listingkit.c m4;
    public dagger.a n2;
    public final ObservableBoolean n3;
    public final Lazy n4;
    public dagger.a o2;
    public String o3;
    public final in.swiggy.android.mxn.grid.helpers.f o4;
    public in.swiggy.android.mxn.feature.menu.a p0;
    public dagger.a p1;
    public in.swiggy.android.commons.utils.a p2;
    public String p3;
    public final ObservableBoolean p4;
    public dagger.a q2;
    public String q3;
    public final ObservableBoolean q4;
    public in.swiggy.android.menupage.utils.cart.e r2;
    public String r3;
    public final ObservableField r4;
    public final Lazy s2;
    public boolean s3;
    public final ObservableBoolean s4;
    public final Lazy t2;
    public boolean t3;
    public int t4;
    public final LinkedHashMap u2;
    public String u3;
    public final ObservableBoolean u4;
    public Timer v2;
    public boolean v3;
    public final ObservableInt v4;
    public boolean w2;
    public boolean w3;
    public float w4;
    public in.swiggy.android.menupage.prefetch.b x1;
    public final String x2;
    public boolean x3;
    public boolean x4;
    public in.swiggy.android.services.appdebuglogs.c y1;
    public final ObservableField y2;
    public boolean y3;
    public final ObservableBoolean y4;
    public final String z2;
    public final in.swiggy.android.logging.listing.a z3;
    public String z4;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r0v3, types: [in.swiggy.android.menupage.viewmodel.g] */
    public s(in.swiggy.android.cartkit.interfaces.b bVar, in.swiggy.android.menupage.service.b bVar2, com.google.android.play.core.integrity.d dVar, in.swiggy.android.tejas.feature.relevance.b bVar3, in.swiggy.grouporder.data.usecase.b bVar4, in.swiggy.grouporder.data.usecase.a aVar, in.swiggy.grouporder.data.usecase.a aVar2, in.swiggy.grouporder.m mVar, in.swiggy.grouporder.a aVar3, in.swiggy.android.repositories.interfaces.a aVar4, FlowContext flowContext, in.swiggy.android.mvvm.e eVar, in.swiggy.android.mvvm.e eVar2, com.airbnb.lottie.network.f fVar, in.swiggy.android.commons.utils.a aVar5, in.swiggy.android.menupage.usecase.d dVar2, ICartServiceProvider iCartServiceProvider) {
        bVar.getClass();
        bVar2.getClass();
        bVar3.getClass();
        bVar4.getClass();
        mVar.getClass();
        aVar3.getClass();
        aVar4.getClass();
        eVar.getClass();
        eVar2.getClass();
        aVar5.getClass();
        iCartServiceProvider.getClass();
        in.swiggy.android.dependencyconfig.d dVar3 = (in.swiggy.android.dependencyconfig.d) aVar5;
        super(bVar, bVar2, bVar3, eVar2, dVar3.a(), iCartServiceProvider);
        this.F = bVar2;
        this.G = dVar;
        this.H = bVar3;
        this.I = bVar4;
        this.J = aVar;
        this.K = aVar2;
        this.L = mVar;
        this.M = aVar3;
        this.N = aVar4;
        this.O = flowContext;
        this.P = eVar;
        this.Q = fVar;
        this.R = dVar2;
        this.S = iCartServiceProvider;
        Boolean bool = Boolean.FALSE;
        this.T1 = new ObservableField(bool);
        int i2 = 7;
        this.s2 = LazyKt.lazy(new l(this, i2));
        this.t2 = LazyKt.lazy(new i(this, 9));
        this.u2 = new LinkedHashMap();
        this.x2 = "menu";
        this.y2 = new ObservableField();
        this.z2 = "https://payments.swiggy.com/connect";
        this.A2 = EmptyList.f87280a;
        int i3 = 0;
        this.B2 = new ObservableBoolean(false);
        this.C2 = new ObservableBoolean(false);
        this.D2 = new ObservableBoolean(false);
        this.E2 = new ObservableBoolean(false);
        this.F2 = new ObservableBoolean(false);
        this.G2 = new ObservableInt(140);
        this.H2 = new ObservableInt(224);
        this.I2 = new ObservableInt();
        this.J2 = new ObservableInt(0);
        this.K2 = new ObservableBoolean(false);
        d0 viewModelScope = ViewModelKt.getViewModelScope(this);
        MenuFragmentViewModel$showShimmerOnIdle$1 menuFragmentViewModel$showShimmerOnIdle$1 = new MenuFragmentViewModel$showShimmerOnIdle$1(1, this, s.class, "showAnimationOnIdle", "showAnimationOnIdle(Lin/swiggy/android/commons/utils/SwiggyAction;)V", 0);
        viewModelScope.getClass();
        this.L2 = new in.swiggy.guidedshopping.utils.b(new Ref$ObjectRef(), viewModelScope, menuFragmentViewModel$showShimmerOnIdle$1);
        this.M2 = new ObservableBoolean(false);
        this.O2 = new ObservableBoolean(false);
        this.Q2 = new ObservableBoolean(false);
        this.S2 = new ObservableBoolean(false);
        this.T2 = new ObservableBoolean(false);
        this.U2 = new ObservableField();
        this.W2 = LazyKt.lazy(new i(this, 17));
        this.Y2 = new i(this, 19);
        this.Z2 = LazyKt.lazy(new i(this, 20));
        this.a3 = LazyKt.lazy(new i(this, 21));
        this.b3 = LazyKt.lazy(new i(this, 22));
        this.c3 = LazyKt.lazy(new i(this, 23));
        this.d3 = LazyKt.lazy(new i(this, 25));
        this.f3 = LazyKt.lazy(new i(this, 26));
        this.h3 = BoundedSchedulers.a();
        this.i3 = io.reactivex.android.schedulers.b.a();
        MutableLiveData mutableLiveData = new MutableLiveData("");
        this.j3 = mutableLiveData;
        this.k3 = mutableLiveData;
        this.l3 = new MutableLiveData();
        this.m3 = "-";
        int i4 = 1;
        this.n3 = new ObservableBoolean(true);
        this.w3 = true;
        in.swiggy.android.logging.listing.a aVar6 = new in.swiggy.android.logging.listing.a();
        aVar6.f55574a = "menu_error";
        this.z3 = aVar6;
        int i5 = 8;
        this.B3 = LazyKt.lazy(new l(this, i5));
        this.C3 = LazyKt.lazy(new i(this, 2));
        this.P3 = new ObservableField(bool);
        this.Q3 = new ObservableInt(8);
        this.R3 = new ObservableField(bool);
        this.S3 = new ObservableField(bool);
        this.T3 = new ObservableBoolean(false);
        int i6 = 3;
        this.W3 = LazyKt.lazy(new i(this, i6));
        this.X3 = true;
        this.Y3 = LazyKt.lazy(new i(this, 4));
        this.Z3 = LazyKt.lazy(new i(this, 5));
        this.c4 = -1;
        this.d4 = -1;
        this.e4 = true;
        this.f4 = LazyKt.lazy(new i(this, 6));
        this.g4 = new o(this, i3);
        this.h4 = new ObservableBoolean(false);
        this.i4 = new ObservableBoolean(false);
        ObservableArrayList observableArrayList = new ObservableArrayList();
        this.k4 = observableArrayList;
        this.m4 = new in.swiggy.android.listingkit.c();
        this.n4 = LazyKt.lazy(new i(this, i2));
        this.o4 = new in.swiggy.android.mxn.grid.helpers.f(observableArrayList, null, null, null, 30);
        this.p4 = new ObservableBoolean(false);
        this.q4 = new ObservableBoolean(false);
        this.r4 = new ObservableField(bool);
        this.s4 = new ObservableBoolean(false);
        this.t4 = -1;
        this.u4 = new ObservableBoolean(false);
        this.v4 = new ObservableInt(3);
        this.w4 = 1.0f;
        this.y4 = new ObservableBoolean(false);
        this.z4 = "-";
        this.A4 = new ObservableBoolean(false);
        this.B4 = new ObservableBoolean(false);
        this.C4 = LazyKt.lazy(new i(this, i5));
        f fVar2 = new f(this, i4);
        this.D4 = fVar2;
        f fVar3 = new f(this, i3);
        this.E4 = fVar3;
        this.F4 = new f(this, 2);
        i iVar = new i(this, 11);
        this.G4 = iVar;
        this.H4 = new v(iVar);
        this.I4 = new i(this, 12);
        this.J4 = LazyKt.lazy(new i(this, 13));
        this.K4 = LazyKt.lazy(new i(this, 14));
        z zVar = new z(mVar, aVar3, flowContext, fVar2, fVar3, new i(this, i4), new i(this, 27));
        this.L4 = zVar;
        in.swiggy.android.mvvm.viewmodels.k kVar = this.D;
        kVar.getClass();
        this.M4 = new d(kVar, observableArrayList, zVar, new i(this, 15));
        this.N4 = LazyKt.lazy(new y(dVar3, i6));
        this.O4 = LazyKt.lazy(new i(this, 16));
        this.P4 = LazyKt.lazy(new in.swiggy.android.lottieloader.b(17));
        int i7 = MenuFragmentViewModel$errorViewModelFactory$1.b;
        this.Q4 = new in.swiggy.android.menupage.factories.d(new in.swiggy.android.menupage.error.a(), new MenuFragmentViewModel$errorViewModelFactory$2(0, this, s.class, "changeLocationHandler", "changeLocationHandler()V", 0), new MenuFragmentViewModel$errorViewModelFactory$3(0, this, s.class, "retryDataHandler", "retryDataHandler()V", 0), "menu");
        this.R4 = new in.swiggy.android.viewmodelfactoryutils.error.l(new in.swiggy.android.menupage.error.b(), new MenuFragmentViewModel$toingErrorViewModel$1(0, this, s.class, "changeLocationHandler", "changeLocationHandler()V", 0), new MenuFragmentViewModel$toingErrorViewModel$2(0, this, s.class, "retryDataHandler", "retryDataHandler()V", 0), "menu");
        this.S4 = new kotlin.jvm.functions.c() { // from class: in.swiggy.android.menupage.viewmodel.g
            @Override // kotlin.jvm.functions.c
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                String itemId;
                int iIndexOf;
                s sVar = this.f56918a;
                Lazy lazy = sVar.W3;
                Boolean bool2 = (Boolean) obj;
                bool2.getClass();
                int iIntValue = ((Integer) obj2).intValue();
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                ObservableField observableField = sVar.P3;
                z zVar2 = sVar.L4;
                d dVar4 = sVar.M4;
                Object obj4 = observableField.b;
                Boolean bool3 = Boolean.TRUE;
                Object obj5 = null;
                if (Intrinsics.e(obj4, bool3) && com.facebook.appevents.j.C(bool2)) {
                    zVar2.d(iIntValue, null);
                    sVar.T5(zVar2.t.b);
                    if (zBooleanValue) {
                        x xVar = sVar.c5().g1;
                        zVar2.d(iIntValue, xVar != null ? xVar.S3() : null);
                        sVar.C2.f(true);
                    }
                    if (Intrinsics.e((String) lazy.getF87262a(), "v1")) {
                        observableField.f(Boolean.FALSE);
                    } else if (Intrinsics.e((String) lazy.getF87262a(), "v2")) {
                        Boolean bool4 = Boolean.FALSE;
                        observableField.f(bool4);
                        sVar.R3.f(bool4);
                    }
                    sVar.Z5();
                    FilterUiType filterUiType = sVar.m2;
                    if (filterUiType == null) {
                        Intrinsics.l("filterUiType");
                        throw null;
                    }
                    if (filterUiType == FilterUiType.New) {
                        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(sVar), null, null, new MenuFragmentViewModel$filterApplied$1$1(sVar, iIntValue, null), 3);
                    } else {
                        d.u0(dVar4, iIntValue);
                        dVar4.u.b();
                    }
                }
                if (bool2.equals(bool3) && sVar.t4 > sVar.c5().U && sVar.t4 != -1) {
                    d.u0(dVar4, -1);
                    d.u0(dVar4, sVar.t4);
                }
                if (Intrinsics.e(sVar.f5().getSubSource(), "update_bolt_sla") && !sVar.U3 && (itemId = sVar.f5().getItemId()) != null) {
                    for (Object obj6 : sVar.c5().b) {
                        in.swiggy.android.mvvm.base.a aVar7 = (in.swiggy.android.mvvm.base.a) obj6;
                        if ((aVar7 instanceof in.swiggy.android.dish.dishviewmodels.c0) && Intrinsics.e(((in.swiggy.android.dish.dishviewmodels.c0) aVar7).f43692j.mId, itemId)) {
                            obj5 = obj6;
                            break;
                        }
                    }
                    in.swiggy.android.mvvm.base.a aVar8 = (in.swiggy.android.mvvm.base.a) obj5;
                    if (aVar8 != null && (iIndexOf = sVar.c5().b.indexOf(aVar8)) != -1) {
                        d.u0(dVar4, iIndexOf);
                        sVar.U3 = true;
                    }
                }
                return Unit.f87273a;
            }
        };
        this.T4 = LazyKt.lazy(new i(this, i3));
        this.V4 = new f(this, i6);
        this.W4 = new f(this, 4);
        this.X4 = new i(this, 18);
    }

    public static in.swiggy.android.tejas.feature.menu.header.model.f Q4(List list) {
        Object next;
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(((ListingCardEntity) next) instanceof in.swiggy.android.tejas.feature.menu.header.model.f));
        if (next instanceof in.swiggy.android.tejas.feature.menu.header.model.f) {
            return (in.swiggy.android.tejas.feature.menu.header.model.f) next;
        }
        return null;
    }

    public static final void q4(s sVar) {
        MovComputationType movComputationTypeE;
        if (sVar.R.f56711h) {
            return;
        }
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = sVar.D4().getCart();
        Restaurant restaurantA = sVar.Z4().a();
        Double dF = restaurantA != null ? restaurantA.f() : null;
        Restaurant restaurantA2 = sVar.Z4().a();
        if (restaurantA2 == null || (movComputationTypeE = restaurantA2.e()) == null) {
            movComputationTypeE = MovComputationType.MOV_COMPUTATION_TYPE_DISCOUNTED_PRICE;
        }
        String str = sVar.l4;
        if (str == null) {
            str = "";
        }
        movComputationTypeE.getClass();
        if (cart == null) {
            return;
        }
        double dL = movComputationTypeE == MovComputationType.MOV_COMPUTATION_TYPE_BASE_ITEM_TOTAL ? cart.l() : cart.i0();
        boolean zE = Intrinsics.e(cart.g0(), str);
        if (dF == null || dF.doubleValue() <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE || dL < dF.doubleValue() || in.swiggy.android.restaurantlistingpage.repeatitems.e.f62872e || !zE || sVar.V2) {
            return;
        }
        Restaurant restaurantA3 = sVar.Z4().a();
        Double dF2 = restaurantA3 != null ? restaurantA3.f() : null;
        in.swiggy.android.analytics.interfaces.a aVarB4 = sVar.b4();
        String str2 = sVar.x2;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart2 = sVar.D4().getCart();
        String strG0 = cart2 != null ? cart2.g0() : null;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart3 = sVar.D4().getCart();
        cart3.getClass();
        double dDoubleValue = dF2 != null ? dF2.doubleValue() : 0.0d;
        double dI0 = cart3.i0();
        boolean z = dDoubleValue > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("threshold_amount", String.valueOf(dDoubleValue));
        linkedHashMap.put("cart_amount", String.valueOf(dI0));
        linkedHashMap.put("is_extra_offer", String.valueOf(z));
        sVar.b4().a(aVarB4.v(9999, str2, "impression-offer-unlocked-nudge-halfcard", strG0, linkedHashMap));
        in.swiggy.android.restaurantlistingpage.repeatitems.e.f62872e = true;
        sVar.V2 = true;
        sVar.t5(null, true);
    }

    public final ObservableBoolean A4() {
        return this.u4;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d5  */
    public final void A5(Restaurant restaurant, in.swiggy.matchhours_kit.state.f fVar) {
        String str;
        in.swiggy.android.menu.header.j jVar;
        RequestContextMetadata contextMetadata;
        String requestId;
        RestaurantEntity restaurantEntity = Z4().f56064a;
        String str2 = (restaurantEntity == null || (contextMetadata = restaurantEntity.getContextMetadata()) == null || (requestId = contextMetadata.getRequestId()) == null) ? "" : requestId;
        RestaurantAvailability restaurantAvailability = restaurant.availability;
        if (restaurantAvailability == null || (str = restaurantAvailability.nextCloseTime) == null) {
            return;
        }
        in.swiggy.android.menu.header.j jVar2 = this.P2;
        int i2 = 0;
        if (jVar2 == null) {
            String str3 = restaurant.mId;
            str3.getClass();
            Long l2 = Z4().f56066d;
            io.reactivex.internal.disposables.a aVar = this.V;
            if (aVar == null) {
                Intrinsics.l("disposableContainer");
                throw null;
            }
            in.swiggy.android.menu.impl.a aVarY4 = Y4();
            in.swiggy.android.analytics.interfaces.a aVarB4 = b4();
            SharedPreferences sharedPreferencesI5 = i5();
            in.swiggy.android.mvvm.services.k kVarF4 = f4();
            in.swiggy.android.repositories.interfaces.b bVarG4 = g4();
            IFeatureFlags iFeatureFlagsJ4 = J4();
            in.swiggy.android.commons.utils.contextservice.c cVarV3 = V3();
            in.swiggy.android.commonsui.utils.dls.j jVar3 = this.U;
            if (jVar3 == null) {
                Intrinsics.l("imageUrlBuilder");
                throw null;
            }
            in.swiggy.android.menu.header.j jVar4 = new in.swiggy.android.menu.header.j(str3, l2, str, str, aVar, aVarY4, aVarB4, sharedPreferencesI5, kVarF4, bVarG4, str2, cVarV3, fVar, iFeatureFlagsJ4, jVar3, this.Q2, new l(this, i2), T4());
            jVar4.init();
            this.P2 = jVar4;
        } else {
            jVar2.p = fVar;
            long time = Long.MAX_VALUE;
            try {
                Date date = in.swiggy.android.menu.header.j.T.parse(str);
                if (date != null) {
                    time = date.getTime();
                }
            } catch (Exception e2) {
                in.swiggy.android.commons.utils.w.h("MenuFragmentViewModel", e2.toString());
            }
            if (fVar == null || !in.swiggy.android.dodineoutwidgets.di.a.w(fVar)) {
                jVar = this.P2;
                if (jVar != null) {
                    jVar.S = true;
                    jVar.f55901f = str;
                    jVar.x.f(false);
                    jVar.N.f("");
                    jVar.V3("#FF1B1E24");
                    jVar.init();
                }
            } else {
                SimpleDateFormat simpleDateFormat = in.swiggy.android.menu.header.j.T;
                in.swiggy.matchhours_kit.data.a aVarA = fVar.a();
                Long l3 = aVarA != null ? aVarA.f85347e : null;
                long j2 = time / 1000;
                if (l3 != null && l3.longValue() < j2) {
                    in.swiggy.android.menu.header.j jVar5 = this.P2;
                    if (jVar5 != null) {
                        jVar5.W3(fVar);
                    }
                } else {
                    jVar = this.P2;
                    if (jVar != null) {
                        jVar.S = true;
                        jVar.f55901f = str;
                        jVar.x.f(false);
                        jVar.N.f("");
                        jVar.V3("#FF1B1E24");
                        jVar.init();
                    }
                }
            }
        }
        this.y2.f(this.P2);
        in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) CollectionsKt.firstOrNull(this.k4);
        if (aVar2 != null) {
            if (aVar2 instanceof h0) {
                ((h0) aVar2).a2.f(this.P2);
            }
            if (aVar2 instanceof l0) {
                ((l0) aVar2).X1.f(this.P2);
            }
        }
    }

    public final in.swiggy.android.repositories.cart.interfaces.cart.a B4() {
        return D4().getCart();
    }

    public final ObservableBoolean B5() {
        return this.A4;
    }

    public final in.swiggy.android.menupage.utils.cart.e C4() {
        in.swiggy.android.menupage.utils.cart.e eVar = this.r2;
        if (eVar != null) {
            return eVar;
        }
        Intrinsics.l("cartPrefetchService");
        throw null;
    }

    public final void C5(in.swiggy.android.searchresults.f fVar) {
        fVar.getClass();
        if (this.N2) {
            fVar.a(new MenuFragmentViewModel$isInternetConnected$1(0, this, s.class, "retryDataHandler", "retryDataHandler()V", 0), b4(), "menu", ViewModelKt.getViewModelScope(this), false);
            this.N2 = false;
        }
    }

    public final ICartService D4() {
        ICartService iCartService = this.c0;
        if (iCartService != null) {
            return iCartService;
        }
        String str = this.l4;
        if (str == null) {
            str = "";
        }
        return this.S.getCartService(new CartServiceProviderContext(str, null, 2, null));
    }

    public final boolean D5() {
        Bundle bundle = this.f57508a;
        String string = bundle != null ? bundle.getString(in.swiggy.android.tejas.feature.menu.fixture.b.HEADER_FIXTURE_FILE) : null;
        if (string != null && !StringsKt.T(string)) {
            return true;
        }
        Bundle bundle2 = this.f57508a;
        String string2 = bundle2 != null ? bundle2.getString(in.swiggy.android.tejas.feature.menu.fixture.b.HEADER_FIXTURE_ID) : null;
        return (string2 == null || StringsKt.T(string2)) ? false : true;
    }

    public final ObservableField E4() {
        return this.y2;
    }

    public final ObservableBoolean E5() {
        return this.E2;
    }

    public final ObservableBoolean F4() {
        return this.p4;
    }

    public final boolean F5() {
        String string = i5().getString("android_food_similar_rest_cache_enabled_v2", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        if (string == null) {
            string = "";
        }
        boolean zO = com.facebook.appevents.j.O(string, false);
        in.swiggy.android.repositories.interfaces.b bVar = this.A0;
        if (bVar != null) {
            return zO && com.facebook.appevents.j.O(((in.swiggy.android.repositories.saveablecontexts.h) bVar).b("food_similar_rest_cache_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false);
        }
        Intrinsics.l("xExperimentContext");
        throw null;
    }

    public final ObservableBoolean G4() {
        return this.T3;
    }

    public final ObservableBoolean G5() {
        return this.S2;
    }

    public final ObservableBoolean H4() {
        return this.F2;
    }

    public final void H5() {
        in.swiggy.android.menupage.provider.e eVarC5 = c5();
        if (eVarC5.c0 && com.google.android.play.core.appupdate.b.v0(eVarC5.Z)) {
            eVarC5.c0 = false;
            eVarC5.e0(new PopupInfo(eVarC5.m().getString(in.swiggy.android.menupage.k.deals_expired_msg), null, null, new CTA(null, null, CTAData.TYPE_REFRESH_MENU_AND_RESET_OFFER_EXPIRY, null, null, null, null, null, null, null, null, null, 4091, null), 6, null));
        } else if (com.google.android.play.core.appupdate.b.v0(eVarC5.Z)) {
            eVarC5.c0 = true;
        }
    }

    public final in.swiggy.android.viewmodelfactoryutils.f I4(in.swiggy.android.tejas.g gVar) {
        if (((Boolean) this.N4.getF87262a()).booleanValue()) {
            in.swiggy.android.viewmodelfactoryutils.f fVarF = in.swiggy.android.viewmodelfactoryutils.error.e.f(this.R4, gVar.a(), new in.swiggy.android.logging.error.a("menu", this.z4), null, false, 12);
            fVarF.getClass();
            return (in.swiggy.android.menupage.error.b) fVarF;
        }
        in.swiggy.android.viewmodelfactoryutils.f fVarF2 = in.swiggy.android.viewmodelfactoryutils.error.e.f(this.Q4, gVar.a(), new in.swiggy.android.logging.error.a("menu", this.z4), null, false, 12);
        fVarF2.getClass();
        return (in.swiggy.android.menupage.error.a) fVarF2;
    }

    public final in.swiggy.android.imshoppinglist.databinding.f I5() {
        return new in.swiggy.android.imshoppinglist.databinding.f(this, 3);
    }

    public final IFeatureFlags J4() {
        IFeatureFlags iFeatureFlags = this.e1;
        if (iFeatureFlags != null) {
            return iFeatureFlags;
        }
        Intrinsics.l("featureFlags");
        throw null;
    }

    public final void J5(String str, String str2, String str3) {
        str3.getClass();
        if (str == null) {
            str = "";
        }
        if (str.equals(this.l4)) {
            if (com.google.android.play.core.appupdate.b.v0(str2 != null ? str2 : "")) {
                Y4().i();
                this.i4.f(false);
                boolean zBooleanValue = ((Boolean) this.t2.getF87262a()).booleanValue();
                v vVar = this.H4;
                if (zBooleanValue) {
                    this.Q.y(this, vVar);
                }
                this.h4.f(true);
                this.z4 = str3;
                str2.getClass();
                vVar.c4(str2);
            }
        }
    }

    public final in.swiggy.android.tejas.feature.menu.swiggydirect.usecase.a K4() {
        in.swiggy.android.tejas.feature.menu.swiggydirect.usecase.a aVar = this.T;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("fetchRestaurantIDUseCase");
        throw null;
    }

    public final void K5() {
        if (c5().p1 != -1 || U5()) {
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new MenuFragmentViewModel$performScrollPreInflation$1(this, null), 3);
        } else {
            this.B4.f(true);
            w5();
        }
    }

    public final ObservableBoolean L4() {
        return this.q4;
    }

    public final void L5(boolean z) {
        if (!z) {
            in.swiggy.android.repositories.cart.interfaces.cart.a cart = D4().getCart();
            if (cart == null || !cart.W()) {
                return;
            }
            in.swiggy.android.repositories.cart.interfaces.cart.a cart2 = D4().getCart();
            if (!Intrinsics.e(cart2 != null ? cart2.g0() : null, this.l4)) {
                return;
            }
        }
        w4(this.l4, null, true, true);
    }

    public final ObservableBoolean M4() {
        return this.D2;
    }

    public final void M5() {
        this.u4.f(false);
        U4().f55866f.f(false);
        Y4().h(0, 0, false);
        if (Intrinsics.e(c5().Y1.b, Boolean.TRUE)) {
            U4().f55871k.f(true);
        }
        c5().Y1.f(Boolean.FALSE);
    }

    public final in.swiggy.android.mxn.grid.helpers.f N4() {
        return this.o4;
    }

    public final void N5() {
        in.swiggy.android.feature.menuv2.viewmodel.d dVarX4 = X4();
        dVarX4.A.f(false);
        dVarX4.C.f("");
        ObservableField observableField = dVarX4.D;
        TextColor textColor = dVarX4.B;
        observableField.f(textColor);
        dVarX4.E.f("");
        dVarX4.F.f(textColor);
        dVarX4.G.f(false);
        dVarX4.I.f(false);
        dVarX4.H.f(false);
        in.swiggy.android.dish.impl.c cVar = dVarX4.v;
        if (cVar != null) {
            cVar.f43728a = false;
        }
    }

    @Override // in.swiggy.android.base.g, in.swiggy.android.mvvm.aarch.a
    public final void O3() {
        this.V1 = false;
        LambdaSubscriber lambdaSubscriber = X4().M;
        if (lambdaSubscriber != null) {
            SubscriptionHelper.cancel(lambdaSubscriber);
        }
        this.D.a4().edit().putBoolean("IS_MENU_ON_PAUSE", true).apply();
        io.reactivex.processors.b bVar = this.d2;
        if (bVar == null) {
            Intrinsics.l("foregroundSubject");
            throw null;
        }
        bVar.onNext(Boolean.FALSE);
        this.o4.m();
        this.O2.f(false);
        this.J2.f(0);
        Timer timer = this.v2;
        if (timer != null) {
            timer.cancel();
        }
        this.v2 = null;
        this.z = false;
        in.swiggy.android.discovery.timetracker.a aVar = this.C0;
        if (aVar != null) {
            aVar.b(this.x2);
        } else {
            Intrinsics.l("pageTimeTracker");
            throw null;
        }
    }

    public final in.swiggy.android.menu.footer.b O4() {
        return (in.swiggy.android.menu.footer.b) this.Y3.getF87262a();
    }

    public final void O5() {
        String str;
        String str2 = this.o3;
        if (str2 == null || StringsKt.T(str2) || !((str = this.l4) == null || StringsKt.T(str))) {
            w4(this.l4, null, true, true);
            return;
        }
        String str3 = this.o3;
        String str4 = this.p3;
        y5(str3);
        kotlinx.coroutines.flow.i.o(K4().e(new in.swiggy.android.tejas.feature.menu.swiggydirect.model.a(str3, str4)), ViewModelKt.getViewModelScope(this));
    }

    @Override // in.swiggy.android.base.a, in.swiggy.android.base.g, in.swiggy.android.mvvm.aarch.a
    public final void P3() {
        String str;
        this.U1 = true;
        this.V1 = true;
        n4();
        in.swiggy.android.feature.menuv2.viewmodel.d dVarX4 = X4();
        if (dVarX4.k4()) {
            dVarX4.m4();
        }
        ObservableBoolean observableBoolean = this.p4;
        observableBoolean.f(true);
        observableBoolean.b();
        in.swiggy.android.mvvm.viewmodels.k kVar = this.D;
        kVar.a4().edit().putBoolean("IS_MENU_ON_PAUSE", false).apply();
        io.reactivex.processors.b bVar = this.d2;
        if (bVar == null) {
            Intrinsics.l("foregroundSubject");
            throw null;
        }
        bVar.onNext(Boolean.TRUE);
        this.o4.n();
        c5().s();
        if (kVar.v.b) {
            u5();
        }
        super.P3();
        in.swiggy.android.discovery.timetracker.a aVar = this.C0;
        if (aVar == null) {
            Intrinsics.l("pageTimeTracker");
            throw null;
        }
        aVar.a(this.x2);
        d dVar = this.M4;
        dVar.f56907e.F4();
        dVar.f56907e.i2 = new i(this, 10);
        if (v4() && O4().u) {
            O4().init();
        }
        if (t4() && (str = q5().f30304h) != null) {
            w4(str, f5().getSubSource(), true, false);
        }
        T4().k();
    }

    public final in.swiggy.grouporder.m P4() {
        return this.L;
    }

    public final i1 P5() {
        return new androidx.recyclerview.widget.u(this, 20);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.base.g, in.swiggy.android.mvvm.aarch.a
    public final void Q3() {
        int i2 = c5().X1;
        ObservableArrayList observableArrayList = this.k4;
        if (i2 < observableArrayList.size() && (observableArrayList.get(i2) instanceof in.swiggy.android.feature.home.grid.nativemn.b)) {
            T t = observableArrayList.get(i2);
            t.getClass();
            ((in.swiggy.android.feature.home.grid.nativemn.b) t).s1();
        }
        O4().U3();
        y4().n.f(false);
    }

    public final void Q5(boolean z) {
        b4().a(b4().v(9999, "menu", "menu_loader_event", "-", p0.i(new Pair("is_low_end_device", String.valueOf(z)))));
    }

    public final ObservableField R4() {
        return this.S3;
    }

    public final void R5(String str) {
        RestaurantAvailability restaurantAvailability;
        RestaurantSla restaurantSla;
        this.V3 = true;
        in.swiggy.android.apputils.usecase.a aVar = this.h2;
        Boolean boolValueOf = null;
        if (aVar == null) {
            Intrinsics.l("deeplinkAnalyticsUsecase");
            throw null;
        }
        boolean z = this.G3;
        String str2 = this.l4;
        String str3 = this.o3;
        Restaurant restaurantA = Z4().a();
        String str4 = restaurantA != null ? restaurantA.parentId : null;
        Restaurant restaurantA2 = Z4().a();
        String str5 = (restaurantA2 == null || (restaurantSla = restaurantA2.sla) == null) ? null : restaurantSla.serviceability;
        Restaurant restaurantA3 = Z4().a();
        if (restaurantA3 != null && (restaurantAvailability = restaurantA3.availability) != null) {
            boolValueOf = Boolean.valueOf(restaurantAvailability.isOpen);
        }
        aVar.e(str, z, str2, this.x2, str3, str4, str5, boolValueOf, g0.b(J4()));
    }

    public final ObservableArrayList S4() {
        return this.k4;
    }

    public final void S5(boolean z) {
        in.swiggy.android.mvvm.viewmodels.k kVar = this.D;
        try {
            if (kVar.J4()) {
                in.swiggy.android.repositories.cart.interfaces.cart.a aVarB4 = B4();
                if ((aVarB4 != null ? aVarB4.d() : 0) > 0) {
                    float fN = Y3().n(in.swiggy.android.commonsui.ui.g.dimen_133dp);
                    float fN2 = Y3().n(in.swiggy.android.commonsui.ui.g.dimen_88dp);
                    if (!z) {
                        boolean z2 = in.swiggy.android.feature.menuprogressbar.a.f49569a != MenuProgressBarState.DEFAULT;
                        kVar.C0.f(z2);
                        kVar.K.f(z2 ? fN : fN2);
                    }
                    ObservableFloat observableFloat = kVar.P;
                    if (in.swiggy.android.feature.menuprogressbar.a.f49569a == MenuProgressBarState.DEFAULT && !kVar.T.b) {
                        fN = fN2;
                    }
                    observableFloat.f(fN);
                }
            }
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.e("MenuFragmentViewModel", e2.toString());
        }
    }

    public final in.swiggy.matchhours.viewmodel.b T4() {
        return (in.swiggy.matchhours.viewmodel.b) this.Z3.getF87262a();
    }

    public final void T5(boolean z) {
        in.swiggy.android.menu.header.j jVar = (in.swiggy.android.menu.header.j) this.y2.b;
        if (jVar == null || jVar.x.b) {
            return;
        }
        jVar.O.f(z);
    }

    public final ObservableBoolean U2() {
        return this.M2;
    }

    public final in.swiggy.android.menu.header.g U4() {
        return (in.swiggy.android.menu.header.g) this.J4.getF87262a();
    }

    public final boolean U5() {
        if (this.X3) {
            return com.google.android.play.core.appupdate.b.z0(f5().getItemId()) || com.google.android.play.core.appupdate.b.z0((String) this.B3.getF87262a());
        }
        return false;
    }

    public final ObservableField V4() {
        return this.U2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005e, code lost:
    
        if (r6.s() == r8) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object V5(e0 e0Var, ContinuationImpl continuationImpl) {
        MenuFragmentViewModel$showAnimation$1 menuFragmentViewModel$showAnimation$1;
        if (continuationImpl instanceof MenuFragmentViewModel$showAnimation$1) {
            menuFragmentViewModel$showAnimation$1 = (MenuFragmentViewModel$showAnimation$1) continuationImpl;
            int i2 = menuFragmentViewModel$showAnimation$1.f56870d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                menuFragmentViewModel$showAnimation$1.f56870d = i2 - Integer.MIN_VALUE;
            } else {
                menuFragmentViewModel$showAnimation$1 = new MenuFragmentViewModel$showAnimation$1(this, continuationImpl);
            }
        } else {
            menuFragmentViewModel$showAnimation$1 = new MenuFragmentViewModel$showAnimation$1(this, continuationImpl);
        }
        Object obj = menuFragmentViewModel$showAnimation$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = menuFragmentViewModel$showAnimation$1.f56870d;
        if (i3 == 0) {
            kotlin.l.b(obj);
            menuFragmentViewModel$showAnimation$1.f56868a = e0Var;
            menuFragmentViewModel$showAnimation$1.f56870d = 1;
            if (kotlinx.coroutines.n.l(500L, menuFragmentViewModel$showAnimation$1) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            e0Var = menuFragmentViewModel$showAnimation$1.f56868a;
            kotlin.l.b(obj);
        } else {
            if (i3 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
        menuFragmentViewModel$showAnimation$1.f56868a = e0Var;
        menuFragmentViewModel$showAnimation$1.f56870d = 2;
        kotlinx.coroutines.m mVar = new kotlinx.coroutines.m(1, kotlin.coroutines.intrinsics.a.c(menuFragmentViewModel$showAnimation$1));
        mVar.t();
        e0Var.run();
    }

    public final d W4() {
        return this.M4;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0046  */
    /* JADX WARN: Code duplicated, block: B:16:0x0072  */
    /* JADX WARN: Code duplicated, block: B:18:0x0075  */
    /* JADX WARN: Code duplicated, block: B:19:0x0085  */
    public final void W5() {
        boolean zO;
        boolean z;
        List listC;
        boolean zBooleanValue;
        in.swiggy.android.mvvm.base.a bVar;
        in.swiggy.android.mvvm.base.a aVarA;
        this.X3 = this.k4.isEmpty();
        this.k4.clear();
        if (in.swiggy.android.perfmetrics.utils.b.f62146a.a(J4())) {
            this.k4.add(new in.swiggy.android.feature.menuv2.viewmodel.shimmer.d());
            this.S2.f(true);
            Q5(true);
        } else {
            if (U5()) {
                IFeatureFlags iFeatureFlagsJ4 = J4();
                in.swiggy.android.repositories.interfaces.b bVarG4 = g4();
                zO = com.facebook.appevents.j.O(iFeatureFlagsJ4.getValue("android_enable_skip_to_dish_page"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
                boolean zEquals = ((in.swiggy.android.repositories.saveablecontexts.h) bVarG4).b("search_skip_dish_add", "dish_page").equals("dish_page");
                if (zO || zEquals) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    listC = kotlin.collections.z.c(f4().getString(in.swiggy.android.menupage.k.opening_menu_to_explore));
                } else {
                    listC = null;
                }
            } else {
                Bundle bundle = this.f57508a;
                if (bundle != null ? bundle.getBoolean("isFromReorderWidget", false) : false) {
                    IFeatureFlags iFeatureFlagsJ5 = J4();
                    in.swiggy.android.repositories.interfaces.b bVarG5 = g4();
                    zO = com.facebook.appevents.j.O(iFeatureFlagsJ5.getValue("android_enable_skip_to_dish_page"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
                    boolean zEquals2 = ((in.swiggy.android.repositories.saveablecontexts.h) bVarG5).b("search_skip_dish_add", "dish_page").equals("dish_page");
                    if (zO) {
                        z = false;
                    } else {
                        z = false;
                    }
                    if (z) {
                        listC = kotlin.collections.z.c(f4().getString(in.swiggy.android.menupage.k.opening_menu_to_explore));
                    } else {
                        listC = null;
                    }
                } else {
                    listC = null;
                }
            }
            ScreenName screenName = ((Boolean) this.N4.getF87262a()).booleanValue() ? ScreenName.MENU_TOING : ScreenName.MENU;
            in.swiggy.android.discovery.shimmercomms.d dVar = this.e2;
            if (dVar == null) {
                Intrinsics.l("shimmerCommsUseCase");
                throw null;
            }
            MenuFragmentViewModel$addLoaderViewModel$1 menuFragmentViewModel$addLoaderViewModel$1 = new MenuFragmentViewModel$addLoaderViewModel$1(1, this, s.class, "sendDevicePerfLoaderEvent", "sendDevicePerfLoaderEvent(Z)V", 0);
            screenName.getClass();
            if (((List) dVar.r.getF87262a()).isEmpty()) {
                aVarA = in.swiggy.android.lottieloader.k.d((in.swiggy.android.lottieloader.k) dVar.f42457h.getF87262a(), screenName, listC, new in.swiggy.android.discovery.fragment.c(18), menuFragmentViewModel$addLoaderViewModel$1);
            } else {
                in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.a aVar = (in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.a) CollectionsKt.m0((List) dVar.r.getF87262a(), Random.f87473a);
                int i2 = in.swiggy.android.discovery.shimmercomms.b.f42447a[aVar.d().ordinal()];
                if (i2 != 1) {
                    if (i2 == 2 && in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.k((File) dVar.p.getF87262a(), aVar.c())) {
                        bVar = new in.swiggy.android.feature.menuv2.viewmodel.shimmer.b(aVar, ((Number) dVar.f42460k.getF87262a()).intValue());
                    } else {
                        aVarA = in.swiggy.android.discovery.shimmercomms.d.a(dVar, screenName, listC);
                    }
                    if (!(aVarA instanceof in.swiggy.android.feature.menuv2.viewmodel.shimmer.b) && dVar.f42462m) {
                        Object obj = dVar.f42455f.get();
                        obj.getClass();
                        com.facebook.appevents.internal.e.P((SharedPreferences) obj, "NETWORK_ASSET_PRECACHE_WORKER_PAYLOAD_PREVIOUS", APIConstants.AUTHENTICATION_INFO_VALUE);
                    }
                } else {
                    synchronized (dVar.f42461l) {
                        androidx.collection.g gVar = dVar.f42461l;
                        String strC = aVar.c();
                        Lazy lazy = dVar.f42460k;
                        Boolean bool = (Boolean) gVar.get(in.swiggy.android.commons.utils.imageutil.g.m(((Number) lazy.getF87262a()).intValue(), ((Number) lazy.getF87262a()).intValue(), 480, null, strC, false, true, false, false));
                        zBooleanValue = bool != null ? bool.booleanValue() : false;
                    }
                    bVar = zBooleanValue ? new in.swiggy.android.feature.menuv2.viewmodel.shimmer.b(aVar, ((Number) dVar.f42460k.getF87262a()).intValue()) : in.swiggy.android.discovery.shimmercomms.d.a(dVar, screenName, listC);
                }
                aVarA = bVar;
                if (!(aVarA instanceof in.swiggy.android.feature.menuv2.viewmodel.shimmer.b)) {
                    Object obj2 = dVar.f42455f.get();
                    obj2.getClass();
                    com.facebook.appevents.internal.e.P((SharedPreferences) obj2, "NETWORK_ASSET_PRECACHE_WORKER_PAYLOAD_PREVIOUS", APIConstants.AUTHENTICATION_INFO_VALUE);
                }
            }
            this.k4.add(aVarA);
            this.S2.f(true);
        }
        in.swiggy.android.menupage.provider.e eVarC5 = c5();
        eVarC5.P.clear();
        eVarC5.R.clear();
    }

    public final in.swiggy.android.feature.menuv2.viewmodel.d X4() {
        return (in.swiggy.android.feature.menuv2.viewmodel.d) this.K4.getF87262a();
    }

    public final androidx.swiperefreshlayout.widget.l X5() {
        return new h(this, 0);
    }

    public final in.swiggy.android.menu.impl.a Y4() {
        in.swiggy.android.menu.impl.a aVar = this.Z1;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("menuClickNavigationService");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:149:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:155:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:158:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:160:0x0305  */
    /* JADX WARN: Code duplicated, block: B:161:0x0316  */
    /* JADX WARN: Code duplicated, block: B:163:0x0328  */
    /* JADX WARN: Code duplicated, block: B:164:0x0339  */
    /* JADX WARN: Code duplicated, block: B:166:0x0341  */
    /* JADX WARN: Code duplicated, block: B:167:0x0352  */
    /* JADX WARN: Code duplicated, block: B:170:0x0381  */
    /* JADX WARN: Code duplicated, block: B:171:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:181:0x0468  */
    /* JADX WARN: Code duplicated, block: B:182:0x0470  */
    /* JADX WARN: Code duplicated, block: B:185:0x047e  */
    /* JADX WARN: Code duplicated, block: B:188:0x0491  */
    /* JADX WARN: Code duplicated, block: B:191:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:192:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:194:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:196:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:197:0x04bc  */
    /* JADX WARN: Code duplicated, block: B:200:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:201:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:210:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:211:0x04ee  */
    /* JADX WARN: Code duplicated, block: B:215:0x0500  */
    /* JADX WARN: Code duplicated, block: B:217:0x051b  */
    /* JADX WARN: Code duplicated, block: B:220:0x052c  */
    /* JADX WARN: Code duplicated, block: B:222:0x0536  */
    /* JADX WARN: Code duplicated, block: B:224:0x0545  */
    /* JADX WARN: Code duplicated, block: B:225:0x0548  */
    /* JADX WARN: Code duplicated, block: B:227:0x054c  */
    /* JADX WARN: Code duplicated, block: B:228:0x054f  */
    /* JADX WARN: Code duplicated, block: B:230:0x0556  */
    /* JADX WARN: Code duplicated, block: B:232:0x055c  */
    /* JADX WARN: Code duplicated, block: B:234:0x0566  */
    /* JADX WARN: Code duplicated, block: B:236:0x0575  */
    /* JADX WARN: Code duplicated, block: B:237:0x0578  */
    /* JADX WARN: Code duplicated, block: B:239:0x057c  */
    /* JADX WARN: Code duplicated, block: B:240:0x057f  */
    /* JADX WARN: Code duplicated, block: B:247:0x0595  */
    /* JADX WARN: Code duplicated, block: B:250:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:252:0x05a8  */
    /* JADX WARN: Code duplicated, block: B:254:0x05ac  */
    /* JADX WARN: Code duplicated, block: B:260:0x05bd  */
    /* JADX WARN: Code duplicated, block: B:263:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:269:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:272:0x05d9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:273:0x05db  */
    /* JADX WARN: Code duplicated, block: B:274:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:275:0x05e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:276:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:278:0x05ea  */
    /* JADX WARN: Code duplicated, block: B:280:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:284:0x05f6  */
    /* JADX WARN: Code duplicated, block: B:291:0x060d  */
    /* JADX WARN: Code duplicated, block: B:293:0x0616  */
    /* JADX WARN: Code duplicated, block: B:299:0x0637  */
    /* JADX WARN: Code duplicated, block: B:302:0x065b  */
    /* JADX WARN: Code duplicated, block: B:307:0x0673  */
    /* JADX WARN: Code duplicated, block: B:312:0x0688  */
    /* JADX WARN: Code duplicated, block: B:315:0x0693  */
    /* JADX WARN: Code duplicated, block: B:316:0x0698  */
    /* JADX WARN: Code duplicated, block: B:319:0x06ee  */
    /* JADX WARN: Code duplicated, block: B:321:0x06f5  */
    /* JADX WARN: Code duplicated, block: B:323:0x0747  */
    /* JADX WARN: Code duplicated, block: B:328:0x0766  */
    /* JADX WARN: Code duplicated, block: B:331:0x0787  */
    /* JADX WARN: Code duplicated, block: B:346:0x07d5  */
    /* JADX WARN: Code duplicated, block: B:352:0x0845  */
    /* JADX WARN: Code duplicated, block: B:354:0x084d  */
    /* JADX WARN: Code duplicated, block: B:356:0x0853  */
    /* JADX WARN: Code duplicated, block: B:362:0x0868  */
    /* JADX WARN: Code duplicated, block: B:364:0x0874  */
    /* JADX WARN: Code duplicated, block: B:365:0x0877  */
    /* JADX WARN: Code duplicated, block: B:371:0x0889  */
    /* JADX WARN: Code duplicated, block: B:379:0x089e  */
    /* JADX WARN: Code duplicated, block: B:380:0x08a1  */
    /* JADX WARN: Code duplicated, block: B:384:0x08ac  */
    /* JADX WARN: Code duplicated, block: B:392:0x08c3  */
    /* JADX WARN: Code duplicated, block: B:394:0x08dd  */
    /* JADX WARN: Code duplicated, block: B:411:0x0925  */
    /* JADX WARN: Code duplicated, block: B:413:0x092d  */
    /* JADX WARN: Code duplicated, block: B:416:0x0935  */
    /* JADX WARN: Code duplicated, block: B:425:0x0970  */
    /* JADX WARN: Code duplicated, block: B:428:0x098c  */
    /* JADX WARN: Code duplicated, block: B:429:0x0991  */
    /* JADX WARN: Code duplicated, block: B:432:0x09a6  */
    /* JADX WARN: Code duplicated, block: B:435:0x09c1  */
    /* JADX WARN: Code duplicated, block: B:438:0x09da  */
    /* JADX WARN: Code duplicated, block: B:439:0x09df  */
    /* JADX WARN: Code duplicated, block: B:442:0x0a04  */
    /* JADX WARN: Code duplicated, block: B:443:0x0a07  */
    /* JADX WARN: Code duplicated, block: B:446:0x0a2d  */
    /* JADX WARN: Code duplicated, block: B:448:0x0a33  */
    /* JADX WARN: Code duplicated, block: B:449:0x0a36  */
    /* JADX WARN: Code duplicated, block: B:451:0x0a3c  */
    /* JADX WARN: Code duplicated, block: B:452:0x0a3f  */
    /* JADX WARN: Code duplicated, block: B:453:0x0a42  */
    /* JADX WARN: Code duplicated, block: B:462:0x0b1a  */
    /* JADX WARN: Code duplicated, block: B:464:0x0b1d  */
    /* JADX WARN: Code duplicated, block: B:473:0x0b47  */
    /* JADX WARN: Code duplicated, block: B:474:0x0b4b  */
    /* JADX WARN: Code duplicated, block: B:478:0x0b66  */
    /* JADX WARN: Code duplicated, block: B:480:0x0b6f  */
    /* JADX WARN: Code duplicated, block: B:483:0x0ba8  */
    /* JADX WARN: Code duplicated, block: B:485:0x0bbc  */
    /* JADX WARN: Code duplicated, block: B:486:0x0bbf  */
    /* JADX WARN: Code duplicated, block: B:489:0x0bcc  */
    /* JADX WARN: Code duplicated, block: B:491:0x0be0  */
    /* JADX WARN: Code duplicated, block: B:492:0x0be3  */
    /* JADX WARN: Code duplicated, block: B:495:0x0bef A[Catch: all -> 0x0bf7, TRY_LEAVE, TryCatch #2 {all -> 0x0bf7, blocks: (B:493:0x0be5, B:495:0x0bef), top: B:550:0x0be5 }] */
    /* JADX WARN: Code duplicated, block: B:499:0x0bfc  */
    /* JADX WARN: Code duplicated, block: B:501:0x0c02  */
    /* JADX WARN: Code duplicated, block: B:510:0x0c34  */
    /* JADX WARN: Code duplicated, block: B:525:0x0c8b  */
    /* JADX WARN: Code duplicated, block: B:527:0x0ca3  */
    /* JADX WARN: Code duplicated, block: B:530:0x0cc5  */
    /* JADX WARN: Code duplicated, block: B:531:0x0cd4  */
    /* JADX WARN: Code duplicated, block: B:533:0x0cd9  */
    /* JADX WARN: Code duplicated, block: B:540:0x0d0b  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Instruction removed from duplicated block: B:432:0x09a6, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:435:0x09c1, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v26 */
    /* JADX WARN: Type inference failed for: r14v27 */
    /* JADX WARN: Type inference failed for: r14v28 */
    /* JADX WARN: Type inference failed for: r14v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r14v4, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v152 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v36 */
    public final Object Y5(in.swiggy.android.tejas.f fVar, boolean z, LinkedHashMap linkedHashMap, ContinuationImpl continuationImpl) throws Throwable {
        MenuFragmentViewModel$transformResponse$1 menuFragmentViewModel$transformResponse$1;
        boolean z2;
        Object obj;
        ?? r14;
        in.swiggy.android.tejas.f fVar2;
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean z3;
        boolean z4;
        String str;
        Object obj2;
        Object next;
        Restaurant data;
        in.swiggy.android.tejas.feature.menu.header.model.e eVarA;
        in.swiggy.android.tejas.f fVar3;
        List listE0;
        List<String> list;
        String string;
        in.swiggy.android.commons.utils.j jVar;
        ?? r15;
        in.swiggy.android.commonsui.analytics.d dVarF;
        in.swiggy.android.tejas.h hVar;
        List listI;
        Restaurant restaurantA;
        boolean zBooleanValue;
        in.swiggy.android.commons.utils.a aVar;
        String value;
        String strQ;
        final d dVar;
        ObservableInt observableInt;
        ObservableInt observableInt2;
        ObservableInt observableInt3;
        boolean z5;
        ObservableInt observableInt4;
        ObservableInt observableInt5;
        ObservableField observableField;
        ObservableField observableField2;
        v vVar;
        Bundle bundle;
        boolean z6;
        RestaurantEntity restaurantEntity;
        Restaurant restaurantA2;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart;
        m0 m0VarO;
        String str2;
        in.swiggy.android.mvvm.viewmodels.k kVar;
        String str3;
        in.swiggy.android.tejas.feature.menu.header.model.f fVarQ4;
        in.swiggy.android.repositories.interfaces.b bVar;
        boolean zO;
        Restaurant restaurantA3;
        boolean z7;
        String strH;
        Long lJ;
        long jLongValue;
        in.swiggy.android.menupage.provider.e eVarC5;
        StringBuilder sb;
        String str4;
        String str5;
        String str6;
        Restaurant restaurantA4;
        String str7;
        String str8;
        String str9;
        Restaurant restaurantA5;
        Restaurant restaurantA6;
        com.google.android.play.core.integrity.d dVar2;
        in.swiggy.android.menupage.usecase.d dVar3;
        in.swiggy.android.menupage.lpg.d dVarE;
        String str10;
        SharedPreferences sharedPreferences;
        String str11;
        HashMap map;
        String str12;
        in.swiggy.android.analytics.impl.a aVarC4;
        in.swiggy.android.commons.utils.a aVar2;
        AppType appTypeA;
        String str13;
        in.swiggy.android.analytics.impl.a aVarC5;
        in.swiggy.android.commons.utils.a aVar3;
        AppType appTypeA2;
        String str14;
        in.swiggy.android.mxn.feature.menu.a aVar4;
        IFeatureFlags iFeatureFlagsJ4;
        String value2;
        RequestContextMetadata contextMetadata;
        in.swiggy.android.menu.componentviewmodel.pop.b bVar2;
        in.swiggy.android.menu.componentviewmodel.pop.b bVar3;
        Restaurant restaurantA7;
        String str15;
        in.swiggy.android.repositories.cart.interfaces.cart.a aVarL4;
        String strC;
        in.swiggy.android.repositories.cart.interfaces.cart.a aVarL5;
        m0 m0VarO2;
        List<MenuOfferNudge> list2;
        m0 m0VarO3;
        z zVar;
        Boolean bool;
        in.swiggy.android.mvvm.services.k kVarB;
        int i2;
        in.swiggy.android.commons.utils.a aVar5;
        AppType appTypeA3;
        int i3;
        int iT;
        Restaurant restaurant;
        boolean zBooleanValue2;
        boolean z8;
        Restaurant restaurant2;
        String strL;
        String strO;
        Restaurant restaurant3;
        String str16;
        ObservableBoolean observableBoolean;
        in.swiggy.android.repositories.interfaces.b bVar4;
        boolean z9;
        Restaurant data2;
        String str17;
        RequestContextMetadata contextMetadata2;
        String requestId;
        in.swiggy.android.feature.menuv2.viewmodel.d dVarX4;
        String name;
        double dQ;
        LambdaSubscriber lambdaSubscriber;
        ObservableBoolean observableBoolean2;
        String value3;
        double dQ2;
        LambdaSubscriber lambdaSubscriber2;
        in.swiggy.android.discovery.pageskeleton.datamanager.b bVar5;
        Restaurant restaurant4;
        String str18;
        String strF;
        String strConcat;
        in.swiggy.android.repositories.interfaces.a aVar6;
        Boolean bool2;
        in.swiggy.android.mvvm.services.k kVarB2;
        int i4;
        in.swiggy.android.commons.utils.a aVar7;
        AppType appTypeA4;
        int i5;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart2;
        String strG0;
        Restaurant restaurantA8;
        String str19;
        in.swiggy.android.repositories.cart.interfaces.cart.a aVarB4;
        m0 m0VarO4;
        Restaurant restaurantA9;
        Boolean boolValueOf;
        Boolean bool3;
        if (continuationImpl instanceof MenuFragmentViewModel$transformResponse$1) {
            menuFragmentViewModel$transformResponse$1 = (MenuFragmentViewModel$transformResponse$1) continuationImpl;
            int i6 = menuFragmentViewModel$transformResponse$1.f56879g;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                menuFragmentViewModel$transformResponse$1.f56879g = i6 - Integer.MIN_VALUE;
            } else {
                menuFragmentViewModel$transformResponse$1 = new MenuFragmentViewModel$transformResponse$1(this, continuationImpl);
            }
        } else {
            menuFragmentViewModel$transformResponse$1 = new MenuFragmentViewModel$transformResponse$1(this, continuationImpl);
        }
        MenuFragmentViewModel$transformResponse$1 menuFragmentViewModel$transformResponse$2 = menuFragmentViewModel$transformResponse$1;
        Object objD = menuFragmentViewModel$transformResponse$2.f56877e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i7 = menuFragmentViewModel$transformResponse$2.f56879g;
        in.swiggy.android.logging.listing.a aVar8 = this.z3;
        ObservableBoolean observableBoolean3 = this.S2;
        ObservableArrayList observableArrayList = this.k4;
        if (i7 == 0) {
            kotlin.l.b(objD);
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            if (fVar instanceof in.swiggy.android.tejas.h) {
                in.swiggy.android.tejas.h hVar2 = (in.swiggy.android.tejas.h) fVar;
                Z4().f56066d = ((in.swiggy.android.tejas.feature.listing.l) hVar2.c()).j();
                Z4().f56067e = new Long(System.currentTimeMillis());
                if (!((in.swiggy.android.tejas.feature.listing.l) hVar2.c()).i().isEmpty() && this.F3 != null) {
                    Iterator it = ((in.swiggy.android.tejas.feature.listing.l) hVar2.c()).i().iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!(((ListingCardEntity) next) instanceof RestaurantEntity));
                    RestaurantEntity restaurantEntityE = next instanceof RestaurantEntity ? (RestaurantEntity) next : null;
                    if (restaurantEntityE == null) {
                        in.swiggy.android.tejas.feature.menu.header.model.f fVarQ5 = Q4(((in.swiggy.android.tejas.feature.listing.l) hVar2.c()).i());
                        restaurantEntityE = (fVarQ5 == null || (eVarA = fVarQ5.a()) == null) ? null : eVarA.e();
                    }
                    if (restaurantEntityE != null && (data = restaurantEntityE.getData()) != null) {
                        data.fasterOutletBanner = this.F3;
                    }
                    this.F3 = null;
                }
                if (F5()) {
                    kotlin.sequences.f fVar4 = new kotlin.sequences.f(kotlin.sequences.s.f(CollectionsKt.L(((in.swiggy.android.tejas.feature.listing.l) hVar2.c()).i()), r.f56929a));
                    while (true) {
                        if (!fVar4.hasNext()) {
                            obj2 = null;
                            break;
                        }
                        Object next2 = fVar4.next();
                        if (((GridEntity) next2).getData().getWidgetItem() instanceof GridSimilarRestaurantSection) {
                            obj2 = next2;
                            break;
                        }
                    }
                    this.a4 = (GridEntity) obj2;
                }
                IFeatureFlags iFeatureFlagsJ5 = J4();
                if (in.swiggy.android.discovery.viewmodels.l.b == null) {
                    String value4 = iFeatureFlagsJ5.getValue("android_ipl_2025_config");
                    try {
                        kotlinx.serialization.json.a aVar9 = kotlinx.serialization.json.b.f88604d;
                        if (value4 == null) {
                            value4 = "";
                        }
                        aVar9.getClass();
                        in.swiggy.android.discovery.viewmodels.l.b = (in.swiggy.matchhours.utils.f) aVar9.b(value4, in.swiggy.matchhours.utils.f.Companion.serializer());
                        obj = null;
                    } catch (Exception unused) {
                        obj = null;
                        in.swiggy.android.discovery.viewmodels.l.b = null;
                    }
                } else {
                    obj = null;
                }
                in.swiggy.matchhours.utils.f fVar5 = in.swiggy.android.discovery.viewmodels.l.b;
                if (fVar5 != null ? fVar5.b : false) {
                    T4().f(((in.swiggy.android.tejas.feature.listing.l) hVar2.c()).f(), false);
                }
                List listI2 = ((in.swiggy.android.tejas.feature.listing.l) hVar2.c()).i();
                Iterator it2 = listI2.iterator();
                int i8 = 0;
                while (true) {
                    if (!it2.hasNext()) {
                        i8 = -1;
                        break;
                    }
                    if (((ListingCardEntity) it2.next()) instanceof RestaurantEntity) {
                        break;
                    }
                    i8++;
                }
                if (i8 == -1) {
                    List list3 = listI2;
                    if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                        Iterator it3 = list3.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                z4 = false;
                                break;
                            }
                            if (((ListingCardEntity) it3.next()) instanceof in.swiggy.android.tejas.feature.menu.header.model.f) {
                                z4 = true;
                                break;
                            }
                        }
                    } else {
                        z4 = false;
                        break;
                    }
                    if (!z4 && (str = this.O3) != null) {
                        RestaurantBundle.INSTANCE.getClass();
                        Restaurant restaurantB = RestaurantBundle.Companion.b(str);
                        if (restaurantB != null) {
                            arrayList3.add(new RestaurantEntity(restaurantB, null, null, null, null, null, false, null, null, 510, null));
                        }
                    }
                }
                kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
                kotlinx.coroutines.scheduling.d dVar4 = kotlinx.coroutines.scheduling.d.f88225a;
                r14 = obj;
                MenuFragmentViewModel$transformResponse$viewModels$1 menuFragmentViewModel$transformResponse$viewModels$1 = new MenuFragmentViewModel$transformResponse$viewModels$1(arrayList3, this, fVar, linkedHashMap, null);
                menuFragmentViewModel$transformResponse$2.f56874a = fVar;
                menuFragmentViewModel$transformResponse$2.b = arrayList3;
                menuFragmentViewModel$transformResponse$2.f56875c = arrayList4;
                menuFragmentViewModel$transformResponse$2.f56876d = z;
                menuFragmentViewModel$transformResponse$2.f56879g = 1;
                objD = kotlinx.coroutines.n.D(dVar4, menuFragmentViewModel$transformResponse$viewModels$1, menuFragmentViewModel$transformResponse$2);
                if (objD != coroutineSingletons) {
                    fVar2 = fVar;
                    arrayList = arrayList4;
                    arrayList2 = arrayList3;
                    z3 = z;
                }
                return coroutineSingletons;
            }
            z2 = false;
            z2 = false;
            if (fVar instanceof in.swiggy.android.tejas.g) {
                observableArrayList.clear();
                in.swiggy.android.tejas.g gVar = (in.swiggy.android.tejas.g) fVar;
                observableArrayList.add(I4(gVar));
                observableBoolean3.f(false);
                aVar8.b(false, gVar.a(), p0.c());
                this.N2 = true;
            }
            jVar = ((in.swiggy.android.commons.utils.contextservice.b) V3()).b;
            if (jVar.q) {
                jVar.e();
                jVar.q = z2;
            }
            return Unit.f87273a;
        }
        if (i7 == 1) {
            z3 = menuFragmentViewModel$transformResponse$2.f56876d;
            arrayList = menuFragmentViewModel$transformResponse$2.f56875c;
            arrayList2 = menuFragmentViewModel$transformResponse$2.b;
            fVar2 = menuFragmentViewModel$transformResponse$2.f56874a;
            kotlin.l.b(objD);
            r14 = 0;
        } else {
            if (i7 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z3 = menuFragmentViewModel$transformResponse$2.f56876d;
            arrayList = menuFragmentViewModel$transformResponse$2.f56875c;
            fVar3 = menuFragmentViewModel$transformResponse$2.f56874a;
            kotlin.l.b(objD);
            observableBoolean3 = observableBoolean3;
            r15 = 0;
        }
        dVarF = ((in.swiggy.android.listingkit.f) this.n4.getF87262a()).f();
        if (dVarF != null) {
            dVarF.f32108h = arrayList.size();
        }
        hVar = (in.swiggy.android.tejas.h) fVar3;
        listI = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).i();
        listI.getClass();
        restaurantA = Z4().a();
        if (restaurantA != null || (bool3 = restaurantA.isGuiltFreeBrand) == null) {
            zBooleanValue = false;
        } else {
            zBooleanValue = bool3.booleanValue();
        }
        aVar = this.p2;
        if (aVar != null) {
            Intrinsics.l("appBuildDetails");
            throw r15;
        }
        if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVar).a())) {
            String string2 = f4().getString(in.swiggy.android.menupage.k.menu_text);
            Locale locale = Locale.ROOT;
            strQ = o6.q(locale, string2, locale);
        } else {
            value = J4().getValue("menu_fab_label");
            if (Intrinsics.e(value, "test_dishes")) {
                String string3 = f4().getString(in.swiggy.android.menupage.k.menu_fab_label_dishes);
                Locale locale2 = Locale.ROOT;
                strQ = o6.q(locale2, string3, locale2);
            } else if (Intrinsics.e(value, "test_items")) {
                String string4 = f4().getString(in.swiggy.android.menupage.k.menu_fab_label_items);
                Locale locale3 = Locale.ROOT;
                strQ = o6.q(locale3, string4, locale3);
            } else {
                String string5 = f4().getString(in.swiggy.android.menupage.k.menu_text);
                Locale locale4 = Locale.ROOT;
                strQ = o6.q(locale4, string5, locale4);
            }
        }
        dVar = this.M4;
        observableInt = dVar.I;
        observableInt2 = dVar.H;
        observableInt3 = dVar.G;
        z5 = z3;
        observableInt4 = dVar.F;
        observableInt5 = dVar.E;
        observableField = dVar.D;
        dVar.N.f(zBooleanValue);
        observableField2 = dVar.C;
        if (zBooleanValue) {
            observableField2.f(Integer.valueOf(in.swiggy.android.menupage.h.ic_guiltfree_fab));
            observableField.f(TextColor.TEXT_COLOR_MED_EMPHASIS);
            observableInt5.f(dVar.r0().n(in.swiggy.android.commonsui.ui.g.dimen_2dp));
            observableInt4.f(in.swiggy.android.commonsui.ui.g.dimen_98dp);
            observableInt3.f(dVar.r0().n(in.swiggy.android.commonsui.ui.g.dimen_98dp));
            observableInt2.f(dVar.r0().n(in.swiggy.android.commonsui.ui.g.dimen_64dp));
            observableInt.f(dVar.r0().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
            dVar.K.f(dVar.r0().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
        } else {
            observableField2.f(Integer.valueOf(in.swiggy.android.menupage.h.ic_browse_menu));
            observableField.f(TextColor.TEXT_COLOR_HIGH_EMPHASIS);
            observableInt5.f(dVar.r0().n(in.swiggy.android.commonsui.ui.g.dimen_4dp));
            observableInt4.f(in.swiggy.android.commonsui.ui.g.dimen_74dp);
            observableInt3.f(dVar.r0().n(in.swiggy.android.commonsui.ui.g.dimen_74dp));
            observableInt2.f(dVar.r0().n(in.swiggy.android.commonsui.ui.g.dimen_74dp));
            observableInt.f(dVar.r0().n(in.swiggy.android.commonsui.ui.g.dimen_2dp));
            dVar.O.f(strQ);
        }
        vVar = this.H4;
        vVar.init();
        if (((Boolean) vVar.c0.getF87262a()).booleanValue() && (z5 || vVar.p0 == null)) {
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(vVar), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new MenuSearchViewModel$initLocalSearchIfNeeded$$inlined$ioScope$1(null, vVar), 2);
        }
        com.facebook.internal.x.L(new Callable() { // from class: in.swiggy.android.menupage.viewmodel.c
            @Override // java.util.concurrent.Callable
            public final Object call() {
                d dVar5 = dVar;
                ObservableBoolean observableBoolean4 = dVar5.p;
                Boolean boolValueOf2 = Boolean.valueOf(dVar5.f56907e.v.b);
                Boolean bool4 = Boolean.TRUE;
                observableBoolean4.f(boolValueOf2.equals(bool4));
                dVar5.o.f(true);
                dVar5.n.f(true);
                return bool4;
            }
        }, 100L, TimeUnit.MILLISECONDS, io.reactivex.android.schedulers.b.a());
        bundle = this.f57508a;
        if (bundle != null) {
            z6 = bundle.getBoolean("menuComparisonChrome", true);
        } else {
            z6 = true;
        }
        this.i4.f(z6);
        restaurantEntity = Z4().f56064a;
        if (restaurantEntity != null) {
            s4(restaurantEntity.getData().mId);
        }
        restaurantA2 = Z4().a();
        if (restaurantA2 != null) {
            restaurantA2.isSld = f5().getSld();
        }
        cart = D4().getCart();
        if (cart != null) {
            m0VarO = cart.o();
        } else {
            m0VarO = null;
        }
        if (m0VarO != null) {
            cart2 = D4().getCart();
            if (cart2 != null) {
                strG0 = cart2.g0();
            } else {
                strG0 = null;
            }
            restaurantA8 = Z4().a();
            if (restaurantA8 != null) {
                str19 = restaurantA8.mId;
            } else {
                str19 = null;
            }
            if (Intrinsics.e(strG0, str19) && (aVarB4 = B4()) != null && (m0VarO4 = aVarB4.o()) != null) {
                restaurantA9 = Z4().a();
                if (restaurantA9 != null) {
                    boolValueOf = Boolean.valueOf(restaurantA9.isSld);
                } else {
                    boolValueOf = null;
                }
                m0VarO4.i(Intrinsics.e(boolValueOf, Boolean.TRUE));
            }
        }
        str2 = "true";
        kVar = this.D;
        if (restaurantEntity != null) {
            Restaurant data3 = restaurantEntity.getData();
            zVar = this.L4;
            zVar.getClass();
            data3.getClass();
            zVar.G = data3;
            zVar.y.f(data3.p());
            bool = data3.disableSearch;
            if (bool != null) {
                zVar.A.f(bool.booleanValue());
            }
            ObservableInt observableInt6 = zVar.E;
            if (zVar.c()) {
                kVarB2 = zVar.b();
                i4 = in.swiggy.android.dls.f.colorBackgroundTertiary;
                aVar7 = zVar.f56965m;
                if (aVar7 != null) {
                    Intrinsics.l("appBuildDetails");
                    throw null;
                }
                appTypeA4 = ((in.swiggy.android.dependencyconfig.d) aVar7).a();
                appTypeA4.getClass();
                if (com.bumptech.glide.d.c0(appTypeA4)) {
                    i5 = in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light;
                } else if (appTypeA4 == AppType.Toing) {
                    i5 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Toing;
                } else {
                    i5 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light;
                }
                iT = kVarB2.t(i4, i5);
            } else {
                kVarB = zVar.b();
                i2 = in.swiggy.android.dls.f.colorBorderTertiary;
                aVar5 = zVar.f56965m;
                if (aVar5 != null) {
                    Intrinsics.l("appBuildDetails");
                    throw null;
                }
                appTypeA3 = ((in.swiggy.android.dependencyconfig.d) aVar5).a();
                appTypeA3.getClass();
                if (com.bumptech.glide.d.c0(appTypeA3)) {
                    i3 = in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light;
                } else if (appTypeA3 == AppType.Toing) {
                    i3 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Toing;
                } else {
                    i3 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light;
                }
                iT = kVarB.t(i2, i3);
            }
            observableInt6.f(iT);
            restaurant = zVar.G;
            if (restaurant != null || (bool2 = restaurant.hideGroupOrder) == null) {
                zBooleanValue2 = false;
            } else {
                zBooleanValue2 = bool2.booleanValue();
            }
            ObservableBoolean observableBoolean4 = zVar.z;
            if (zVar.b.b.b) {
                z8 = true;
            } else {
                if (zVar.f56954a.k()) {
                    aVar6 = zVar.f56963k;
                    if (aVar6 != null) {
                        Intrinsics.l(LogSubCategory.Action.USER);
                        throw null;
                    }
                    if (!((in.swiggy.android.repositories.saveablecontexts.f) aVar6).T() && !zVar.c() && !zBooleanValue2) {
                        z8 = true;
                    }
                }
                z8 = false;
            }
            observableBoolean4.f(z8);
            restaurant2 = zVar.G;
            if (restaurant2 != null || (strL = restaurant2.mName) == null) {
                strL = "";
            }
            if (zVar.f56955c != null) {
                if (restaurant2 != null) {
                    strO = restaurant2.k();
                } else {
                    strO = null;
                }
            } else if (restaurant2 != null) {
                strO = restaurant2.o();
            } else {
                strO = null;
            }
            if (strO != null) {
                bVar5 = zVar.f56960h;
                if (bVar5 != null) {
                    Intrinsics.l("pageSkeletonDataManager");
                    throw null;
                }
                restaurant4 = zVar.G;
                if (restaurant4 != null || (str18 = restaurant4.mId) == null) {
                    str18 = "";
                }
                strF = ((in.swiggy.android.discovery.datamanager.c) bVar5).f(str18);
                if (strF != null || StringsKt.T(strF)) {
                    strConcat = " • ".concat(strO);
                } else {
                    strConcat = " • ".concat(strF);
                }
                strL = com.airbnb.lottie.compose.a.l(strL, strConcat);
            }
            zVar.n.f(strL);
            String string6 = zVar.b().getString(in.swiggy.android.menupage.k.search_in);
            ObservableField observableField3 = zVar.s;
            restaurant3 = zVar.G;
            if (restaurant3 != null || (str16 = restaurant3.mName) == null) {
                str16 = "";
            }
            observableField3.f(string6 + " " + str16);
            zVar.u.f(true);
            observableBoolean = zVar.v;
            bVar4 = zVar.f56962j;
            if (bVar4 != null) {
                Intrinsics.l("xExperimentContext");
                throw null;
            }
            if (((in.swiggy.android.repositories.saveablecontexts.h) bVar4).b("enable_menu_voice_search", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT).equals("true") || zVar.c()) {
                z9 = false;
            } else {
                z9 = true;
            }
            observableBoolean.f(z9);
            in.swiggy.android.menu.header.g gVarU4 = U4();
            gVarU4.getClass();
            data2 = restaurantEntity.getData();
            if (data2 != null || (str17 = data2.mId) == null) {
                str17 = "";
            }
            gVarU4.y = str17;
            in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar10 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
            contextMetadata2 = restaurantEntity.getContextMetadata();
            if (contextMetadata2 != null) {
                requestId = contextMetadata2.getRequestId();
            } else {
                requestId = null;
            }
            String widgetId = restaurantEntity.getWidgetId();
            aVar10.getClass();
            gVarU4.u = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId);
            kVar.e1 = restaurantEntity.getData();
            kVar.C4();
            kVar.F4();
            kVar.c1.f(kVar.J4());
            dVarX4 = X4();
            Restaurant data4 = restaurantEntity.getData();
            dVarX4.getClass();
            data4.getClass();
            dVarX4.L = data4;
            str3 = "xExperimentContext";
            dVarX4.P = com.facebook.appevents.j.Q(((in.swiggy.android.repositories.saveablecontexts.h) dVarX4.g4()).b("cart_reject_api_throttle", "0"), FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
            if (dVarX4.k4()) {
                dVarX4.m4();
                lambdaSubscriber2 = dVarX4.K;
                if (lambdaSubscriber2 != null) {
                    lambdaSubscriber2.dispose();
                }
                io.reactivex.processors.c cVar = dVarX4.J;
                long j2 = (long) (dVarX4.P * 1000.0d);
                cVar.getClass();
                io.reactivex.s sVar = io.reactivex.schedulers.f.b;
                io.reactivex.internal.functions.d.b(sVar, "scheduler is null");
                io.reactivex.disposables.b bVarL = new n0(cVar, j2, sVar).p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a()).l(new in.swiggy.android.feature.menuv2.viewmodel.b(5, new in.swiggy.android.feature.menuv2.viewmodel.a(dVarX4, 2)), new in.swiggy.android.feature.menuv2.viewmodel.b(0, new in.swiggy.android.dosplitbill.presentation.ui.b(29)));
                dVarX4.K = (LambdaSubscriber) bVarL;
                dVarX4.w.b(bVarL);
            }
            r1 r1Var = new r1(28);
            r1 r1Var2 = new r1(29);
            try {
                value3 = kVar.o4().getValue("android_menu_progress_bar_debouncing_value");
                if (value3 == null) {
                    value3 = "1";
                }
                dQ2 = com.facebook.appevents.j.Q(value3, Double.parseDouble("1"));
                dQ = com.facebook.appevents.j.Q(((in.swiggy.android.repositories.saveablecontexts.h) kVar.g4()).b("cart_reject_api_throttle", "0"), FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
                if (kVar.J4()) {
                    dQ = dQ2;
                }
            } catch (Exception e2) {
                if (kVar.getClass().isAnonymousClass()) {
                    name = kVar.getClass().getName();
                    if (name.length() > 23) {
                        name = name.substring(name.length() - 23, name.length());
                    }
                } else {
                    name = kVar.getClass().getSimpleName();
                    if (name.length() > 23) {
                        name = name.substring(0, 23);
                    }
                }
                in.swiggy.android.commons.utils.w.e(name, e2.toString());
                dQ = 1.5d;
            }
            lambdaSubscriber = kVar.A1;
            if (lambdaSubscriber != null) {
                lambdaSubscriber.dispose();
            }
            io.reactivex.processors.c cVar2 = kVar.y1;
            in.swiggy.android.mvvm.viewmodels.f fVar6 = new in.swiggy.android.mvvm.viewmodels.f(3, new in.swiggy.android.mvvm.viewmodels.g(kVar, 1));
            cVar2.getClass();
            io.reactivex.disposables.b bVarL2 = new io.reactivex.internal.operators.flowable.n(cVar2, fVar6, io.reactivex.internal.functions.c.f86442d).e((long) (dQ * 1000.0d)).p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a()).l(new in.swiggy.android.mvvm.viewmodels.f(4, new in.swiggy.android.dls.compose.filterchip.dropdown.a(13, kVar, r1Var, r1Var2)), new in.swiggy.android.mvvm.viewmodels.f(5, new in.swiggy.android.mvvm.viewmodels.g(kVar, 2)));
            kVar.A1 = (LambdaSubscriber) bVarL2;
            kVar.p1.b(bVarL2);
            kVar.E4(true);
            observableBoolean2 = this.n3;
            if (observableBoolean2.b && restaurantEntity.getData().p()) {
                observableBoolean2.f(false);
            }
        } else {
            str3 = "xExperimentContext";
            str2 = "true";
        }
        if (z5 && !kVar.J4()) {
            Lazy lazy = this.O4;
            bVar2 = (in.swiggy.android.menu.componentviewmodel.pop.b) lazy.getF87262a();
            if (bVar2 != null) {
                restaurantA7 = Z4().a();
                bVar2.H = restaurantA7;
                if (restaurantA7 != null) {
                    str15 = restaurantA7.mId;
                } else {
                    str15 = null;
                }
                aVarL4 = bVar2.l4();
                if (aVarL4 != null || (m0VarO3 = aVarL4.o()) == null) {
                    strC = null;
                } else {
                    strC = m0VarO3.c();
                }
                if (Intrinsics.e(str15, strC) && (aVarL5 = bVar2.l4()) != null && (m0VarO2 = aVarL5.o()) != null) {
                    if (restaurantA7 != null) {
                        list2 = restaurantA7.nudgeBanners;
                    } else {
                        list2 = null;
                    }
                    m0VarO2.nudgeBanners = list2;
                }
            }
            bVar3 = (in.swiggy.android.menu.componentviewmodel.pop.b) lazy.getF87262a();
            if (bVar3 != null) {
                bVar3.i4();
            }
        }
        fVarQ4 = Q4(listI);
        if (fVarQ4 != null && (contextMetadata = fVarQ4.getContextMetadata()) != null) {
            contextMetadata.getRequestId();
        }
        bVar = this.A0;
        if (bVar != null) {
            Intrinsics.l(str3);
            throw null;
        }
        zO = com.facebook.appevents.j.O(((in.swiggy.android.repositories.saveablecontexts.h) bVar).b("show_serviceability_timer", str2), com.facebook.appevents.j.O(str2, false));
        restaurantA3 = Z4().a();
        if (restaurantA3 != null) {
            if (zO || !restaurantA3.q()) {
                iFeatureFlagsJ4 = J4();
                if (in.swiggy.android.discovery.viewmodels.l.b == null) {
                    value2 = iFeatureFlagsJ4.getValue("android_ipl_2025_config");
                    try {
                        kotlinx.serialization.json.a aVar11 = kotlinx.serialization.json.b.f88604d;
                        if (value2 == null) {
                            value2 = "";
                        }
                        aVar11.getClass();
                        in.swiggy.android.discovery.viewmodels.l.b = (in.swiggy.matchhours.utils.f) aVar11.b(value2, in.swiggy.matchhours.utils.f.Companion.serializer());
                    } catch (Exception unused2) {
                        in.swiggy.android.discovery.viewmodels.l.b = null;
                    }
                }
            } else {
                SimpleDateFormat simpleDateFormat = in.swiggy.android.menu.header.j.T;
                RestaurantAvailability restaurantAvailability = restaurantA3.availability;
                String str20 = restaurantAvailability != null ? restaurantAvailability.nextCloseTime : null;
                Z4();
                in.swiggy.android.repositories.interfaces.b bVarG4 = g4();
                if (str20 == null || str20.length() == 0) {
                    iFeatureFlagsJ4 = J4();
                    if (in.swiggy.android.discovery.viewmodels.l.b == null) {
                        value2 = iFeatureFlagsJ4.getValue("android_ipl_2025_config");
                        kotlinx.serialization.json.a aVar12 = kotlinx.serialization.json.b.f88604d;
                        if (value2 == null) {
                            value2 = "";
                        }
                        aVar12.getClass();
                        in.swiggy.android.discovery.viewmodels.l.b = (in.swiggy.matchhours.utils.f) aVar12.b(value2, in.swiggy.matchhours.utils.f.Companion.serializer());
                    }
                } else {
                    long jT = in.swiggy.android.accounts.utils.b.t(str20);
                    long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                    int iG = in.swiggy.android.accounts.utils.b.G(bVarG4);
                    if (jT <= jCurrentTimeMillis || jT - jCurrentTimeMillis > iG) {
                        iFeatureFlagsJ4 = J4();
                        if (in.swiggy.android.discovery.viewmodels.l.b == null) {
                            value2 = iFeatureFlagsJ4.getValue("android_ipl_2025_config");
                            kotlinx.serialization.json.a aVar13 = kotlinx.serialization.json.b.f88604d;
                            if (value2 == null) {
                                value2 = "";
                            }
                            aVar13.getClass();
                            in.swiggy.android.discovery.viewmodels.l.b = (in.swiggy.matchhours.utils.f) aVar13.b(value2, in.swiggy.matchhours.utils.f.Companion.serializer());
                        }
                    } else {
                        A5(restaurantA3, T4().e());
                    }
                }
            }
        }
        if (com.facebook.appevents.j.O(i5().getString("menu_pull_to_refresh", str2), false) || !Intrinsics.e(c5().Y1.b, Boolean.FALSE)) {
            z7 = false;
        } else {
            z7 = true;
        }
        this.F2.f(z7);
        strH = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).h();
        lJ = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).j();
        if (lJ != null) {
            jLongValue = lJ.longValue();
        } else {
            jLongValue = 0;
        }
        eVarC5 = c5();
        sb = new StringBuilder();
        if (com.google.android.play.core.appupdate.b.v0(eVarC5.W)) {
            sb.append("t=" + eVarC5.W);
        }
        if (com.google.android.play.core.appupdate.b.v0(eVarC5.V)) {
            sb.append("~collid=" + eVarC5.V);
        }
        String string7 = sb.toString();
        if (strH == null) {
            str4 = "null";
        } else {
            str4 = strH;
        }
        in.swiggy.android.analytics.attribution.a aVar14 = new in.swiggy.android.analytics.attribution.a(null, null, null, null, null, null, strH, null, string7, null, str4, null, null, null, 15039);
        str5 = this.l4;
        if (str5 == null) {
            str6 = "";
        } else {
            str6 = str5;
        }
        b4().k(new in.swiggy.android.analytics.attribution.b("menu", (String) null, str6, (String) null, aVar14, 42));
        in.swiggy.android.analytics.interfaces.a aVarB5 = b4();
        restaurantA4 = Z4().a();
        if (restaurantA4 != null) {
            str7 = null;
        } else if (restaurantA4.q()) {
            str7 = "serviceable";
        } else if (restaurantA4.s()) {
            str7 = "closed";
        } else {
            str7 = "unservicable";
        }
        aVarB5.u(strH, String.valueOf(jLongValue), kotlin.collections.z.c(str7));
        c5().k().b = strH;
        in.swiggy.android.tejas.feature.listing.l lVar = (in.swiggy.android.tejas.feature.listing.l) hVar.c();
        lVar.getClass();
        str8 = "menu";
        if (z5 || !lVar.i().isEmpty()) {
            z2 = false;
            z2 = false;
            z2 = false;
            if (!z5 && lVar.i().isEmpty()) {
                in.swiggy.android.logging.listing.a.e(aVar8, false, "empty response", null, new HashMap(), 12);
            }
        } else {
            if (!D5()) {
                observableArrayList.clear();
                final in.swiggy.android.logging.error.a aVar15 = new in.swiggy.android.logging.error.a("menu", this.z4);
                final in.swiggy.android.menupage.factories.d dVar5 = this.Q4;
                dVar5.getClass();
                int i9 = in.swiggy.android.searchresults.i.error_no_results;
                final String string8 = dVar5.d().getString(in.swiggy.android.commonsui.ui.n.misc_error_title);
                final String string9 = dVar5.d().getString(in.swiggy.android.commonsui.ui.n.misc_error_message);
                final String string10 = dVar5.d().getString(in.swiggy.android.menupage.k.retry);
                final Function0 function0 = dVar5.f68398c;
                in.swiggy.android.viewmodelfactoryutils.f fVar7 = dVar5.f68397a;
                in.swiggy.android.commonsui.model.c cVar3 = new in.swiggy.android.commonsui.model.c(i9);
                e0 e0Var = new e0() { // from class: in.swiggy.android.menupage.factories.c
                    @Override // in.swiggy.android.commons.utils.e0
                    public final void run() {
                        Function0 function1 = function0;
                        if (function1 != null) {
                            function1.invoke();
                        }
                        in.swiggy.android.logging.error.b.b(dVar5.b(), string8, string9, string10, "empty-response", aVar15, null);
                    }
                };
                fVar7.getClass();
                fVar7.Y3(cVar3, string8, string9, string10, e0Var);
                in.swiggy.android.logging.error.b.e(dVar5.b(), string8, string9, "empty-response", aVar15, null, null, 96);
                in.swiggy.android.logging.error.b.c(dVar5.b(), string8, string9, string10, "empty-response", aVar15, null);
                observableArrayList.add(fVar7);
            }
            observableBoolean3.f(false);
            z2 = false;
            in.swiggy.android.logging.listing.a.e(aVar8, false, "empty response", null, new HashMap(), 12);
        }
        str9 = this.l4;
        if (str9 != null && !Intrinsics.e(this.q3, "similar_restaurants")) {
            aVar4 = this.p0;
            if (aVar4 != null) {
                Intrinsics.l("callbacksObservable");
                throw null;
            }
            aVar4.b(str9);
        }
        this.s4.f(true);
        observableBoolean3.f(z2);
        restaurantA5 = Z4().a();
        if (restaurantA5 != null) {
            map = new HashMap();
            str12 = restaurantA5.mId;
            if (str12 != null) {
                map.put(AFInAppEventParameterName.CONTENT_ID, str12);
            }
            map.put(AFInAppEventParameterName.CONTENT_TYPE, JSONArrayInstrumentation.toString(new JSONArray((Collection) a0.j("product", "local_service_business"))));
            map.put(AFInAppEventParameterName.REVENUE, Integer.valueOf(z2 ? 1 : 0));
            map.put(AFInAppEventParameterName.CURRENCY, "INR");
            aVarC4 = c4();
            aVar2 = this.p2;
            if (aVar2 != null) {
                Intrinsics.l("appBuildDetails");
                throw null;
            }
            appTypeA = ((in.swiggy.android.dependencyconfig.d) aVar2).a();
            appTypeA.getClass();
            if (in.swiggy.android.analytics.appsflyer.e.f29963a[appTypeA.ordinal()] == 1) {
                str13 = "af_toing_content_view";
            } else {
                str13 = AFInAppEventType.CONTENT_VIEW;
            }
            aVarC4.j(str13, map);
            aVarC5 = c4();
            aVar3 = this.p2;
            if (aVar3 != null) {
                Intrinsics.l("appBuildDetails");
                throw null;
            }
            appTypeA2 = ((in.swiggy.android.dependencyconfig.d) aVar3).a();
            appTypeA2.getClass();
            if (in.swiggy.android.analytics.firebase.d.f30003a[appTypeA2.ordinal()] == 1) {
                str14 = "toing_content_view";
            } else {
                str14 = "firebase_content_view";
            }
            try {
                if (aVarC5.c().y()) {
                    aVarC5.c().z(str14, map);
                }
            } catch (Throwable th) {
                in.swiggy.android.analytics.impl.a.i(th);
            }
        }
        restaurantA6 = Z4().a();
        dVar2 = this.G;
        if (restaurantA6 == null && !restaurantA6.isVeg && Z3().h() == 0) {
            c4().u(Z4().a(), dVar2, Boolean.TRUE);
        } else {
            c4().u(Z4().a(), dVar2, Boolean.FALSE);
        }
        if (!this.R2 && com.facebook.appevents.f.b) {
            c4().k("IRCTC_MenuPage", null);
            this.R2 = true;
            str11 = this.B;
            if (str11 != null && str11.length() != 0) {
                str8 = this.B;
            }
            in.swiggy.android.analytics.gtm.c cVarT = b4().t(str8, "irctc_menu_screen_view", "-", 9999);
            cVarT.getClass();
            b4().p(cVarT);
        }
        d6();
        dVar3 = this.R;
        dVarE = dVar3.e();
        if (dVarE != null) {
            com.google.android.material.snackbar.e eVar2 = dVar3.f56708e;
            eVar2.getClass();
            str10 = dVarE.f56313d;
            sharedPreferences = (SharedPreferences) eVar2.b;
            if (!Intrinsics.e(sharedPreferences.getString("lpg_reset_identifier", null), str10)) {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.remove("lpg_last_session_start_date");
                editorEdit.putBoolean("lpg_session_shown_flag", z2);
                editorEdit.putString("lpg_reset_identifier", str10);
                editorEdit.apply();
            }
        }
        if (com.google.android.play.core.appupdate.b.v0(f5().getItemId())) {
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new MenuFragmentViewModel$transformResponse$4(this, null), 3);
        }
        jVar = ((in.swiggy.android.commons.utils.contextservice.b) V3()).b;
        if (jVar.q && !jVar.f()) {
            jVar.e();
            jVar.q = z2;
        }
        return Unit.f87273a;
        List list4 = (List) objD;
        if (this.M3 == null) {
            this.M3 = Z4().a();
            String str21 = this.N3;
            if (str21 == null || str21.length() == 0) {
                Bundle bundle2 = this.f57508a;
                if (bundle2 == null || (string = bundle2.getString("launchReferrer")) == null) {
                    string = "";
                }
                R5(string);
            } else {
                String str22 = this.N3;
                if (str22 == null) {
                    str22 = "";
                }
                R5(str22);
            }
        }
        Restaurant restaurantA10 = Z4().a();
        Collection collection = (Collection) (restaurantA10 != null ? restaurantA10.requestContexts : r14);
        if (!(collection == null || collection.isEmpty())) {
            Restaurant restaurantA11 = Z4().a();
            if (restaurantA11 == null || (list = restaurantA11.requestContexts) == null || (listE0 = CollectionsKt.E0(list)) == null) {
                listE0 = EmptyList.f87280a;
            }
            this.A2 = listE0;
        }
        r4();
        arrayList.addAll(list4);
        in.swiggy.android.menupage.provider.e eVarC6 = c5();
        menuFragmentViewModel$transformResponse$2.f56874a = fVar2;
        menuFragmentViewModel$transformResponse$2.b = r14;
        menuFragmentViewModel$transformResponse$2.f56875c = arrayList;
        menuFragmentViewModel$transformResponse$2.f56876d = z3;
        menuFragmentViewModel$transformResponse$2.f56879g = 2;
        if (eVarC6.u(arrayList, arrayList2, menuFragmentViewModel$transformResponse$2) != coroutineSingletons) {
            fVar3 = fVar2;
            r15 = r14;
            dVarF = ((in.swiggy.android.listingkit.f) this.n4.getF87262a()).f();
            if (dVarF != null) {
                dVarF.f32108h = arrayList.size();
            }
            hVar = (in.swiggy.android.tejas.h) fVar3;
            listI = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).i();
            listI.getClass();
            restaurantA = Z4().a();
            if (restaurantA != null) {
                zBooleanValue = false;
            } else {
                zBooleanValue = false;
            }
            aVar = this.p2;
            if (aVar != null) {
                Intrinsics.l("appBuildDetails");
                throw r15;
            }
            if (com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVar).a())) {
                String string11 = f4().getString(in.swiggy.android.menupage.k.menu_text);
                Locale locale5 = Locale.ROOT;
                strQ = o6.q(locale5, string11, locale5);
            } else {
                value = J4().getValue("menu_fab_label");
                if (Intrinsics.e(value, "test_dishes")) {
                    String string12 = f4().getString(in.swiggy.android.menupage.k.menu_fab_label_dishes);
                    Locale locale6 = Locale.ROOT;
                    strQ = o6.q(locale6, string12, locale6);
                } else if (Intrinsics.e(value, "test_items")) {
                    String string13 = f4().getString(in.swiggy.android.menupage.k.menu_fab_label_items);
                    Locale locale7 = Locale.ROOT;
                    strQ = o6.q(locale7, string13, locale7);
                } else {
                    String string14 = f4().getString(in.swiggy.android.menupage.k.menu_text);
                    Locale locale8 = Locale.ROOT;
                    strQ = o6.q(locale8, string14, locale8);
                }
            }
            dVar = this.M4;
            observableInt = dVar.I;
            observableInt2 = dVar.H;
            observableInt3 = dVar.G;
            z5 = z3;
            observableInt4 = dVar.F;
            observableInt5 = dVar.E;
            observableField = dVar.D;
            dVar.N.f(zBooleanValue);
            observableField2 = dVar.C;
            if (zBooleanValue) {
                observableField2.f(Integer.valueOf(in.swiggy.android.menupage.h.ic_guiltfree_fab));
                observableField.f(TextColor.TEXT_COLOR_MED_EMPHASIS);
                observableInt5.f(dVar.r0().n(in.swiggy.android.commonsui.ui.g.dimen_2dp));
                observableInt4.f(in.swiggy.android.commonsui.ui.g.dimen_98dp);
                observableInt3.f(dVar.r0().n(in.swiggy.android.commonsui.ui.g.dimen_98dp));
                observableInt2.f(dVar.r0().n(in.swiggy.android.commonsui.ui.g.dimen_64dp));
                observableInt.f(dVar.r0().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
                dVar.K.f(dVar.r0().n(in.swiggy.android.commonsui.ui.g.dimen_16dp));
            } else {
                observableField2.f(Integer.valueOf(in.swiggy.android.menupage.h.ic_browse_menu));
                observableField.f(TextColor.TEXT_COLOR_HIGH_EMPHASIS);
                observableInt5.f(dVar.r0().n(in.swiggy.android.commonsui.ui.g.dimen_4dp));
                observableInt4.f(in.swiggy.android.commonsui.ui.g.dimen_74dp);
                observableInt3.f(dVar.r0().n(in.swiggy.android.commonsui.ui.g.dimen_74dp));
                observableInt2.f(dVar.r0().n(in.swiggy.android.commonsui.ui.g.dimen_74dp));
                observableInt.f(dVar.r0().n(in.swiggy.android.commonsui.ui.g.dimen_2dp));
                dVar.O.f(strQ);
            }
            vVar = this.H4;
            vVar.init();
            if (((Boolean) vVar.c0.getF87262a()).booleanValue()) {
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(vVar), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new MenuSearchViewModel$initLocalSearchIfNeeded$$inlined$ioScope$1(null, vVar), 2);
            }
            com.facebook.internal.x.L(new Callable() { // from class: in.swiggy.android.menupage.viewmodel.c
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    d dVar6 = dVar;
                    ObservableBoolean observableBoolean5 = dVar6.p;
                    Boolean boolValueOf2 = Boolean.valueOf(dVar6.f56907e.v.b);
                    Boolean bool4 = Boolean.TRUE;
                    observableBoolean5.f(boolValueOf2.equals(bool4));
                    dVar6.o.f(true);
                    dVar6.n.f(true);
                    return bool4;
                }
            }, 100L, TimeUnit.MILLISECONDS, io.reactivex.android.schedulers.b.a());
            bundle = this.f57508a;
            if (bundle != null) {
                z6 = bundle.getBoolean("menuComparisonChrome", true);
            } else {
                z6 = true;
            }
            this.i4.f(z6);
            restaurantEntity = Z4().f56064a;
            if (restaurantEntity != null) {
                s4(restaurantEntity.getData().mId);
            }
            restaurantA2 = Z4().a();
            if (restaurantA2 != null) {
                restaurantA2.isSld = f5().getSld();
            }
            cart = D4().getCart();
            if (cart != null) {
                m0VarO = cart.o();
            } else {
                m0VarO = null;
            }
            if (m0VarO != null) {
                cart2 = D4().getCart();
                if (cart2 != null) {
                    strG0 = cart2.g0();
                } else {
                    strG0 = null;
                }
                restaurantA8 = Z4().a();
                if (restaurantA8 != null) {
                    str19 = restaurantA8.mId;
                } else {
                    str19 = null;
                }
                if (Intrinsics.e(strG0, str19)) {
                    restaurantA9 = Z4().a();
                    if (restaurantA9 != null) {
                        boolValueOf = Boolean.valueOf(restaurantA9.isSld);
                    } else {
                        boolValueOf = null;
                    }
                    m0VarO4.i(Intrinsics.e(boolValueOf, Boolean.TRUE));
                }
            }
            str2 = "true";
            kVar = this.D;
            if (restaurantEntity != null) {
                Restaurant data5 = restaurantEntity.getData();
                zVar = this.L4;
                zVar.getClass();
                data5.getClass();
                zVar.G = data5;
                zVar.y.f(data5.p());
                bool = data5.disableSearch;
                if (bool != null) {
                    zVar.A.f(bool.booleanValue());
                }
                ObservableInt observableInt7 = zVar.E;
                if (zVar.c()) {
                    kVarB2 = zVar.b();
                    i4 = in.swiggy.android.dls.f.colorBackgroundTertiary;
                    aVar7 = zVar.f56965m;
                    if (aVar7 != null) {
                        Intrinsics.l("appBuildDetails");
                        throw null;
                    }
                    appTypeA4 = ((in.swiggy.android.dependencyconfig.d) aVar7).a();
                    appTypeA4.getClass();
                    if (com.bumptech.glide.d.c0(appTypeA4)) {
                        i5 = in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light;
                    } else if (appTypeA4 == AppType.Toing) {
                        i5 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Toing;
                    } else {
                        i5 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light;
                    }
                    iT = kVarB2.t(i4, i5);
                } else {
                    kVarB = zVar.b();
                    i2 = in.swiggy.android.dls.f.colorBorderTertiary;
                    aVar5 = zVar.f56965m;
                    if (aVar5 != null) {
                        Intrinsics.l("appBuildDetails");
                        throw null;
                    }
                    appTypeA3 = ((in.swiggy.android.dependencyconfig.d) aVar5).a();
                    appTypeA3.getClass();
                    if (com.bumptech.glide.d.c0(appTypeA3)) {
                        i3 = in.swiggy.android.dls.q.Theme_Swiggy_Instamart_Light;
                    } else if (appTypeA3 == AppType.Toing) {
                        i3 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Toing;
                    } else {
                        i3 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light;
                    }
                    iT = kVarB.t(i2, i3);
                }
                observableInt7.f(iT);
                restaurant = zVar.G;
                if (restaurant != null) {
                    zBooleanValue2 = false;
                } else {
                    zBooleanValue2 = false;
                }
                ObservableBoolean observableBoolean5 = zVar.z;
                if (zVar.b.b.b) {
                    z8 = true;
                } else {
                    if (zVar.f56954a.k()) {
                        aVar6 = zVar.f56963k;
                        if (aVar6 != null) {
                            Intrinsics.l(LogSubCategory.Action.USER);
                            throw null;
                        }
                        if (!((in.swiggy.android.repositories.saveablecontexts.f) aVar6).T()) {
                        }
                    }
                    z8 = false;
                }
                observableBoolean5.f(z8);
                restaurant2 = zVar.G;
                if (restaurant2 != null) {
                    strL = "";
                } else {
                    strL = "";
                }
                if (zVar.f56955c != null) {
                    if (restaurant2 != null) {
                        strO = restaurant2.k();
                    } else {
                        strO = null;
                    }
                } else if (restaurant2 != null) {
                    strO = restaurant2.o();
                } else {
                    strO = null;
                }
                if (strO != null) {
                    bVar5 = zVar.f56960h;
                    if (bVar5 != null) {
                        Intrinsics.l("pageSkeletonDataManager");
                        throw null;
                    }
                    restaurant4 = zVar.G;
                    if (restaurant4 != null) {
                        str18 = "";
                    } else {
                        str18 = "";
                    }
                    strF = ((in.swiggy.android.discovery.datamanager.c) bVar5).f(str18);
                    if (strF != null) {
                        strConcat = " • ".concat(strO);
                    } else {
                        strConcat = " • ".concat(strO);
                    }
                    strL = com.airbnb.lottie.compose.a.l(strL, strConcat);
                }
                zVar.n.f(strL);
                String string15 = zVar.b().getString(in.swiggy.android.menupage.k.search_in);
                ObservableField observableField4 = zVar.s;
                restaurant3 = zVar.G;
                if (restaurant3 != null) {
                    str16 = "";
                } else {
                    str16 = "";
                }
                observableField4.f(string15 + " " + str16);
                zVar.u.f(true);
                observableBoolean = zVar.v;
                bVar4 = zVar.f56962j;
                if (bVar4 != null) {
                    Intrinsics.l("xExperimentContext");
                    throw null;
                }
                if (((in.swiggy.android.repositories.saveablecontexts.h) bVar4).b("enable_menu_voice_search", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT).equals("true")) {
                    z9 = false;
                } else {
                    z9 = false;
                }
                observableBoolean.f(z9);
                in.swiggy.android.menu.header.g gVarU5 = U4();
                gVarU5.getClass();
                data2 = restaurantEntity.getData();
                if (data2 != null) {
                    str17 = "";
                } else {
                    str17 = "";
                }
                gVarU5.y = str17;
                in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar16 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
                contextMetadata2 = restaurantEntity.getContextMetadata();
                if (contextMetadata2 != null) {
                    requestId = contextMetadata2.getRequestId();
                } else {
                    requestId = null;
                }
                String widgetId2 = restaurantEntity.getWidgetId();
                aVar16.getClass();
                gVarU5.u = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.c(requestId, widgetId2);
                kVar.e1 = restaurantEntity.getData();
                kVar.C4();
                kVar.F4();
                kVar.c1.f(kVar.J4());
                dVarX4 = X4();
                Restaurant data6 = restaurantEntity.getData();
                dVarX4.getClass();
                data6.getClass();
                dVarX4.L = data6;
                str3 = "xExperimentContext";
                dVarX4.P = com.facebook.appevents.j.Q(((in.swiggy.android.repositories.saveablecontexts.h) dVarX4.g4()).b("cart_reject_api_throttle", "0"), FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
                if (dVarX4.k4()) {
                    dVarX4.m4();
                    lambdaSubscriber2 = dVarX4.K;
                    if (lambdaSubscriber2 != null) {
                        lambdaSubscriber2.dispose();
                    }
                    io.reactivex.processors.c cVar4 = dVarX4.J;
                    long j3 = (long) (dVarX4.P * 1000.0d);
                    cVar4.getClass();
                    io.reactivex.s sVar2 = io.reactivex.schedulers.f.b;
                    io.reactivex.internal.functions.d.b(sVar2, "scheduler is null");
                    io.reactivex.disposables.b bVarL3 = new n0(cVar4, j3, sVar2).p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a()).l(new in.swiggy.android.feature.menuv2.viewmodel.b(5, new in.swiggy.android.feature.menuv2.viewmodel.a(dVarX4, 2)), new in.swiggy.android.feature.menuv2.viewmodel.b(0, new in.swiggy.android.dosplitbill.presentation.ui.b(29)));
                    dVarX4.K = (LambdaSubscriber) bVarL3;
                    dVarX4.w.b(bVarL3);
                }
                r1 r1Var3 = new r1(28);
                r1 r1Var4 = new r1(29);
                value3 = kVar.o4().getValue("android_menu_progress_bar_debouncing_value");
                if (value3 == null) {
                    value3 = "1";
                }
                dQ2 = com.facebook.appevents.j.Q(value3, Double.parseDouble("1"));
                dQ = com.facebook.appevents.j.Q(((in.swiggy.android.repositories.saveablecontexts.h) kVar.g4()).b("cart_reject_api_throttle", "0"), FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
                if (kVar.J4()) {
                    dQ = dQ2;
                }
                lambdaSubscriber = kVar.A1;
                if (lambdaSubscriber != null) {
                    lambdaSubscriber.dispose();
                }
                io.reactivex.processors.c cVar5 = kVar.y1;
                in.swiggy.android.mvvm.viewmodels.f fVar8 = new in.swiggy.android.mvvm.viewmodels.f(3, new in.swiggy.android.mvvm.viewmodels.g(kVar, 1));
                cVar5.getClass();
                io.reactivex.disposables.b bVarL4 = new io.reactivex.internal.operators.flowable.n(cVar5, fVar8, io.reactivex.internal.functions.c.f86442d).e((long) (dQ * 1000.0d)).p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a()).l(new in.swiggy.android.mvvm.viewmodels.f(4, new in.swiggy.android.dls.compose.filterchip.dropdown.a(13, kVar, r1Var3, r1Var4)), new in.swiggy.android.mvvm.viewmodels.f(5, new in.swiggy.android.mvvm.viewmodels.g(kVar, 2)));
                kVar.A1 = (LambdaSubscriber) bVarL4;
                kVar.p1.b(bVarL4);
                kVar.E4(true);
                observableBoolean2 = this.n3;
                if (observableBoolean2.b) {
                    observableBoolean2.f(false);
                }
            } else {
                str3 = "xExperimentContext";
                str2 = "true";
            }
            if (z5) {
                Lazy lazy2 = this.O4;
                bVar2 = (in.swiggy.android.menu.componentviewmodel.pop.b) lazy2.getF87262a();
                if (bVar2 != null) {
                    restaurantA7 = Z4().a();
                    bVar2.H = restaurantA7;
                    if (restaurantA7 != null) {
                        str15 = restaurantA7.mId;
                    } else {
                        str15 = null;
                    }
                    aVarL4 = bVar2.l4();
                    if (aVarL4 != null) {
                        strC = null;
                    } else {
                        strC = null;
                    }
                    if (Intrinsics.e(str15, strC)) {
                        if (restaurantA7 != null) {
                            list2 = restaurantA7.nudgeBanners;
                        } else {
                            list2 = null;
                        }
                        m0VarO2.nudgeBanners = list2;
                    }
                }
                bVar3 = (in.swiggy.android.menu.componentviewmodel.pop.b) lazy2.getF87262a();
                if (bVar3 != null) {
                    bVar3.i4();
                }
            }
            fVarQ4 = Q4(listI);
            if (fVarQ4 != null) {
                contextMetadata.getRequestId();
            }
            bVar = this.A0;
            if (bVar != null) {
                Intrinsics.l(str3);
                throw null;
            }
            zO = com.facebook.appevents.j.O(((in.swiggy.android.repositories.saveablecontexts.h) bVar).b("show_serviceability_timer", str2), com.facebook.appevents.j.O(str2, false));
            restaurantA3 = Z4().a();
            if (restaurantA3 != null) {
                if (zO) {
                    iFeatureFlagsJ4 = J4();
                    if (in.swiggy.android.discovery.viewmodels.l.b == null) {
                        value2 = iFeatureFlagsJ4.getValue("android_ipl_2025_config");
                        kotlinx.serialization.json.a aVar17 = kotlinx.serialization.json.b.f88604d;
                        if (value2 == null) {
                            value2 = "";
                        }
                        aVar17.getClass();
                        in.swiggy.android.discovery.viewmodels.l.b = (in.swiggy.matchhours.utils.f) aVar17.b(value2, in.swiggy.matchhours.utils.f.Companion.serializer());
                    }
                } else {
                    iFeatureFlagsJ4 = J4();
                    if (in.swiggy.android.discovery.viewmodels.l.b == null) {
                        value2 = iFeatureFlagsJ4.getValue("android_ipl_2025_config");
                        kotlinx.serialization.json.a aVar18 = kotlinx.serialization.json.b.f88604d;
                        if (value2 == null) {
                            value2 = "";
                        }
                        aVar18.getClass();
                        in.swiggy.android.discovery.viewmodels.l.b = (in.swiggy.matchhours.utils.f) aVar18.b(value2, in.swiggy.matchhours.utils.f.Companion.serializer());
                    }
                }
            }
            if (com.facebook.appevents.j.O(i5().getString("menu_pull_to_refresh", str2), false)) {
                z7 = false;
            } else {
                z7 = false;
            }
            this.F2.f(z7);
            strH = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).h();
            lJ = ((in.swiggy.android.tejas.feature.listing.l) hVar.c()).j();
            if (lJ != null) {
                jLongValue = lJ.longValue();
            } else {
                jLongValue = 0;
            }
            eVarC5 = c5();
            sb = new StringBuilder();
            if (com.google.android.play.core.appupdate.b.v0(eVarC5.W)) {
                sb.append("t=" + eVarC5.W);
            }
            if (com.google.android.play.core.appupdate.b.v0(eVarC5.V)) {
                sb.append("~collid=" + eVarC5.V);
            }
            String string16 = sb.toString();
            if (strH == null) {
                str4 = "null";
            } else {
                str4 = strH;
            }
            in.swiggy.android.analytics.attribution.a aVar19 = new in.swiggy.android.analytics.attribution.a(null, null, null, null, null, null, strH, null, string16, null, str4, null, null, null, 15039);
            str5 = this.l4;
            if (str5 == null) {
                str6 = "";
            } else {
                str6 = str5;
            }
            b4().k(new in.swiggy.android.analytics.attribution.b("menu", (String) null, str6, (String) null, aVar19, 42));
            in.swiggy.android.analytics.interfaces.a aVarB6 = b4();
            restaurantA4 = Z4().a();
            if (restaurantA4 != null) {
                str7 = null;
            } else if (restaurantA4.q()) {
                str7 = "serviceable";
            } else if (restaurantA4.s()) {
                str7 = "unservicable";
            } else {
                str7 = "closed";
            }
            aVarB6.u(strH, String.valueOf(jLongValue), kotlin.collections.z.c(str7));
            c5().k().b = strH;
            in.swiggy.android.tejas.feature.listing.l lVar2 = (in.swiggy.android.tejas.feature.listing.l) hVar.c();
            lVar2.getClass();
            str8 = "menu";
            if (z5) {
                z2 = false;
                z2 = false;
                z2 = false;
                if (!z5) {
                    in.swiggy.android.logging.listing.a.e(aVar8, false, "empty response", null, new HashMap(), 12);
                }
            } else {
                z2 = false;
                z2 = false;
                z2 = false;
                if (!z5) {
                    in.swiggy.android.logging.listing.a.e(aVar8, false, "empty response", null, new HashMap(), 12);
                }
            }
            str9 = this.l4;
            if (str9 != null) {
                aVar4 = this.p0;
                if (aVar4 != null) {
                    Intrinsics.l("callbacksObservable");
                    throw null;
                }
                aVar4.b(str9);
            }
            this.s4.f(true);
            observableBoolean3.f(z2);
            restaurantA5 = Z4().a();
            if (restaurantA5 != null) {
                map = new HashMap();
                str12 = restaurantA5.mId;
                if (str12 != null) {
                    map.put(AFInAppEventParameterName.CONTENT_ID, str12);
                }
                map.put(AFInAppEventParameterName.CONTENT_TYPE, JSONArrayInstrumentation.toString(new JSONArray((Collection) a0.j("product", "local_service_business"))));
                map.put(AFInAppEventParameterName.REVENUE, Integer.valueOf(z2 ? 1 : 0));
                map.put(AFInAppEventParameterName.CURRENCY, "INR");
                aVarC4 = c4();
                aVar2 = this.p2;
                if (aVar2 != null) {
                    Intrinsics.l("appBuildDetails");
                    throw null;
                }
                appTypeA = ((in.swiggy.android.dependencyconfig.d) aVar2).a();
                appTypeA.getClass();
                if (in.swiggy.android.analytics.appsflyer.e.f29963a[appTypeA.ordinal()] == 1) {
                    str13 = "af_toing_content_view";
                } else {
                    str13 = AFInAppEventType.CONTENT_VIEW;
                }
                aVarC4.j(str13, map);
                aVarC5 = c4();
                aVar3 = this.p2;
                if (aVar3 != null) {
                    Intrinsics.l("appBuildDetails");
                    throw null;
                }
                appTypeA2 = ((in.swiggy.android.dependencyconfig.d) aVar3).a();
                appTypeA2.getClass();
                if (in.swiggy.android.analytics.firebase.d.f30003a[appTypeA2.ordinal()] == 1) {
                    str14 = "toing_content_view";
                } else {
                    str14 = "firebase_content_view";
                }
                if (aVarC5.c().y()) {
                    aVarC5.c().z(str14, map);
                }
            }
            restaurantA6 = Z4().a();
            dVar2 = this.G;
            if (restaurantA6 == null) {
                c4().u(Z4().a(), dVar2, Boolean.FALSE);
            } else {
                c4().u(Z4().a(), dVar2, Boolean.FALSE);
            }
            if (!this.R2) {
                c4().k("IRCTC_MenuPage", null);
                this.R2 = true;
                str11 = this.B;
                if (str11 != null) {
                    str8 = this.B;
                }
                in.swiggy.android.analytics.gtm.c cVarT2 = b4().t(str8, "irctc_menu_screen_view", "-", 9999);
                cVarT2.getClass();
                b4().p(cVarT2);
            }
            d6();
            dVar3 = this.R;
            dVarE = dVar3.e();
            if (dVarE != null) {
                com.google.android.material.snackbar.e eVar3 = dVar3.f56708e;
                eVar3.getClass();
                str10 = dVarE.f56313d;
                sharedPreferences = (SharedPreferences) eVar3.b;
                if (!Intrinsics.e(sharedPreferences.getString("lpg_reset_identifier", null), str10)) {
                    SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
                    editorEdit2.remove("lpg_last_session_start_date");
                    editorEdit2.putBoolean("lpg_session_shown_flag", z2);
                    editorEdit2.putString("lpg_reset_identifier", str10);
                    editorEdit2.apply();
                }
            }
            if (com.google.android.play.core.appupdate.b.v0(f5().getItemId())) {
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new MenuFragmentViewModel$transformResponse$4(this, null), 3);
            }
            jVar = ((in.swiggy.android.commons.utils.contextservice.b) V3()).b;
            if (jVar.q) {
                jVar.e();
                jVar.q = z2;
            }
            return Unit.f87273a;
        }
        return coroutineSingletons;
    }

    public final h1 Z4() {
        h1 h1Var = this.Z;
        if (h1Var != null) {
            return h1Var;
        }
        Intrinsics.l("menuItemRestaurant");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0030  */
    public final void Z5() {
        int i2;
        ObservableBoolean observableBoolean;
        Object obj = this.P3.b;
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.e(obj, bool) || c5().C0 == null) {
            i2 = 8;
        } else {
            in.swiggy.android.menupage.widgetviewmodel.k kVar = c5().C0;
            if (Intrinsics.e((kVar == null || (observableBoolean = kVar.D) == null) ? null : Boolean.valueOf(observableBoolean.b), bool)) {
                i2 = 0;
            } else {
                i2 = 8;
            }
        }
        this.Q3.f(i2);
    }

    public final v a5() {
        return this.H4;
    }

    public final void a6() {
        in.swiggy.android.mvvm.viewmodels.k kVar = this.M4.f56907e;
        ICartService iCartServiceD4 = D4();
        if (kVar.W1 != iCartServiceD4) {
            kVar.W1 = iCartServiceD4;
            if (kVar.V1 != null) {
                kVar.C4();
                kVar.F4();
            }
        }
        if (this.L3) {
            ICartService iCartServiceD5 = D4();
            v vVar = this.H4;
            vVar.getClass();
            iCartServiceD5.getClass();
            vVar.o = iCartServiceD5;
            in.swiggy.android.menupage.provider.e eVarC5 = c5();
            ICartService iCartServiceD6 = D4();
            eVarC5.getClass();
            iCartServiceD6.getClass();
            eVarC5.G = iCartServiceD6;
        }
    }

    public final boolean b5() {
        return ((Boolean) this.d3.getF87262a()).booleanValue();
    }

    public final void b6(int i2, String str) {
        z zVar = this.L4;
        if (!Intrinsics.e(zVar.o.b, str == null ? "" : str)) {
            boolean z = i2 > zVar.x;
            ObservableInt observableInt = this.M4.M;
            if (z) {
                observableInt.f(1);
            } else {
                observableInt.f(-1);
            }
            observableInt.b();
        }
        zVar.d(i2, str);
        T5(zVar.t.b);
    }

    public final in.swiggy.android.menupage.provider.e c5() {
        return (in.swiggy.android.menupage.provider.e) this.T4.getF87262a();
    }

    public final void c6() {
        if (this.w2) {
            return;
        }
        this.w2 = true;
        in.swiggy.grouporder.a aVar = this.M;
        String str = aVar.f84377f;
        String str2 = aVar.f84378g;
        String str3 = this.l4;
        if (str == null || str2 == null || str3 == null) {
            return;
        }
        Y4().f56022a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.menucommons.datamodel.w(str, str2, str3, new l(this, 5))));
    }

    public final void d1() {
        RestaurantEntity restaurantEntity;
        RestaurantEntity restaurantEntity2;
        boolean zU5 = U5();
        d dVar = this.M4;
        ObservableArrayList observableArrayList = this.k4;
        if (zU5) {
            Ref$IntRef ref$IntRef = new Ref$IntRef();
            ref$IntRef.f87427a = -1;
            in.swiggy.android.mvvm.base.a aVar = c5().e().f56701c;
            if (aVar != null) {
                int iIndexOf = observableArrayList.indexOf(aVar);
                ref$IntRef.f87427a = iIndexOf;
                if (iIndexOf != -1) {
                    IFeatureFlags iFeatureFlagsJ4 = J4();
                    in.swiggy.android.repositories.interfaces.b bVarG4 = g4();
                    boolean zO = com.facebook.appevents.j.O(iFeatureFlagsJ4.getValue("android_enable_skip_to_dish_page"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
                    boolean zEquals = ((in.swiggy.android.repositories.saveablecontexts.h) bVarG4).b("search_skip_dish_add", "dish_page").equals("menu_page_with_cross_sell");
                    if (zO && zEquals) {
                        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new MenuFragmentViewModel$focusMenuItemWithCrossSell$1(aVar, this, ref$IntRef, null), 3);
                    }
                    if (Intrinsics.e((Boolean) c5().Y1.b, Boolean.TRUE)) {
                        U4().s.f(((in.swiggy.android.commons.utils.contextservice.b) V3()).b.c());
                    }
                    dVar.u.f(ref$IntRef.f87427a);
                }
            }
        } else if (c5().p1 != -1 && !this.L.b()) {
            dVar.u.f(c5().p1);
            dVar.L.f(true);
        }
        Object objFirstOrNull = CollectionsKt.firstOrNull(observableArrayList);
        h0 h0Var = objFirstOrNull instanceof h0 ? (h0) objFirstOrNull : null;
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new MenuFragmentViewModel$checkLaunchForPocketHeroPopUp$1((h0Var == null || (restaurantEntity2 = h0Var.f55877e) == null) ? null : restaurantEntity2.getData(), this, null), 3);
        Object objFirstOrNull2 = CollectionsKt.firstOrNull(observableArrayList);
        l0 l0Var = objFirstOrNull2 instanceof l0 ? (l0) objFirstOrNull2 : null;
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new MenuFragmentViewModel$checkLaunchForPocketHeroPopUp$1((l0Var == null || (restaurantEntity = l0Var.f55914e) == null) ? null : restaurantEntity.getData(), this, null), 3);
    }

    public final ObservableBoolean d5() {
        return this.C2;
    }

    public final void d6() {
        in.swiggy.grouporder.data.config.o oVar;
        String str;
        in.swiggy.grouporder.data.config.o oVar2;
        RestaurantEntity restaurantEntity = Z4().f56064a;
        String str2 = null;
        in.swiggy.android.tejas.commons.oldapi.models.restaurant.c groupCartData = restaurantEntity != null ? restaurantEntity.getGroupCartData() : null;
        if (groupCartData != null) {
            Integer statusCode = groupCartData.getStatusCode();
            String str3 = "";
            in.swiggy.grouporder.m mVar = this.L;
            if (statusCode != null && statusCode.intValue() == 0) {
                GroupUserType groupUserType = groupCartData.getGroupUserType();
                int i2 = groupUserType == null ? -1 : n.f56925a[groupUserType.ordinal()];
                in.swiggy.grouporder.a aVar = this.M;
                if (i2 == 1) {
                    mVar.f84535k.f(true);
                    mVar.f84534j.f(true);
                    aVar.f84373a.f(true);
                    aVar.b.f(true);
                    aVar.f84374c.f(groupCartData.getTitle());
                    O4().init();
                } else if (i2 != 2) {
                    String str4 = aVar.f84377f;
                    if (str4 != null && str4.length() != 0) {
                        c6();
                    }
                    mVar.f84535k.f(false);
                    mVar.f84534j.f(false);
                    aVar.f84373a.f(false);
                    aVar.b.f(false);
                    aVar.f84374c.f("");
                } else {
                    mVar.f84535k.f(false);
                    mVar.f84534j.f(true);
                    aVar.f84373a.f(false);
                    aVar.b.f(true);
                    aVar.f84374c.f(groupCartData.getTitle());
                    O4().init();
                }
                in.swiggy.android.mvvm.viewmodels.k kVar = this.D;
                if (kVar.k2 != null && kVar.p4().b.b) {
                    kVar.P.f(kVar.f4().n(in.swiggy.android.commonsui.ui.g.dimen_84dp));
                }
                in.swiggy.android.tejas.commons.oldapi.models.restaurant.e hostLocation = groupCartData.getHostLocation();
                if (hostLocation != null) {
                    mVar.f84533i = hostLocation;
                    aVar.f84375d = hostLocation;
                    return;
                }
                return;
            }
            if (statusCode != null && statusCode.intValue() == 87) {
                c6();
                return;
            }
            if (statusCode == null || statusCode.intValue() != 94) {
                in.swiggy.android.menu.impl.a aVarY4 = Y4();
                String strE = mVar.n;
                if (strE == null) {
                    dagger.a aVar2 = this.o2;
                    if (aVar2 == null) {
                        Intrinsics.l("userDetailsUseCase");
                        throw null;
                    }
                    strE = ((in.swiggy.android.dataencryption.userdetails.g) aVar2.get()).e();
                }
                in.swiggy.grouporder.data.config.u uVarE = mVar.e();
                if (uVarE != null && (oVar = uVarE.f84464e) != null && (str = oVar.b) != null) {
                    str3 = str;
                }
                aVarY4.l(strE, str3, false);
                return;
            }
            in.swiggy.android.menu.impl.a aVarY5 = Y4();
            String strE2 = mVar.n;
            if (strE2 == null) {
                dagger.a aVar3 = this.o2;
                if (aVar3 == null) {
                    Intrinsics.l("userDetailsUseCase");
                    throw null;
                }
                strE2 = ((in.swiggy.android.dataencryption.userdetails.g) aVar3.get()).e();
            }
            String statusMessage = groupCartData.getStatusMessage();
            if (statusMessage == null) {
                in.swiggy.grouporder.data.config.u uVarE2 = mVar.e();
                if (uVarE2 != null && (oVar2 = uVarE2.f84464e) != null) {
                    str2 = oVar2.b;
                }
                if (str2 != null) {
                    str3 = str2;
                }
            } else {
                str3 = statusMessage;
            }
            aVarY5.l(strE2, str3, false);
        }
    }

    public final in.swiggy.android.commonsui.analytics.d e5() {
        return (in.swiggy.android.commonsui.analytics.d) this.C4.getF87262a();
    }

    public final boolean e6() {
        ExpectationNotifier expectationNotifier;
        IconData icon;
        try {
            Restaurant restaurantA = Z4().a();
            if (restaurantA != null) {
                List<ExpectationNotifier> list = restaurantA.expectationNotifiers;
                boolean z = (list != null ? list.size() : 0) != 0;
                List<ExpectationNotifier> list2 = restaurantA.expectationNotifiers;
                boolean clickable = (list2 == null || (expectationNotifier = (ExpectationNotifier) CollectionsKt.W(0, list2)) == null || (icon = expectationNotifier.getIcon()) == null) ? false : icon.getClickable();
                String str = this.L.t;
                boolean z2 = str == null || str.length() == 0;
                if (z && clickable && z2 && !com.facebook.appevents.f.b) {
                    return true;
                }
            }
            return false;
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("MenuFragmentViewModel", e2);
            return false;
        }
    }

    public final PostableMenuRequest f5() {
        return (PostableMenuRequest) this.C3.getF87262a();
    }

    public final ObservableBoolean g5() {
        return this.h4;
    }

    public final Function0 h5() {
        return this.Y2;
    }

    public final SharedPreferences i5() {
        SharedPreferences sharedPreferences = this.Y1;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.l("sharedPreferences");
        throw null;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        String string;
        String string2;
        List requestContexts;
        String str;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart;
        m0 m0VarO;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart2;
        w1 w1Var = (w1) this.E.f57536a;
        in.swiggy.android.mvvm.viewmodels.k kVar = this.D;
        w1Var.d0(kVar);
        kVar.init();
        Bundle bundle = this.f57508a;
        this.l4 = bundle != null ? bundle.getString(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID) : null;
        Bundle bundle2 = this.f57508a;
        if (bundle2 == null || (string = bundle2.getString("launchReferrer")) == null) {
            string = "-";
        }
        this.z4 = string;
        Bundle bundle3 = this.f57508a;
        Boolean boolValueOf = bundle3 != null ? Boolean.valueOf(bundle3.getBoolean(CollectionLinkProcessor.QUERY_PARAM_IS_PROMOTED, false)) : null;
        Boolean bool = Boolean.TRUE;
        this.D3 = Intrinsics.e(boolValueOf, bool);
        Bundle bundle4 = this.f57508a;
        this.r3 = bundle4 != null ? bundle4.getString("source-widget-id") : null;
        Bundle bundle5 = this.f57508a;
        this.s3 = Intrinsics.e(bundle5 != null ? Boolean.valueOf(bundle5.getBoolean("sourceWidgetCached", false)) : null, bool);
        Bundle bundle6 = this.f57508a;
        if (bundle6 == null || (string2 = bundle6.getString("delivery_date")) == null) {
            string2 = "0";
        }
        this.H3 = Long.parseLong(string2);
        Bundle bundle7 = this.f57508a;
        this.O3 = bundle7 != null ? bundle7.getString("restaurant_meta_data") : null;
        Bundle bundle8 = this.f57508a;
        this.t3 = Intrinsics.e(bundle8 != null ? Boolean.valueOf(bundle8.getBoolean("is_seo_flow", false)) : null, bool);
        Bundle bundle9 = this.f57508a;
        this.u3 = bundle9 != null ? bundle9.getString("resolveMenuRestaurantName") : null;
        s4(this.l4);
        long j2 = 0;
        if (this.H3 == 0) {
            String str2 = this.l4;
            ICartService iCartServiceD4 = D4();
            if (kotlin.text.x.q(str2, (iCartServiceD4 == null || (cart2 = iCartServiceD4.getCart()) == null) ? null : cart2.g0(), false)) {
                ICartService iCartServiceD5 = D4();
                if (iCartServiceD5 != null && (cart = iCartServiceD5.getCart()) != null && (m0VarO = cart.o()) != null) {
                    j2 = m0VarO.occasionDate;
                }
                this.H3 = j2;
            }
        }
        in.swiggy.android.menu.componentviewmodel.pop.b bVar = (in.swiggy.android.menu.componentviewmodel.pop.b) this.O4.getF87262a();
        in.swiggy.android.mvvm.e eVar = this.P;
        in.swiggy.android.dagger.i iVar = eVar.f57536a;
        in.swiggy.android.dagger.i iVar2 = eVar.f57536a;
        ((w1) iVar).c0(bVar);
        d dVar = this.M4;
        dVar.getClass();
        w1 w1Var2 = (w1) iVar2;
        dVar.f56911i = (in.swiggy.android.analytics.interfaces.a) w1Var2.N.get();
        dVar.f56912j = (in.swiggy.android.commons.utils.a) w1Var2.f40467l.get();
        dVar.f56913k = (in.swiggy.android.mvvm.services.k) w1Var2.r.get();
        dagger.b bVar2 = this.b2;
        if (bVar2 == null) {
            Intrinsics.l("errorVmFactoryMembersInjector");
            throw null;
        }
        bVar2.injectMembers(this.Q4);
        dagger.b bVar3 = this.c2;
        if (bVar3 == null) {
            Intrinsics.l("toingVmFactoryMembersInjector");
            throw null;
        }
        bVar3.injectMembers(this.R4);
        w1 w1Var3 = (w1) iVar2;
        dagger.a aVarA = dagger.internal.b.a(w1Var3.f40465j);
        in.swiggy.android.logging.listing.a aVar = this.z3;
        aVar.b = aVarA;
        aVar.f55575c = (in.swiggy.android.commons.utils.contextservice.c) w1Var3.t.get();
        dagger.android.b bVar4 = this.X;
        if (bVar4 == null) {
            Intrinsics.l("injector");
            throw null;
        }
        v vVar = this.H4;
        bVar4.inject(vVar);
        ICartService iCartServiceD6 = D4();
        vVar.getClass();
        iCartServiceD6.getClass();
        vVar.o = iCartServiceD6;
        dagger.android.b bVar5 = this.X;
        if (bVar5 == null) {
            Intrinsics.l("injector");
            throw null;
        }
        bVar5.inject(c5());
        in.swiggy.android.menupage.provider.e eVarC5 = c5();
        ICartService iCartServiceD7 = D4();
        eVarC5.getClass();
        iCartServiceD7.getClass();
        eVarC5.G = iCartServiceD7;
        this.L3 = true;
        z zVar = this.L4;
        zVar.getClass();
        w1 w1Var4 = (w1) iVar2;
        zVar.f56960h = (in.swiggy.android.discovery.pageskeleton.datamanager.b) w1Var4.Z.get();
        zVar.f56961i = (in.swiggy.android.mvvm.services.k) w1Var4.r.get();
        zVar.f56962j = (in.swiggy.android.repositories.interfaces.b) w1Var4.f40466k.get();
        zVar.f56963k = (in.swiggy.android.repositories.interfaces.a) w1Var4.o.get();
        zVar.f56964l = (in.swiggy.android.commons.utils.contextservice.c) w1Var4.t.get();
        zVar.f56965m = (in.swiggy.android.commons.utils.a) w1Var4.f40467l.get();
        in.swiggy.android.menu.header.g gVarU4 = U4();
        gVarU4.getClass();
        w1 w1Var5 = (w1) iVar2;
        gVarU4.v = (in.swiggy.android.mvvm.services.k) w1Var5.r.get();
        gVarU4.w = (in.swiggy.android.analytics.interfaces.a) w1Var5.N.get();
        in.swiggy.android.feature.menuv2.viewmodel.d dVarX4 = X4();
        dVarX4.getClass();
        w1 w1Var6 = (w1) iVar2;
        dVarX4.f30499g = (in.swiggy.koordinates.compass.core.b) w1Var6.v.get();
        w1Var6.B();
        dVarX4.f30500h = (in.swiggy.android.compass.defaulting.d) w1Var6.x1.get();
        dVarX4.f30501i = (in.swiggy.android.repositories.saveablecontexts.d) w1Var6.I5.get();
        dVarX4.f30502j = (in.swiggy.android.repositories.interfaces.a) w1Var6.o.get();
        dVarX4.f30503k = (SharedPreferences) w1Var6.f40459d.get();
        dVarX4.f30504l = (in.swiggy.android.mvvm.services.k) w1Var6.r.get();
        dVarX4.f30505m = (in.swiggy.android.mvvm.services.k) w1Var6.r.get();
        dVarX4.n = (in.swiggy.android.analytics.interfaces.a) w1Var6.N.get();
        dVarX4.o = (in.swiggy.android.commons.utils.contextservice.c) w1Var6.t.get();
        dVarX4.p = (in.swiggy.android.commons.utils.contextservice.c) w1Var6.t.get();
        dVarX4.q = (in.swiggy.android.repositories.interfaces.b) w1Var6.f40466k.get();
        dVarX4.r = (in.swiggy.android.analytics.impl.a) w1Var6.Q.get();
        dVarX4.s = (in.swiggy.android.analytics.newrelic.b) w1Var6.f40465j.get();
        dVarX4.t = (in.swiggy.android.commonsui.view.fonts.d) w1Var6.u5.get();
        dVarX4.N = (IMroCartService) w1Var6.p0.get();
        in.swiggy.koordinates.compass.core.b bVar6 = this.Y;
        if (bVar6 == null) {
            Intrinsics.l("locationContext");
            throw null;
        }
        in.swiggy.koordinates.core.e eVar2 = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) bVar6).f85010f.getValue()).f84864a;
        this.U4 = new LatLng(eVar2.f85061a, eVar2.b);
        Bundle bundle10 = this.f57508a;
        this.o3 = bundle10 != null ? bundle10.getString("brandId") : null;
        Bundle bundle11 = this.f57508a;
        this.p3 = bundle11 != null ? bundle11.getString("sessionRef") : null;
        Bundle bundle12 = this.f57508a;
        this.q3 = bundle12 != null ? bundle12.getString("source") : null;
        Bundle bundle13 = this.f57508a;
        ArrayList<String> stringArrayList = bundle13 != null ? bundle13.getStringArrayList("restaurant_request_context") : null;
        if (stringArrayList == null || stringArrayList.isEmpty()) {
            List requestContexts2 = f5().getRequestContexts();
            if (requestContexts2 == null || requestContexts2.isEmpty() || (requestContexts = f5().getRequestContexts()) == null) {
                requestContexts = EmptyList.f87280a;
            }
        } else {
            Bundle bundle14 = this.f57508a;
            if (bundle14 == null || (requestContexts = bundle14.getStringArrayList("restaurant_request_context")) == null) {
                requestContexts = EmptyList.f87280a;
            }
        }
        this.A2 = requestContexts;
        r4();
        in.swiggy.grouporder.a aVar2 = this.M;
        aVar2.a();
        Bundle bundle15 = this.f57508a;
        String string3 = bundle15 != null ? bundle15.getString(CollectionLinkProcessor.QUERY_PARAM_REST_ID) : null;
        if (string3 == null) {
            Bundle bundle16 = this.f57508a;
            string3 = bundle16 != null ? bundle16.getString(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID) : null;
        }
        aVar2.f84376e = string3;
        Bundle bundle17 = this.f57508a;
        aVar2.f84377f = bundle17 != null ? bundle17.getString("group_cart_id") : null;
        Bundle bundle18 = this.f57508a;
        aVar2.f84378g = bundle18 != null ? bundle18.getString("host_name") : null;
        Bundle bundle19 = this.f57508a;
        this.L.n = bundle19 != null ? bundle19.getString("host_name") : null;
        if (this.t3) {
            in.swiggy.android.seo.a aVar3 = new in.swiggy.android.seo.a(i5().getString("app_launch_url", "-"), i5().getString("app_launch_referrer", "-"), false);
            SharedPreferences.Editor editorEdit = i5().edit();
            editorEdit.remove("app_launch_source");
            editorEdit.remove("app_launch_referrer");
            editorEdit.remove("app_launch_url");
            editorEdit.apply();
            if (aVar3.f64248h) {
                in.swiggy.android.analytics.gtm.c cVarN = b4().n(aVar3.f64247g, aVar3.f64246f, aVar3.f64242a, aVar3.b, aVar3.f64243c, aVar3.f64244d, aVar3.f64245e);
                cVarN.getClass();
                b4().e(cVarN);
            }
        }
        if (v4()) {
            O4().f55798k.wipe();
        }
        String str3 = this.o3;
        if (str3 == null || StringsKt.T(str3) || !((str = this.l4) == null || StringsKt.T(str))) {
            z5(this.l4);
        } else {
            y5(this.o3);
            if (!Intrinsics.e(K4().c(), this.o3)) {
                kotlinx.coroutines.flow.i.o(K4().e(new in.swiggy.android.tejas.feature.menu.swiggydirect.model.a(this.o3, this.p3)), ViewModelKt.getViewModelScope(this));
            }
        }
        this.e3 = ((in.swiggy.android.commons.utils.contextservice.b) V3()).u().z().intValue() + ((DisplayMetrics) ((in.swiggy.android.commons.utils.contextservice.b) V3()).u().f12685c).heightPixels;
        this.C2.z(new o(this, 1));
        kVar.v.z(new o(this, 2));
        D4().setOnCartChangedListener(this);
        this.K3 = true;
        d0 viewModelScope = ViewModelKt.getViewModelScope(this);
        kotlinx.coroutines.scheduling.e eVar3 = o0.f88175a;
        kotlinx.coroutines.n.w(viewModelScope, kotlinx.coroutines.scheduling.d.f88225a, null, new MenuFragmentViewModel$subscribeFirstItemAdded$1(this, null), 2);
        Integer numZ = ((in.swiggy.android.commons.utils.contextservice.b) V3()).u().z();
        if (numZ != null) {
            this.I2.f(numZ.intValue());
        }
        T4().i(new MenuFragmentViewModel$init$4(0, this, s.class, "observeMatchState", "observeMatchState()V", 0));
        int i2 = 3;
        this.q4.z(new o(this, i2));
        zVar.t.z(new o(this, 4));
        this.v.d(((in.swiggy.android.repositories.saveablecontexts.f) d4()).O.p(this.h3).i(this.i3).k(new h(new f(this, 8), 1)));
        FlowContext flowContext = this.O;
        vVar.w = flowContext;
        kVar.h2 = flowContext;
        kVar.t2 = new l(this, 6);
        ICartService iCartServiceD8 = D4();
        f fVar = new f(this, 9);
        iCartServiceD8.getClass();
        in.swiggy.android.repositories.cart.interfaces.cart.a cart3 = iCartServiceD8.getCart();
        if (cart3 == null) {
            iCartServiceD8.setOnCartChangedListener(new in.swiggy.android.cartkit.a(iCartServiceD8, new in.swiggy.android.feature.home.b(i2, iCartServiceD8, fVar), 1));
        } else {
            fVar.invoke(cart3);
        }
        o oVar = new o(this, 5);
        this.X2 = oVar;
        dVar.X.z(oVar);
        C4().f(ViewModelKt.getViewModelScope(this));
        in.swiggy.android.menupage.usecase.d dVar2 = this.R;
        in.swiggy.android.menupage.lpg.d dVarE = dVar2.e();
        if (dVarE != null) {
            dVar2.f56708e.t(dVarE);
        }
        dVar2.f56710g = this.l4;
    }

    public final ObservableBoolean j5() {
        return this.y4;
    }

    public final ObservableBoolean k5() {
        return this.T2;
    }

    public final ObservableField l5() {
        return this.r4;
    }

    public final ObservableInt m5() {
        return this.Q3;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0034  */
    /* JADX WARN: Code duplicated, block: B:19:0x0040  */
    @Override // in.swiggy.android.base.g
    public final void n4() {
        String strConcat;
        in.swiggy.android.analytics.gtm.b.d(this.x2);
        if (this.y && this.U1) {
            if (Intrinsics.e(this.m3, "-")) {
                strConcat = in.swiggy.android.analytics.gtm.b.f30011c;
                strConcat.getClass();
            } else {
                String str = this.m3;
                if (str == null) {
                    strConcat = "other";
                } else if (StringsKt.K(str, "com.whatsapp", false)) {
                    strConcat = "whatsapp";
                } else if (StringsKt.K(str, "com.facebook", false)) {
                    strConcat = "facebook";
                } else if (StringsKt.K(str, "com.instagram", false)) {
                    strConcat = "instagram";
                } else if (StringsKt.K(str, "com.telegram", false)) {
                    strConcat = "facebook";
                } else if (StringsKt.K(str, "com.signal", false)) {
                    strConcat = "instagram";
                } else {
                    strConcat = "other~".concat(str);
                }
            }
            this.m3 = strConcat;
            b4().p(b4().f(9999, "menu", "-", this.l4, this.m3));
        }
    }

    public final ObservableField n5() {
        return this.R3;
    }

    public final ObservableInt o5() {
        return this.I2;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.a
    public final void onCartChanged() {
        Restaurant data;
        in.swiggy.android.repositories.cart.interfaces.cart.a aVarB4 = B4();
        if (aVarB4 != null) {
            if (aVarB4.S() <= 0) {
                in.swiggy.android.repositories.cart.interfaces.cart.a aVarB5 = B4();
                if (aVarB5 != null) {
                    aVarB5.F(null);
                }
                in.swiggy.android.repositories.cart.interfaces.cart.a aVarB6 = B4();
                if (aVarB6 != null) {
                    aVarB6.R(null);
                }
            } else {
                in.swiggy.android.repositories.cart.interfaces.cart.a aVarB7 = B4();
                if (aVarB7 != null) {
                    PostableMenuRequest postableMenuRequestF5 = f5();
                    aVarB7.F(postableMenuRequestF5 != null ? postableMenuRequestF5.getOfferIds() : null);
                }
                in.swiggy.android.repositories.cart.interfaces.cart.a aVarB8 = B4();
                if (aVarB8 != null) {
                    PostableMenuRequest postableMenuRequestF6 = f5();
                    aVarB8.R(postableMenuRequestF6 != null ? postableMenuRequestF6.getCollectionId() : null);
                }
            }
        }
        boolean zBooleanValue = Boolean.valueOf(i5().getBoolean("IS_MENU_ON_PAUSE", true)).booleanValue();
        SharedPreferences.Editor editorEdit = i5().edit();
        editorEdit.putBoolean("CART_CHANGED", true);
        editorEdit.putBoolean("IS_CART_CHANGED_FROM_MENU", !zBooleanValue);
        editorEdit.apply();
        RestaurantEntity restaurantEntity = Z4().f56064a;
        boolean zE = (restaurantEntity == null || (data = restaurantEntity.getData()) == null) ? false : Intrinsics.e(data.hideGroupOrder, Boolean.FALSE);
        in.swiggy.grouporder.a aVar = this.M;
        if (zE && this.L.a(this.l4) && !aVar.f84379h && this.V1) {
            in.swiggy.android.menu.impl.a aVarY4 = Y4();
            String str = this.l4;
            aVarY4.f56022a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.menucommons.datamodel.o(str != null ? str : "", new i(this, 24))));
            aVar.f84379h = true;
        }
        if (!zBooleanValue) {
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new MenuFragmentViewModel$onCartChanged$3(this, null), 3);
        }
        if (zBooleanValue || ICartServiceProvider.isMroCartSession$default(this.S, null, 1, null)) {
            return;
        }
        in.swiggy.android.repositories.cart.interfaces.cart.a aVarB9 = B4();
        if ((aVarB9 != null ? aVarB9.S() : 0) <= 0 || !((in.swiggy.android.repositories.saveablecontexts.f) this.N).T() || aVar.b.b || com.facebook.appevents.f.b) {
            return;
        }
        C4().h();
    }

    @Override // in.swiggy.android.mvvm.viewmodels.e, androidx.lifecycle.ViewModel
    public final void onCleared() {
        if (this.K3) {
            D4().removeOnCartChangedListener(this);
            LambdaSubscriber lambdaSubscriber = this.J3;
            if (lambdaSubscriber != null) {
                SubscriptionHelper.cancel(lambdaSubscriber);
            }
            this.J3 = null;
            this.K3 = false;
        }
        super.onCleared();
        K4().f();
        io.reactivex.internal.disposables.a aVar = this.V;
        if (aVar == null) {
            Intrinsics.l("disposableContainer");
            throw null;
        }
        if (aVar instanceof io.reactivex.disposables.a) {
            io.reactivex.disposables.a aVar2 = (io.reactivex.disposables.a) aVar;
            if (!aVar2.b) {
                aVar2.dispose();
            }
        }
        in.swiggy.android.mvvm.viewmodels.k kVar = this.M4.f56907e;
        ICartService iCartService = kVar.V1;
        if (iCartService != null) {
            iCartService.removeOnCartChangedListener(kVar);
        }
        LambdaSubscriber lambdaSubscriber2 = kVar.T1;
        if (lambdaSubscriber2 != null) {
            SubscriptionHelper.cancel(lambdaSubscriber2);
        }
        kVar.V1 = null;
        kVar.T1 = null;
        this.v.dispose();
        O4().onCleared();
        this.F4 = null;
        c5().f56522g = null;
        c5().A0 = null;
        in.swiggy.android.menupage.usecase.d dVar = this.R;
        in.swiggy.android.menupage.usecase.e eVar = (in.swiggy.android.menupage.usecase.e) this.W2.getF87262a();
        dVar.getClass();
        eVar.getClass();
        u1 u1Var = eVar.f56713c;
        if (u1Var != null) {
            u1Var.e(null);
        }
        eVar.f56713c = null;
        if (dVar.f56711h) {
            eVar.b.invoke(Boolean.FALSE, null);
            dVar.f56711h = false;
        }
        t5(null, false);
        if (c5().O != null) {
            in.swiggy.android.widgetitem.dishfirst.kit.c cVar = c5().O;
            if (cVar == null) {
                Intrinsics.l("crossSellSharedViewModel");
                throw null;
            }
            cVar.b = null;
            cVar.f79491a = null;
        }
        Iterator<T> it = this.k4.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.mvvm.base.a) it.next()).onRelease();
        }
    }

    @Override // in.swiggy.android.base.g, in.swiggy.android.base.h, in.swiggy.android.mvvm.aarch.a
    public final void onDestroy() {
        u4();
        this.D.a2.y3(this.g4);
        o oVar = this.X2;
        if (oVar != null) {
            this.M4.X.y3(oVar);
        }
        io.reactivex.subjects.b bVar = in.swiggy.android.mxn.utils.g.f60107a;
        in.swiggy.android.mxn.utils.g.d(this.k4);
        in.swiggy.android.menucommons.viewmodel.d dVar = c5().c1;
        if (dVar != null && dVar.f56171d != null) {
            dVar.a().removeOnCartChangedListener(dVar);
        }
        x xVar = c5().g1;
        if (xVar != null) {
            xVar.onDestroy();
        }
        D4().removeOnCartChangedListener(this);
        this.K3 = false;
        in.swiggy.android.dish.dishviewmodels.s.b = false;
        x0 x0Var = (x0) c5().Q.getF87262a();
        ObservableArrayList observableArrayList = c5().b;
        x0Var.getClass();
        x0.b(observableArrayList);
        this.M.b.f(false);
        this.L.f84534j.f(false);
        super.onDestroy();
    }

    public final ObservableField p5() {
        return this.T1;
    }

    public final c0 q5() {
        c0 c0Var = this.g2;
        if (c0Var != null) {
            return c0Var;
        }
        Intrinsics.l("swiggyDataSourceHandler");
        throw null;
    }

    public final void r4() {
        in.swiggy.android.menu.impl.a aVarY4 = Y4();
        List list = this.A2;
        list.getClass();
        aVarY4.f56022a.setValue(new in.swiggy.android.commons.utils.l(new f1(list)));
    }

    public final ObservableInt r5() {
        return this.H2;
    }

    public final void s4(String str) {
        Object failure;
        if (str == null) {
            str = "";
        }
        ICartService cartService = this.S.getCartService(new CartServiceProviderContext(str, null, 2, null));
        try {
            kotlin.k kVar = Result.b;
            failure = D4();
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            failure = null;
        }
        ICartService iCartService = (ICartService) failure;
        if (iCartService == cartService) {
            a6();
            if (this.r2 != null) {
                C4().f56755i = cartService;
                return;
            }
            return;
        }
        if (this.K3) {
            if (iCartService != null) {
                iCartService.removeOnCartChangedListener(this);
            }
            LambdaSubscriber lambdaSubscriber = this.J3;
            if (lambdaSubscriber != null) {
                SubscriptionHelper.cancel(lambdaSubscriber);
            }
            this.J3 = null;
        }
        this.c0 = cartService;
        a6();
        if (this.r2 != null) {
            C4().f56755i = cartService;
        }
        if (this.K3) {
            D4().setOnCartChangedListener(this);
            d0 viewModelScope = ViewModelKt.getViewModelScope(this);
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            kotlinx.coroutines.n.w(viewModelScope, kotlinx.coroutines.scheduling.d.f88225a, null, new MenuFragmentViewModel$subscribeFirstItemAdded$1(this, null), 2);
        }
    }

    public final ObservableInt s5() {
        return this.G2;
    }

    public final boolean t4() {
        return ((Boolean) this.f3.getF87262a()).booleanValue() && Intrinsics.e(q5().f30303g, Boolean.TRUE) && Intrinsics.e(this.l4, q5().f30304h) && q5().f30304h != null;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002e A[PHI: r4
  0x002e: PHI (r4v5 java.lang.String) = (r4v3 java.lang.String), (r4v6 java.lang.String) binds: [B:21:0x0043, B:12:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    public final void t5(String str, boolean z) {
        String str2;
        String str3;
        ObservableBoolean observableBoolean = this.T2;
        ObservableField observableField = this.U2;
        if (!z) {
            observableBoolean.f(false);
            observableField.f("");
            this.V2 = false;
            return;
        }
        if (str == null) {
            in.swiggy.android.repositories.interfaces.a aVarD4 = d4();
            IFeatureFlags iFeatureFlagsJ4 = J4();
            if (((in.swiggy.android.repositories.saveablecontexts.f) aVarD4).Q().booleanValue()) {
                String value = iFeatureFlagsJ4.getValue("eo_saver_one_black_lottie");
                if (value != null) {
                    str3 = StringsKt.T(value) ? null : value;
                    if (str3 != null) {
                        str = str3;
                    }
                }
                str2 = "https://media-assets.swiggy.com/Food_EO/BLCK_EO_mov_unlocked_new-5.lottie";
                str = str2;
            } else {
                String value2 = iFeatureFlagsJ4.getValue("eo_saver_one_lottie");
                if (value2 != null) {
                    str3 = StringsKt.T(value2) ? null : value2;
                    if (str3 != null) {
                        str = str3;
                    }
                }
                str2 = "https://media-assets.swiggy.com/Food_EO/ONE_EO_mov_unlocked_new-5.lottie";
                str = str2;
            }
        }
        observableField.f(str);
        observableBoolean.f(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u4() {
        ObservableArrayList observableArrayList = this.k4;
        if (observableArrayList.size() > 0 && (observableArrayList.get(0) instanceof h0)) {
            T t = observableArrayList.get(0);
            t.getClass();
            h0 h0Var = (h0) t;
            h0Var.A0.f(false);
            h0Var.c0.f(-1);
            u1 u1Var = ((in.swiggy.android.menu.header.t) h0Var.A2.getF87262a()).X;
            if (u1Var != null) {
                u1Var.e(null);
            }
        }
        if (observableArrayList.size() <= 0 || !(observableArrayList.get(0) instanceof l0)) {
            return;
        }
        T t2 = observableArrayList.get(0);
        t2.getClass();
        l0 l0Var = (l0) t2;
        Lazy lazy = l0Var.m2;
        l0Var.S3().f55845m.f(false);
        l0Var.S3().f55844l.f(-1);
        u1 u1Var2 = ((in.swiggy.android.menu.header.t) l0Var.n2.getF87262a()).X;
        if (u1Var2 != null) {
            u1Var2.e(null);
        }
        in.swiggy.android.mxn.menu.c cVar = (in.swiggy.android.mxn.menu.c) lazy.getF87262a();
        ObservableBoolean observableBoolean = cVar.f60003g;
        observableBoolean.f(false);
        observableBoolean.b();
        in.swiggy.android.mxn.grid.helpers.a aVar = cVar.f60004h;
        if (aVar != null) {
            aVar.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
        }
        ((in.swiggy.android.mxn.menu.c) lazy.getF87262a()).onRelease();
    }

    public final void u5() {
        String str = (String) this.c3.getF87262a();
        boolean zE = Intrinsics.e(str, "preheat_once");
        ObservableBoolean observableBoolean = this.O2;
        if (zE) {
            observableBoolean.f(true);
            w5();
            d0 viewModelScope = ViewModelKt.getViewModelScope(this);
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            kotlinx.coroutines.n.w(viewModelScope, kotlinx.coroutines.scheduling.d.f88225a, null, new MenuFragmentViewModel$periodicCartPreheatUrlOnce$1(this, null), 2);
            return;
        }
        if (!Intrinsics.e(str, "enabled")) {
            observableBoolean.f(false);
            return;
        }
        observableBoolean.f(true);
        w5();
        long jU = com.facebook.appevents.j.U(-1L, J4().getValue("cart_page_preheat_url_polling_gap_in_ms"));
        Timer timer = this.v2;
        if (timer != null) {
            timer.cancel();
        }
        Timer timer2 = new Timer();
        this.v2 = timer2;
        timer2.schedule(new com.facebook.appevents.codeless.j(this, 3), 3000L, jU);
    }

    public final boolean v4() {
        Pair pairD = this.L.d();
        Object obj = pairD.b;
        Object obj2 = pairD.f87263a;
        return com.google.android.play.core.appupdate.b.v0((String) obj2) && Intrinsics.e(obj2, this.M.f84377f) && com.google.android.play.core.appupdate.b.v0((String) obj) && Intrinsics.e(obj, this.l4) && ((in.swiggy.android.repositories.saveablecontexts.f) this.N).T();
    }

    /* JADX WARN: Code duplicated, block: B:68:0x0172  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object v5(in.swiggy.android.tejas.f fVar, boolean z, ContinuationImpl continuationImpl) {
        MenuFragmentViewModel$handleResponse$1 menuFragmentViewModel$handleResponse$1;
        Object next;
        Restaurant data;
        FasterOutletBanner fasterOutletBanner;
        in.swiggy.android.tejas.feature.menu.header.model.e eVarA;
        String str;
        String text;
        TextMessage subTitle;
        String text2;
        TextMessage title;
        if (continuationImpl instanceof MenuFragmentViewModel$handleResponse$1) {
            menuFragmentViewModel$handleResponse$1 = (MenuFragmentViewModel$handleResponse$1) continuationImpl;
            int i2 = menuFragmentViewModel$handleResponse$1.f56856c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                menuFragmentViewModel$handleResponse$1.f56856c = i2 - Integer.MIN_VALUE;
            } else {
                menuFragmentViewModel$handleResponse$1 = new MenuFragmentViewModel$handleResponse$1(this, continuationImpl);
            }
        } else {
            menuFragmentViewModel$handleResponse$1 = new MenuFragmentViewModel$handleResponse$1(this, continuationImpl);
        }
        Object obj = menuFragmentViewModel$handleResponse$1.f56855a;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = menuFragmentViewModel$handleResponse$1.f56856c;
        LinkedHashMap linkedHashMap = this.u2;
        if (i3 == 0) {
            kotlin.l.b(obj);
            this.E3 = this.l4;
            c0 c0VarQ5 = q5();
            c0VarQ5.f30303g = Boolean.FALSE;
            c0VarQ5.f30304h = null;
            if (com.google.android.play.core.appupdate.b.t0(this.M.f84377f) && (fVar instanceof in.swiggy.android.tejas.h)) {
                List listI = ((in.swiggy.android.tejas.feature.listing.l) ((in.swiggy.android.tejas.h) fVar).c()).i();
                Iterator it = listI.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!(((ListingCardEntity) next) instanceof RestaurantEntity));
                RestaurantEntity restaurantEntityE = next instanceof RestaurantEntity ? (RestaurantEntity) next : null;
                if (restaurantEntityE == null) {
                    in.swiggy.android.tejas.feature.menu.header.model.f fVarQ4 = Q4(listI);
                    restaurantEntityE = (fVarQ4 == null || (eVarA = fVarQ4.a()) == null) ? null : eVarA.e();
                }
                if (((restaurantEntityE == null || (data = restaurantEntityE.getData()) == null || (fasterOutletBanner = data.fasterOutletBanner) == null) ? null : fasterOutletBanner.getFastestOutletViewType()) == FastestOutletViewType.FASTEST_OUTLET_VIEW_TYPE_AUTO_TRANSITION) {
                    FasterOutletBanner fasterOutletBanner2 = restaurantEntityE.getData().fasterOutletBanner;
                    String siblingOutletId = fasterOutletBanner2 != null ? fasterOutletBanner2.getSiblingOutletId() : null;
                    this.l4 = siblingOutletId;
                    this.D3 = false;
                    this.F3 = fasterOutletBanner2;
                    this.G3 = true;
                    u1 u1Var = this.I3;
                    if (u1Var != null) {
                        u1Var.e(null);
                    }
                    w4(siblingOutletId, "faster-outlet", z, false);
                    return Unit.f87273a;
                }
            }
            menuFragmentViewModel$handleResponse$1.f56856c = 1;
            if (Y5(fVar, z, linkedHashMap, menuFragmentViewModel$handleResponse$1) == obj2) {
                return obj2;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        in.swiggy.android.dish.crosssell.d dVar = c5().A0;
        if (dVar != null) {
            in.swiggy.android.tejas.feature.menu.crossSell.model.a aVar = dVar.f43356d;
            if (!aVar.b().b().c().isEmpty() || linkedHashMap.isEmpty()) {
                str = null;
            } else {
                str = null;
                in.swiggy.android.dish.crosssell.d dVar2 = new in.swiggy.android.dish.crosssell.d(in.swiggy.android.tejas.feature.menu.crossSell.model.a.a(aVar, in.swiggy.android.tejas.feature.menu.crossSell.model.c.a(aVar.b(), in.swiggy.android.tejas.feature.menu.crossSell.model.b.a(aVar.b().b(), linkedHashMap))), dVar.f43357e, dVar.f43358f, dVar.f43359g, dVar.f43360h, dVar.f43361i, dVar.f43362j, dVar.f43363k, dVar.f43364l, dVar.f43365m, dVar.n, dVar.o, dVar.t, null, 24576);
                dagger.b bVar = c5().M;
                if (bVar == null) {
                    Intrinsics.l("menuCrossSellViewModelInjector");
                    throw null;
                }
                bVar.injectMembers(dVar2);
                ICartService iCartServiceD4 = D4();
                iCartServiceD4.getClass();
                dVar2.D = iCartServiceD4;
                in.swiggy.android.menupage.provider.e eVarC5 = c5();
                eVarC5.getClass();
                eVarC5.A0 = dVar2;
            }
        } else {
            str = null;
        }
        String string = f4().getString(in.swiggy.android.menupage.k.announce_menu_page_content_description);
        if (string != null) {
            Restaurant restaurantA = Z4().a();
            String str2 = String.format(string, Arrays.copyOf(new Object[]{restaurantA != null ? restaurantA.mName : str}, 1));
            Restaurant restaurantA2 = Z4().a();
            OrderabilityCommunication orderabilityCommunication = restaurantA2 != null ? restaurantA2.orderabilityCommunication : str;
            String str3 = "";
            if (orderabilityCommunication == 0 || (title = orderabilityCommunication.getTitle()) == null || (text = title.getText()) == null) {
                text = "";
            }
            if (orderabilityCommunication != 0 && (subTitle = orderabilityCommunication.getSubTitle()) != null && (text2 = subTitle.getText()) != null) {
                str3 = text2;
            }
            this.j3.setValue(str2.concat(text.concat(str3)));
        }
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0109  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void w4(String str, String str2, boolean z, boolean z2) {
        String string;
        Restaurant restaurantB;
        Z4();
        this.s4.f(false);
        this.i4.f(false);
        O4().U3();
        M5();
        N5();
        in.swiggy.android.menupage.provider.e eVarC5 = c5();
        eVarC5.e1.clear();
        eVarC5.g1 = null;
        eVarC5.c1 = null;
        c5().T = false;
        in.swiggy.android.dish.dishviewmodels.s.b = false;
        Y4().f56023c.f(b5());
        u4();
        if (z) {
            ObservableArrayList observableArrayList = this.k4;
            if (observableArrayList.isEmpty() || (!(observableArrayList.get(0) instanceof in.swiggy.android.lottieloader.l) && !(observableArrayList.get(0) instanceof in.swiggy.android.feature.menuv2.viewmodel.shimmer.c) && !(observableArrayList.get(0) instanceof in.swiggy.android.feature.menuv2.viewmodel.shimmer.b) && !(observableArrayList.get(0) instanceof in.swiggy.android.feature.menuv2.viewmodel.shimmer.d))) {
                W5();
            }
        }
        PostableMenuRequest postableMenuRequestF5 = f5();
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = D4().getCart();
        String strG0 = cart != null ? cart.g0() : null;
        boolean z3 = this.D3;
        String str3 = this.E3;
        Bundle bundle = this.f57508a;
        dagger.a aVar = this.q2;
        if (aVar == null) {
            Intrinsics.l("searchFilterStateManager");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        PostableMenuRequest postableMenuRequestC = in.swiggy.android.feature.fingerprint.e.C(postableMenuRequestF5, str2, strG0, z3, str3, bundle, (in.swiggy.android.smart_filters.f) obj, B4());
        Bundle bundle2 = this.f57508a;
        if (bundle2 == null || (string = bundle2.getString("menu_prefetch_key")) == null || z2 || !z) {
            string = null;
        }
        Bundle bundle3 = this.f57508a;
        if (bundle3 != null) {
            bundle3.remove("menu_prefetch_key");
        }
        new Handler().postDelayed(new k(this, 0), 100L);
        in.swiggy.android.tejas.f fVar = (in.swiggy.android.tejas.f) this.l3.getValue();
        if (fVar != null) {
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new MenuFragmentViewModel$fetchMenuListing$2$1(this, fVar, z, null), 3);
        } else {
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new MenuFragmentViewModel$fetchMenuListing$3(this, postableMenuRequestC, z, z2, string, str, null), 3);
        }
        String str4 = this.O3;
        if (str4 != null) {
            RestaurantBundle.INSTANCE.getClass();
            restaurantB = RestaurantBundle.Companion.b(str4);
            if (restaurantB == null) {
                restaurantB = null;
            }
        } else {
            restaurantB = null;
        }
        if ((restaurantB == null || restaurantB.q()) && str != null) {
            this.I3 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new MenuFragmentViewModel$fetchCrossSellItems$1$1(this, new in.swiggy.android.tejas.feature.relevance.model.k(str, null, null, null, f5().getSource(), this.O, null, 158), null), 3);
        }
    }

    public final void w5() {
        Y4().f56022a.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.menucommons.datamodel.k(this.B4.b && this.O2.b && this.D.v.b)));
    }

    public final in.swiggy.android.listingkit.c x4() {
        return this.m4;
    }

    public final void x5() {
        List colors;
        boolean z;
        RestaurantBackgroundOverlay restaurantBackgroundOverlay;
        LinearGradientWithOrientation linearGradientWithOrientationA;
        this.T1.f(Boolean.TRUE);
        Restaurant restaurantA = Z4().a();
        if (restaurantA == null || (restaurantBackgroundOverlay = restaurantA.restaurantBackgroundOverlay) == null || (linearGradientWithOrientationA = restaurantBackgroundOverlay.getLinearGradient()) == null || (colors = linearGradientWithOrientationA.getColors()) == null) {
            colors = EmptyList.f87280a;
        }
        boolean z2 = true;
        ObservableArrayList observableArrayList = this.k4;
        if (observableArrayList != null && observableArrayList.isEmpty()) {
            z = false;
            break;
        }
        Iterator<T> it = observableArrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            } else if (((in.swiggy.android.mvvm.base.a) it.next()) instanceof l0) {
                z = true;
                break;
            }
        }
        if (!Intrinsics.e(this.b4, Boolean.TRUE)) {
            colors.getClass();
            List list = colors;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it2 = list.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (((String) it2.next()).length() != 0) {
                            if (colors.size() >= 2) {
                                break;
                            } else {
                                break;
                            }
                        }
                    }
                    z2 = false;
                    break;
                }
            }
            z2 = false;
            break;
            if (!z2 && !z) {
                return;
            }
        }
        Y4().i();
    }

    public final in.swiggy.android.discovery.backToTop.c y4() {
        in.swiggy.android.discovery.backToTop.c cVar = this.C1;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("backToTopUseCase");
        throw null;
    }

    public final void y5(String str) {
        this.s4.f(false);
        M5();
        N5();
        u4();
        W5();
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new MenuFragmentViewModel$initWithBrandId$1(this, str, null), 3);
    }

    public final ObservableInt z4() {
        return this.v4;
    }

    public final void z5(String str) {
        String string;
        String string2;
        String[] preSelectedTabs;
        String string3;
        String source;
        Bundle bundle;
        String string4;
        if (str == null) {
            Bundle bundle2 = this.f57508a;
            string = bundle2 != null ? bundle2.getString(CollectionLinkProcessor.QUERY_PARAM_REST_ID) : null;
        } else {
            string = str;
        }
        int i2 = 0;
        if (com.facebook.appevents.j.O(J4().getValue("enable_cinepolis_additional_context_in_cart"), false) && (bundle = this.f57508a) != null && (string4 = bundle.getString("cart_additional_ctx")) != null) {
            String strD = com.bumptech.glide.f.D(string4);
            String strD2 = com.bumptech.glide.f.D(string);
            if (strD != null && strD2 != null) {
                com.bumptech.glide.f.f15026i = new in.swiggy.android.foodcartcommons.services.deeplinkctx.a(strD2, strD);
            }
        }
        v vVar = this.H4;
        in.swiggy.android.menupage.provider.e eVarC5 = c5();
        PostableMenuRequest postableMenuRequestF5 = f5();
        LatLng latLng = this.U4;
        vVar.getClass();
        eVarC5.getClass();
        postableMenuRequestF5.getClass();
        vVar.v = eVarC5;
        vVar.S = latLng;
        vVar.x = postableMenuRequestF5;
        String str2 = "";
        vVar.T = str == null ? "" : str;
        vVar.U = androidx.compose.ui.unit.a.g();
        io.reactivex.internal.disposables.a aVar = vVar.f56934f;
        if (aVar == null) {
            Intrinsics.l("disposableContainer");
            throw null;
        }
        ObservableField observableField = vVar.y;
        in.swiggy.android.commonsui.extensions.b bVar = new in.swiggy.android.commonsui.extensions.b(observableField, 1);
        BackpressureStrategy backpressureStrategy = BackpressureStrategy.BUFFER;
        int i3 = io.reactivex.d.f86431a;
        io.reactivex.internal.functions.d.b(backpressureStrategy, "mode is null");
        aVar.b(new io.reactivex.internal.operators.flowable.d(bVar, backpressureStrategy).e(300L).p(io.reactivex.android.schedulers.b.a()).i(io.reactivex.android.schedulers.b.a()).l(new h(new u(vVar, i2), 4), new h(new q(1), 5)));
        observableField.z(vVar.A0);
        Bundle bundle3 = this.f57508a;
        String str3 = "-";
        if (bundle3 == null || (string2 = bundle3.getString("launchReferrer")) == null) {
            string2 = "-";
        }
        PostableMenuRequest postableMenuRequestF6 = f5();
        if (postableMenuRequestF6 != null && (source = postableMenuRequestF6.getSource()) != null) {
            str2 = source;
        }
        if (com.google.android.play.core.appupdate.b.t0(str2)) {
            J5(this.l4, f5().getQuery(), string2);
        }
        Bundle bundle4 = this.f57508a;
        if (bundle4 == null || (preSelectedTabs = bundle4.getStringArray("category_tab")) == null) {
            preSelectedTabs = f5().getPreSelectedTabs();
        }
        this.g3 = preSelectedTabs;
        Bundle bundle5 = this.f57508a;
        if (bundle5 != null && (string3 = bundle5.getString("source")) != null) {
            str3 = string3;
        }
        this.m3 = str3;
        c5().W1 = this.g3;
        in.swiggy.android.menupage.provider.e eVarC6 = c5();
        f5().getClass();
        eVarC6.getClass();
        f5().N(this.g3);
        this.g3 = null;
        this.D.a2.z(this.g4);
        List list = this.A2;
        if (list != null && !list.isEmpty()) {
            f5().O(this.A2);
        }
        w4(str, f5().getSubSource(), true, false);
        this.n3.f(true);
    }
}
