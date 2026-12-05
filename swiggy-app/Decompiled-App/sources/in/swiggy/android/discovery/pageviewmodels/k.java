package in.swiggy.android.discovery.pageviewmodels;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.recyclerview.widget.i1;
import com.facebook.network.connectionclass.ConnectionQuality;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.swiggy.gandalf.widgets.v2.RequestMode;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.commons.discovery.DiscoveryType;
import in.swiggy.android.commons.discovery.LayoutType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.compose.screen.host.yf;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.discovery.contextualtrigger.triggers.FloatyOffsetBlockReason;
import in.swiggy.android.discovery.models.ApiSource;
import in.swiggy.android.discovery.overlay.OverlayState;
import in.swiggy.android.discovery.usecases.a2;
import in.swiggy.android.discovery.usecases.b2;
import in.swiggy.android.discovery.usecases.k1;
import in.swiggy.android.discovery.usecases.l1;
import in.swiggy.android.discovery.usecases.o0;
import in.swiggy.android.discovery.usecases.q0;
import in.swiggy.android.discovery.usecases.q1;
import in.swiggy.android.discovery.usecases.r1;
import in.swiggy.android.discovery.usecases.t1;
import in.swiggy.android.discovery.usecases.u0;
import in.swiggy.android.discovery.usecases.v0;
import in.swiggy.android.discovery.usecases.w1;
import in.swiggy.android.discovery.usecases.x0;
import in.swiggy.android.discovery.usecases.y0;
import in.swiggy.android.discovery_kit.CollectionType;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.feature.collection.HeaderAppearance;
import in.swiggy.android.feature.landing.croutonbanner.CartCroutonPage;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.instamart.utils.VideoPopupState;
import in.swiggy.android.instamart_base.store.ServiceabilityStatus;
import in.swiggy.android.instamart_base.store.ServiceabilityType;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.instamart_tooltip_kit.e1;
import in.swiggy.android.lottieloader.ScreenName;
import in.swiggy.android.mndutils.enums.LocationHalfCardAction;
import in.swiggy.android.mndutils.model.LiteModeConfig;
import in.swiggy.android.mndutils.navigation.a1;
import in.swiggy.android.mndutils.navigation.c4;
import in.swiggy.android.mndutils.navigation.f4;
import in.swiggy.android.mndutils.navigation.g3;
import in.swiggy.android.mndutils.navigation.j2;
import in.swiggy.android.mndutils.navigation.k4;
import in.swiggy.android.mndutils.navigation.l2;
import in.swiggy.android.mndutils.navigation.m0;
import in.swiggy.android.mndutils.navigation.m1;
import in.swiggy.android.mndutils.navigation.m4;
import in.swiggy.android.mndutils.navigation.q4;
import in.swiggy.android.mndutils.navigation.r3;
import in.swiggy.android.mndutils.navigation.s3;
import in.swiggy.android.mndutils.navigation.u2;
import in.swiggy.android.mndutils.navigation.w3;
import in.swiggy.android.mndutils.navigation.y3;
import in.swiggy.android.nudgeFramework.Nudge;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.swiggylynx.plugin.payment.paymentcoreplugin.postorder.PaymentSuccessData;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.GridNBAWidgetV2Section;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarItemThemeConfig;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieEntity;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieItem;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieProperties;
import in.swiggy.android.tejas.commons.feature.home.grid.model.remotelottie.RemoteLottieRepeatMode;
import in.swiggy.android.tejas.commons.feature.home.model.ContextualTrigger;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicInfoV2;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.DynamicValue;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.EndAction;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.PopupInfo;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.TimerInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.feature.listing.metadata.model.RequestContextMetadata;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.android.tejas.commons.listing.grid.model.CardGrid;
import in.swiggy.android.tejas.commons.listing.grid.model.ClusterThemeType;
import in.swiggy.android.tejas.commons.listing.grid.model.GridEntity;
import in.swiggy.android.tejas.commons.listing.grid.model.GridLayout;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.listing.grid.model.Padding;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeInfo;
import in.swiggy.android.tejas.commons.listing.grid.model.WidgetTheme;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.feature.home.model.dynamicinfov2.StaggeredRefreshInfo;
import in.swiggy.android.tejas.im.clustercard.data.ClusterCardContainerEntity;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.u1;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public final class k extends in.swiggy.android.mvvm.aarch.a implements y0, in.swiggy.android.listingkit.handlers.a, in.swiggy.android.listingkit.handlers.c, in.swiggy.android.bottombar.interfaces.e, in.swiggy.android.dishkit.interfaces.a {
    public in.swiggy.android.commons.utils.contextservice.c A;
    public in.swiggy.android.discovery.timetracker.a A0;
    public in.swiggy.android.mxn.instamart.pdp.a A1;
    public in.swiggy.android.mxn.grid.viewmodels.utils.a A2;
    public final MediatorLiveData A3;
    public in.swiggy.android.feature.header.e B;
    public in.swiggy.android.widget.clustercard.kit.b B2;
    public final MediatorLiveData B3;
    public in.swiggy.android.services.f C;
    public dagger.a C0;
    public p0 C1;
    public in.swiggy.android.commonsui.utils.dls.j C2;
    public final Lazy C3;
    public dagger.a D;
    public in.swiggy.android.commonsui.utils.dls.i D2;
    public final MutableLiveData D3;
    public dagger.a E;
    public in.swiggy.android.commoninterfaces.d E2;
    public final MutableLiveData E3;
    public in.swiggy.android.feature.landing.croutonbanner.b F;
    public in.swiggy.android.nudgeFramework.d F2;
    public final MediatorLiveData F3;
    public ICartServiceProvider G;
    public in.swiggy.android.swiggylocation.reverseGeocode.a G2;
    public final MediatorLiveData G3;
    public final HashMap H;
    public dagger.b H2;
    public final MediatorLiveData H3;
    public dagger.a I;
    public in.swiggy.android.mndutils.interfaces.p I2;
    public final MediatorLiveData I3;
    public dagger.a J;
    public dagger.a J2;
    public final MutableLiveData J3;
    public dagger.b K;
    public in.swiggy.android.swiggylocation.base.a K2;
    public final MutableLiveData K3;
    public in.swiggy.android.dish.impl.a L;
    public final Lazy L2;
    public in.swiggy.android.discovery.usecases.y L3;
    public io.reactivex.internal.disposables.a M;
    public final ObservableField M2;
    public final Lazy M3;
    public IFeatureFlags N;
    public dagger.a N2;
    public final Lazy N3;
    public in.swiggy.android.discovery.backToTop.c O;
    public dagger.a O2;
    public in.swiggy.android.discovery.usecases.o O3;
    public in.swiggy.android.discovery.backToTop.a P;
    public dagger.a P2;
    public final Lazy P3;
    public dagger.a Q;
    public dagger.a Q2;
    public final ObservableInt Q3;
    public io.reactivex.processors.b R;
    public final Lazy R2;
    public final ObservableBoolean R3;
    public dagger.a S;
    public final ObservableInt S2;
    public final ObservableInt S3;
    public dagger.a T;
    public final Lazy T1;
    public final ObservableInt T2;
    public final ObservableInt T3;
    public dagger.a U;
    public final String U1;
    public final e U2;
    public final ObservableInt U3;
    public dagger.a V;
    public final ObservableInt V1;
    public final Lazy V2;
    public final ObservableBoolean V3;
    public dagger.a W;
    public final ObservableArrayList W1;
    public final MediatorLiveData W2;
    public final ObservableBoolean W3;
    public in.swiggy.android.feature.instamart.usecase.b X;
    public final MutableLiveData X1;
    public final MediatorLiveData X2;
    public boolean X3;
    public in.swiggy.android.commons.utils.a Y;
    public boolean Y1;
    public final Lazy Y2;
    public final ObservableInt Y3;
    public dagger.a Z;
    public boolean Z1;
    public final Lazy Z2;
    public final Lazy Z3;
    public boolean a2;
    public final Lazy a3;
    public in.swiggy.android.locationhalfcard.handler.c a4;
    public final String b2;
    public final Lazy b3;
    public final Lazy b4;
    public dagger.a c0;
    public in.swiggy.android.overlay.handler.b c1;
    public final String c2;
    public final Lazy c3;
    public final Lazy c4;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.discovery.usecases.q f42242d;
    public String d2;
    public final kotlinx.coroutines.d0 d3;
    public final Lazy d4;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final dagger.a f42243e;
    public in.swiggy.android.differentialapps.b e1;
    public String e2;
    public dagger.a e3;
    public final Lazy e4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.a f42244f;
    public String f2;
    public final Lazy f3;
    public final kotlinx.coroutines.flow.j0 f4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.instamart.repository.k f42245g;
    public dagger.a g1;
    public final in.swiggy.android.discovery.helpers.c g2;
    public final ObservableField g3;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final dagger.a f42246h;
    public final Lazy h2;
    public final ObservableBoolean h3;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.b f42247i;
    public dagger.a i2;
    public final Lazy i3;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.feature.address.dormantNudges.a f42248j;
    public final Lazy j2;
    public final io.reactivex.disposables.a j3;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Context f42249k;
    public final MutableLiveData k2;
    public u1 k3;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final f0 f42250l;
    public final MutableLiveData l2;
    public u1 l3;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.splashcommon.b f42251m;
    public final ObservableBoolean m2;
    public u1 m3;
    public final dagger.a n;
    public final ObservableBoolean n2;
    public u1 n3;
    public final in.swiggy.android.feature.dineout.loyalty.e o;
    public final Lazy o2;
    public u1 o3;
    public final in.swiggy.android.commonsui.lifecycle.a p;
    public dagger.a p0;
    public dagger.a p1;
    public in.swiggy.android.utils.w p2;
    public u1 p3;
    public final in.swiggy.android.discovery.dynamicbottombar.d q;
    public final Lazy q2;
    public u1 q3;
    public FilterUiType r;
    public final Lazy r2;
    public u1 r3;
    public in.swiggy.android.feature.home.bookinghud.h s;
    public final Lazy s2;
    public final Lazy s3;
    public dagger.b t;
    public dagger.a t2;
    public final Lazy t3;
    public dagger.b u;
    public in.swiggy.android.apputils.usecase.a u2;
    public final b u3;
    public dagger.a v;
    public in.swiggy.android.cappingsdk.b v2;
    public final Lazy v3;
    public dagger.a w;
    public in.swiggy.android.apputils.d0 w2;
    public boolean w3;
    public in.swiggy.android.dodineoutwidgets.viewmodels.h x;
    public in.swiggy.android.launchApi.consumers.b x1;
    public in.swiggy.android.discovery.pageskeleton.datamanager.b x2;
    public String x3;
    public dagger.a y;
    public final Lazy y1;
    public in.swiggy.android.mndutils.d y2;
    public final MediatorLiveData y3;
    public in.swiggy.android.analytics.interfaces.a z;
    public in.swiggy.android.analytics.newrelic.b z2;
    public final MediatorLiveData z3;

    public k(in.swiggy.android.discovery.usecases.q qVar, dagger.a aVar, dagger.a aVar2, in.swiggy.android.instamart.repository.k kVar, dagger.a aVar3, in.swiggy.android.repositories.interfaces.b bVar, in.swiggy.android.feature.address.dormantNudges.a aVar4, in.swiggy.android.discovery.models.d dVar, Context context, f0 f0Var, in.swiggy.android.splashcommon.b bVar2, dagger.a aVar5, in.swiggy.android.feature.dineout.loyalty.e eVar, in.swiggy.android.commonsui.lifecycle.a aVar6, in.swiggy.android.discovery.dynamicbottombar.d dVar2) {
        qVar.getClass();
        aVar.getClass();
        aVar2.getClass();
        kVar.getClass();
        aVar3.getClass();
        bVar.getClass();
        aVar4.getClass();
        dVar.getClass();
        context.getClass();
        f0Var.getClass();
        bVar2.getClass();
        aVar5.getClass();
        eVar.getClass();
        dVar2.getClass();
        this.f42242d = qVar;
        this.f42243e = aVar;
        this.f42244f = aVar2;
        this.f42245g = kVar;
        this.f42246h = aVar3;
        this.f42247i = bVar;
        this.f42248j = aVar4;
        this.f42249k = context;
        this.f42250l = f0Var;
        this.f42251m = bVar2;
        this.n = aVar5;
        this.o = eVar;
        this.p = aVar6;
        this.q = dVar2;
        this.H = new HashMap();
        int i2 = 10;
        this.y1 = LazyKt.lazy(new d(this, i2));
        this.C1 = kotlinx.coroutines.flow.i.a(FloatyOffsetBlockReason.None);
        this.T1 = LazyKt.lazy(new b(this, 11));
        this.U1 = qVar.s();
        this.V1 = new ObservableInt();
        ObservableArrayList observableArrayList = new ObservableArrayList();
        this.W1 = observableArrayList;
        this.X1 = new MutableLiveData(null);
        this.Z1 = true;
        this.a2 = true;
        this.b2 = "";
        this.c2 = "";
        this.g2 = new in.swiggy.android.discovery.helpers.c(dVar, observableArrayList);
        this.h2 = LazyKt.lazy(new b(this, 19));
        this.j2 = LazyKt.lazy(new b(this, 22));
        MutableLiveData mutableLiveData = new MutableLiveData(Boolean.FALSE);
        this.k2 = mutableLiveData;
        this.l2 = mutableLiveData;
        this.m2 = new ObservableBoolean(false);
        this.n2 = new ObservableBoolean(false);
        this.o2 = LazyKt.lazy(new b(this, 23));
        this.q2 = LazyKt.lazy(new b(this, 24));
        this.r2 = LazyKt.lazy(new b(this, 25));
        this.s2 = LazyKt.lazy(new b(this, 26));
        int i3 = 5;
        this.L2 = LazyKt.lazy(new in.swiggy.android.discovery.fragment.c(i3));
        this.M2 = new ObservableField();
        this.R2 = LazyKt.lazy(new b(this, 27));
        this.S2 = new ObservableInt();
        this.T2 = new ObservableInt(0);
        int i4 = 12;
        this.U2 = new e(this, i4);
        this.V2 = LazyKt.lazy(new b(this, 3));
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        this.W2 = mediatorLiveData;
        this.X2 = mediatorLiveData;
        int i5 = 4;
        this.Y2 = LazyKt.lazy(new b(this, i5));
        this.Z2 = LazyKt.lazy(new b(this, i3));
        this.a3 = LazyKt.lazy(new b(this, 0));
        this.b3 = LazyKt.lazy(new b(this, 6));
        this.c3 = LazyKt.lazy(new b(this, 7));
        this.d3 = ViewModelKt.getViewModelScope(this);
        this.f3 = LazyKt.lazy(new b(this, 8));
        this.g3 = new ObservableField("");
        this.h3 = new ObservableBoolean(false);
        this.i3 = LazyKt.lazy(new b(this, 9));
        this.j3 = new io.reactivex.disposables.a();
        this.s3 = LazyKt.lazy(new b(this, i2));
        this.t3 = LazyKt.lazy(new b(this, i4));
        this.u3 = new b(this, 1);
        this.v3 = LazyKt.lazy(new b(this, 13));
        this.x3 = "";
        MediatorLiveData mediatorLiveData2 = new MediatorLiveData();
        this.y3 = mediatorLiveData2;
        MediatorLiveData mediatorLiveData3 = new MediatorLiveData();
        this.z3 = mediatorLiveData3;
        this.A3 = mediatorLiveData3;
        this.B3 = mediatorLiveData2;
        this.C3 = LazyKt.lazy(new b(this, 14));
        MutableLiveData mutableLiveData2 = new MutableLiveData();
        this.D3 = mutableLiveData2;
        this.E3 = mutableLiveData2;
        MediatorLiveData mediatorLiveData4 = new MediatorLiveData();
        this.F3 = mediatorLiveData4;
        this.G3 = mediatorLiveData4;
        MediatorLiveData mediatorLiveData5 = new MediatorLiveData();
        this.H3 = mediatorLiveData5;
        this.I3 = mediatorLiveData5;
        MutableLiveData mutableLiveData3 = new MutableLiveData();
        this.J3 = mutableLiveData3;
        this.K3 = mutableLiveData3;
        this.M3 = LazyKt.lazy(new b(this, 2));
        this.N3 = LazyKt.lazy(new b(this, 15));
        this.P3 = LazyKt.lazy(new b(this, 16));
        this.Q3 = new ObservableInt(8);
        this.R3 = new ObservableBoolean(false);
        this.S3 = new ObservableInt(8);
        this.T3 = new ObservableInt(8);
        this.U3 = new ObservableInt(Color.parseColor("#F2F3F3"));
        this.V3 = new ObservableBoolean(false);
        this.W3 = new ObservableBoolean(false);
        this.Y3 = new ObservableInt();
        this.Z3 = LazyKt.lazy(new b(this, 17));
        this.b4 = LazyKt.lazy(new b(this, 18));
        this.c4 = LazyKt.lazy(new in.swiggy.android.discovery.fragment.c(i5));
        this.d4 = LazyKt.lazy(new b(this, 20));
        this.e4 = LazyKt.lazy(new b(this, 21));
        new HashMap();
        this.f4 = kotlinx.coroutines.flow.k.b(0, 1, null, 5);
    }

    public final in.swiggy.android.feature.header.e A4() {
        in.swiggy.android.feature.header.e eVar = this.B;
        if (eVar != null) {
            return eVar;
        }
        Intrinsics.l("headerWidgetUseCase");
        throw null;
    }

    public final void A5() {
        if (in.swiggy.android.dish.dishviewmodels.s.H(this.f42242d)) {
            if (!x4().h() && !((Boolean) x4().f48577i.f87960a.getValue()).booleanValue()) {
                boolean z = n.f42264a;
                if (!n.f42267e) {
                    return;
                }
            }
            t4().z5();
        }
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void B() {
        L4().y();
    }

    public final LiveData B4() {
        return this.X2;
    }

    public final i1 B5() {
        if (in.swiggy.android.dish.dishviewmodels.s.H(this.f42242d)) {
            return new j(this);
        }
        v0 v0Var = (v0) t4().U3.getF87262a();
        v0Var.getClass();
        return new u0(v0Var);
    }

    public final f0 C4() {
        return this.f42250l;
    }

    public final void C5() {
        o0 o0VarT4 = t4();
        if (o0VarT4.f42908d.o() == LayoutType.DINEOUT) {
            ObservableBoolean observableBoolean = o0VarT4.j3;
            observableBoolean.f(true);
            observableBoolean.b();
            ObservableInt observableInt = o0VarT4.D4;
            observableInt.f(0);
            observableInt.b();
        }
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void D3(String str, String str2, String str3, String str4, ArrayList arrayList) {
        str2.getClass();
        this.y3.setValue(new in.swiggy.android.commons.utils.l(new f4(str, str2, null, null, null, str3, str4, arrayList)));
    }

    public final in.swiggy.android.mndutils.theming.f D4() {
        return (in.swiggy.android.mndutils.theming.f) this.C3.getF87262a();
    }

    public final void D5() {
        o0 o0VarT4 = t4();
        in.swiggy.android.discovery.usecases.q qVar = o0VarT4.f42908d;
        if (qVar.o() == LayoutType.GIFTING) {
            ObservableBoolean observableBoolean = o0VarT4.j3;
            observableBoolean.f(true);
            observableBoolean.b();
            o0VarT4.H4.invoke(0, 0);
            o0VarT4.r.i(0, 0, null);
            return;
        }
        if (qVar.o() != LayoutType.DINEOUT) {
            ObservableInt observableInt = o0VarT4.D4;
            observableInt.f(0);
            observableInt.b();
        }
    }

    public final l1 E4() {
        return (l1) this.i3.getF87262a();
    }

    public final void E5(boolean z) {
        in.swiggy.android.discovery.usecases.y yVar;
        this.Z1 = z;
        if (z) {
            R3();
        } else {
            i4().c(CartCroutonPage.PATHWAYS, this);
        }
        in.swiggy.android.discovery.usecases.y yVar2 = this.L3;
        if (yVar2 != null) {
            yVar2.C1 = z;
        }
        t4().z = z;
        t4().l4.f59413i = z;
        in.swiggy.android.dodineoutwidgets.viewmodels.h hVarQ4 = Q4();
        in.swiggy.android.discovery.usecases.q qVar = this.f42242d;
        hVarQ4.f46799j.f(z && in.swiggy.android.dish.dishviewmodels.s.H(qVar));
        hVarQ4.a();
        qVar.f42945l = z;
        in.swiggy.android.feature.dineout.overlay.c cVarX4 = x4();
        if (z) {
            cVarX4.getClass();
        } else if (((Boolean) cVarX4.f48577i.f87960a.getValue()).booleanValue()) {
            cVarX4.f(Boolean.FALSE);
        }
        if (z && com.facebook.appevents.j.O(w4().getValue("android_im_cart_location_change_refresh_enabled"), com.facebook.appevents.j.O("true", false)) && (yVar = this.L3) != null && com.facebook.appevents.j.O(yVar.V3().getValue("android_im_cart_location_change_refresh_enabled"), com.facebook.appevents.j.O("true", false)) && in.swiggy.android.dish.dishviewmodels.s.O(yVar.f43012d) && ((in.swiggy.android.discovery.datamanager.c) yVar.Z3()).w() && ((in.swiggy.android.discovery.datamanager.c) yVar.Z3()).y() && !yVar.A1 && yVar.C1 && yVar.T1) {
            yVar.T1 = false;
            o0.u5(yVar.f43015g);
        }
        if (z) {
            K5(false);
        }
        if (in.swiggy.android.dish.dishviewmodels.s.H(qVar)) {
            if (z) {
                z5();
                return;
            }
            u1 u1Var = this.q3;
            if (u1Var != null) {
                u1Var.e(null);
            }
            this.q3 = null;
        }
    }

    @Override // in.swiggy.android.dishkit.interfaces.a
    public final void F(ListingMenuItem listingMenuItem, RequestContextMetadata requestContextMetadata, AnalyticsData analyticsData, AnalyticsData analyticsData2, Restaurant restaurant, HashMap map, Function0 function0, boolean z) {
        listingMenuItem.getClass();
        restaurant.getClass();
        function0.getClass();
        this.y3.setValue(new in.swiggy.android.commons.utils.l(new y3(listingMenuItem.getRestaurant(), listingMenuItem.getMenuItem(), this.f42242d.s(), function0)));
    }

    public final in.swiggy.android.locationhalfcard.handler.c F4() {
        return this.a4;
    }

    public final void F5(boolean z) {
        this.X3 = z;
    }

    public final MediatorLiveData G4() {
        return this.G3;
    }

    public final void G5(boolean z) {
        this.w3 = z;
    }

    public final MutableLiveData H4() {
        return this.E3;
    }

    public final void H5() {
        in.swiggy.android.discovery.usecases.y yVar;
        if (in.swiggy.android.dish.dishviewmodels.s.H(this.f42242d)) {
            boolean z = n.f42264a;
            if (n.f42267e) {
                return;
            }
        }
        if (in.swiggy.android.dish.dishviewmodels.s.R(this.f42242d)) {
            if (!in.swiggy.android.dish.dishviewmodels.s.O(this.f42242d) || (yVar = this.L3) == null) {
                return;
            }
            yVar.t.setValue(new in.swiggy.android.commons.utils.l(new m0(new in.swiggy.android.discovery.usecases.t(yVar, 6))));
            return;
        }
        in.swiggy.android.discovery.usecases.y yVar2 = this.L3;
        if (yVar2 != null) {
            yVar2.l4();
        }
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void I0(boolean z) {
        this.y3.setValue(new in.swiggy.android.commons.utils.l(new l2(z)));
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void I2(in.swiggy.android.listingkit.actions.c cVar, in.swiggy.android.mvvm.base.a aVar) {
        cVar.getClass();
        aVar.getClass();
        in.swiggy.android.discovery.usecases.y yVar = this.L3;
        if (yVar != null && (cVar instanceof in.swiggy.android.instamart_tooltip_kit.a) && (aVar instanceof in.swiggy.android.listingkit.interfaces.t)) {
            ((e1) yVar.h2.getF87262a()).b(((in.swiggy.android.instamart_tooltip_kit.a) cVar).f54315a, (in.swiggy.android.listingkit.interfaces.t) aVar, new yf(23));
        }
        t4().p5(cVar, aVar);
    }

    public final dagger.a I4() {
        dagger.a aVar = this.Q;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mLocationContext");
        throw null;
    }

    public final void I5() {
        if (in.swiggy.android.dish.dishviewmodels.s.H(this.f42242d)) {
            in.swiggy.android.mndutils.litemode.a.f57155a.c();
            o0 o0VarT4 = t4();
            AtomicBoolean atomicBoolean = o0.T4;
            ApiSource apiSource = ApiSource.Others;
            o0VarT4.getClass();
            apiSource.getClass();
            o0VarT4.x2 = false;
            o0VarT4.t5(apiSource);
            Y4().S3();
        }
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void J1(RestaurantEntity restaurantEntity, Map map, in.swiggy.koordinates.core.e eVar, Map map2, in.swiggy.android.widget.rxcards.viewmodels.l lVar) {
        restaurantEntity.getClass();
        eVar.getClass();
        this.y3.setValue(new in.swiggy.android.commons.utils.l(new m1(restaurantEntity, map, eVar, map2, lVar)));
    }

    public final in.swiggy.android.analytics.interfaces.a J4() {
        in.swiggy.android.analytics.interfaces.a aVar = this.z;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mSwiggyEventHandler");
        throw null;
    }

    public final void J5(VideoPopupState videoPopupState) {
        videoPopupState.getClass();
        if (in.swiggy.android.dish.dishviewmodels.s.O(this.f42242d)) {
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new DiscoveryViewModel$toggleVideoPopup$1(this, videoPopupState, null), 3);
        }
    }

    @Override // in.swiggy.android.bottombar.interfaces.e
    public final void K1(boolean z) {
        t4().s4.f(Integer.valueOf(z ? 0 : 8));
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void K3(int i2, int i3, Intent intent) throws Throwable {
        o0 o0VarT4 = t4();
        if (i2 == 257) {
            LambdaSubscriber lambdaSubscriber = o0VarT4.o4().P;
            if (com.facebook.appevents.j.C(lambdaSubscriber != null ? Boolean.valueOf(lambdaSubscriber.isDisposed()) : null)) {
                o0VarT4.E4().f62804e = false;
                LambdaSubscriber lambdaSubscriber2 = o0VarT4.o4().P;
                if (lambdaSubscriber2 != null) {
                    SubscriptionHelper.cancel(lambdaSubscriber2);
                }
            }
            if (i3 == -1) {
                o0VarT4.o4().L = true;
                if (o0VarT4.s2.b == null) {
                    o0VarT4.W4(new in.swiggy.android.tejas.h(6, (Integer) null, o0VarT4.E4().a()), 0, ApiSource.Filters);
                }
            } else {
                k1 k1VarO4 = o0VarT4.o4();
                ArrayList arrayList = o0VarT4.E4().f62807h;
                arrayList.getClass();
                k1VarO4.O = in.swiggy.android.mxn.feature.filters.a.f(arrayList);
                o0VarT4.o4().D = in.swiggy.android.mxn.feature.filters.a.b(o0VarT4.E4().f62805f);
            }
        } else {
            o0VarT4.getClass();
        }
        in.swiggy.android.discovery.usecases.q qVar = this.f42242d;
        MediatorLiveData mediatorLiveData = this.y3;
        if (i3 != -1) {
            if (i2 == 145 && s4().d4()) {
                mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(new g3(qVar.c())));
                return;
            }
            return;
        }
        in.swiggy.android.locationhalfcard.handler.c cVar = this.a4;
        boolean zB = cVar != null ? cVar.b() : false;
        if (i2 == 145 && s4().d4() && zB) {
            mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(new g3(qVar.c())));
        }
    }

    public final dagger.a K4() {
        dagger.a aVar = this.U;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mUser");
        throw null;
    }

    public final void K5(boolean z) {
        if (in.swiggy.android.dish.dishviewmodels.s.H(this.f42242d) && this.Z1 && d5() && !this.f42251m.f64514f) {
            in.swiggy.android.feature.dineout.overlay.c cVarX4 = x4();
            String strO5 = O5();
            cVarX4.getClass();
            if (!StringsKt.T(strO5)) {
                cVarX4.A = strO5;
            }
            if (z) {
                x4().m(false);
                return;
            }
            in.swiggy.android.locationhalfcard.handler.c cVar = this.a4;
            if (cVar != null && (cVar.t || cVar.s)) {
                A5();
            } else {
                this.F3.setValue(new in.swiggy.android.commons.utils.l(new m0(new e(this, 3))));
            }
        }
    }

    @Override // in.swiggy.android.dishkit.interfaces.a
    public final Function1 L2() {
        return new e(this, 2);
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void L3() {
        in.swiggy.android.locationhalfcard.handler.c cVar = this.a4;
        if (cVar != null) {
            cVar.r = true;
        }
        in.swiggy.android.discovery.usecases.y yVar = this.L3;
        Boolean boolValueOf = yVar != null ? Boolean.valueOf(yVar.T1) : null;
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.e(boolValueOf, bool)) {
            in.swiggy.android.discovery.usecases.y yVar2 = this.L3;
            if (Intrinsics.e(yVar2 != null ? Boolean.valueOf(yVar2.C1) : null, bool)) {
                k1 k1VarO4 = t4().o4();
                k1VarO4.D = null;
                k1VarO4.O = null;
                k1VarO4.J.clear();
                o0.u5(t4());
            }
        }
        Integer numZ = ((in.swiggy.android.commons.utils.contextservice.b) l4()).u().z();
        numZ.getClass();
        this.Y3.f(numZ.intValue());
        t4().L3();
        in.swiggy.android.discovery.usecases.y yVar3 = this.L3;
        if (yVar3 != null) {
            yVar3.L3();
        }
        this.Y1 = false;
        in.swiggy.android.analytics.gtm.b.d(this.f42242d.s());
    }

    public final in.swiggy.android.clusterwidget.masthead.i L4() {
        return (in.swiggy.android.clusterwidget.masthead.i) this.a3.getF87262a();
    }

    public final void L5() {
        this.y3.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.navigation.b0(this.f42242d.s())));
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void M3() {
        in.swiggy.android.discovery.usecases.o oVar = this.O3;
        if (oVar != null) {
            oVar.M3();
        }
    }

    public final in.swiggy.matchhours.viewmodel.b M4() {
        return (in.swiggy.matchhours.viewmodel.b) this.Y2.getF87262a();
    }

    public final void M5() {
        int i2 = this.T2.b;
        in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) S4().get();
        in.swiggy.android.imCart.e0 cart = ((in.swiggy.android.imCart.y) this.f42243e.get()).getCart();
        this.S2.f(((!(cart instanceof in.swiggy.android.imCart.c0) || ((in.swiggy.android.imCart.c0) cart).f52017a.b.isEmpty()) ? 0 : Float.valueOf(kVar.s(in.swiggy.android.commonsui.ui.g.dimen_80dp))).intValue() + kVar.e() + ((int) kVar.s(in.swiggy.android.commonsui.ui.g.dimen_20dp)) + i2);
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void N3() {
        in.swiggy.android.locationhalfcard.handler.c cVar = this.a4;
        if (cVar != null) {
            cVar.r = false;
        }
        this.Y1 = true;
        in.swiggy.android.discovery.usecases.y yVar = this.L3;
        if (yVar != null) {
            yVar.N3();
        }
    }

    public final in.swiggy.android.discovery.pageskeleton.datamanager.b N4() {
        in.swiggy.android.discovery.pageskeleton.datamanager.b bVar = this.x2;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("pageSkeletonDataManager");
        throw null;
    }

    public final void N5(boolean z) {
        this.W3.f(z);
        this.V3.f(!z);
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void O3() {
        Object next;
        io.ktor.client.plugins.api.c cVar = t4().j4;
        if (cVar != null) {
            Iterator it = ((com.mixpanel.android.util.b) cVar.f85983c).c().iterator();
            while (it.hasNext()) {
                ((in.swiggy.android.mxn.grid.nativemxn.u) it.next()).s1().d();
            }
        }
        n5();
        t4().l4.m();
        ObservableArrayList observableArrayList = t4().f42916l;
        ArrayList arrayList = new ArrayList();
        for (Object obj : observableArrayList) {
            if (obj instanceof in.swiggy.android.widget.clustercard.i) {
                arrayList.add(obj);
            }
        }
        Iterator it2 = arrayList.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!((in.swiggy.android.widget.clustercard.i) next).h1());
        in.swiggy.android.widget.clustercard.i iVar = (in.swiggy.android.widget.clustercard.i) next;
        if (iVar != null) {
            iVar.x1(true);
        }
        ((in.swiggy.android.discovery.contextualtrigger.triggers.usecase.c) n4().get()).l();
        this.Y1 = true;
        in.swiggy.android.discovery.timetracker.a aVar = this.A0;
        if (aVar == null) {
            Intrinsics.l("pageTimeTracker");
            throw null;
        }
        aVar.b(this.U1);
    }

    public final ThemeType O4() {
        in.swiggy.android.apputils.d0 d0VarX4 = X4();
        in.swiggy.android.discovery.usecases.q qVar = this.f42242d;
        return d0VarX4.e(qVar.c(), null, qVar.s());
    }

    public final String O5() {
        in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) I4().get())).f85010f.getValue()).f84864a;
        return eVar.f85061a + "," + eVar.b;
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void P3() {
        if (!this.w3) {
            o5();
        }
        in.swiggy.android.discovery.usecases.q qVar = this.f42242d;
        if (in.swiggy.android.dish.dishviewmodels.s.R(qVar)) {
            ((in.swiggy.android.imCart.utils.b) this.f42244f.get()).a(qVar.s(), in.swiggy.android.dish.dishviewmodels.s.O(qVar), new b(this, 28));
        }
        ((in.swiggy.android.discovery.contextualtrigger.triggers.usecase.c) n4().get()).f();
        in.swiggy.android.discovery.timetracker.a aVar = this.A0;
        if (aVar == null) {
            Intrinsics.l("pageTimeTracker");
            throw null;
        }
        aVar.a(this.U1);
        if (in.swiggy.android.dish.dishviewmodels.s.H(qVar) || in.swiggy.android.dish.dishviewmodels.s.O(qVar)) {
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), in.swiggy.android.commons.utils.f.b().R0(), null, new DiscoveryViewModel$evaluateReDefaultingL2$1(this, null), 2);
        }
        M4().k();
    }

    public final MediatorLiveData P4() {
        return this.I3;
    }

    @Override // in.swiggy.android.listingkit.handlers.a
    public final void Q0(ListingCardEntity listingCardEntity) {
        listingCardEntity.getClass();
        if (listingCardEntity instanceof in.swiggy.android.tejas.feature.listing.facets.model.b) {
            t4().o4().U3((in.swiggy.android.tejas.feature.listing.facets.model.b) listingCardEntity);
        }
    }

    public final in.swiggy.android.dodineoutwidgets.viewmodels.h Q4() {
        in.swiggy.android.dodineoutwidgets.viewmodels.h hVar = this.x;
        if (hVar != null) {
            return hVar;
        }
        Intrinsics.l("paymentSuccessCroutonViewModel");
        throw null;
    }

    public final void R3() {
        in.swiggy.android.feature.landing.croutonbanner.b bVarI4 = i4();
        CartCroutonPage cartCroutonPage = CartCroutonPage.PATHWAYS;
        in.swiggy.android.feature.landing.croutonbanner.c cVar = (in.swiggy.android.feature.landing.croutonbanner.c) this.H.get(Integer.valueOf(t4().w4().X3()));
        if (cVar == null) {
            cVar = new in.swiggy.android.feature.landing.croutonbanner.c();
        }
        bVarI4.b(cartCroutonPage, cVar, String.valueOf(t4().w4().X3()), this);
    }

    public final MutableLiveData R4() {
        return this.X1;
    }

    public final void S3(in.swiggy.android.tejas.feature.home.model.pageconfig.l lVar) {
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        in.swiggy.android.clusterwidget.themedrop.c cVarF4;
        if (lVar != null) {
            in.swiggy.android.discovery.usecases.y yVar = this.L3;
            if (yVar != null && (cVarF4 = yVar.f4()) != null) {
                if (!cVarF4.t(lVar)) {
                    cVarF4.D = null;
                    cVarF4.b(true);
                } else if (cVarF4.D == null) {
                    cVarF4.D = new in.swiggy.android.tejas.feature.home.model.pageconfig.m(lVar, 1);
                    cVarF4.a(false);
                }
            }
            in.swiggy.android.discovery.usecases.y yVar2 = this.L3;
            if (yVar2 != null && (observableBoolean2 = yVar2.V1) != null) {
                observableBoolean2.f(true);
            }
            in.swiggy.android.discovery.usecases.y yVar3 = this.L3;
            if (yVar3 == null || (observableBoolean = yVar3.V1) == null) {
                return;
            }
            observableBoolean.b();
        }
    }

    public final dagger.a S4() {
        dagger.a aVar = this.I;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void T(StaggeredRefreshInfo staggeredRefreshInfo, String str) {
        Integer numValueOf;
        staggeredRefreshInfo.getClass();
        str.getClass();
        if (!in.swiggy.android.dish.dishviewmodels.s.O(this.f42242d)) {
            s5(staggeredRefreshInfo, str, this.W1);
            return;
        }
        t1 t1VarW4 = t4().w4();
        t1VarW4.getClass();
        int iX3 = t1VarW4.X3();
        if (!t1.U3(str, t1VarW4.f42969f)) {
            Iterator it = t1VarW4.w.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    numValueOf = null;
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                int iIntValue = ((Number) entry.getKey()).intValue();
                if (t1.U3(str, (ArrayList) entry.getValue())) {
                    numValueOf = Integer.valueOf(iIntValue);
                    break;
                }
            }
        } else {
            numValueOf = Integer.valueOf(iX3);
        }
        int iIntValue2 = numValueOf != null ? numValueOf.intValue() : t1VarW4.X3();
        LinkedHashMap linkedHashMap = t1VarW4.y;
        Integer numValueOf2 = Integer.valueOf(iIntValue2);
        Object arrayList = linkedHashMap.get(numValueOf2);
        if (arrayList == null) {
            arrayList = new ArrayList();
            linkedHashMap.put(numValueOf2, arrayList);
        }
        ((List) arrayList).add(new q1(staggeredRefreshInfo, str));
        t1VarW4.W3(t1VarW4.X3());
    }

    public final void T3(in.swiggy.android.discovery.viewmodels.i iVar) {
        String str;
        String strB;
        ObservableField observableField = this.M2;
        in.swiggy.android.discovery.usecases.q qVar = this.f42242d;
        if (iVar != null) {
            dagger.b bVar = this.H2;
            if (bVar == null) {
                Intrinsics.l("discoveryPageHeaderMembersInjectors");
                throw null;
            }
            bVar.injectMembers(iVar);
            qVar.getClass();
            if (in.swiggy.android.dish.dishviewmodels.s.H(qVar) || in.swiggy.android.dish.dishviewmodels.s.O(qVar)) {
                in.swiggy.android.utils.w wVar = this.p2;
                if (wVar == null) {
                    Intrinsics.l("ofoUtil");
                    throw null;
                }
                iVar.I = wVar;
                iVar.y0 = new d(this, 8);
            }
            observableField.f(iVar);
            return;
        }
        Object obj = S4().get();
        obj.getClass();
        in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) obj;
        Object obj2 = I4().get();
        obj2.getClass();
        in.swiggy.koordinates.compass.core.b bVar2 = (in.swiggy.koordinates.compass.core.b) obj2;
        Object obj3 = U4().get();
        obj3.getClass();
        SharedPreferences sharedPreferences = (SharedPreferences) obj3;
        Object obj4 = K4().get();
        obj4.getClass();
        in.swiggy.android.repositories.interfaces.a aVar = (in.swiggy.android.repositories.interfaces.a) obj4;
        in.swiggy.android.swiggylocation.reverseGeocode.a aVar2 = this.G2;
        if (aVar2 == null) {
            Intrinsics.l("reverseGeoCodeManager");
            throw null;
        }
        in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) j4().get();
        in.swiggy.android.commonsui.utils.dls.i iVar2 = this.D2;
        if (iVar2 == null) {
            Intrinsics.l("dlsImageLoader");
            throw null;
        }
        in.swiggy.android.commonsui.utils.dls.j jVar = this.C2;
        if (jVar == null) {
            Intrinsics.l("dlsImageUrlBuilder");
            throw null;
        }
        in.swiggy.android.nudgeFramework.d dVar = this.F2;
        if (dVar == null) {
            Intrinsics.l("smartNudgeManager");
            throw null;
        }
        dagger.a aVar3 = this.S;
        if (aVar3 == null) {
            Intrinsics.l("appDefaultingContext");
            throw null;
        }
        Object obj5 = aVar3.get();
        obj5.getClass();
        in.swiggy.android.compass.defaulting.d dVar2 = (in.swiggy.android.compass.defaulting.d) obj5;
        BusinessLine businessLineC = qVar.c();
        kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(this);
        boolean z = qVar.c() == BusinessLine.Events;
        int i2 = in.swiggy.dls.componentkit.f.dls_ck_ic_profile;
        if (in.swiggy.android.dish.dishviewmodels.s.O(qVar)) {
            str = "ofoUtil";
            String string = ((SharedPreferences) U4().get()).getString("im_toolbar_icon_background_color", null);
            strB = string == null ? ((in.swiggy.android.mvvm.services.k) S4().get()).b(in.swiggy.android.dls.g.orange1) : string;
        } else {
            str = "ofoUtil";
            strB = null;
        }
        in.swiggy.android.swiggylocation.base.a aVar4 = this.K2;
        if (aVar4 == null) {
            Intrinsics.l("addressPresentation");
            throw null;
        }
        in.swiggy.android.discovery.viewmodels.i iVar3 = new in.swiggy.android.discovery.viewmodels.i(kVar, bVar2, sharedPreferences, aVar, aVar2, this.j3, null, kVar2, iVar2, jVar, this.f42248j, dVar, dVar2, businessLineC, viewModelScope, z, i2, strB, aVar4, ((in.swiggy.android.dependencyconfig.d) d4()).a(), this.f42251m, 16448);
        dagger.b bVar3 = this.H2;
        if (bVar3 == null) {
            Intrinsics.l("discoveryPageHeaderMembersInjectors");
            throw null;
        }
        bVar3.injectMembers(iVar3);
        if (qVar.c() == BusinessLine.Instamart) {
            String strF = in.swiggy.android.commons.utils.p.f(qVar.s());
            if (strF == null) {
                strF = "store-menu-instamart";
            }
            iVar3.y = strF;
        }
        if (in.swiggy.android.dish.dishviewmodels.s.H(qVar) || in.swiggy.android.dish.dishviewmodels.s.O(qVar)) {
            in.swiggy.android.utils.w wVar2 = this.p2;
            if (wVar2 == null) {
                Intrinsics.l(str);
                throw null;
            }
            iVar3.I = wVar2;
            iVar3.y0 = new d(this, 9);
        }
        observableField.f(iVar3);
    }

    public final MediatorLiveData T4() {
        return this.A3;
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void U1(List list, boolean z, int i2, int i3, ObservableInt observableInt, int[] iArr, ObservableInt observableInt2, boolean z2) {
        list.getClass();
        observableInt.getClass();
        if (i2 >= list.size() || i2 < 0) {
            return;
        }
        in.swiggy.android.mxn.instamart.pdp.a aVar = this.A1;
        if (aVar != null) {
            aVar.j();
        }
        in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) list.get(i2);
        if (z) {
            in.swiggy.android.mxn.instamart.pdp.a aVar3 = new in.swiggy.android.mxn.instamart.pdp.a(list);
            dagger.a aVar4 = this.p1;
            if (aVar4 == null) {
                Intrinsics.l("imPdpRendererMembersInjector");
                throw null;
            }
            ((dagger.b) aVar4.get()).injectMembers(aVar3);
            aVar3.h(observableInt, new ObservableInt(), iArr, i2, aVar2, observableInt2, z2);
            this.A1 = aVar3;
            return;
        }
        if (t4().s2.b == null || this.T3.b != 0) {
            in.swiggy.android.mxn.instamart.pdp.a aVar5 = new in.swiggy.android.mxn.instamart.pdp.a(this.W1);
            dagger.a aVar6 = this.p1;
            if (aVar6 == null) {
                Intrinsics.l("imPdpRendererMembersInjector");
                throw null;
            }
            ((dagger.b) aVar6.get()).injectMembers(aVar5);
            in.swiggy.android.mxn.instamart.pdp.a.i(aVar5, t4().B4, new ObservableInt(), iArr, i2, aVar2, t4().C4, 128);
            this.A1 = aVar5;
            return;
        }
        in.swiggy.android.discovery.splitpage.s sVar = (in.swiggy.android.discovery.splitpage.s) t4().s2.b;
        if (sVar != null) {
            in.swiggy.android.mxn.instamart.pdp.a aVar7 = new in.swiggy.android.mxn.instamart.pdp.a(sVar.y1);
            dagger.a aVar8 = this.p1;
            if (aVar8 == null) {
                Intrinsics.l("imPdpRendererMembersInjector");
                throw null;
            }
            ((dagger.b) aVar8.get()).injectMembers(aVar7);
            in.swiggy.android.mxn.instamart.pdp.a.i(aVar7, sVar.y2, sVar.z2, iArr, i2, aVar2, sVar.U2, 128);
            this.A1 = aVar7;
        }
    }

    public final void U3(kotlinx.coroutines.flow.e0 e0Var) {
        this.C1 = e0Var;
    }

    public final dagger.a U4() {
        dagger.a aVar = this.V;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("sharedPreferences");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void V2(String str) {
        ArrayList arrayList;
        str.getClass();
        for (in.swiggy.android.mvvm.base.a aVar : t4().f42916l) {
            if (aVar instanceof in.swiggy.android.clusterwidget.k) {
                in.swiggy.android.clusterwidget.k kVar = (in.swiggy.android.clusterwidget.k) aVar;
                if (Intrinsics.e(kVar.x1, str)) {
                    ObservableField observableField = kVar.Y;
                    if (Intrinsics.e(kVar.e2, "themeOne")) {
                        kVar.e2 = "themeTwo";
                        observableField.f(Boolean.TRUE);
                        arrayList = kVar.h2;
                    } else {
                        kVar.e2 = "themeOne";
                        observableField.f(Boolean.FALSE);
                        arrayList = kVar.g2;
                    }
                    kVar.f2 = arrayList;
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((in.swiggy.android.clusterwidget.datamodel.f) it.next()).f31152a.init();
                    }
                    ObservableField observableField2 = kVar.w;
                    in.swiggy.android.clusterwidget.datamodel.i iVar = (in.swiggy.android.clusterwidget.datamodel.i) observableField2.b;
                    if (iVar != null) {
                        observableField2.f(in.swiggy.android.clusterwidget.datamodel.i.a(iVar, new in.swiggy.android.clusterwidget.datamodel.j(kVar.f2, kVar.x.k())));
                    }
                }
            }
        }
    }

    public final void V3() {
        kotlinx.coroutines.n.w(this.d3, null, null, new DiscoveryViewModel$callForceRefreshWithDelay$1(this, null), 3);
    }

    public final in.swiggy.android.splashcommon.b V4() {
        return this.f42251m;
    }

    public final boolean W3() {
        if (!in.swiggy.android.dish.dishviewmodels.s.H(this.f42242d) || !this.Z1 || !this.a2 || !((in.swiggy.android.discovery.datamanager.c) N4()).s("dineoutLiteEnabled")) {
            return false;
        }
        in.swiggy.koordinates.compass.core.dataModels.q qVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) I4().get())).f85010f.getValue()).b;
        return !(in.swiggy.android.mndutils.litemode.a.f57161h || (qVar instanceof in.swiggy.koordinates.compass.core.dataModels.l) || (qVar instanceof in.swiggy.koordinates.compass.core.dataModels.p));
    }

    public final int W4(int i2, int i3, int i4, boolean z, boolean z2, boolean z3, boolean z4) {
        if (z && z2) {
            return (!z3 || i2 == 0) ? ((in.swiggy.android.mvvm.services.k) S4().get()).a(in.swiggy.android.commonapp.e.cluster_card_sticky_bg) : in.swiggy.android.mvvm.bindingadapters.d.a(0.3f, i2);
        }
        return z4 ? i3 : i4;
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void X0(String str, in.swiggy.android.clusterwidget.h hVar) {
        dagger.a aVar = this.i2;
        if (aVar != null) {
            ((a2) aVar.get()).b(ViewModelKt.getViewModelScope(this), str, hVar);
        } else {
            Intrinsics.l("updateClusterWidgetUseCase");
            throw null;
        }
    }

    public final void X3() {
        in.swiggy.dls.componentkit.addressSelector.datamodel.o oVar;
        ObservableBoolean observableBoolean;
        in.swiggy.android.discovery.usecases.y yVar = this.L3;
        if (yVar != null) {
            ObservableField observableField = yVar.o;
            if (!yVar.f43015g.h4().b) {
                in.swiggy.android.discovery.viewmodels.i iVar = (in.swiggy.android.discovery.viewmodels.i) observableField.e();
                if (iVar != null) {
                    iVar.q0 = "";
                }
                in.swiggy.android.discovery.viewmodels.i iVar2 = (in.swiggy.android.discovery.viewmodels.i) observableField.e();
                if (iVar2 != null && (observableBoolean = iVar2.e0) != null) {
                    observableBoolean.f(false);
                }
                in.swiggy.android.discovery.viewmodels.i iVar3 = (in.swiggy.android.discovery.viewmodels.i) observableField.e();
                if (iVar3 != null && (oVar = iVar3.t0) != null) {
                    oVar.f79978c = null;
                }
                in.swiggy.android.discovery.viewmodels.i iVar4 = (in.swiggy.android.discovery.viewmodels.i) observableField.e();
                if (iVar4 != null) {
                    iVar4.l(false);
                }
            }
            yVar.f4().b(true);
            yVar.f43020l.d(true);
        }
        in.swiggy.android.discovery.usecases.o oVarK4 = k4();
        if (oVarK4 != null) {
            oVarK4.onCleared();
        }
    }

    public final in.swiggy.android.apputils.d0 X4() {
        in.swiggy.android.apputils.d0 d0Var = this.w2;
        if (d0Var != null) {
            return d0Var;
        }
        Intrinsics.l("themeManager");
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003e, code lost:
    
        if (in.swiggy.android.discovery.pageviewmodels.n.f42267e != false) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Y3() {
        if (in.swiggy.android.dish.dishviewmodels.s.H(this.f42242d) && d5() && this.Z1 && !this.f42251m.f64514f) {
            if (!((Boolean) x4().n.f87960a.getValue()).booleanValue() && !x4().h()) {
                boolean z = n.f42264a;
            }
            K5(true);
            return;
        }
        H5();
    }

    public final b2 Y4() {
        return (b2) this.b3.getF87262a();
    }

    public final void Z3() {
        if (in.swiggy.android.dish.dishviewmodels.s.H(this.f42242d)) {
            in.swiggy.android.mndutils.litemode.a aVar = in.swiggy.android.mndutils.litemode.a.f57155a;
            if (in.swiggy.android.mndutils.litemode.a.d() || in.swiggy.android.mndutils.litemode.a.f57156c) {
                synchronized (aVar) {
                    if (!in.swiggy.android.mndutils.litemode.a.f57157d || !in.swiggy.android.mndutils.litemode.a.f57158e) {
                        boolean z = in.swiggy.android.mndutils.litemode.a.b || in.swiggy.android.mndutils.litemode.a.f57156c || in.swiggy.android.mndutils.litemode.a.f57158e;
                        in.swiggy.android.mndutils.litemode.e eVar = in.swiggy.android.mndutils.litemode.a.f57159f;
                        if (eVar != null) {
                            eVar.S3();
                            eVar.X3(false);
                        }
                        in.swiggy.android.mndutils.litemode.a.f57159f = null;
                        in.swiggy.android.mndutils.litemode.a.f57156c = false;
                        in.swiggy.android.mndutils.litemode.a.f57160g = 0;
                        if (z) {
                            in.swiggy.android.mndutils.litemode.a.f57158e = true;
                            in.swiggy.android.mndutils.litemode.a.f57157d = true;
                        } else {
                            in.swiggy.android.mndutils.litemode.a.b = false;
                        }
                    }
                }
                t4().g3.f(false);
            }
        }
    }

    public final void Z4() {
        in.swiggy.android.locationhalfcard.handler.c cVar = this.a4;
        if (cVar != null) {
            cVar.o = false;
        }
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new DiscoveryViewModel$gpsWasGranted$1(this, null), 3);
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void a1() {
        if (in.swiggy.android.dish.dishviewmodels.s.T(this.f42242d)) {
            int i2 = 0;
            s0(false);
            o0 o0VarT4 = t4();
            ObservableArrayList observableArrayList = o0VarT4.f42916l;
            if (in.swiggy.android.dish.dishviewmodels.s.T(o0VarT4.f42908d)) {
                y0 y0Var = o0VarT4.f42909e;
                if (y0Var != null) {
                    ((k) y0Var).w5(ApiSource.Others);
                }
                Iterator<T> it = observableArrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        i2 = -1;
                        break;
                    } else if (((in.swiggy.android.mvvm.base.a) it.next()) instanceof in.swiggy.android.discovery.splitpage.f) {
                        break;
                    } else {
                        i2++;
                    }
                }
                Integer numValueOf = Integer.valueOf(i2);
                if (i2 < 0) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                }
                o0.n5(o0VarT4);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f  */
    @Override // in.swiggy.android.listingkit.handlers.c
    public final boolean a3(String str) {
        String queryParameter;
        Integer numD;
        o0 o0VarT4 = t4();
        if (!in.swiggy.android.dish.dishviewmodels.s.G(o0VarT4.f42908d)) {
            return false;
        }
        in.swiggy.android.discovery.usecases.m1 m1VarT4 = o0VarT4.t4();
        if (str == null || StringsKt.T(str)) {
            queryParameter = null;
        } else {
            try {
                queryParameter = Uri.parse(str).getQueryParameter("scrollTo");
                if (queryParameter == null || StringsKt.T(queryParameter)) {
                    queryParameter = null;
                }
            } catch (Exception unused) {
            }
        }
        m1VarT4.getClass();
        if (queryParameter == null) {
            return false;
        }
        String str2 = StringsKt.T(queryParameter) ? null : queryParameter;
        if (str2 == null || !m1VarT4.f42893g || (numD = m1VarT4.d(str2)) == null) {
            return false;
        }
        m1VarT4.e(numD.intValue());
        return true;
    }

    public final void a4() {
        in.swiggy.android.discovery.usecases.q qVar = this.f42242d;
        if (in.swiggy.android.dish.dishviewmodels.s.H(qVar) || in.swiggy.android.dish.dishviewmodels.s.O(qVar)) {
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), in.swiggy.android.commons.utils.f.b().R0(), null, new DiscoveryViewModel$evaluateReDefaulting$1(this, null), 2);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:269:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e7  */
    public final void a5(ApiSource apiSource, Long l2, String str, List list) {
        int i2;
        in.swiggy.android.discovery.usecases.y yVar;
        ObservableInt observableInt;
        boolean z;
        boolean z2;
        Object next;
        GridEntity gridEntityB;
        String lottieUrl;
        GridEntity gridEntityB2;
        CardGrid data;
        GridLayout layout;
        WidgetTheme widgetTheme;
        ThemeInfo defaultMode;
        in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a aVarC;
        RemoteLottieItem data2;
        RemoteLottieItem data3;
        RemoteLottieItem data4;
        List info;
        Object next2;
        boolean z3;
        Object next3;
        String str2;
        in.swiggy.android.discovery.usecases.o oVar;
        ObservableInt observableInt2;
        in.swiggy.android.tejas.im.configs.l lVarF;
        CTA ctaA;
        Object next4;
        apiSource.getClass();
        in.swiggy.android.discovery.usecases.q qVar = this.f42242d;
        int i3 = 0;
        if (in.swiggy.android.dish.dishviewmodels.s.O(qVar)) {
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next4 = null;
                    break;
                }
                next4 = it.next();
            } while (!(((HomeConfig) next4) instanceof in.swiggy.android.tejas.feature.home.model.pageconfig.h));
            boolean z4 = next4 instanceof in.swiggy.android.tejas.feature.home.model.pageconfig.h;
            dagger.a aVar = this.C0;
            if (aVar == null) {
                Intrinsics.l("videoPopupUtils");
                throw null;
            }
            ((in.swiggy.android.instamart.utils.g) aVar.get()).f54197d = z4;
            if (z4 && t4().w4().D) {
                dagger.a aVar2 = this.C0;
                if (aVar2 == null) {
                    Intrinsics.l("videoPopupUtils");
                    throw null;
                }
                ((in.swiggy.android.instamart.utils.g) aVar2.get()).f54196c = false;
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new DiscoveryViewModel$handleConfigData$$inlined$delayOnUiThread$default$1(this, null), 2);
            }
        }
        if (in.swiggy.android.dish.dishviewmodels.s.R(qVar)) {
            List list2 = list;
            Iterator it2 = list2.iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (!(((HomeConfig) next2) instanceof in.swiggy.android.tejas.im.configs.i));
            in.swiggy.android.tejas.im.configs.i iVar = next2 instanceof in.swiggy.android.tejas.im.configs.i ? (in.swiggy.android.tejas.im.configs.i) next2 : null;
            String link = (iVar == null || (lVarF = iVar.f()) == null || (ctaA = lVarF.a()) == null) ? null : ctaA.getLink();
            if (iVar != null && link != null) {
                Uri uriE = in.swiggy.android.widget.rxcards.viewmodels.rig.h.E(link);
                this.X1.postValue(uriE != null ? uriE.getQueryParameter("storeId") : null);
            }
            boolean zO = in.swiggy.android.dish.dishviewmodels.s.O(qVar);
            in.swiggy.android.instamart.repository.k kVar = this.f42245g;
            if (zO || in.swiggy.android.dish.dishviewmodels.s.P(qVar)) {
                z3 = true;
            } else {
                kVar.getClass();
                if (kVar.f(StoreType.PRIMARY) != null) {
                    z3 = false;
                } else {
                    z3 = true;
                }
            }
            boolean z5 = t4().w4().B.b;
            dagger.a aVar3 = this.f42244f;
            if (z5) {
                in.swiggy.android.mxn.instamart.pathways.g gVar = t4().w4().x;
                if (gVar != null && (observableInt2 = gVar.f59919l) != null && observableInt2.b == 0 && z3) {
                    ((in.swiggy.android.imCart.utils.b) aVar3.get()).b(iVar, (in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) I4().get())).f85010f.getValue(), qVar.s());
                    ((in.swiggy.android.imCart.utils.b) aVar3.get()).c(iVar != null ? iVar.j() : null);
                }
                String strF = kVar.f(StoreType.PRIMARY);
                if (strF != null) {
                    in.swiggy.android.imCart.utils.b bVar = (in.swiggy.android.imCart.utils.b) aVar3.get();
                    bVar.getClass();
                    boolean zA = bVar.f52482d.a(strF);
                    t4().w4().a4(zA);
                    if (!zA) {
                        Y4().R3();
                        t4().b4().d();
                    }
                }
            } else {
                Y4().R3();
                t4().b4().d();
                if (z3) {
                    ((in.swiggy.android.imCart.utils.b) aVar3.get()).b(iVar, (in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) I4().get())).f85010f.getValue(), qVar.s());
                    ((in.swiggy.android.imCart.utils.b) aVar3.get()).c(iVar != null ? iVar.j() : null);
                }
            }
            if (in.swiggy.android.dish.dishviewmodels.s.O(qVar)) {
                dagger.a aVar4 = this.Z;
                if (aVar4 == null) {
                    Intrinsics.l("imAppLauncherIconsUtility");
                    throw null;
                }
                if (((in.swiggy.android.utils.s) aVar4.get()).d()) {
                    if (iVar != null) {
                        dagger.a aVar5 = this.Z;
                        if (aVar5 == null) {
                            Intrinsics.l("imAppLauncherIconsUtility");
                            throw null;
                        }
                        in.swiggy.android.utils.s sVar = (in.swiggy.android.utils.s) aVar5.get();
                        Boolean boolI = iVar.i();
                        sVar.h(boolI != null ? boolI.booleanValue() : false, ViewModelKt.getViewModelScope(this));
                    } else {
                        in.swiggy.android.commons.utils.w.e("IM_CART", "Error : No clm info. present");
                    }
                }
            }
            if (qVar.A()) {
                Iterator it3 = list2.iterator();
                do {
                    if (!it3.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it3.next();
                } while (!(((HomeConfig) next3) instanceof in.swiggy.android.tejas.feature.listing.splitcard.model.a));
                in.swiggy.android.tejas.feature.listing.splitcard.model.a aVar6 = next3 instanceof in.swiggy.android.tejas.feature.listing.splitcard.model.a ? (in.swiggy.android.tejas.feature.listing.splitcard.model.a) next3 : null;
                in.swiggy.android.discovery.usecases.o oVar2 = this.O3;
                if (oVar2 == null || oVar2.A0 != HeaderAppearance.HEADERLESS_DARK_ICONS) {
                    if (aVar6 != null) {
                        str2 = StringsKt.T(aVar6.getTitle()) ? "title_blank" : "config_absent";
                    }
                    in.swiggy.android.analytics.newrelic.b bVar2 = this.z2;
                    if (bVar2 == null) {
                        Intrinsics.l("newrelicPerformanceUtils");
                        throw null;
                    }
                    bVar2.h("instamart_l2_header_missing", kotlin.collections.p0.l(new in.swiggy.android.listingkit.utils.l(null, qVar.f(), qVar.s(), (String) qVar.l().get("layout_id")).a(), new Pair(AnalyticsAttribute.APP_EXIT_REASON_ATTRIBUTE, str2)));
                }
                if (aVar6 != null && (oVar = this.O3) != null) {
                    oVar.q4(aVar6);
                }
            }
        }
        in.swiggy.android.feature.dineout.loyalty.d dVarO4 = o4();
        boolean z6 = L4().w.b;
        in.swiggy.android.feature.dineout.loyalty.e eVar = dVarO4.f48535f;
        in.swiggy.android.commons.utils.contextservice.c cVar = dVarO4.f48533d;
        if (in.swiggy.android.dish.dishviewmodels.s.H(dVarO4.f48531a) && z6) {
            if (com.facebook.appevents.j.O(dVarO4.f48537h.getValue("android_dineout_enable_thinstrip"), false)) {
                Iterator it4 = list.iterator();
                do {
                    if (!it4.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it4.next();
                } while (!(((HomeConfig) next) instanceof in.swiggy.android.tejas.feature.home.model.pageconfig.a));
                in.swiggy.android.tejas.feature.home.model.pageconfig.a aVar7 = next instanceof in.swiggy.android.tejas.feature.home.model.pageconfig.a ? (in.swiggy.android.tejas.feature.home.model.pageconfig.a) next : null;
                dVarO4.f48541l = aVar7;
                if (aVar7 != null) {
                    in.swiggy.android.tejas.feature.home.grid.model.remotelottie.a aVarC2 = aVar7.c();
                    RemoteLottieEntity remoteLottieEntity = (aVarC2 == null || (info = aVarC2.getInfo()) == null) ? null : (RemoteLottieEntity) CollectionsKt.W(0, info);
                    RemoteLottieProperties remoteLottieProperties = (remoteLottieEntity == null || (data4 = remoteLottieEntity.getData()) == null) ? null : data4.getRemoteLottieProperties();
                    in.swiggy.android.tejas.feature.home.model.pageconfig.a aVar8 = dVarO4.f48541l;
                    if (aVar8 != null && (gridEntityB = aVar8.b()) != null) {
                        List<DynamicInfoV2> dynamicInfoV2 = (remoteLottieEntity == null || (data3 = remoteLottieEntity.getData()) == null) ? null : data3.getDynamicInfoV2();
                        int repeatCount = remoteLottieProperties != null ? remoteLottieProperties.getRepeatCount() : 0;
                        RemoteLottieRepeatMode repeatMode = remoteLottieProperties != null ? remoteLottieProperties.getRepeatMode() : null;
                        int i4 = (repeatMode == null ? -1 : in.swiggy.android.feature.dineout.loyalty.c.f48530a[repeatMode.ordinal()]) == 1 ? 2 : 1;
                        if (remoteLottieEntity == null || (data2 = remoteLottieEntity.getData()) == null || (lottieUrl = data2.getLottieUrl()) == null) {
                            lottieUrl = "";
                        }
                        in.swiggy.android.tejas.feature.home.model.pageconfig.a aVar9 = dVarO4.f48541l;
                        ItemStyle itemStyle = (aVar9 == null || (aVarC = aVar9.c()) == null) ? null : aVarC.getItemStyle();
                        int iC = new in.swiggy.android.listingkit.utils.c(cVar, itemStyle != null ? itemStyle.getWidth() : null, itemStyle != null ? itemStyle.getHeight() : null, new Padding(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 112).c();
                        float fD = in.swiggy.android.utils.k.d(gridEntityB.getData().getLayout().getWidgetPadding().getBottom(), cVar);
                        in.swiggy.android.tejas.feature.home.model.pageconfig.a aVar10 = dVarO4.f48541l;
                        in.swiggy.android.mndutils.model.i iVar2 = new in.swiggy.android.mndutils.model.i(lottieUrl, iC, fD, dynamicInfoV2, repeatCount, i4, (aVar10 == null || (gridEntityB2 = aVar10.b()) == null || (data = gridEntityB2.getData()) == null || (layout = data.getLayout()) == null || (widgetTheme = layout.getWidgetTheme()) == null || (defaultMode = widgetTheme.getDefaultMode()) == null) ? null : defaultMode.getThemeType(), new in.swiggy.android.feature.dineout.loyalty.b(dVarO4, 1));
                        iVar2.f57216i = true;
                        eVar.f48543a = iVar2;
                        in.swiggy.android.tejas.feature.home.model.pageconfig.a aVar11 = dVarO4.f48541l;
                        dVarO4.d(aVar11 != null ? aVar11.c() : null, false);
                        dVarO4.h();
                        in.swiggy.android.mvvm.services.k kVar2 = dVarO4.f48538i;
                        kVar2.getClass();
                        dVarO4.f48539j.setValue(new in.swiggy.android.commons.utils.l(new u2(kVar2.t(in.swiggy.android.dls.f.colorBackgroundPrimary, in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light))));
                    }
                } else {
                    eVar.f48543a = null;
                    dVarO4.h();
                    dVarO4.g();
                }
            } else {
                eVar.f48543a = null;
                dVarO4.h();
                dVarO4.g();
            }
        }
        if (L4().y.b) {
            o4().e();
        }
        if (d5()) {
            in.swiggy.android.feature.dineout.overlay.c cVarX4 = x4();
            boolean z7 = this.Z1;
            kotlinx.coroutines.flow.e0 e0Var = cVarX4.f48577i;
            if (in.swiggy.android.dish.dishviewmodels.s.H(cVarX4.f48570a)) {
                switch (in.swiggy.android.feature.dineout.overlay.b.f48569a[cVarX4.v.ordinal()]) {
                    case 1:
                        if (!z7 && ((Boolean) e0Var.f87960a.getValue()).booleanValue()) {
                            cVarX4.f(Boolean.FALSE);
                        }
                        break;
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                        break;
                    case 6:
                        if (!z7 && ((Boolean) e0Var.f87960a.getValue()).booleanValue()) {
                            cVarX4.f(Boolean.FALSE);
                        }
                        break;
                    default:
                        androidx.work.impl.model.p.j();
                        return;
                }
            }
            if (!((Boolean) x4().f48577i.f87960a.getValue()).booleanValue() && !((Boolean) x4().n.f87960a.getValue()).booleanValue()) {
                if (x4().h()) {
                    K5(false);
                } else if (x4().d()) {
                    H5();
                }
            }
        } else {
            x4().c();
        }
        if (qVar.k() == DiscoveryType.LANDING) {
            in.swiggy.android.feature.header.e eVarA4 = A4();
            in.swiggy.android.discovery.usecases.y yVar2 = this.L3;
            if (yVar2 != null) {
                z = true;
                z2 = yVar2.d4();
                if (!eVarA4.b()) {
                    eVarA4.f48918a.f48909e = z2;
                }
                A4().j(z);
                A4().c(list, qVar.c(), in.swiggy.android.menu.header.s.x(apiSource));
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new DiscoveryViewModel$handleConfigData$3(this, list, apiSource, null), 3);
                i2 = 1;
                this.F3.setValue(new in.swiggy.android.commons.utils.l(new m0(new e(this, i2))));
            } else {
                z = true;
            }
            if (!eVarA4.b()) {
                eVarA4.f48918a.f48909e = z2;
            }
            A4().j(z);
            A4().c(list, qVar.c(), in.swiggy.android.menu.header.s.x(apiSource));
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new DiscoveryViewModel$handleConfigData$3(this, list, apiSource, null), 3);
            i2 = 1;
            this.F3.setValue(new in.swiggy.android.commons.utils.l(new m0(new e(this, i2))));
        } else {
            i2 = 1;
        }
        if (!t4().w4().B.b) {
            in.swiggy.android.discovery.usecases.y yVar3 = this.L3;
            if (yVar3 != null) {
                yVar3.g4(apiSource, l2, str, list);
                return;
            }
            return;
        }
        in.swiggy.android.mxn.instamart.pathways.g gVar2 = t4().w4().x;
        if (gVar2 != null && (observableInt = gVar2.f59919l) != null && observableInt.b == 0) {
            i3 = i2;
        }
        if (i3 == 0 || (yVar = this.L3) == null) {
            return;
        }
        yVar.g4(apiSource, l2, str, list);
    }

    public final void b4() {
        o0.u5(t4());
        Y4().S3();
    }

    public final void b5(ApiSource apiSource, in.swiggy.android.tejas.feature.listing.l lVar) {
        HomeConfig homeConfig;
        Object next;
        boolean z;
        boolean z2;
        boolean z3;
        ServiceabilityStatus serviceabilityStatus;
        String string;
        in.swiggy.android.instamart_base.store.i iVar;
        ServiceabilityType serviceabilityType;
        ServiceabilityStatus serviceabilityStatus2;
        lVar.getClass();
        apiSource.getClass();
        b2 b2VarY4 = Y4();
        b2VarY4.f42791l.f(in.swiggy.android.widget.rxcards.viewmodels.rig.o.Y(b2VarY4.f42785f, b2VarY4.f42786g, b2VarY4.f42783d));
        in.swiggy.android.discovery.usecases.o oVar = this.O3;
        if (oVar != null) {
            oVar.x4(apiSource, lVar);
        }
        List<HomeConfig> listF = lVar.f();
        if (listF != null) {
            for (HomeConfig homeConfig2 : listF) {
                if (homeConfig2 instanceof in.swiggy.android.tejas.im.configs.i) {
                    in.swiggy.android.instamart_base.store.l lVar2 = (in.swiggy.android.instamart_base.store.l) CollectionsKt.W(0, ((in.swiggy.android.tejas.im.configs.i) homeConfig2).j());
                    this.d2 = (lVar2 == null || (serviceabilityStatus2 = lVar2.f54248f) == null) ? null : serviceabilityStatus2.name();
                    this.e2 = (lVar2 == null || (serviceabilityType = lVar2.f54249g) == null) ? null : serviceabilityType.name();
                    this.f2 = (lVar2 == null || (iVar = lVar2.f54251i) == null) ? null : iVar.f54238a;
                }
            }
        }
        Bundle bundle = this.f57508a;
        String strValueOf = "";
        if (bundle != null && bundle.containsKey("deeplink")) {
            Bundle bundle2 = this.f57508a;
            String str = (bundle2 == null || (string = bundle2.getString("deeplink")) == null) ? "" : string;
            in.swiggy.android.apputils.usecase.a aVar = this.u2;
            if (aVar == null) {
                Intrinsics.l("deeplinkAnalyticsUsecase");
                throw null;
            }
            aVar.b(str, this.U1, this.d2, this.e2, this.f2);
        }
        in.swiggy.android.discovery.usecases.q qVar = this.f42242d;
        if (in.swiggy.android.dish.dishviewmodels.s.O(qVar)) {
            List listI = lVar.i();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listI) {
                if (obj instanceof in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                z = false;
                break;
            }
            Iterator it = arrayList.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b) it.next()).a().w()) {
                        z = true;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
            List listI2 = lVar.i();
            if (!(listI2 instanceof Collection) || !listI2.isEmpty()) {
                Iterator it2 = listI2.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (((ListingCardEntity) it2.next()) instanceof ClusterCardContainerEntity) {
                            z2 = true;
                            break;
                        }
                    } else {
                        z2 = false;
                        break;
                    }
                }
            } else {
                z2 = false;
                break;
            }
            if (z2) {
                t1 t1VarW4 = t4().w4();
                if (t1VarW4.B.b) {
                    t1VarW4.a4(false);
                    in.swiggy.android.mndutils.theming.f fVar = t1VarW4.u;
                    if (fVar != null) {
                        fVar.f57454c[2] = null;
                        fVar.g(fVar.b(), false, true);
                    }
                }
                N5(false);
            } else {
                N5(z || t4().w4().B.b);
            }
            in.swiggy.android.widget.clustercard.kit.b bVar = this.B2;
            if (bVar == null) {
                Intrinsics.l("clusterCardLoggingUtil");
                throw null;
            }
            HashMap map = new HashMap();
            map.put("cluster_card_visible", Boolean.valueOf(z2));
            bVar.f69460a.a("cluster_card_widget_visibility", map);
            if (!in.swiggy.android.menu.header.s.x(apiSource)) {
                List<HomeConfig> listF2 = lVar.f();
                if (listF2 != null) {
                    for (HomeConfig homeConfig3 : listF2) {
                        if (homeConfig3 instanceof in.swiggy.android.tejas.im.configs.i) {
                            in.swiggy.android.instamart_base.store.l lVar3 = (in.swiggy.android.instamart_base.store.l) CollectionsKt.W(0, ((in.swiggy.android.tejas.im.configs.i) homeConfig3).j());
                            strValueOf = String.valueOf((lVar3 == null || (serviceabilityStatus = lVar3.f54248f) == null) ? null : serviceabilityStatus.name());
                        }
                    }
                }
                in.swiggy.android.mxn.grid.viewmodels.utils.a aVar2 = this.A2;
                if (aVar2 == null) {
                    Intrinsics.l("pathwayLoggingUtil");
                    throw null;
                }
                List listI3 = lVar.i();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : listI3) {
                    if (obj2 instanceof in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b) {
                        arrayList2.add(obj2);
                    }
                }
                if (arrayList2.isEmpty()) {
                    z3 = false;
                    break;
                }
                Iterator it3 = arrayList2.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        if (((in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b) it3.next()).a().w()) {
                            z3 = true;
                            break;
                        }
                    } else {
                        z3 = false;
                        break;
                    }
                }
                HashMap map2 = new HashMap();
                map2.put("pathway_available", Boolean.valueOf(z3));
                map2.put("serviceability_status", strValueOf);
                aVar2.f59717a.a("pathway_from_first_api_call", map2);
            }
        } else {
            N5(false);
        }
        List listF3 = lVar.f();
        v5(listF3);
        if (listF3 != null) {
            Iterator it4 = listF3.iterator();
            do {
                if (!it4.hasNext()) {
                    next = null;
                    break;
                }
                next = it4.next();
            } while (!(((HomeConfig) next) instanceof ContextualTrigger));
            homeConfig = (HomeConfig) next;
        } else {
            homeConfig = null;
        }
        ContextualTrigger contextualTrigger = homeConfig instanceof ContextualTrigger ? (ContextualTrigger) homeConfig : null;
        ((in.swiggy.android.discovery.contextualtrigger.triggers.usecase.c) n4().get()).init();
        ((in.swiggy.android.discovery.contextualtrigger.triggers.usecase.c) n4().get()).e(M4());
        if (contextualTrigger != null) {
            ((in.swiggy.android.discovery.contextualtrigger.triggers.usecase.c) n4().get()).j(contextualTrigger);
        }
        if (!this.Y1 && this.Z1) {
            ((in.swiggy.android.discovery.contextualtrigger.triggers.usecase.c) n4().get()).f();
            if (!lVar.i().isEmpty() && in.swiggy.android.dish.dishviewmodels.s.O(qVar) && !t4().w4().D) {
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new DiscoveryViewModel$handleFirstPageSuccessResponse$$inlined$delayOnUiThread$default$1(this, null), 2);
            }
        }
        if (this.e1 == null) {
            Intrinsics.l("differentialAppExperienceProvider");
            throw null;
        }
        boolean z4 = t4().w4().X3() == 0;
        if (M4().q(listF3) && z4 && !in.swiggy.android.menu.header.s.x(apiSource)) {
            M4().n();
        }
        if (listF3 != null) {
            M4().f(listF3, false);
        }
        int iX3 = t4().w4().X3();
        in.swiggy.android.feature.landing.croutonbanner.c cVarA = i4().a(listF3, new e(this, 8), in.swiggy.android.widget.list.label.di.a.n(qVar.s(), new DiscoveryViewModel$handleFirstPageSuccessResponse$bannerState$2(0, this, k.class, "isMroCartSession", "isMroCartSession()Z", 0)));
        this.H.put(Integer.valueOf(iX3), cVarA);
        i4().d(CartCroutonPage.PATHWAYS, cVarA, String.valueOf(iX3), this);
        if (in.swiggy.android.dish.dishviewmodels.s.R(qVar) && !in.swiggy.matchhours.utils.a.a(listF3).isEmpty()) {
            ((in.swiggy.android.discovery.contextualtrigger.triggers.k) this.T1.getF87262a()).b();
        }
        if (this.f42251m.f64514f) {
            return;
        }
        this.k2.setValue(Boolean.TRUE);
    }

    public final dagger.a c4() {
        dagger.a aVar = this.T;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("addressReDefaultingUtil");
        throw null;
    }

    public final boolean c5() {
        return this.Z1;
    }

    public final in.swiggy.android.commons.utils.a d4() {
        in.swiggy.android.commons.utils.a aVar = this.Y;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("appBuildDetails");
        throw null;
    }

    public final boolean d5() {
        return com.facebook.appevents.j.O(w4().getValue("dineout_new_to_city_welcome_lottie_enabled"), true);
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void e0(PopupInfo popupInfo) {
        popupInfo.getClass();
        in.swiggy.android.discovery.usecases.q qVar = this.f42242d;
        this.y3.setValue(new in.swiggy.android.commons.utils.l(new w3(popupInfo, qVar.s(), qVar.e())));
    }

    public final in.swiggy.android.discovery.backToTop.a e4() {
        in.swiggy.android.discovery.backToTop.a aVar = this.P;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("backToTopMarginManager");
        throw null;
    }

    public final boolean e5() {
        in.swiggy.android.discovery.usecases.q qVar = this.f42242d;
        return (qVar.k() != DiscoveryType.COLLECTION || qVar.g() == CollectionType.QUICKS || qVar.g() == CollectionType.QUICKS_OFFERZONE) ? false : true;
    }

    public final in.swiggy.android.discovery.backToTop.c f4() {
        in.swiggy.android.discovery.backToTop.c cVar = this.O;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("backToTopUseCase");
        throw null;
    }

    public final ObservableBoolean f5() {
        return this.h3;
    }

    public final MutableLiveData g4() {
        return this.K3;
    }

    public final boolean g5() {
        return com.bumptech.glide.e.J(w4().getValue("screenshot_capture_kill_switch"), w4().getValue("screenshot_capture_config"));
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void h(in.swiggy.dls.componentkit.snackbar.datamodels.g gVar) {
        this.y3.setValue(new in.swiggy.android.commons.utils.l(new c4(gVar)));
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void h1(StaggeredRefreshInfo staggeredRefreshInfo) {
        staggeredRefreshInfo.getClass();
        ((w1) this.e4.getF87262a()).a(staggeredRefreshInfo);
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void h2(String str, ArrayList arrayList, String str2, in.swiggy.android.feature.collection.compose.b bVar) {
        this.y3.setValue(new in.swiggy.android.commons.utils.l(new r3(str, arrayList, str2, bVar)));
    }

    public final in.swiggy.android.commoninterfaces.d h4() {
        in.swiggy.android.commoninterfaces.d dVar = this.E2;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.l("buildConfigDataProvider");
        throw null;
    }

    public final boolean h5() {
        return this.w3;
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void i3(String str) {
        str.getClass();
        ((x0) this.c4.getF87262a()).getClass();
        x0.a(this.W1, str);
    }

    public final in.swiggy.android.feature.landing.croutonbanner.b i4() {
        in.swiggy.android.feature.landing.croutonbanner.b bVar = this.F;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("cartCroutonBannerUseCase");
        throw null;
    }

    public final void i5() {
        if (W3()) {
            in.swiggy.android.mndutils.litemode.a aVar = in.swiggy.android.mndutils.litemode.a.f57155a;
            if (in.swiggy.android.mndutils.litemode.a.f57157d || in.swiggy.android.mndutils.litemode.a.f57158e || !E4().a().b()) {
                return;
            }
            boolean zF = aVar.f();
            if (zF || !(!in.swiggy.android.mndutils.litemode.a.b || in.swiggy.android.mndutils.litemode.a.f57158e || in.swiggy.android.mndutils.litemode.a.f57157d)) {
                u5(zF);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:139:0x033b  */
    /* JADX WARN: Code duplicated, block: B:141:0x034d  */
    /* JADX WARN: Code duplicated, block: B:143:0x035b  */
    /* JADX WARN: Code duplicated, block: B:145:0x0365  */
    /* JADX WARN: Code duplicated, block: B:147:0x0374  */
    /* JADX WARN: Code duplicated, block: B:149:0x037e  */
    /* JADX WARN: Code duplicated, block: B:155:0x038e  */
    /* JADX WARN: Code duplicated, block: B:157:0x0392  */
    /* JADX WARN: Code duplicated, block: B:162:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:175:0x0435  */
    /* JADX WARN: Code duplicated, block: B:177:0x043c  */
    /* JADX WARN: Code duplicated, block: B:179:0x0444  */
    /* JADX WARN: Code duplicated, block: B:181:0x044c  */
    /* JADX WARN: Code duplicated, block: B:93:0x0259  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v100 */
    /* JADX WARN: Type inference failed for: r0v103 */
    /* JADX WARN: Type inference failed for: r0v50 */
    /* JADX WARN: Type inference failed for: r0v51 */
    /* JADX WARN: Type inference failed for: r0v63 */
    /* JADX WARN: Type inference failed for: r0v64 */
    /* JADX WARN: Type inference failed for: r0v70 */
    /* JADX WARN: Type inference failed for: r0v72 */
    /* JADX WARN: Type inference failed for: r0v89 */
    /* JADX WARN: Type inference failed for: r0v90 */
    /* JADX WARN: Type inference failed for: r0v93 */
    /* JADX WARN: Type inference failed for: r0v94, types: [kotlinx.coroutines.m1, kotlinx.coroutines.u1] */
    /* JADX WARN: Type inference failed for: r0v99 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32, types: [kotlin.coroutines.CoroutineContext, kotlin.coroutines.d, kotlinx.coroutines.CoroutineStart] */
    /* JADX WARN: Type inference failed for: r3v81, types: [java.util.concurrent.CancellationException, kotlin.coroutines.CoroutineContext, kotlin.coroutines.d, kotlinx.coroutines.CoroutineStart] */
    /* JADX WARN: Type inference failed for: r3v83 */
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
    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() throws Throwable {
        boolean zO;
        Throwable th;
        ?? r3;
        l1 l1VarE4;
        in.swiggy.android.discovery.usecases.q qVar;
        ConnectionQuality connectionQualityA;
        IFeatureFlags iFeatureFlags;
        in.swiggy.android.analytics.interfaces.a aVarC;
        String strS;
        in.swiggy.android.commons.utils.contextservice.c cVar;
        String strD;
        in.swiggy.android.commons.utils.contextservice.c cVar2;
        in.swiggy.android.discovery.pageskeleton.datamanager.b bVar;
        int i2;
        in.swiggy.android.repositories.interfaces.b bVar2;
        ?? r0;
        LiteModeConfig liteModeConfigB;
        ScreenName screenName;
        in.swiggy.android.mvvm.base.a aVarA;
        in.swiggy.android.lottieloader.l lVar;
        ObservableBoolean observableBoolean;
        String string;
        int i3 = 5;
        if (in.swiggy.android.dish.dishviewmodels.s.O(this.f42242d)) {
            in.swiggy.android.discovery.usecases.y yVarS4 = s4();
            ((in.swiggy.android.discovery.datamanager.c) yVarS4.Z3()).J = new in.swiggy.android.discovery.usecases.w(yVarS4, i3);
        }
        dagger.b bVar3 = this.t;
        if (bVar3 == null) {
            Intrinsics.l("discoveryListingUseCaseMembersinjector");
            throw null;
        }
        bVar3.injectMembers(t4());
        dagger.b bVar4 = this.u;
        if (bVar4 == null) {
            Intrinsics.l("overlayUseCaseMembersinjector");
            throw null;
        }
        bVar4.injectMembers((q0) this.v3.getF87262a());
        in.swiggy.android.utils.toolargetool.d.h(t4().B, this.y3);
        in.swiggy.android.utils.toolargetool.d.h(((q0) this.v3.getF87262a()).f42950g, this.y3);
        in.swiggy.android.utils.toolargetool.d.h(o4().f48540k, this.y3);
        in.swiggy.android.utils.toolargetool.d.h(s4().p0, this.y3);
        in.swiggy.android.utils.toolargetool.d.h(this.f42250l.f42218m, this.y3);
        in.swiggy.android.utils.toolargetool.d.h(t4().D, this.W2);
        if (in.swiggy.android.dish.dishviewmodels.s.H(this.f42242d)) {
            u1 u1Var = this.r3;
            if (u1Var != null) {
                u1Var.e(null);
            }
            in.swiggy.android.discovery.viewmodels.i iVar = (in.swiggy.android.discovery.viewmodels.i) this.M2.b;
            if (iVar != null) {
                boolean zE = Intrinsics.e(iVar.F.getValue(), Boolean.TRUE);
                in.swiggy.android.mndutils.litemode.a.f57161h = zE;
                if (zE) {
                    Z3();
                } else {
                    i5();
                }
                this.r3 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new DiscoveryViewModel$observeAddressUnavailableForDoLite$1(iVar, this, null), 3);
            }
        }
        Bundle bundle = this.f57508a;
        boolean z = false;
        z = false;
        if (bundle == null || (string = bundle.getString("deeplink")) == null) {
            zO = false;
        } else {
            Uri uriE = in.swiggy.android.widget.rxcards.viewmodels.rig.h.E(string);
            zO = com.facebook.appevents.j.O(uriE != null ? uriE.getQueryParameter("disableLiteMode") : null, false);
        }
        if (zO) {
            in.swiggy.android.mndutils.litemode.a.f57155a.c();
        } else if (W3() && E4().a().b()) {
            in.swiggy.android.mndutils.litemode.a.f57155a.f();
        }
        t4().init();
        t4().w4().A = new e(this, i3);
        x4().C = new d(this, 6);
        ((q0) this.v3.getF87262a()).init();
        DiscoveryType discoveryTypeK = this.f42242d.k();
        DiscoveryType discoveryType = DiscoveryType.LANDING;
        if (discoveryTypeK == discoveryType) {
            in.swiggy.android.discovery.usecases.y yVarS5 = s4();
            this.L3 = yVarS5;
            yVarS5.getClass();
            yVarS5.init();
        }
        int i4 = 1;
        if (e5()) {
            in.swiggy.android.utils.toolargetool.d.h(k4().q, this.y3);
            in.swiggy.android.discovery.usecases.o oVarK4 = k4();
            this.O3 = oVarK4;
            if (oVarK4 != null) {
                ObservableBoolean observableBoolean2 = oVarK4.c0;
                ObservableBoolean observableBoolean3 = oVarK4.Z;
                ObservableBoolean observableBoolean4 = oVarK4.p0;
                in.swiggy.android.commons.utils.contextservice.c cVar3 = oVarK4.f42899e;
                in.swiggy.android.mvvm.services.k kVar = oVarK4.f42900f;
                oVarK4.X = new in.swiggy.android.feature.home.viewmodel.a(cVar3, kVar);
                oVarK4.Y = new in.swiggy.android.lottieloader.l();
                in.swiggy.android.discovery.usecases.q qVar2 = oVarK4.f42898d;
                String strR = qVar2.r("showPOILottieAsLoader");
                boolean z2 = strR != null ? Boolean.parseBoolean(strR) : false;
                int i5 = in.swiggy.android.discovery.usecases.n.f42896a[qVar2.o().ordinal()];
                if (i5 == 1) {
                    screenName = ScreenName.DINEOUT_COLLECTION;
                } else if (i5 == 2) {
                    screenName = ScreenName.INSTAMART_COLLECTION;
                } else if (i5 != 3) {
                    screenName = i5 != 4 ? ScreenName.COLLECTION : ScreenName.GIFTING;
                } else {
                    screenName = ScreenName.DINEOUT_COLLECTION;
                }
                observableBoolean4.f(z2);
                if (observableBoolean4.b) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    String strR2 = qVar2.r(EntityTileTextContainer.TITLE);
                    th = null;
                    if (strR2 != null) {
                        linkedHashMap.put("Title", strR2);
                    }
                    LinkedHashMap linkedHashMap2 = linkedHashMap.isEmpty() ? null : linkedHashMap;
                    in.swiggy.android.lottieloader.k kVar2 = oVarK4.f42901g;
                    ScreenName screenName2 = ScreenName.DINEOUT_COLLECTION_POI;
                    boolean z3 = qVar2.c() == BusinessLine.Dineout && oVarK4.o.i();
                    in.swiggy.android.discovery.usecases.l lVar2 = new in.swiggy.android.discovery.usecases.l(oVarK4, 1);
                    kVar2.getClass();
                    screenName2.getClass();
                    aVarA = in.swiggy.android.lottieloader.k.c(kVar2, screenName2, lVar2, 0, null, null, linkedHashMap2, z2, z3, 24);
                } else {
                    th = null;
                    aVarA = oVarK4.f42901g.a(screenName, -1, new in.swiggy.android.discovery.usecases.l(oVarK4, 2));
                }
                if (aVarA instanceof in.swiggy.android.feature.home.viewmodel.a) {
                    oVarK4.X = (in.swiggy.android.feature.home.viewmodel.a) aVarA;
                    observableBoolean3.f(true);
                    observableBoolean2.f(false);
                    oVarK4.C = false;
                } else if (aVarA instanceof in.swiggy.android.lottieloader.l) {
                    in.swiggy.android.lottieloader.l lVar3 = (in.swiggy.android.lottieloader.l) aVarA;
                    oVarK4.Y = lVar3;
                    lVar3.init();
                    observableBoolean2.f(true);
                    observableBoolean3.f(false);
                    oVarK4.C = true;
                    if (observableBoolean4.b && (lVar = oVarK4.Y) != null && (observableBoolean = lVar.f55623m) != null) {
                        observableBoolean.z(new r1(oVarK4, i4));
                    }
                } else {
                    oVarK4.X = new in.swiggy.android.feature.home.viewmodel.a(cVar3, kVar);
                    observableBoolean3.f(true);
                    observableBoolean2.f(false);
                    oVarK4.C = false;
                }
            } else {
                th = null;
            }
        } else {
            th = null;
        }
        in.swiggy.android.discovery.usecases.q qVar3 = this.f42242d;
        int i6 = h.f42221a[qVar3.k().ordinal()];
        if (i6 != 1) {
            if (i6 == 2) {
                this.Q3.f(0);
            }
        } else if (qVar3.g() == CollectionType.QUICKS || qVar3.g() == CollectionType.QUICKS_OFFERZONE) {
            this.S3.f(0);
        } else if (in.swiggy.android.dish.dishviewmodels.s.T(qVar3)) {
            this.T3.f(0);
            if (in.swiggy.android.dish.dishviewmodels.s.R(qVar3)) {
                in.swiggy.android.repositories.listing.d dVarE4 = t4().E4();
                String strF = this.f42245g.f(StoreType.PRIMARY);
                if (strF == null) {
                    strF = "-";
                }
                dVarE4.f62811l = kotlin.collections.p0.i(new Pair("storeId", strF), new Pair("bl", "IM"));
            }
        } else {
            this.R3.f(true);
        }
        if (in.swiggy.android.dish.dishviewmodels.s.H(this.f42242d)) {
            boolean z4 = n.f42264a;
            b bVar5 = this.u3;
            bVar5.getClass();
            ArrayList arrayList = n.f42270h;
            synchronized (arrayList) {
                if (!arrayList.contains(bVar5)) {
                    arrayList.add(bVar5);
                }
            }
            io.reactivex.internal.disposables.a aVar = this.M;
            if (aVar == null) {
                Throwable th2 = th;
                Intrinsics.l("disposableContainer");
                throw th2;
            }
            aVar.b(((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) K4().get())).O.l(new f(z ? 1 : 0, new e(this, z ? 1 : 0)), new f(i4, new in.swiggy.android.dagger.generated.c(26))));
            if (W3()) {
                if (((!in.swiggy.android.mndutils.litemode.a.b || in.swiggy.android.mndutils.litemode.a.f57158e || in.swiggy.android.mndutils.litemode.a.f57157d) ? false : true) == true) {
                    u5(false);
                } else {
                    l1VarE4 = E4();
                    qVar = l1VarE4.f42877a;
                    connectionQualityA = l1VarE4.a().a();
                    iFeatureFlags = l1VarE4.f42881f;
                    if (iFeatureFlags != null) {
                        Throwable th3 = th;
                        Intrinsics.l("featureFlags");
                        throw th3;
                    }
                    aVarC = l1VarE4.c();
                    strS = qVar.s();
                    cVar = l1VarE4.f42882g;
                    if (cVar != null) {
                        Throwable th4 = th;
                        Intrinsics.l("contextService");
                        throw th4;
                    }
                    strD = ((in.swiggy.android.commons.utils.contextservice.b) cVar).D();
                    cVar2 = l1VarE4.f42882g;
                    if (cVar2 != null) {
                        Throwable th5 = th;
                        Intrinsics.l("contextService");
                        throw th5;
                    }
                    in.swiggy.android.utils.k.k(iFeatureFlags, aVarC, strS, "dineout_home_decision", connectionQualityA, strD, ((in.swiggy.android.commons.utils.contextservice.b) cVar2).J(), null);
                    bVar = l1VarE4.f42879d;
                    if (bVar != null) {
                        Intrinsics.l("pageSkeletonDataManager");
                        throw null;
                    }
                    if (((in.swiggy.android.discovery.datamanager.c) bVar).s("dineoutLiteEnabled")) {
                        in.swiggy.android.discovery.utils.g.b = i2 + 1;
                        if (in.swiggy.android.dish.dishviewmodels.s.H(qVar)) {
                            bVar2 = l1VarE4.f42878c;
                            if (bVar2 != null) {
                                Intrinsics.l("xpExperimentContext");
                                throw th;
                            }
                            if (com.facebook.appevents.j.O(((in.swiggy.android.repositories.saveablecontexts.h) bVar2).b("xp_experiment_dineout_lite", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false)) {
                                r0 = false;
                            } else {
                                r0 = false;
                            }
                        } else {
                            r0 = false;
                        }
                    } else {
                        r0 = false;
                    }
                    if (r0 != false) {
                        this.y3.setValue(new in.swiggy.android.commons.utils.l(new a1(liteModeConfigB, this.f42242d.s())));
                    }
                }
            } else {
                l1VarE4 = E4();
                qVar = l1VarE4.f42877a;
                connectionQualityA = l1VarE4.a().a();
                iFeatureFlags = l1VarE4.f42881f;
                if (iFeatureFlags != null) {
                    Throwable th6 = th;
                    Intrinsics.l("featureFlags");
                    throw th6;
                }
                aVarC = l1VarE4.c();
                strS = qVar.s();
                cVar = l1VarE4.f42882g;
                if (cVar != null) {
                    Throwable th7 = th;
                    Intrinsics.l("contextService");
                    throw th7;
                }
                strD = ((in.swiggy.android.commons.utils.contextservice.b) cVar).D();
                cVar2 = l1VarE4.f42882g;
                if (cVar2 != null) {
                    Throwable th8 = th;
                    Intrinsics.l("contextService");
                    throw th8;
                }
                in.swiggy.android.utils.k.k(iFeatureFlags, aVarC, strS, "dineout_home_decision", connectionQualityA, strD, ((in.swiggy.android.commons.utils.contextservice.b) cVar2).J(), null);
                bVar = l1VarE4.f42879d;
                if (bVar != null) {
                    Intrinsics.l("pageSkeletonDataManager");
                    throw null;
                }
                if (((in.swiggy.android.discovery.datamanager.c) bVar).s("dineoutLiteEnabled") && (i2 = in.swiggy.android.discovery.utils.g.b) < 1) {
                    in.swiggy.android.discovery.utils.g.b = i2 + 1;
                    if (in.swiggy.android.dish.dishviewmodels.s.H(qVar)) {
                        r0 = false;
                    } else {
                        bVar2 = l1VarE4.f42878c;
                        if (bVar2 != null) {
                            Intrinsics.l("xpExperimentContext");
                            throw th;
                        }
                        if (com.facebook.appevents.j.O(((in.swiggy.android.repositories.saveablecontexts.h) bVar2).b("xp_experiment_dineout_lite", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT), false) || l1VarE4.a().a() != ConnectionQuality.POOR) {
                            r0 = false;
                        } else {
                            r0 = true;
                        }
                    }
                } else {
                    r0 = false;
                }
                if (r0 != false && (liteModeConfigB = E4().b()) != null) {
                    this.y3.setValue(new in.swiggy.android.commons.utils.l(new a1(liteModeConfigB, this.f42242d.s())));
                }
            }
            ?? r1 = this.q3;
            ?? r4 = th;
            if (r1 != 0) {
                r1.e(r4);
            }
            this.q3 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), r4, r4, new DiscoveryViewModel$listenForLowNetworkChanges$1(this, r4), 3);
            l1 l1VarE5 = E4();
            in.swiggy.android.discovery.usecases.q qVar4 = l1VarE5.f42877a;
            if (in.swiggy.android.dish.dishviewmodels.s.H(qVar4)) {
                l1VarE5.c().a(l1VarE5.c().f(9999, qVar4.s(), "network", "network-strength", JSONObjectInstrumentation.toString(new JSONObject(androidx.compose.ui.unit.a.q("network_Strength", l1VarE5.a().a().name())))));
            }
            l1VarE5.d();
            r3 = 0;
        } else {
            r3 = th;
        }
        in.swiggy.android.discovery.usecases.q qVar5 = this.f42242d;
        if (in.swiggy.android.dish.dishviewmodels.s.R(qVar5)) {
            this.k3 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), r3, r3, new DiscoveryViewModel$listenForCartUpdates$1(this, r3), 3);
            this.p3 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), r3, r3, new DiscoveryViewModel$listenForCartUpdates$2(this, r3), 3);
            this.l3 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), r3, r3, new DiscoveryViewModel$listenForCartUpdates$3(this, r3), 3);
            this.m3 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), r3, r3, new DiscoveryViewModel$listenForCartUpdates$4(this, r3), 3);
            this.n3 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), r3, r3, new DiscoveryViewModel$listenForCartUpdates$5(this, r3), 3);
        }
        if (in.swiggy.android.dish.dishviewmodels.s.T(qVar5)) {
            ((in.swiggy.android.discovery.splitpage.b) this.h2.getF87262a()).c(!in.swiggy.android.dish.dishviewmodels.s.C(qVar5));
            ((in.swiggy.android.discovery.splitpage.b) this.h2.getF87262a()).a(ViewModelKt.getViewModelScope(this));
        }
        if (in.swiggy.android.dish.dishviewmodels.s.L(qVar5)) {
            this.o3 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new DiscoveryViewModel$listenForCartUpdates$6(this, null), 3);
        }
        t1 t1VarW4 = t4().w4();
        in.swiggy.android.discovery.overlay.a aVar2 = (in.swiggy.android.discovery.overlay.a) this.b4.getF87262a();
        t1VarW4.getClass();
        aVar2.getClass();
        t1VarW4.L = aVar2;
        in.swiggy.android.discovery.usecases.f fVarB4 = t4().b4();
        in.swiggy.android.discovery.overlay.a aVar3 = (in.swiggy.android.discovery.overlay.a) this.b4.getF87262a();
        fVarB4.getClass();
        aVar3.getClass();
        if (in.swiggy.android.dish.dishviewmodels.s.R(this.f42242d)) {
            M5();
        }
        this.n2.f(this.f42251m.c() && (this.f42242d.k() == discoveryType) == true && !((in.swiggy.android.discovery.datamanager.c) N4()).u());
        in.swiggy.android.discovery.usecases.q qVar6 = this.f42242d;
        in.swiggy.android.commons.utils.contextservice.c cVarL4 = l4();
        Object obj = U4().get();
        obj.getClass();
        SharedPreferences sharedPreferences = (SharedPreferences) obj;
        Object obj2 = I4().get();
        obj2.getClass();
        in.swiggy.koordinates.compass.core.b bVar6 = (in.swiggy.koordinates.compass.core.b) obj2;
        dagger.a aVar4 = this.S;
        if (aVar4 == null) {
            Intrinsics.l("appDefaultingContext");
            throw null;
        }
        Object obj3 = aVar4.get();
        obj3.getClass();
        in.swiggy.android.compass.defaulting.d dVar = (in.swiggy.android.compass.defaulting.d) obj3;
        Object obj4 = K4().get();
        obj4.getClass();
        in.swiggy.android.repositories.interfaces.a aVar5 = (in.swiggy.android.repositories.interfaces.a) obj4;
        ObservableField observableField = this.M2;
        in.swiggy.android.repositories.interfaces.b bVar7 = this.f42247i;
        in.swiggy.android.overlay.handler.b bVar8 = this.c1;
        if (bVar8 == null) {
            Intrinsics.l("overlayHandlerUseCase");
            throw null;
        }
        this.a4 = new in.swiggy.android.locationhalfcard.handler.c(qVar6, cVarL4, sharedPreferences, bVar6, dVar, aVar5, observableField, bVar7, bVar8, this.y3, this.f42242d.s(), this.f42248j, this.f42250l, w4(), this.f42251m, h4(), N4());
        s4().Z = this.a4;
        L4().u = !this.f42251m.f64514f;
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new DiscoveryViewModel$init$4(this, null), 3);
        M4().i(new DiscoveryViewModel$init$5(0, this, k.class, "observeMatchState", "observeMatchState()V", 0));
        in.swiggy.android.discovery.usecases.q qVar7 = this.f42242d;
        ?? r2 = in.swiggy.android.dish.dishviewmodels.s.T(qVar7) && !com.google.android.play.core.appupdate.b.t0(qVar7.d());
        ObservableBoolean observableBoolean5 = this.h3;
        String value = w4().getValue("taxanomy_new_shimmer_enabled");
        if (value == null) {
            value = "true";
        }
        if (com.facebook.appevents.j.O(value, false) && r2 != false) {
            z = true;
        }
        observableBoolean5.f(z);
        if (in.swiggy.android.dish.dishviewmodels.s.O(this.f42242d)) {
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new DiscoveryViewModel$observeFullScreenAnimationTriggers$1(this, null), 3);
        }
    }

    public final dagger.a j4() {
        dagger.a aVar = this.E;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("clickActionDelegate");
        throw null;
    }

    public final void j5() {
        in.swiggy.matchhours.viewmodel.b bVarM4 = M4();
        bVarM4.g(new DiscoveryViewModel$observeMatchState$1(1, this, k.class, "isActionable", "isActionable(Lin/swiggy/matchhours_kit/state/MatchState;)Z", 0), new DiscoveryViewModel$observeMatchState$2(1, this, k.class, "updateMatchState", "updateMatchState(Lin/swiggy/matchhours_kit/state/MatchState;)V", 0), new in.swiggy.dls.componentkit.orderitemcard.ui.c(bVarM4, 8));
    }

    public final in.swiggy.android.discovery.usecases.o k4() {
        return (in.swiggy.android.discovery.usecases.o) this.N3.getF87262a();
    }

    public final void k5(boolean z) {
        if (in.swiggy.android.dish.dishviewmodels.s.H(this.f42242d)) {
            this.a2 = z;
            if (z) {
                z5();
                return;
            }
            u1 u1Var = this.q3;
            if (u1Var != null) {
                u1Var.e(null);
            }
            this.q3 = null;
        }
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void l0(boolean z) {
        L4().i();
    }

    public final in.swiggy.android.commons.utils.contextservice.c l4() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.A;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("contextService");
        throw null;
    }

    public final void l5() {
        in.swiggy.android.discovery.usecases.y yVar = this.L3;
        if (yVar != null) {
            ObservableField observableField = yVar.o;
            in.swiggy.android.discovery.viewmodels.i iVar = (in.swiggy.android.discovery.viewmodels.i) observableField.e();
            Nudge nudgeC = iVar != null ? iVar.c() : null;
            if (nudgeC == null) {
                ((DiscoveryViewModel$discoveryLandingUseCase$2$useCase$2) yVar.r).invoke();
                return;
            }
            in.swiggy.android.discovery.viewmodels.i iVar2 = (in.swiggy.android.discovery.viewmodels.i) observableField.e();
            if (iVar2 != null) {
                yVar.f43017i.getClass();
                androidx.transition.h.I(iVar2, nudgeC);
            }
        }
    }

    public final in.swiggy.android.discovery.contextualtrigger.triggers.d m4() {
        return (in.swiggy.android.discovery.contextualtrigger.triggers.d) this.V2.getF87262a();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0035  */
    public final void m5() {
        boolean z;
        this.y3.setValue(new in.swiggy.android.commons.utils.l(j2.f57306a));
        in.swiggy.android.discovery.reorder.p pVar = t4().M;
        if (pVar == null) {
            Intrinsics.l("reOrderOnSearchRepository");
            throw null;
        }
        if (pVar.f42350e.isEmpty()) {
            z = false;
        } else {
            dagger.a aVar = this.g1;
            if (aVar == null) {
                Intrinsics.l("reorderSearchBarHandler");
                throw null;
            }
            if (((in.swiggy.android.discovery.reorder.n) aVar.get()).a()) {
                z = true;
            } else {
                z = false;
            }
        }
        this.m2.f(z);
    }

    public final dagger.a n4() {
        dagger.a aVar = this.c0;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("contextualTriggerUseCase");
        throw null;
    }

    public final void n5() {
        i4().c(CartCroutonPage.PATHWAYS, this);
        t4().A5(false);
        in.swiggy.android.discovery.usecases.y yVar = this.L3;
        if (yVar != null) {
            yVar.O3();
        }
        io.reactivex.processors.b bVar = this.R;
        if (bVar == null) {
            Intrinsics.l("foregroundSubject");
            throw null;
        }
        bVar.onNext(Boolean.FALSE);
        M4().t();
        t4().l4.m();
    }

    public final in.swiggy.android.feature.dineout.loyalty.d o4() {
        return (in.swiggy.android.feature.dineout.loyalty.d) this.s3.getF87262a();
    }

    public final void o5() {
        R3();
        t4().A5(true);
        in.swiggy.android.discovery.usecases.q qVar = this.f42242d;
        boolean zO = in.swiggy.android.dish.dishviewmodels.s.O(qVar);
        MediatorLiveData mediatorLiveData = this.y3;
        if (!zO) {
            dagger.a aVar = this.Z;
            if (aVar == null) {
                Intrinsics.l("imAppLauncherIconsUtility");
                throw null;
            }
            if (((in.swiggy.android.utils.s) aVar.get()).d()) {
                mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.navigation.x0()));
            }
        }
        boolean z = false;
        if (in.swiggy.android.dish.dishviewmodels.s.O(qVar)) {
            mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.navigation.y0(true)));
        } else {
            mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.navigation.y0(false)));
        }
        io.reactivex.processors.b bVar = this.R;
        if (bVar == null) {
            Intrinsics.l("foregroundSubject");
            throw null;
        }
        bVar.onNext(Boolean.TRUE);
        mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(q4.f57364a));
        mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(new k4(true)));
        in.swiggy.android.discovery.overlay.a aVar2 = (in.swiggy.android.discovery.overlay.a) this.b4.getF87262a();
        aVar2.getClass();
        aVar2.b = OverlayState.VISIBLE;
        aVar2.f42023a.setValue(new in.swiggy.android.commons.utils.l(new m4(null, 2, true, true)));
        t4().P3();
        in.swiggy.android.discovery.usecases.y yVar = this.L3;
        if (yVar != null) {
            yVar.P3();
        }
        in.swiggy.android.discovery.usecases.o oVar = this.O3;
        if (oVar != null) {
            oVar.P3();
        }
        if (!in.swiggy.android.dish.dishviewmodels.s.R(qVar)) {
            J4().h(qVar.s());
        }
        if (in.swiggy.android.dish.dishviewmodels.s.H(qVar)) {
            Q4().f46802m = qVar.s();
            in.swiggy.android.dodineoutwidgets.viewmodels.h hVarQ4 = Q4();
            hVarQ4.f46799j.f(true);
            hVarQ4.a();
            in.swiggy.android.dodineoutwidgets.viewmodels.h hVarQ5 = Q4();
            ObservableBoolean observableBoolean = hVarQ5.f46800k;
            dagger.a aVar3 = hVarQ5.f46791a;
            String string = ((SharedPreferences) aVar3.get()).getString("lastPaymentData", null);
            if (string != null) {
                try {
                    String value = ((IFeatureFlags) hVarQ5.f46792c.get()).getValue("payment_success_crouton_display_time");
                    if (value == null) {
                        value = ComposeSessionReplayConstants.CSS.WEIGHT_BLACK;
                    }
                    Long lS0 = StringsKt.s0(10, value);
                    long jLongValue = lS0 != null ? lS0.longValue() : Long.parseLong(ComposeSessionReplayConstants.CSS.WEIGHT_BLACK);
                    PaymentSuccessData paymentSuccessData = (PaymentSuccessData) kotlin.jvm.internal.m.t().a(string, PaymentSuccessData.class);
                    if (System.currentTimeMillis() - paymentSuccessData.getTime() < jLongValue * 1000) {
                        dagger.a aVar4 = hVarQ5.f46795f;
                        if (aVar4 == null) {
                            Intrinsics.l(LogSubCategory.Action.USER);
                            throw null;
                        }
                        if (((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) aVar4.get())).T()) {
                            dagger.a aVar5 = hVarQ5.f46795f;
                            if (aVar5 == null) {
                                Intrinsics.l(LogSubCategory.Action.USER);
                                throw null;
                            }
                            String strT = ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) aVar5.get())).t();
                            if (strT == null) {
                                strT = "";
                            }
                            if (!strT.equals(paymentSuccessData.getUserId())) {
                                observableBoolean.f(false);
                                hVarQ5.a();
                            } else if (!Intrinsics.e(hVarQ5.n, paymentSuccessData.getOrderId()) || !observableBoolean.b) {
                                if (!observableBoolean.b && hVarQ5.f46799j.b) {
                                    z = true;
                                }
                                observableBoolean.f(true);
                                hVarQ5.o.f(paymentSuccessData.getRestaurantName());
                                hVarQ5.a();
                                observableBoolean.b();
                                ObservableField observableField = hVarQ5.f46801l;
                                in.swiggy.android.mvvm.services.k kVar = hVarQ5.f46794e;
                                if (kVar == null) {
                                    Intrinsics.l("resourcesService");
                                    throw null;
                                }
                                observableField.f(kVar.d(in.swiggy.android.swiggylynx.g.payment_success_message, paymentSuccessData.getRestaurantName()));
                                hVarQ5.n = paymentSuccessData.getOrderId();
                                if (z) {
                                    dagger.a aVar6 = hVarQ5.b;
                                    ((in.swiggy.android.analytics.interfaces.a) aVar6.get()).a(((in.swiggy.android.analytics.interfaces.a) aVar6.get()).t(hVarQ5.f46802m, "payment-success-shortcut", "payment-success-shortcut-impression", 9999));
                                }
                            }
                        } else {
                            observableBoolean.f(false);
                            hVarQ5.a();
                        }
                    } else {
                        ((SharedPreferences) aVar3.get()).edit().remove("lastPaymentData").apply();
                        observableBoolean.f(false);
                        hVarQ5.a();
                    }
                } catch (Exception unused) {
                }
            }
        } else {
            in.swiggy.android.dodineoutwidgets.viewmodels.h hVarQ6 = Q4();
            hVarQ6.f46799j.f(false);
            hVarQ6.a();
        }
        j5();
        M4().k();
        in.swiggy.android.mxn.grid.helpers.f fVar = t4().l4;
        dagger.a aVar7 = this.t2;
        if (aVar7 == null) {
            Intrinsics.l("lazyAppBarLayoutConfig");
            throw null;
        }
        fVar.o = in.swiggy.android.utils.k.d(((in.swiggy.android.clusterwidget.masthead.b) aVar7.get()).c(), l4()) + ((in.swiggy.android.commons.utils.contextservice.b) l4()).u().z().intValue();
        t4().l4.n();
        io.ktor.client.plugins.api.c cVar = t4().j4;
        if (cVar != null) {
            Iterator it = ((com.mixpanel.android.util.b) cVar.f85983c).c().iterator();
            while (it.hasNext()) {
                ((in.swiggy.android.mxn.grid.nativemxn.u) it.next()).s1().g();
            }
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        in.swiggy.android.mxn.instamart.pathways.g gVar;
        ObservableField observableField;
        boolean z = n.f42264a;
        b bVar = this.u3;
        bVar.getClass();
        ArrayList arrayList = n.f42270h;
        synchronized (arrayList) {
            arrayList.remove(bVar);
        }
        u1 u1Var = this.k3;
        if (u1Var != null) {
            u1Var.e(null);
        }
        u1 u1Var2 = this.l3;
        if (u1Var2 != null) {
            u1Var2.e(null);
        }
        u1 u1Var3 = this.m3;
        if (u1Var3 != null) {
            u1Var3.e(null);
        }
        u1 u1Var4 = this.n3;
        if (u1Var4 != null) {
            u1Var4.e(null);
        }
        u1 u1Var5 = this.o3;
        if (u1Var5 != null) {
            u1Var5.e(null);
        }
        u1 u1Var6 = this.p3;
        if (u1Var6 != null) {
            u1Var6.e(null);
        }
        u1 u1Var7 = this.q3;
        if (u1Var7 != null) {
            u1Var7.e(null);
        }
        u1 u1Var8 = this.r3;
        if (u1Var8 != null) {
            u1Var8.e(null);
        }
        in.swiggy.android.discovery.viewmodels.i iVar = (in.swiggy.android.discovery.viewmodels.i) this.M2.b;
        if (iVar != null) {
            iVar.e();
        }
        for (in.swiggy.android.mvvm.base.a aVar : this.W1) {
            in.swiggy.android.mxn.grid.viewmodels.remotelottie.h hVar = aVar instanceof in.swiggy.android.mxn.grid.viewmodels.remotelottie.h ? (in.swiggy.android.mxn.grid.viewmodels.remotelottie.h) aVar : null;
            if (hVar != null) {
                hVar.r0();
            }
        }
        ((in.swiggy.android.discovery.contextualtrigger.triggers.usecase.c) n4().get()).e(null);
        if (this.f3.isInitialized()) {
            o0 o0VarT4 = t4();
            ObservableField observableField2 = o0VarT4.s2;
            o0VarT4.a3.dispose();
            in.swiggy.android.discovery.usecases.g0 g0Var = o0VarT4.z3;
            if (g0Var != null) {
                o0VarT4.C4().unregisterOnSharedPreferenceChangeListener(g0Var);
                o0VarT4.z3 = null;
            }
            in.swiggy.android.discovery.splitpage.s sVar = (in.swiggy.android.discovery.splitpage.s) observableField2.b;
            if (sVar != null) {
                sVar.onCleared();
            }
            observableField2.f(null);
            o0VarT4.n4().a();
            io.ktor.client.plugins.api.c cVar = o0VarT4.j4;
            if (cVar != null) {
                com.mixpanel.android.util.b bVar2 = (com.mixpanel.android.util.b) cVar.f85983c;
                if (bVar2.b) {
                    ((ObservableArrayList) ((androidx.databinding.q) bVar2.f23837c)).c((in.swiggy.android.discovery.usecases.a1) bVar2.f23839e);
                    bVar2.b = false;
                }
                ((ArrayList) bVar2.f23838d).clear();
                bVar2.f23836a = true;
            }
            u1 u1Var9 = o0VarT4.V3;
            if (u1Var9 != null) {
                in.swiggy.android.commons.utils.p.c(u1Var9);
            }
            o0VarT4.V3 = null;
            u1 u1Var10 = o0VarT4.K2;
            if (u1Var10 != null) {
                u1Var10.e(null);
            }
            o0VarT4.K2 = null;
            u1 u1Var11 = o0VarT4.W3;
            if (u1Var11 != null) {
                in.swiggy.android.commons.utils.p.c(u1Var11);
            }
            o0VarT4.W3 = null;
            o0VarT4.f42909e = null;
        }
        t1 t1VarW4 = t4().w4();
        in.swiggy.android.clusterwidget.k kVar = (in.swiggy.android.clusterwidget.k) t1VarW4.z.b;
        if (kVar != null && (gVar = kVar.S) != null && (observableField = gVar.f59920m) != null) {
            observableField.y3((in.swiggy.android.clusterwidget.j) kVar.r2.getF87262a());
        }
        t1VarW4.c4();
        in.swiggy.android.mndutils.theming.f fVar = t1VarW4.u;
        if (fVar != null) {
            fVar.f57454c[2] = null;
            fVar.g(fVar.b(), false, true);
        }
        t1VarW4.r = null;
        in.swiggy.android.mxn.instamart.pdp.a aVar2 = this.A1;
        if (aVar2 != null) {
            aVar2.j();
        }
        this.A1 = null;
        in.swiggy.android.discovery.usecases.y yVar = this.L3;
        if (yVar != null) {
            yVar.onCleared();
        }
        if (in.swiggy.android.dish.dishviewmodels.s.H(this.f42242d)) {
            x4().c();
        }
        super.onCleared();
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void onDestroy() {
        ((q0) this.v3.getF87262a()).onDestroy();
        in.swiggy.android.discovery.usecases.o oVar = this.O3;
        if (oVar != null) {
            oVar.onDestroy();
        }
        in.swiggy.android.discovery.usecases.y yVar = this.L3;
        if (yVar != null) {
            yVar.onDestroy();
        }
        io.reactivex.internal.disposables.a aVar = this.M;
        if (aVar == null) {
            Intrinsics.l("disposableContainer");
            throw null;
        }
        io.reactivex.disposables.a aVar2 = aVar instanceof io.reactivex.disposables.a ? (io.reactivex.disposables.a) aVar : null;
        if (aVar2 != null) {
            aVar2.dispose();
        }
        for (in.swiggy.android.mvvm.base.a aVar3 : t4().f42916l) {
            aVar3.onRelease();
            if (aVar3 instanceof in.swiggy.swiggy.mxn_kit.interfaces.b) {
                ((in.swiggy.swiggy.mxn_kit.interfaces.b) aVar3).onDestroy();
            } else if (aVar3 instanceof in.swiggy.android.mxn.grid.viewmodels.itemcollection.f) {
                ((in.swiggy.android.mxn.grid.viewmodels.itemcollection.f) aVar3).onDestroy();
            }
        }
        t4().B5();
        ((x0) this.c4.getF87262a()).getClass();
        x0.b(this.W1);
        ((in.swiggy.android.discovery.contextualtrigger.triggers.usecase.c) n4().get()).e(null);
    }

    public final int p4(int i2, int i3, int i4, boolean z) {
        int i5;
        if (!z || i2 <= 0 || i3 > (-i2)) {
            return i4;
        }
        in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) S4().get();
        int i6 = in.swiggy.android.dls.f.colorBackgroundPrimary;
        ThemeType themeTypeO4 = O4();
        int i7 = themeTypeO4 == null ? -1 : in.swiggy.android.dlsutils.g.b[themeTypeO4.ordinal()];
        if (i7 == 1) {
            i5 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark;
        } else if (i7 != 2) {
            i5 = i7 != 3 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
        } else {
            i5 = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
        }
        return kVar.t(i6, i5);
    }

    public final void p5() {
        in.swiggy.android.locationhalfcard.handler.c cVar;
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new DiscoveryViewModel$onLocationHalfCardClearedForWelcomeLottie$1(this, null), 3);
        if (!in.swiggy.android.dish.dishviewmodels.s.H(this.f42242d) || (cVar = this.a4) == null || !cVar.b()) {
            Y3();
            return;
        }
        if (x4().e()) {
            t4().z5();
        }
        H5();
    }

    public final in.swiggy.android.discovery.usecases.q q4() {
        return this.f42242d;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0065  */
    public final void q5(LocationHalfCardAction locationHalfCardAction) {
        in.swiggy.android.locationhalfcard.handler.c cVar;
        locationHalfCardAction.getClass();
        boolean z = in.swiggy.android.dish.dishviewmodels.s.H(this.f42242d) && (cVar = this.a4) != null && cVar.b();
        if (z && x4().e()) {
            t4().z5();
        }
        in.swiggy.android.locationhalfcard.handler.c cVar2 = this.a4;
        if (cVar2 != null) {
            cVar2.t = false;
            cVar2.v = locationHalfCardAction;
            cVar2.p = true;
            com.facebook.appevents.codeless.i.f15996a = true;
            in.swiggy.koordinates.compass.core.dataModels.q qVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) cVar2.f55506d).f85010f.getValue()).b;
            if (cVar2.v == LocationHalfCardAction.SelectedSavedAddress && cVar2.A && cVar2.b()) {
                if (in.swiggy.android.dish.dishviewmodels.s.H(cVar2.f55504a)) {
                    boolean z2 = n.f42264a;
                    if (!n.f42267e) {
                        cVar2.f55512j.setValue(new in.swiggy.android.commons.utils.l(new g3(cVar2.f55504a.c())));
                    }
                } else {
                    cVar2.f55512j.setValue(new in.swiggy.android.commons.utils.l(new g3(cVar2.f55504a.c())));
                }
            }
            if (cVar2.v == LocationHalfCardAction.AskedForPermission) {
                cVar2.o = true;
            } else {
                cVar2.o = false;
            }
        }
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new DiscoveryViewModel$onLocationHalfCardDismissedByUser$1(this, null), 3);
        if (z) {
            H5();
        } else {
            Y3();
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0058  */
    /* JADX WARN: Code duplicated, block: B:29:0x0072  */
    /* JADX WARN: Code duplicated, block: B:31:0x007c  */
    /* JADX WARN: Code duplicated, block: B:32:0x007f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0082  */
    /* JADX WARN: Code duplicated, block: B:35:0x0085  */
    /* JADX WARN: Code duplicated, block: B:67:0x008e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x0068 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x008c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0052 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:? A[LOOP:1: B:27:0x006c->B:73:?, LOOP_END, SYNTHETIC] */
    @Override // in.swiggy.android.listingkit.handlers.c
    public final void r3(String str, in.swiggy.android.tejas.feature.listing.clusterwidget.entity.b bVar) {
        ArrayList arrayList;
        t1 t1VarW4;
        Iterator it;
        ArrayList<in.swiggy.android.mvvm.base.a> arrayList2;
        in.swiggy.android.clusterwidget.k kVar;
        String str2;
        str.getClass();
        bVar.getClass();
        ObservableArrayList observableArrayList = this.W1;
        if (observableArrayList == null || !observableArrayList.isEmpty()) {
            Iterator<T> it2 = observableArrayList.iterator();
            while (true) {
                if (it2.hasNext()) {
                    in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) it2.next();
                    in.swiggy.android.clusterwidget.k kVar2 = aVar instanceof in.swiggy.android.clusterwidget.k ? (in.swiggy.android.clusterwidget.k) aVar : null;
                    if (Intrinsics.e(kVar2 != null ? kVar2.x1 : null, str)) {
                    }
                } else {
                    t1VarW4 = t4().w4();
                    t1VarW4.getClass();
                    Collection collectionValues = t1VarW4.w.values();
                    collectionValues.getClass();
                    it = collectionValues.iterator();
                    loop0: while (true) {
                        if (!it.hasNext()) {
                            arrayList2 = (ArrayList) it.next();
                            arrayList2.getClass();
                            if (arrayList2.isEmpty()) {
                                while (r4.hasNext()) {
                                    if (aVar instanceof in.swiggy.android.clusterwidget.k) {
                                        kVar = (in.swiggy.android.clusterwidget.k) aVar;
                                    } else {
                                        kVar = null;
                                    }
                                    if (kVar != null) {
                                        str2 = kVar.x1;
                                    } else {
                                        str2 = null;
                                    }
                                    if (Intrinsics.e(str2, str)) {
                                        arrayList = arrayList2;
                                        break loop0;
                                    }
                                }
                            }
                        } else {
                            observableArrayList = t1VarW4.f42969f;
                        }
                    }
                }
                arrayList = observableArrayList;
                break;
            }
        }
        t1VarW4 = t4().w4();
        t1VarW4.getClass();
        Collection collectionValues2 = t1VarW4.w.values();
        collectionValues2.getClass();
        it = collectionValues2.iterator();
        loop0: while (true) {
            if (!it.hasNext()) {
                observableArrayList = t1VarW4.f42969f;
                arrayList = observableArrayList;
                break;
            }
            arrayList2 = (ArrayList) it.next();
            arrayList2.getClass();
            if (arrayList2.isEmpty()) {
                for (in.swiggy.android.mvvm.base.a aVar2 : arrayList2) {
                    if (aVar2 instanceof in.swiggy.android.clusterwidget.k) {
                        kVar = (in.swiggy.android.clusterwidget.k) aVar2;
                    } else {
                        kVar = null;
                    }
                    if (kVar != null) {
                        str2 = kVar.x1;
                    } else {
                        str2 = null;
                    }
                    if (Intrinsics.e(str2, str)) {
                        arrayList = arrayList2;
                        break loop0;
                    }
                }
            }
        }
        x0 x0Var = (x0) this.c4.getF87262a();
        androidx.compose.animation.core.a aVar3 = new androidx.compose.animation.core.a(this, bVar, arrayList, str, 18);
        x0Var.getClass();
        arrayList.getClass();
        Iterator it3 = arrayList.iterator();
        int i2 = 0;
        while (true) {
            if (!it3.hasNext()) {
                i2 = -1;
                break;
            }
            in.swiggy.android.mvvm.base.a aVar4 = (in.swiggy.android.mvvm.base.a) it3.next();
            in.swiggy.android.clusterwidget.k kVar3 = aVar4 instanceof in.swiggy.android.clusterwidget.k ? (in.swiggy.android.clusterwidget.k) aVar4 : null;
            if (Intrinsics.e(kVar3 != null ? kVar3.x1 : null, str)) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 == -1) {
            return;
        }
        Object obj = arrayList.get(i2);
        in.swiggy.android.clusterwidget.k kVar4 = obj instanceof in.swiggy.android.clusterwidget.k ? (in.swiggy.android.clusterwidget.k) obj : null;
        if (kVar4 != null) {
            kVar4.i1();
        }
        in.swiggy.android.clusterwidget.k kVar5 = (in.swiggy.android.clusterwidget.k) aVar3.invoke(Integer.valueOf(i2));
        if (kVar5 == null) {
            return;
        }
        arrayList.remove(i2);
        arrayList.add(i2, kVar5);
    }

    public final LiveData r4() {
        return this.B3;
    }

    public final void r5() {
        L4().u = true;
        if (com.google.android.play.core.appupdate.b.v0(L4().v)) {
            L4().a(L4().v);
        }
        this.k2.setValue(Boolean.TRUE);
        in.swiggy.android.locationhalfcard.handler.c cVar = this.a4;
        if (cVar != null && !cVar.c()) {
            cVar.a();
        }
        K5(false);
        ((DiscoveryViewModel$discoveryLandingUseCase$2$useCase$2) s4().r).invoke();
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void s0(boolean z) {
        in.swiggy.android.discovery.splitpage.b bVar = (in.swiggy.android.discovery.splitpage.b) this.h2.getF87262a();
        bVar.f42514g.f(z);
        in.swiggy.android.mvvm.services.k kVar = bVar.b;
        bVar.f42513f.f(z ? kVar.a(in.swiggy.android.dls.g.slate00) : kVar.a(in.swiggy.android.dls.g.slate05));
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void s2(in.swiggy.android.commonsui.model.b bVar, BottomBarItemThemeConfig bottomBarItemThemeConfig, in.swiggy.android.tejas.commons.listing.grid.model.ThemeType themeType) {
        themeType.getClass();
        in.swiggy.android.mndutils.theming.f fVarD4 = D4();
        fVarD4.f57454c[2] = new in.swiggy.android.mndutils.theming.c(bVar, bottomBarItemThemeConfig, themeType);
        fVarD4.g(fVarD4.b(), false, true);
    }

    public final in.swiggy.android.discovery.usecases.y s4() {
        return (in.swiggy.android.discovery.usecases.y) this.M3.getF87262a();
    }

    public final void s5(StaggeredRefreshInfo staggeredRefreshInfo, String str, ArrayList arrayList) {
        staggeredRefreshInfo.getClass();
        str.getClass();
        arrayList.getClass();
        ArrayList arrayList2 = arrayList.isEmpty() ? this.W1 : arrayList;
        x0 x0Var = (x0) this.c4.getF87262a();
        long jLongValue = ((Number) this.j2.getF87262a()).longValue();
        x0Var.getClass();
        arrayList2.getClass();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            if (obj instanceof in.swiggy.android.clusterwidget.k) {
                arrayList3.add(obj);
            }
        }
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            in.swiggy.android.clusterwidget.k kVar = (in.swiggy.android.clusterwidget.k) it.next();
            kVar.getClass();
            if (kVar.P0(str)) {
                kVar.P = staggeredRefreshInfo;
                ObservableField observableField = kVar.Q;
                Lazy lazy = in.swiggy.android.clusterwidget.utils.a.f31296a;
                Random.Default r7 = Random.f87473a;
                long jMax = Math.max(jLongValue, 1L);
                r7.getClass();
                long jF = Random.b.f(jMax);
                Object obj2 = ((ThreadLocal) in.swiggy.android.clusterwidget.utils.a.f31296a.getF87262a()).get();
                if (obj2 == null) {
                    defpackage.e.f("Required value was null.");
                    return;
                }
                String str2 = ((SimpleDateFormat) obj2).format(new Date((jF * 1000) + System.currentTimeMillis()));
                String lottie = staggeredRefreshInfo.getLottie();
                String str3 = lottie == null ? "" : lottie;
                RemoteLottieProperties remoteLottieProperties = new RemoteLottieProperties(-1, RemoteLottieRepeatMode.LOTTE_REPEAT_MODE_RESTART);
                ClusterThemeType clusterThemeType = ClusterThemeType.THEME_TYPE_INVALID;
                String key = staggeredRefreshInfo.getKey();
                if (key == null) {
                    key = "";
                }
                str2.getClass();
                RemoteLottieEntity remoteLottieEntity = new RemoteLottieEntity(new RemoteLottieItem("", str3, remoteLottieProperties, null, null, null, null, false, null, null, null, null, null, null, clusterThemeType, kotlin.collections.z.c(new DynamicInfoV2(key, new DynamicValue.Timer(new TimerInfo(str2, new EndAction.Navigation(new CTA(null, null, null, null, null, null, null, null, null, null, null, null, 4095, null)))))), null, null, null, null, 999416, null), "");
                int iD = ((in.swiggy.android.commons.utils.contextservice.b) kVar.f31195d).b.d();
                int i2 = kVar.W.b;
                int i3 = kVar.f31198g;
                observableField.f(new in.swiggy.android.mxn.grid.viewmodels.itemcollection.b(remoteLottieEntity, iD, i2, i3, kVar.f31199h, kVar.f31197f, kVar.f31203l, kVar.f31202k, kVar.f31204m, kVar.f31195d, i3, new in.swiggy.android.clusterwidget.g(kVar, 6)));
                kVar.C0.f(Float.valueOf(0.18f));
                kVar.J.f(true);
                for (in.swiggy.android.clusterwidget.datamodel.f fVar : kVar.R0()) {
                    in.swiggy.android.mvvm.base.a aVar = fVar.f31152a;
                    if (aVar instanceof in.swiggy.android.mxn.grid.nativemxn.u) {
                        for (in.swiggy.android.mvvm.base.a aVar2 : ((in.swiggy.android.mxn.grid.nativemxn.u) aVar).I) {
                            in.swiggy.android.mxn.grid.viewmodels.remotelottie.e eVar = aVar2 instanceof in.swiggy.android.mxn.grid.viewmodels.remotelottie.e ? (in.swiggy.android.mxn.grid.viewmodels.remotelottie.e) aVar2 : null;
                            if (eVar != null) {
                                eVar.M0();
                            }
                        }
                        for (in.swiggy.android.mvvm.base.a aVar3 : ((in.swiggy.android.mxn.grid.nativemxn.u) fVar.f31152a).I) {
                            in.swiggy.android.mxn.grid.viewmodels.remotelottie.e eVar2 = aVar3 instanceof in.swiggy.android.mxn.grid.viewmodels.remotelottie.e ? (in.swiggy.android.mxn.grid.viewmodels.remotelottie.e) aVar3 : null;
                            if (eVar2 != null) {
                                eVar2.r0();
                            }
                        }
                    } else if (aVar instanceof in.swiggy.android.widget.multisizemxn.d) {
                        for (in.swiggy.android.widget.multisizemxn.view.b bVar : ((in.swiggy.android.widget.multisizemxn.d) aVar).F0().f76002a) {
                            in.swiggy.android.widget.multisizemxn.item.r rVar = bVar instanceof in.swiggy.android.widget.multisizemxn.item.r ? (in.swiggy.android.widget.multisizemxn.item.r) bVar : null;
                            if (rVar != null) {
                                ((in.swiggy.android.widget.multisizemxn.item.d) rVar.F.getF87262a()).a();
                            }
                        }
                    }
                }
                kVar.r0();
            }
            it = it;
            jLongValue = jLongValue;
        }
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final String t() {
        return t4().H3;
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void t2(in.swiggy.android.commonsui.model.f fVar) {
        b2 b2VarY4 = Y4();
        if (b2VarY4.f42783d) {
            String str = fVar.f32305a;
            if (str != null) {
                b2VarY4.n.f(in.swiggy.android.foodcartcommons.services.c.N(str, 0));
            }
            b2VarY4.f42792m.f(in.swiggy.android.foodcartcommons.services.c.N("#00000000", 0));
            String str2 = fVar.b;
            if (str2 != null) {
                int iN = in.swiggy.android.foodcartcommons.services.c.N(str2, 0);
                in.swiggy.android.commons.utils.w.e("WishlistTheme", "Icon color: " + str2 + ", parsed: " + iN);
                b2VarY4.o.f(Integer.valueOf(iN));
            }
        }
    }

    public final o0 t4() {
        return (o0) this.f3.getF87262a();
    }

    public final void t5() {
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), in.swiggy.android.commons.utils.f.b().R0(), null, new DiscoveryViewModel$performDefaulting$1(this, null), 2);
    }

    public final ObservableField u4() {
        return this.M2;
    }

    public final void u5(boolean z) {
        if (in.swiggy.android.mndutils.litemode.a.f57157d || in.swiggy.android.mndutils.litemode.a.f57158e || !in.swiggy.android.mndutils.litemode.a.b) {
            return;
        }
        t4().g3.f(true);
        this.y3.setValue(new in.swiggy.android.commons.utils.l(s3.f57379a));
        if (z || !t4().x2) {
            o0 o0VarT4 = t4();
            ApiSource apiSource = ApiSource.Others;
            o0VarT4.getClass();
            apiSource.getClass();
            o0VarT4.x2 = false;
            o0VarT4.t5(apiSource);
        }
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void v0(in.swiggy.android.widget.instamart.item.grid.viewModel.e eVar) {
        this.y3.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.navigation.k(eVar, this.f42242d.c())));
    }

    public final in.swiggy.android.dish.impl.a v4() {
        in.swiggy.android.dish.impl.a aVar = this.L;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("dishClickNavigationService");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x009b  */
    public final void v5(List list) {
        CardGrid data;
        Object next;
        in.swiggy.android.discovery.usecases.q qVar = this.f42242d;
        if (in.swiggy.android.dish.dishviewmodels.s.H(qVar)) {
            in.swiggy.android.feature.home.bookinghud.h hVar = this.s;
            if (hVar == null) {
                Intrinsics.l("bookingHudGridViewModelProvider");
                throw null;
            }
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof in.swiggy.android.tejas.feature.home.transformers.g) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    kotlin.collections.f0.u(((in.swiggy.android.tejas.feature.home.transformers.g) it.next()).b(), arrayList2);
                }
                ArrayList arrayList3 = new ArrayList();
                for (Object obj2 : arrayList2) {
                    if (obj2 instanceof GridEntity) {
                        arrayList3.add(obj2);
                    }
                }
                Iterator it2 = arrayList3.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    GridEntity gridEntity = (GridEntity) next;
                    if (Intrinsics.e(gridEntity.getWidgetId(), "ORDER_STATUS") && (gridEntity.getData().getWidgetItem() instanceof GridNBAWidgetV2Section)) {
                        break;
                    }
                }
                GridEntity gridEntity2 = (GridEntity) next;
                if (gridEntity2 != null) {
                    data = gridEntity2.getData();
                } else {
                    data = null;
                }
            } else {
                data = null;
            }
            CardGrid cardGrid = ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) K4().get())).T() ? data : null;
            BusinessLine businessLineC = qVar.c();
            e eVar = new e(this, 9);
            businessLineC.getClass();
            hVar.f49010k = cardGrid;
            hVar.f49011l = businessLineC;
            hVar.f49012m = eVar;
            hVar.d();
        }
    }

    public final IFeatureFlags w4() {
        IFeatureFlags iFeatureFlags = this.N;
        if (iFeatureFlags != null) {
            return iFeatureFlags;
        }
        Intrinsics.l("featureFlags");
        throw null;
    }

    public final void w5(ApiSource apiSource) {
        in.swiggy.android.discovery.viewmodels.i iVar;
        ObservableField observableField;
        apiSource.getClass();
        in.swiggy.android.discovery.helpers.c cVar = this.g2;
        cVar.getClass();
        if (!cVar.g(apiSource)) {
            ((x0) this.c4.getF87262a()).getClass();
            x0.b(this.W1);
        }
        in.swiggy.android.discovery.overlay.a aVar = (in.swiggy.android.discovery.overlay.a) this.b4.getF87262a();
        aVar.getClass();
        in.swiggy.android.discovery.overlay.a.b(aVar);
        if (!cVar.g(apiSource)) {
            in.swiggy.android.discovery.usecases.y yVar = this.L3;
            if (yVar != null) {
                yVar.U1 = false;
                ObservableField observableField2 = yVar.o;
                in.swiggy.android.discovery.viewmodels.i iVar2 = (in.swiggy.android.discovery.viewmodels.i) observableField2.e();
                if (Intrinsics.e((iVar2 == null || (observableField = iVar2.Q) == null) ? null : (String) observableField.b, yVar.a4().getString(in.swiggy.android.commonapp.m.listing_toolbar_default_title)) && (iVar = (in.swiggy.android.discovery.viewmodels.i) observableField2.e()) != null) {
                    iVar.s();
                }
                in.swiggy.android.discovery.viewmodels.i iVar3 = (in.swiggy.android.discovery.viewmodels.i) observableField2.e();
                if (iVar3 != null) {
                    iVar3.l(true);
                }
            }
            in.swiggy.android.discovery.usecases.o oVar = this.O3;
            if (oVar != null) {
                oVar.Z.f(true ^ oVar.C);
                oVar.c0.f(oVar.C);
            }
        }
        Y4().S3();
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void x0(String str, RequestMode requestMode) {
        requestMode.getClass();
        o0 o0VarT4 = t4();
        o0VarT4.f42917m.d(str);
        o0.u5(o0VarT4);
        Y4().S3();
    }

    public final in.swiggy.android.feature.dineout.overlay.c x4() {
        return (in.swiggy.android.feature.dineout.overlay.c) this.t3.getF87262a();
    }

    public final void x5(String str) {
        in.swiggy.android.feature.search.facets.u uVar;
        String strJ;
        Map mapA;
        if (str != null) {
            o0 o0VarT4 = t4();
            o0VarT4.getClass();
            ObservableArrayList observableArrayList = o0VarT4.f42916l;
            j4.r(observableArrayList, o0VarT4.x3);
            in.swiggy.android.discovery.usecases.q qVar = o0VarT4.f42908d;
            if (qVar.o() == LayoutType.DINEOUT) {
                uVar = new in.swiggy.android.feature.collection.viewmodel.c(o0VarT4.y4().m(in.swiggy.android.commonsui.ui.g.dimen_12dp), true);
            } else {
                uVar = new in.swiggy.android.feature.search.facets.u(o0VarT4.y4().m(in.swiggy.android.commonsui.ui.g.dimen_4dp), true, false, false, in.swiggy.android.dish.dishviewmodels.s.I(qVar) ? in.swiggy.android.tejas.commons.listing.grid.model.ThemeType.THEME_TYPE_DARK : in.swiggy.android.tejas.commons.listing.grid.model.ThemeType.THEME_TYPE_LIGHT, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 44);
            }
            observableArrayList.add(uVar);
            Uri uri = Uri.parse(str);
            if (Intrinsics.e(uri.getQueryParameter("isFiltered"), in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
                o0VarT4.o4().L = false;
            } else {
                o0VarT4.o4().L = true;
            }
            String queryParameter = uri.getQueryParameter("tags");
            if (queryParameter == null || (strJ = StringsKt.u0(queryParameter).toString()) == null) {
                strJ = qVar.j();
            }
            o0VarT4.D3 = strJ;
            String queryParameter2 = uri.getQueryParameter("subPage");
            o0VarT4.F3 = queryParameter2 != null ? StringsKt.u0(queryParameter2).toString() : null;
            String strE = uri.getPathSegments().get(uri.getPathSegments().size() - 1);
            if (strE == null) {
                strE = qVar.e();
            }
            o0VarT4.H3 = strE;
            String queryParameter3 = uri.getQueryParameter("metaMap");
            String string = queryParameter3 != null ? StringsKt.u0(queryParameter3).toString() : null;
            o0VarT4.E3 = (string == null || (mapA = in.swiggy.android.discovery.usecases.q.a(string)) == null) ? new LinkedHashMap() : new LinkedHashMap(mapA);
            o0VarT4.x5();
            o0VarT4.y2 = true;
            o0VarT4.p4.g();
            k1 k1VarO4 = o0VarT4.o4();
            k1VarO4.D = null;
            k1VarO4.O = null;
            k1VarO4.J.clear();
            o0.n5(o0VarT4);
        }
    }

    public final MutableLiveData y4() {
        return this.l2;
    }

    public final void y5() {
        if (in.swiggy.android.dish.dishviewmodels.s.O(this.f42242d)) {
            Lazy lazy = this.d4;
            ((in.swiggy.android.feature.rating.sampling.usecase.a) lazy.getF87262a()).getClass();
            if (in.swiggy.android.feature.rating.sampling.usecase.a.f49944h.getAndSet(false)) {
                ((in.swiggy.android.feature.rating.sampling.usecase.a) lazy.getF87262a()).a();
            }
        }
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void z2(int i2) {
        ObservableInt observableInt;
        if (in.swiggy.android.dish.dishviewmodels.s.O(this.f42242d) && this.f42250l.c()) {
            t4().w4().T = Integer.valueOf(i2);
            t4().w4().d4();
            Object objW = CollectionsKt.W(0, this.W1);
            in.swiggy.android.discovery.viewmodels.p pVar = objW instanceof in.swiggy.android.discovery.viewmodels.p ? (in.swiggy.android.discovery.viewmodels.p) objW : null;
            if (pVar == null || (observableInt = pVar.f43290e) == null) {
                return;
            }
            observableInt.f(i2);
        }
    }

    public final in.swiggy.android.mxn.feature.habitforming.j z4() {
        return (in.swiggy.android.mxn.feature.habitforming.j) this.y1.getF87262a();
    }

    public final void z5() {
        if (this.Z1 && this.a2) {
            u1 u1Var = this.q3;
            if (u1Var == null || !u1Var.a()) {
                u1 u1Var2 = this.q3;
                if (u1Var2 != null) {
                    u1Var2.e(null);
                }
                this.q3 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new DiscoveryViewModel$listenForLowNetworkChanges$1(this, null), 3);
            }
            i5();
        }
    }
}
