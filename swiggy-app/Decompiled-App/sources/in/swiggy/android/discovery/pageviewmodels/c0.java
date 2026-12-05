package in.swiggy.android.discovery.pageviewmodels;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.swiggy.gandalf.widgets.v2.RequestMode;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.discovery.crouton.DiscoveryCardCroutonViewModel;
import in.swiggy.android.discovery.models.ApiSource;
import in.swiggy.android.discovery.usecases.v1;
import in.swiggy.android.discovery.usecases.x0;
import in.swiggy.android.discovery.usecases.z1;
import in.swiggy.android.feature.appUpdate.AppUpdatePopupState;
import in.swiggy.android.feature.landing.croutonbanner.CartCroutonPage;
import in.swiggy.android.mndutils.enums.LocationHalfCardAction;
import in.swiggy.android.mndutils.navigation.b1;
import in.swiggy.android.mndutils.navigation.c4;
import in.swiggy.android.mndutils.navigation.d4;
import in.swiggy.android.mndutils.navigation.i4;
import in.swiggy.android.mndutils.navigation.j3;
import in.swiggy.android.mndutils.navigation.k4;
import in.swiggy.android.mndutils.navigation.m0;
import in.swiggy.android.mndutils.navigation.m2;
import in.swiggy.android.mndutils.navigation.o1;
import in.swiggy.android.mndutils.navigation.o3;
import in.swiggy.android.mndutils.navigation.p1;
import in.swiggy.android.mndutils.navigation.p3;
import in.swiggy.android.mndutils.navigation.t4;
import in.swiggy.android.mndutils.navigation.v0;
import in.swiggy.android.mndutils.navigation.w3;
import in.swiggy.android.mndutils.navigation.z2;
import in.swiggy.android.nudgeFramework.Nudge;
import in.swiggy.android.overlay.data.OverlayType;
import in.swiggy.android.repositories.cart.services.ICartOperationsService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.swiggylynx.model.address.edit.OperationType;
import in.swiggy.android.tejas.commons.feature.home.model.ContextualTrigger;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.PopupInfo;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.feature.listing.searchbar.model.SearchBarItem;
import in.swiggy.android.tejas.feature.address.model.Address;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.u1;
import retrofit2.Response;

/* JADX INFO: loaded from: classes6.dex */
public final class c0 extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.facets.a, in.swiggy.android.listingkit.handlers.a, in.swiggy.android.bottombar.interfaces.e, in.swiggy.android.listingkit.handlers.c, in.swiggy.android.commonapp_kit.discovery.a, in.swiggy.android.discovery.itemremover.a, in.swiggy.android.listingkit.interfaces.v {
    public final MutableLiveData A;
    public dagger.b A0;
    public in.swiggy.android.feature.dbbpopup.datamanager.d A1;
    public ICartServiceProvider A2;
    public final in.swiggy.android.listingkit.c A3;
    public in.swiggy.android.discovery.permissions.pushnotification.c A4;
    public final MutableLiveData B;
    public boolean B2;
    public final in.swiggy.android.listingkit.f B3;
    public boolean B4;
    public final MediatorLiveData C;
    public in.swiggy.android.analytics.interfaces.a C0;
    public in.swiggy.android.mndutils.e C1;
    public final Lazy C2;
    public final in.swiggy.android.mxn.grid.helpers.f C3;
    public final v C4;
    public final MediatorLiveData D;
    public boolean D2;
    public final ObservableBoolean D3;
    public final v D4;
    public AppUpdatePopupState E;
    public boolean E2;
    public final ObservableBoolean E3;
    public in.swiggy.android.tejas.feature.discovery.homev2.b F;
    public final ObservableBoolean F2;
    public final ObservableBoolean F3;
    public in.swiggy.android.commons.utils.contextservice.c G;
    public Set G2;
    public final ObservableField G3;
    public ICartOperationsService H;
    public final z1 H2;
    public final ObservableField H3;
    public dagger.a I;
    public final Lazy I2;
    public boolean I3;
    public dagger.a J;
    public final Lazy J2;
    public int J3;
    public in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a K;
    public final Lazy K2;
    public boolean K3;
    public in.swiggy.android.listingkit.interfaces.k L;
    public boolean L2;
    public boolean L3;
    public dagger.b M;
    public boolean M2;
    public boolean M3;
    public in.swiggy.android.landingkit.b N;
    public boolean N2;
    public final in.swiggy.android.logging.listing.a N3;
    public io.reactivex.processors.b O;
    public LambdaSubscriber O2;
    public final ObservableBoolean O3;
    public in.swiggy.android.feature.rating.b P;
    public LambdaSubscriber P2;
    public final ObservableBoolean P3;
    public in.swiggy.android.feature.landing.croutonbanner.b Q;
    public boolean Q2;
    public final ObservableBoolean Q3;
    public in.swiggy.android.feature.landing.croutonbanner.c R;
    public final ObservableBoolean R2;
    public final ObservableField R3;
    public in.swiggy.android.ratingkit.a S;
    public final ObservableBoolean S2;
    public final ObservableField S3;
    public in.swiggy.android.swiggylocation.utils.locationRefreshUtils.a T;
    public dagger.b T1;
    public final ObservableBoolean T2;
    public final ObservableField T3;
    public in.swiggy.android.repositories.interfaces.a U;
    public dagger.b U1;
    public final ObservableBoolean U2;
    public Map U3;
    public in.swiggy.android.analytics.impl.a V;
    public in.swiggy.android.discovery.pageskeleton.datamanager.b V1;
    public final ObservableBoolean V2;
    public final ObservableField V3;
    public in.swiggy.android.repositories.saveablecontexts.d W;
    public in.swiggy.android.mndutils.g W1;
    public final ObservableBoolean W2;
    public final Lazy W3;
    public in.swiggy.android.tejas.feature.discovery.homev2.d X;
    public in.swiggy.android.utils.w X1;
    public final ObservableField X2;
    public final ObservableField X3;
    public in.swiggy.android.analytics.newrelic.b Y;
    public in.swiggy.android.mndutils.f Y1;
    public final ObservableBoolean Y2;
    public final MutableLiveData Y3;
    public dagger.b Z;
    public in.swiggy.android.apputils.relevance.a Z1;
    public final ObservableInt Z2;
    public final MutableLiveData Z3;
    public in.swiggy.android.mndutils.d a2;
    public final ObservableBoolean a3;
    public in.swiggy.android.feature.home.c a4;
    public dagger.a b2;
    public final ObservableBoolean b3;
    public boolean b4;
    public dagger.b c0;
    public in.swiggy.android.repositories.interfaces.b c1;
    public in.swiggy.android.commonsui.utils.dls.j c2;
    public final in.swiggy.android.viewutils.b c3;
    public boolean c4;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SharedPreferences f42191d;
    public in.swiggy.android.commonsui.utils.dls.i d2;
    public in.swiggy.koordinates.core.e d3;
    public boolean d4;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f42192e;
    public in.swiggy.android.feature.splash.a e1;
    public MutableLiveData e2;
    public boolean e3;
    public boolean e4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.koordinates.compass.core.b f42193f;
    public final io.reactivex.disposables.a f2;
    public final Lazy f3;
    public boolean f4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.swiggylocation.reverseGeocode.a f42194g;
    public in.swiggy.android.discovery.usecases.e g1;
    public in.swiggy.android.overlay.handler.b g2;
    public in.swiggy.android.viewmodelfactoryutils.error.e g3;
    public boolean g4;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.feature.address.dormantNudges.a f42195h;
    public io.reactivex.internal.disposables.a h2;
    public final ObservableArrayList h3;
    public boolean h4;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.nudgeFramework.d f42196i;
    public in.swiggy.android.mndutils.locationintelligence.a i2;
    public final String i3;
    public Integer i4;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.compass.defaulting.d f42197j;
    public in.swiggy.android.food.helpers.a j2;
    public final in.swiggy.android.pagination.d j3;
    public LocationHalfCardAction j4;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.differentialapps.b f42198k;
    public IFeatureFlags k2;
    public u1 k3;
    public boolean k4;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.discovery.models.d f42199l;
    public in.swiggy.android.commons.utils.a l2;
    public u1 l3;
    public final ObservableBoolean l4;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.splashcommon.b f42200m;
    public in.swiggy.android.discovery.contextualtrigger.triggers.d m2;
    public boolean m3;
    public final MutableLiveData m4;
    public final in.swiggy.android.commons.utils.s n;
    public in.swiggy.android.discovery.contextualtrigger.triggers.usecase.c n2;
    public int n3;
    public final Lazy n4;
    public boolean o;
    public in.swiggy.android.discovery.contextualtrigger.triggers.analytics.a o2;
    public boolean o3;
    public final Lazy o4;
    public boolean p;
    public dagger.b p0;
    public in.swiggy.android.feature.homevideopopup.c p1;
    public in.swiggy.android.utils.locationdefaulting.a p2;
    public boolean p3;
    public final MutableLiveData p4;
    public boolean q;
    public dagger.a q2;
    public boolean q3;
    public final Lazy q4;
    public String r;
    public dagger.a r2;
    public final io.reactivex.android.schedulers.e r3;
    public final Lazy r4;
    public in.swiggy.koordinates.core.e s;
    public in.swiggy.android.cappingsdk.b s2;
    public final io.reactivex.s s3;
    public final u s4;
    public final String t;
    public in.swiggy.matchhours.ui.margin.a t2;
    public final ObservableBoolean t3;
    public final in.swiggy.android.commonsui.utils.a t4;
    public String u;
    public dagger.a u2;
    public final x u3;
    public final Lazy u4;
    public final Lazy v;
    public dagger.a v2;
    public final t v3;
    public final Lazy v4;
    public final MediatorLiveData w;
    public dagger.a w2;
    public final ObservableInt w3;
    public final Lazy w4;
    public final MediatorLiveData x;
    public in.swiggy.android.fragments.p004dynamicwidget.k x1;
    public dagger.a x2;
    public final ObservableInt x3;
    public final Lazy x4;
    public final MutableLiveData y;
    public in.swiggy.android.discovery.permissions.pushnotification.a y1;
    public dagger.a y2;
    public final ObservableInt y3;
    public final Lazy y4;
    public final MutableLiveData z;
    public dagger.a z2;
    public in.swiggy.android.discovery.renderer.a z3;
    public final Lazy z4;

    /* JADX WARN: Type inference failed for: r1v43, types: [in.swiggy.android.discovery.pageviewmodels.u] */
    /* JADX WARN: Type inference failed for: r1v57, types: [in.swiggy.android.discovery.pageviewmodels.v] */
    /* JADX WARN: Type inference failed for: r1v58, types: [in.swiggy.android.discovery.pageviewmodels.v] */
    public c0(SharedPreferences sharedPreferences, in.swiggy.android.mvvm.services.k kVar, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.swiggylocation.reverseGeocode.a aVar, in.swiggy.android.feature.address.dormantNudges.a aVar2, in.swiggy.android.nudgeFramework.d dVar, in.swiggy.android.compass.defaulting.d dVar2, in.swiggy.android.differentialapps.b bVar2, in.swiggy.android.discovery.models.d dVar3, in.swiggy.android.splashcommon.b bVar3) {
        sharedPreferences.getClass();
        kVar.getClass();
        bVar.getClass();
        aVar.getClass();
        aVar2.getClass();
        dVar.getClass();
        dVar2.getClass();
        bVar2.getClass();
        bVar3.getClass();
        this.f42191d = sharedPreferences;
        this.f42192e = kVar;
        this.f42193f = bVar;
        this.f42194g = aVar;
        this.f42195h = aVar2;
        this.f42196i = dVar;
        this.f42197j = dVar2;
        this.f42198k = bVar2;
        this.f42199l = dVar3;
        this.f42200m = bVar3;
        this.n = in.swiggy.android.commons.utils.f.b();
        this.t = "ux4-home-page";
        this.u = "";
        int i2 = 12;
        this.v = LazyKt.lazy(new in.swiggy.android.discovery.fragment.c(i2));
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        this.w = mediatorLiveData;
        this.x = mediatorLiveData;
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.y = mutableLiveData;
        this.z = mutableLiveData;
        Boolean bool = Boolean.FALSE;
        MutableLiveData mutableLiveData2 = new MutableLiveData(bool);
        this.A = mutableLiveData2;
        this.B = mutableLiveData2;
        MediatorLiveData mediatorLiveData2 = new MediatorLiveData();
        this.C = mediatorLiveData2;
        this.D = mediatorLiveData2;
        this.E = AppUpdatePopupState.UNINITIALISED;
        this.R = new in.swiggy.android.feature.landing.croutonbanner.c();
        this.f2 = new io.reactivex.disposables.a();
        final int i3 = 1;
        this.B2 = true;
        int i4 = 10;
        this.C2 = LazyKt.lazy(new in.swiggy.android.discovery.fragment.c(i4));
        final int i5 = 0;
        this.F2 = new ObservableBoolean(false);
        this.G2 = new HashSet();
        this.H2 = new z1();
        this.I2 = LazyKt.lazy(new w(this, 9));
        this.J2 = LazyKt.lazy(new w(this, i4));
        final int i6 = 2;
        this.K2 = LazyKt.lazy(new w(this, i6));
        ObservableBoolean observableBoolean = new ObservableBoolean(false);
        this.R2 = observableBoolean;
        this.S2 = new ObservableBoolean(false);
        ObservableBoolean observableBoolean2 = new ObservableBoolean(false);
        this.T2 = observableBoolean2;
        this.U2 = new ObservableBoolean(false);
        this.V2 = new ObservableBoolean(false);
        this.W2 = new ObservableBoolean(true);
        this.X2 = new ObservableField(bool);
        this.Y2 = new ObservableBoolean(false);
        this.Z2 = new ObservableInt();
        this.a3 = new ObservableBoolean(false);
        this.b3 = new ObservableBoolean(false);
        this.c3 = new in.swiggy.android.viewutils.b(observableBoolean, observableBoolean2);
        int i7 = 11;
        this.f3 = LazyKt.lazy(new in.swiggy.android.discovery.fragment.c(i7));
        ObservableArrayList observableArrayList = new ObservableArrayList();
        this.h3 = observableArrayList;
        this.i3 = "ux4-home-page";
        this.j3 = new in.swiggy.android.pagination.d(observableArrayList, BusinessLine.Food, new HomeDiscoveryFragmentViewModel$paginationDelegate$1(0, this, c0.class, "loadMore", "loadMore()V", 0), new w(this, i7), null);
        this.m3 = true;
        this.n3 = -1;
        this.r3 = io.reactivex.android.schedulers.b.a();
        io.reactivex.s sVar = io.reactivex.schedulers.f.f86927c;
        sVar.getClass();
        this.s3 = sVar;
        this.t3 = new ObservableBoolean(false);
        this.u3 = new x(this, i5);
        this.v3 = new t(this, i3);
        this.w3 = new ObservableInt(-1);
        this.x3 = new ObservableInt(0);
        this.y3 = new ObservableInt(0);
        this.A3 = new in.swiggy.android.listingkit.c();
        this.B3 = new in.swiggy.android.listingkit.f((List) observableArrayList, (in.swiggy.android.repositories.interfaces.b) null, (IFeatureFlags) null, (Integer) null, (Integer) null, (BusinessLine) null, (in.swiggy.android.commonsui.lifecycle.a) null, false, 510);
        this.C3 = new in.swiggy.android.mxn.grid.helpers.f(observableArrayList, null, null, null, 30);
        this.D3 = new ObservableBoolean(false);
        this.E3 = new ObservableBoolean(false);
        this.F3 = new ObservableBoolean(false);
        this.G3 = new ObservableField("");
        this.H3 = new ObservableField();
        in.swiggy.android.logging.listing.a aVar3 = new in.swiggy.android.logging.listing.a();
        aVar3.f55574a = "home_v2_listing_error";
        this.N3 = aVar3;
        this.O3 = new ObservableBoolean();
        this.P3 = new ObservableBoolean();
        this.Q3 = new ObservableBoolean(false);
        this.R3 = new ObservableField("");
        this.S3 = new ObservableField("");
        this.T3 = new ObservableField("");
        this.V3 = new ObservableField(0);
        this.W3 = LazyKt.lazy(new w(this, i2));
        this.X3 = new ObservableField(8);
        MutableLiveData mutableLiveData3 = new MutableLiveData();
        this.Y3 = mutableLiveData3;
        this.Z3 = mutableLiveData3;
        this.h4 = true;
        this.k4 = true;
        this.l4 = new ObservableBoolean(true);
        this.m4 = new MutableLiveData();
        this.n4 = LazyKt.lazy(new w(this, 24));
        this.o4 = LazyKt.lazy(new w(this, 25));
        this.p4 = new MutableLiveData(p0.c());
        this.q4 = LazyKt.lazy(new w(this, 26));
        this.r4 = LazyKt.lazy(new w(this, 3));
        this.s4 = new com.google.android.material.appbar.f() { // from class: in.swiggy.android.discovery.pageviewmodels.u
            @Override // com.google.android.material.appbar.f
            public final void a(AppBarLayout appBarLayout, int i8) {
                c0 c0Var = this.f42278a;
                c0Var.A4().i(appBarLayout, i8, false);
                in.swiggy.android.clusterwidget.masthead.i iVarR4 = c0Var.r4();
                if (iVarR4.w.b) {
                    iVarR4.I = Math.abs(i8);
                    appBarLayout.getTotalScrollRange();
                    iVarR4.C();
                }
            }
        };
        this.t4 = new in.swiggy.android.commonsui.utils.a(new kotlin.jvm.functions.c(this) { // from class: in.swiggy.android.discovery.pageviewmodels.v
            public final /* synthetic */ c0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.c
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                String id;
                int i8 = i5;
                c0 c0Var = this.b;
                switch (i8) {
                    case 0:
                        int iIntValue = ((Integer) obj2).intValue();
                        ((Integer) obj3).getClass();
                        ((RecyclerView) obj).getClass();
                        if (((Boolean) c0Var.q4.getF87262a()).booleanValue()) {
                            c0Var.A4().j(iIntValue);
                            c0Var.r4().k(iIntValue);
                        }
                        break;
                    case 1:
                        MediatorLiveData mediatorLiveData3 = c0Var.w;
                        Address address = (Address) obj;
                        OperationType operationType = (OperationType) obj2;
                        int iIntValue2 = ((Integer) obj3).intValue();
                        address.getClass();
                        operationType.getClass();
                        in.swiggy.android.utils.w.f68107g = false;
                        if (iIntValue2 != 1) {
                            c0Var.k5();
                        } else if (operationType == OperationType.GPS_ON_ADD_ADDRESS || operationType == OperationType.GPS_OFF_ADD_ADDRESS) {
                            mediatorLiveData3.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.navigation.b(address, BusinessLine.Food)));
                        } else if (operationType == OperationType.GPS_ON_ADD_RECEIVER_DETAILS || operationType == OperationType.GPS_OFF_ADD_RECEIVER_DETAILS) {
                            mediatorLiveData3.setValue(new in.swiggy.android.commons.utils.l(new o1(address, OperationType.EDIT_RECEIVER_DETAILS_HALF_CARD, c0Var.D4, BusinessLine.Food)));
                        }
                        break;
                    default:
                        Address address2 = (Address) obj;
                        OperationType operationType2 = (OperationType) obj2;
                        int iIntValue3 = ((Integer) obj3).intValue();
                        address2.getClass();
                        operationType2.getClass();
                        if (iIntValue3 == 1 && operationType2 == OperationType.EDIT_RECEIVER_DETAILS_HALF_CARD && (id = address2.getId()) != null) {
                            ((in.swiggy.koordinates.compass.impl.c) c0Var.f42193f).g(new in.swiggy.koordinates.core.e(address2.getLatitude(), address2.getLongitude()), id);
                        }
                        break;
                }
                return Unit.f87273a;
            }
        });
        this.u4 = LazyKt.lazy(new w(this, i5));
        this.v4 = LazyKt.lazy(new w(this, i3));
        this.w4 = LazyKt.lazy(new w(this, 4));
        this.x4 = LazyKt.lazy(new w(this, 5));
        this.y4 = LazyKt.lazy(new w(this, 6));
        this.z4 = LazyKt.lazy(new w(this, 7));
        this.C4 = new kotlin.jvm.functions.c(this) { // from class: in.swiggy.android.discovery.pageviewmodels.v
            public final /* synthetic */ c0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.c
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                String id;
                int i8 = i3;
                c0 c0Var = this.b;
                switch (i8) {
                    case 0:
                        int iIntValue = ((Integer) obj2).intValue();
                        ((Integer) obj3).getClass();
                        ((RecyclerView) obj).getClass();
                        if (((Boolean) c0Var.q4.getF87262a()).booleanValue()) {
                            c0Var.A4().j(iIntValue);
                            c0Var.r4().k(iIntValue);
                        }
                        break;
                    case 1:
                        MediatorLiveData mediatorLiveData3 = c0Var.w;
                        Address address = (Address) obj;
                        OperationType operationType = (OperationType) obj2;
                        int iIntValue2 = ((Integer) obj3).intValue();
                        address.getClass();
                        operationType.getClass();
                        in.swiggy.android.utils.w.f68107g = false;
                        if (iIntValue2 != 1) {
                            c0Var.k5();
                        } else if (operationType == OperationType.GPS_ON_ADD_ADDRESS || operationType == OperationType.GPS_OFF_ADD_ADDRESS) {
                            mediatorLiveData3.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.navigation.b(address, BusinessLine.Food)));
                        } else if (operationType == OperationType.GPS_ON_ADD_RECEIVER_DETAILS || operationType == OperationType.GPS_OFF_ADD_RECEIVER_DETAILS) {
                            mediatorLiveData3.setValue(new in.swiggy.android.commons.utils.l(new o1(address, OperationType.EDIT_RECEIVER_DETAILS_HALF_CARD, c0Var.D4, BusinessLine.Food)));
                        }
                        break;
                    default:
                        Address address2 = (Address) obj;
                        OperationType operationType2 = (OperationType) obj2;
                        int iIntValue3 = ((Integer) obj3).intValue();
                        address2.getClass();
                        operationType2.getClass();
                        if (iIntValue3 == 1 && operationType2 == OperationType.EDIT_RECEIVER_DETAILS_HALF_CARD && (id = address2.getId()) != null) {
                            ((in.swiggy.koordinates.compass.impl.c) c0Var.f42193f).g(new in.swiggy.koordinates.core.e(address2.getLatitude(), address2.getLongitude()), id);
                        }
                        break;
                }
                return Unit.f87273a;
            }
        };
        this.D4 = new kotlin.jvm.functions.c(this) { // from class: in.swiggy.android.discovery.pageviewmodels.v
            public final /* synthetic */ c0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.c
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                String id;
                int i8 = i6;
                c0 c0Var = this.b;
                switch (i8) {
                    case 0:
                        int iIntValue = ((Integer) obj2).intValue();
                        ((Integer) obj3).getClass();
                        ((RecyclerView) obj).getClass();
                        if (((Boolean) c0Var.q4.getF87262a()).booleanValue()) {
                            c0Var.A4().j(iIntValue);
                            c0Var.r4().k(iIntValue);
                        }
                        break;
                    case 1:
                        MediatorLiveData mediatorLiveData3 = c0Var.w;
                        Address address = (Address) obj;
                        OperationType operationType = (OperationType) obj2;
                        int iIntValue2 = ((Integer) obj3).intValue();
                        address.getClass();
                        operationType.getClass();
                        in.swiggy.android.utils.w.f68107g = false;
                        if (iIntValue2 != 1) {
                            c0Var.k5();
                        } else if (operationType == OperationType.GPS_ON_ADD_ADDRESS || operationType == OperationType.GPS_OFF_ADD_ADDRESS) {
                            mediatorLiveData3.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.navigation.b(address, BusinessLine.Food)));
                        } else if (operationType == OperationType.GPS_ON_ADD_RECEIVER_DETAILS || operationType == OperationType.GPS_OFF_ADD_RECEIVER_DETAILS) {
                            mediatorLiveData3.setValue(new in.swiggy.android.commons.utils.l(new o1(address, OperationType.EDIT_RECEIVER_DETAILS_HALF_CARD, c0Var.D4, BusinessLine.Food)));
                        }
                        break;
                    default:
                        Address address2 = (Address) obj;
                        OperationType operationType2 = (OperationType) obj2;
                        int iIntValue3 = ((Integer) obj3).intValue();
                        address2.getClass();
                        operationType2.getClass();
                        if (iIntValue3 == 1 && operationType2 == OperationType.EDIT_RECEIVER_DETAILS_HALF_CARD && (id = address2.getId()) != null) {
                            ((in.swiggy.koordinates.compass.impl.c) c0Var.f42193f).g(new in.swiggy.koordinates.core.e(address2.getLatitude(), address2.getLongitude()), id);
                        }
                        break;
                }
                return Unit.f87273a;
            }
        };
    }

    public static final void R3(c0 c0Var) {
        String str = c0Var.t;
        if (c0Var.m3) {
            in.swiggy.android.overlay.handler.b bVarU4 = c0Var.u4();
            String str2 = in.swiggy.android.overlay.handler.b.f61314k;
            bVarU4.a(in.swiggy.android.overlay.data.d.f61262a, false);
            c0Var.w.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.navigation.c0(new t(c0Var, 6))));
        }
        c0Var.N2 = false;
        if (!c0Var.L2) {
            HashMap map = new HashMap();
            c0Var.j4();
            Boolean bool = Boolean.FALSE;
            map.put("is_from_splash", bool);
            c0Var.j4();
            map.put("is_cached_from_splash", bool);
            str.getClass();
            in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
            in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.f("ux4-home-page", (Map) map, true));
            c0Var.L2 = true;
            if (!c0Var.K3) {
                c0Var.K3 = true;
                in.swiggy.android.analytics.interfaces.a aVarP4 = c0Var.p4();
                kotlinx.serialization.json.r rVar = in.swiggy.android.apputils.n.f30370a;
                aVarP4.a(aVarP4.g("ux4-home-page", "screen-rendered", String.valueOf(true), "-"));
            }
            in.swiggy.android.perfmetrics.h.c("event-time-to-interactive", p0.e(new Pair("screen_name", "home")));
            in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.e(str, c0Var.f42200m.f64512d));
            c0Var.j4();
        }
        in.swiggy.android.mndutils.e eVar = c0Var.C1;
        if (eVar == null) {
            Intrinsics.l("cacheClearHandler");
            throw null;
        }
        eVar.a();
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(c0Var), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new HomeDiscoveryFragmentViewModel$onMakeAPICompletion$$inlined$ioScope$1(c0Var, null), 2);
    }

    @Override // in.swiggy.android.facets.a
    public final void A(in.swiggy.android.tejas.feature.listing.facets.model.e eVar, View view, HashMap map, String str) {
        view.getClass();
        map.getClass();
    }

    public final in.swiggy.android.clusterwidget.themedrop.c A4() {
        return (in.swiggy.android.clusterwidget.themedrop.c) this.w4.getF87262a();
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void B() {
        r4().y();
    }

    @Override // in.swiggy.android.facets.a
    public final void B2(in.swiggy.android.tejas.feature.listing.facets.model.e eVar, HashMap map, String str, Map map2) {
        eVar.getClass();
        map.getClass();
    }

    public final z1 B4() {
        return this.H2;
    }

    public final void C4(AppUpdatePopupState appUpdatePopupState) {
        appUpdatePopupState.getClass();
        this.E = appUpdatePopupState;
        int i2 = a0.f42187a[appUpdatePopupState.ordinal()];
        if (i2 == 1) {
            this.w.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.mndutils.navigation.k0.f57310a));
        } else if (i2 == 2 && !com.facebook.appevents.codeless.i.f15996a) {
            E4();
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0064  */
    public final void D4() {
        boolean z;
        in.swiggy.android.feature.home.c cVar;
        in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.a aVar;
        if (!this.I3 || this.E == AppUpdatePopupState.VISIBLE) {
            z = false;
        } else {
            in.swiggy.android.mndutils.d dVar = this.a2;
            if (dVar == null) {
                Intrinsics.l("fullHomeScreenAnimationUtils");
                throw null;
            }
            if (dVar.b || !this.m3 || this.e4 || in.swiggy.android.utils.w.f68107g || in.swiggy.android.utils.w.f68108h || this.p || this.q || this.c4 || e4().z0 || (cVar = this.a4) == null || (aVar = cVar.n) != null) {
                z = false;
            } else {
                if (cVar == null) {
                    aVar = null;
                }
                if (aVar != null || cVar == null || this.f4 || K4() || this.f42197j.f33062f || this.g4) {
                    z = false;
                } else {
                    z = true;
                }
            }
        }
        t4().a("app_rating_condition_event", p0.e(new Pair("app_rating_condition_attr", Boolean.valueOf(z))));
        if (z) {
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new HomeDiscoveryFragmentViewModel$handleInAppReview$$inlined$delayOnUiThread$1(this.J3, null, this), 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0050  */
    /* JADX WARN: Code duplicated, block: B:39:0x00cf  */
    public final void E4() {
        c0 c0Var;
        boolean z;
        if (this.M3) {
            if (!((in.swiggy.android.commons.utils.contextservice.b) Y3()).J() || N4() || com.facebook.appevents.codeless.i.f15996a || this.E == AppUpdatePopupState.VISIBLE) {
                this.L3 = true;
                return;
            }
            this.s = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) this.f42193f).f85010f.getValue()).f84864a;
            in.swiggy.android.compass.defaulting.d dVar = this.f42197j;
            in.swiggy.koordinates.addressDefaulting.models.i iVar = dVar.f33063g;
            int i2 = 0;
            if (iVar == null) {
                c0Var = this;
            } else {
                if (iVar instanceof in.swiggy.koordinates.addressDefaulting.models.c) {
                    LinkedList linkedListE = ((in.swiggy.android.repositories.saveablecontexts.f) q4()).E();
                    linkedListE.getClass();
                    z = linkedListE.isEmpty() ? false : true;
                }
                boolean z2 = iVar instanceof in.swiggy.koordinates.addressDefaulting.models.f;
                if ((!z2 && !(iVar instanceof in.swiggy.koordinates.addressDefaulting.models.d) && !(iVar instanceof in.swiggy.koordinates.addressDefaulting.models.e) && !z) || dVar.f33062f) {
                    c0Var = this;
                } else if (!((Boolean) this.n4.getF87262a()).booleanValue() || z2) {
                    c0Var = this;
                    c0Var.j5(iVar);
                } else if (this.o3) {
                    c0Var = this;
                } else if (u4().e()) {
                    in.swiggy.android.overlay.handler.b bVarU4 = u4();
                    OverlayType overlayType = OverlayType.LOCATION_HALF_CARD_V4;
                    int iC = bVarU4.c(overlayType);
                    in.swiggy.android.overlay.handler.b bVarU5 = u4();
                    u4();
                    bVarU5.a(new in.swiggy.android.overlay.data.c(new in.swiggy.android.overlay.data.b(iC, kotlin.collections.z.c(0), overlayType, (Function0) new d0(this, iVar, i2), (Function0) new w(this, 27), false, (String) null, 224)), false);
                    c0Var = this;
                } else {
                    c0Var = this;
                    c0Var.i5(iVar, new HomeDiscoveryFragmentViewModelHelperKt$initGpsOffStepTwoOverlay$2(0, c0Var, c0.class, "turnOnGps", "turnOnGps()V", 0));
                }
            }
            c0Var.F4(iVar, c0Var.e4().c());
            c0Var.L3 = false;
        }
    }

    public final void F4(in.swiggy.koordinates.addressDefaulting.models.i iVar, Nudge nudge) {
        if (iVar != null) {
            this.f42197j.getClass();
            if ((iVar instanceof in.swiggy.koordinates.addressDefaulting.models.f) || (iVar instanceof in.swiggy.koordinates.addressDefaulting.models.d)) {
                return;
            }
        }
        if (nudge != null) {
            in.swiggy.android.discovery.viewmodels.i iVarE4 = e4();
            u4();
            androidx.transition.h.I(iVarE4, nudge);
            return;
        }
        in.swiggy.android.feature.address.dormantNudges.a aVar = this.f42195h;
        if (aVar.f47633d || this.f42200m.f64514f) {
            return;
        }
        aVar.f47633d = true;
        in.swiggy.android.discovery.viewmodels.i iVarE5 = e4();
        u4();
        iVarE5.A();
    }

    public final void G4(String str, String str2, boolean z) {
        str2.getClass();
        in.swiggy.android.analytics.interfaces.a aVarP4 = p4();
        aVarP4.a(aVarP4.t(this.t, "impression-successful-opt-notification", str, 9999));
        if (z) {
            a5(ApiSource.Others);
        }
        this.w.setValue(new in.swiggy.android.commons.utils.l(new c4(w4().a(new w(this, 17)))));
    }

    public final void H4() {
        if (this.Q2) {
            LambdaSubscriber lambdaSubscriber = this.P2;
            if (lambdaSubscriber != null) {
                if (lambdaSubscriber.isDisposed()) {
                    lambdaSubscriber = null;
                }
                if (lambdaSubscriber != null) {
                    SubscriptionHelper.cancel(lambdaSubscriber);
                }
            }
            int i2 = io.reactivex.d.f86431a;
            int i3 = 2;
            io.reactivex.disposables.b bVarL = io.reactivex.d.q(2L, TimeUnit.SECONDS, io.reactivex.schedulers.f.b).i(this.r3).l(new f(i3, new t(this, i3)), new com.squareup.wire.a(new in.swiggy.android.dagger.generated.c(29), 20));
            this.P2 = (LambdaSubscriber) bVarL;
            this.f2.b(bVarL);
        }
    }

    public final in.swiggy.android.listingkit.interfaces.k I() {
        in.swiggy.android.listingkit.interfaces.k kVar = this.L;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("clickActionDelegate");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void I2(in.swiggy.android.listingkit.actions.c cVar, in.swiggy.android.mvvm.base.a aVar) {
        cVar.getClass();
        aVar.getClass();
        boolean z = cVar instanceof in.swiggy.android.widget.multisizemxn.rvaction.b;
        MediatorLiveData mediatorLiveData = this.w;
        if (z) {
            mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(new c4(((in.swiggy.android.widget.multisizemxn.rvaction.b) cVar).f75993a)));
        } else if (cVar instanceof in.swiggy.android.widget.multisizemxn.rvaction.a) {
            mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.mndutils.navigation.u.f57388a));
        }
    }

    public final void I4() {
        SearchBarItem searchBarItem;
        SearchBarItem searchBarItem2;
        if (this.m3) {
            boolean zH = ((in.swiggy.android.discovery.datamanager.c) v4()).j().h();
            Float height = null;
            Pair pairL = zH ? ((in.swiggy.android.discovery.datamanager.c) v4()).l() : null;
            this.V3.f(Integer.valueOf(!zH ? this.f42192e.n(in.swiggy.android.commonsui.ui.g.dimen_16dp) : 0));
            this.H3.f(pairL != null ? (SearchBarItem) pairL.f87263a : null);
            this.G3.f((pairL == null || (searchBarItem2 = (SearchBarItem) pairL.f87263a) == null) ? null : searchBarItem2.getPlaceholder());
            in.swiggy.android.discovery.viewmodels.n nVarF4 = f4();
            if (pairL != null && (searchBarItem = (SearchBarItem) pairL.f87263a) != null) {
                height = searchBarItem.getHeight();
            }
            nVarF4.i4(height);
        }
    }

    public final void J4() {
        ObservableInt observableInt = this.w3;
        observableInt.f(0);
        observableInt.b();
        ObservableBoolean observableBoolean = this.V2;
        observableBoolean.f(true);
        observableBoolean.b();
    }

    @Override // in.swiggy.android.bottombar.interfaces.e
    public final void K1(boolean z) {
        this.X3.f(Integer.valueOf(z ? 0 : 8));
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void K3(int i2, int i3, Intent intent) {
        String stringExtra;
        String stringExtra2;
        if (i3 == -1) {
            if (i2 != 22) {
                if (i2 != 149) {
                    if (M4()) {
                        k5();
                        return;
                    }
                    return;
                }
                in.swiggy.koordinates.compass.core.b bVar = this.f42193f;
                bVar.getClass();
                if (intent == null || !intent.hasExtra("addressJson")) {
                    return;
                }
                Object objA = kotlin.jvm.internal.m.t().a(intent.getStringExtra("addressJson"), Address.class);
                objA.getClass();
                Address address = (Address) objA;
                String id = address.getId();
                if (id != null) {
                    ((in.swiggy.koordinates.compass.impl.c) bVar).g(new in.swiggy.koordinates.core.e(address.getLatitude(), address.getLongitude()), id);
                    return;
                }
                return;
            }
            if (intent != null) {
                in.swiggy.android.ratingkit.a aVar = this.S;
                if (aVar == null) {
                    Intrinsics.l("rateLessThanFourUtility");
                    throw null;
                }
                aVar.a(intent);
            }
            if (intent != null && (stringExtra2 = intent.getStringExtra("rating")) != null) {
                this.w.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.navigation.f(stringExtra2)));
                in.swiggy.android.feature.rating.b bVar2 = this.P;
                if (bVar2 == null) {
                    Intrinsics.l("ratingLauncherUtility");
                    throw null;
                }
                bVar2.e(stringExtra2);
            }
            if (intent == null || (stringExtra = intent.getStringExtra("ratingDE")) == null) {
                return;
            }
            in.swiggy.android.feature.rating.b bVar3 = this.P;
            if (bVar3 != null) {
                bVar3.d(stringExtra);
            } else {
                Intrinsics.l("ratingLauncherUtility");
                throw null;
            }
        }
    }

    public final boolean K4() {
        return this.f42196i.f60514c || this.f42195h.f47634e;
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void L3() {
        Integer numZ = ((in.swiggy.android.commons.utils.contextservice.b) Y3()).u().z();
        numZ.getClass();
        this.Z2.f(numZ.intValue());
        boolean z = in.swiggy.android.constants.f.f39054a;
        MediatorLiveData mediatorLiveData = this.w;
        if (z && !in.swiggy.android.constants.f.b && !in.swiggy.android.constants.f.f39055c) {
            mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(p3.f57355a));
        } else if (in.swiggy.android.constants.f.b) {
            mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(o3.f57349a));
        }
        this.M3 = true;
        e4().s();
        this.o3 = false;
        if (this.p3 && this.k4) {
            a5(ApiSource.Others);
        } else {
            H4();
        }
        this.p3 = false;
    }

    public final void L4(in.swiggy.android.searchresults.f fVar) {
        fVar.getClass();
        if (this.o) {
            w wVar = new w(this, 15);
            fVar.a((!this.k4 || this.o3) ? wVar : new HomeDiscoveryFragmentViewModel$isInternetConnected$1(0, this, c0.class, "forceRefreshFromRetry", "forceRefreshFromRetry()V", 0), p4(), "ux4-home-page", ViewModelKt.getViewModelScope(this), false);
            this.o = false;
        }
    }

    public final boolean M4() {
        in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) this.f42193f).f85010f.getValue()).f84864a;
        in.swiggy.koordinates.core.e eVar2 = this.s;
        if (!Intrinsics.b(eVar2 != null ? Double.valueOf(eVar2.f85061a) : null, eVar.f85061a)) {
            return false;
        }
        in.swiggy.koordinates.core.e eVar3 = this.s;
        return Intrinsics.b(eVar3 != null ? Double.valueOf(eVar3.b) : null, eVar.b);
    }

    @Override // in.swiggy.android.discovery.itemremover.a
    public final void N2(in.swiggy.android.feature.listing.reminderbanner.a aVar) {
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new HomeDiscoveryFragmentViewModel$removeItem$1(this, aVar, null), 3);
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void N3() {
        this.M3 = false;
        this.o3 = true;
        this.w.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.mndutils.navigation.j0.f57304a));
    }

    public final boolean N4() {
        return Boolean.valueOf(this.f42191d.getBoolean("launched_from_deeplink", false)).booleanValue();
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void O3() {
        this.t3.f(false);
        this.o3 = true;
        io.reactivex.processors.b bVar = this.O;
        if (bVar == null) {
            Intrinsics.l("foregroundSubject");
            throw null;
        }
        bVar.onNext(Boolean.FALSE);
        this.C3.m();
        A4().p(false);
        a4().l();
        this.B4 = true;
        f4().e4(false);
        f4().Y3().a();
        s4().t();
    }

    public final void O4(in.swiggy.koordinates.core.e eVar, ApiSource apiSource) {
        eVar.getClass();
        apiSource.getClass();
        this.w.setValue(new in.swiggy.android.commons.utils.l(new t4(new t(this, 8))));
        this.e3 = true;
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new HomeDiscoveryFragmentViewModel$makeAPICall$$inlined$launch$1(null, this, eVar, apiSource), 2);
        in.swiggy.android.commons.utils.j jVar = ((in.swiggy.android.commons.utils.contextservice.b) Y3()).b;
        if (jVar.o || jVar.f32011k == null || jVar.f32010j == null || !com.facebook.appevents.j.O(h4().getValue("android_enable_display_metrics_logging"), true)) {
            return;
        }
        p4().a(p4().v(9999, this.t, "display-metrics", ((in.swiggy.android.commons.utils.contextservice.b) Y3()).b.b(), ((in.swiggy.android.commons.utils.contextservice.b) Y3()).b.a()));
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void P3() {
        if (this.k4) {
            e5(true);
        }
        ObservableBoolean observableBoolean = this.U2;
        if (observableBoolean.b) {
            U4(true);
        } else {
            observableBoolean.f(true);
        }
        a4().f();
        e4().s();
        if (this.B4) {
            this.B4 = false;
            this.w.setValue(new in.swiggy.android.commons.utils.l(new k4(true)));
            in.swiggy.android.discovery.viewmodels.n nVarF4 = f4();
            Integer num = this.i4;
            int iIntValue = num != null ? num.intValue() : 0;
            int i2 = this.Z2.b;
            dagger.a aVar = this.r2;
            if (aVar == null) {
                Intrinsics.l("lazyAppBarLayoutConfig");
                throw null;
            }
            nVarF4.a4(iIntValue, i2, ((in.swiggy.android.clusterwidget.masthead.b) aVar.get()).b());
        }
        Q4();
        s4().k();
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), this.n.R0(), null, new HomeDiscoveryFragmentViewModel$evaluateReDefaultingL2$1(this, null), 2);
    }

    public final void P4() {
        in.swiggy.koordinates.core.e eVar = this.d3;
        if (eVar != null) {
            in.swiggy.android.food.helpers.a aVar = this.j2;
            if (aVar != null) {
                aVar.a(((Number) this.o4.getF87262a()).intValue(), this.q3, eVar, ViewModelKt.getViewModelScope(this));
            } else {
                Intrinsics.l("pageSkeletonApiHelper");
                throw null;
            }
        }
    }

    @Override // in.swiggy.android.listingkit.handlers.a
    public final void Q0(ListingCardEntity listingCardEntity) {
        listingCardEntity.getClass();
    }

    @Override // in.swiggy.android.facets.a
    public final void Q2(in.swiggy.android.tejas.feature.listing.facets.model.e eVar, View view, HashMap map, String str, Function1 function1) {
        view.getClass();
        map.getClass();
        function1.getClass();
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void Q3() {
    }

    public final void Q4() {
        in.swiggy.matchhours.viewmodel.b bVarS4 = s4();
        bVarS4.g(new HomeDiscoveryFragmentViewModel$observeMatchState$1(1, this, c0.class, "isActionable", "isActionable(Lin/swiggy/matchhours_kit/state/MatchState;)Z", 0), new HomeDiscoveryFragmentViewModel$observeMatchState$2(1, this, c0.class, "updateMatchState", "updateMatchState(Lin/swiggy/matchhours_kit/state/MatchState;)V", 0), new in.swiggy.dls.componentkit.orderitemcard.ui.c(bVarS4, 8));
    }

    public final void R4() {
        Nudge nudgeC = e4().c();
        if (nudgeC == null) {
            k5();
            return;
        }
        in.swiggy.android.discovery.viewmodels.i iVarE4 = e4();
        u4();
        androidx.transition.h.I(iVarE4, nudgeC);
    }

    public final void S3() {
        if (!this.h4) {
            in.swiggy.android.utils.w wVar = this.X1;
            if (wVar == null) {
                Intrinsics.l("ofoUtil");
                throw null;
            }
            Pair pairC = wVar.c();
            in.swiggy.android.utils.w wVar2 = this.X1;
            if (wVar2 == null) {
                Intrinsics.l("ofoUtil");
                throw null;
            }
            int i2 = 1;
            boolean zA = wVar2.a(pairC, true);
            in.swiggy.android.utils.w wVar3 = this.X1;
            if (zA) {
                if (wVar3 == null) {
                    Intrinsics.l("ofoUtil");
                    throw null;
                }
                in.swiggy.android.utils.w.f68108h = true;
                OperationType operationType = pairC != null ? (OperationType) pairC.f87263a : null;
                Address address = pairC != null ? (Address) pairC.b : null;
                x xVar = new x(this, i2);
                if (operationType != null && address != null) {
                    xVar.invoke(operationType, address);
                }
            } else {
                if (wVar3 == null) {
                    Intrinsics.l("ofoUtil");
                    throw null;
                }
                in.swiggy.android.utils.w.f68108h = false;
            }
        }
        this.h4 = false;
    }

    public final void S4() {
        this.R2.f(false);
        this.Y2.f(true);
        this.S2.f(false);
        this.T2.f(true);
        this.W2.f(false);
        this.o = true;
    }

    public final void T3(LocationHalfCardAction locationHalfCardAction) {
        in.swiggy.android.feature.home.c cVar;
        this.q = false;
        this.j4 = locationHalfCardAction;
        this.b4 = true;
        com.facebook.appevents.codeless.i.f15996a = true;
        this.c4 = true;
        in.swiggy.koordinates.compass.core.dataModels.q qVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) this.f42193f).f85010f.getValue()).b;
        LocationHalfCardAction locationHalfCardAction2 = this.j4;
        LocationHalfCardAction locationHalfCardAction3 = LocationHalfCardAction.EnterLocationManually;
        if (locationHalfCardAction2 == locationHalfCardAction3 && (qVar instanceof in.swiggy.koordinates.compass.core.dataModels.l)) {
            this.r = ((in.swiggy.koordinates.compass.core.dataModels.l) qVar).f84868a;
        }
        if ((!M4() || locationHalfCardAction == locationHalfCardAction3 || locationHalfCardAction == LocationHalfCardAction.AskedForPermission) && (cVar = this.a4) != null) {
            cVar.q = null;
            cVar.s.clear();
            cVar.n = null;
            cVar.r = null;
        }
        Nudge nudgeC = e4().c();
        if (nudgeC != null) {
            in.swiggy.android.discovery.viewmodels.i iVarE4 = e4();
            u4();
            androidx.transition.h.I(iVarE4, nudgeC);
        } else if (this.j4 == LocationHalfCardAction.SelectedSavedAddress && M4()) {
            in.swiggy.android.discovery.viewmodels.i iVarE5 = e4();
            u4();
            if (iVarE5.A() && this.c4) {
                k5();
            }
        }
    }

    public final void T4(in.swiggy.koordinates.core.e eVar) {
        this.d3 = eVar;
        if (((in.swiggy.android.repositories.saveablecontexts.f) q4()).v()) {
            ((in.swiggy.android.repositories.saveablecontexts.f) q4()).e0();
        } else {
            this.f42191d.edit().putBoolean("IM_SHOULD_NOT_MAKE_API_CALL", false).apply();
        }
        in.swiggy.android.repositories.saveablecontexts.d dVar = this.W;
        if (dVar == null) {
            Intrinsics.l("mRestaurantsContext");
            throw null;
        }
        in.swiggy.koordinates.core.e eVar2 = this.d3;
        in.swiggy.koordinates.compass.core.b bVar = this.f42193f;
        bVar.getClass();
        q0 q0Var = ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f;
        in.swiggy.koordinates.compass.core.dataModels.q qVar = ((in.swiggy.koordinates.compass.core.dataModels.j) q0Var.getValue()).b;
        dVar.f62835d.onNext(eVar2);
        ICartOperationsService iCartOperationsService = this.H;
        if (iCartOperationsService == null) {
            Intrinsics.l("cartOperationsService");
            throw null;
        }
        in.swiggy.koordinates.compass.core.dataModels.q qVar2 = ((in.swiggy.koordinates.compass.core.dataModels.j) q0Var.getValue()).b;
        iCartOperationsService.clearStaleFoodCartDeliveryAddress(qVar2 instanceof in.swiggy.koordinates.compass.core.dataModels.l ? ((in.swiggy.koordinates.compass.core.dataModels.l) qVar2).f84868a : null);
        if (this.o3 || !this.k4) {
            this.p3 = true;
        } else if (this.M2) {
            this.N2 = true;
            this.M2 = false;
            e4().getClass();
        } else {
            this.V2.f(true);
            a5(ApiSource.Others);
            if (!this.p && !this.q) {
                in.swiggy.android.discovery.viewmodels.i iVarE4 = e4();
                u4();
                iVarE4.d();
            }
        }
        if (N4()) {
            this.N2 = true;
        }
    }

    public final void U3() {
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), this.n.R0(), null, new HomeDiscoveryFragmentViewModel$evaluateReDefaulting$1(this, null), 2);
    }

    /* JADX WARN: Code duplicated, block: B:56:0x00f8  */
    public final void U4(boolean z) {
        Nudge nudgeC;
        String str;
        int i2 = 0;
        if (k4().b() && !z && k4().f57128c != null) {
            in.swiggy.koordinates.core.e eVar = k4().f57128c;
            eVar.getClass();
            T4(eVar);
        } else if (!z && !k4().b()) {
            in.swiggy.android.tejas.feature.discovery.homev2.d dVar = this.X;
            if (dVar == null) {
                Intrinsics.l("homeDiscoveryStoreManager");
                throw null;
            }
            dVar.c(false);
        }
        String str2 = this.t;
        in.swiggy.android.analytics.gtm.b.d(str2);
        if (!this.b4 || this.L3) {
            E4();
        }
        if (!this.f42200m.f64514f && (str = this.r) != null) {
            in.swiggy.koordinates.compass.core.dataModels.q qVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) this.f42193f).f85010f.getValue()).b;
            if ((qVar instanceof in.swiggy.koordinates.compass.core.dataModels.l) && Intrinsics.e(((in.swiggy.koordinates.compass.core.dataModels.l) qVar).f84868a, str)) {
                this.r = null;
                in.swiggy.android.discovery.viewmodels.i iVarE4 = e4();
                u4();
                iVarE4.A();
            }
        }
        if (this.M3 && !this.q && !this.p && (nudgeC = e4().c()) != null) {
            in.swiggy.android.discovery.viewmodels.i iVarE5 = e4();
            u4();
            androidx.transition.h.I(iVarE5, nudgeC);
        }
        in.swiggy.android.clusterwidget.themedrop.c cVarA4 = A4();
        in.swiggy.android.feature.home.c cVar = this.a4;
        in.swiggy.android.clusterwidget.themedrop.c.l(cVarA4, cVar != null ? cVar.f49026a : EmptyList.f87280a, true, 4);
        cVarA4.k();
        r4().i();
        if (this.k2 != null) {
            P4();
        }
        this.o3 = false;
        this.t3.f(true);
        if (k4().b()) {
            H4();
        } else {
            SharedPreferences sharedPreferences = this.f42191d;
            boolean z2 = sharedPreferences.getBoolean("home_screen_refresh_flag", false);
            if (this.p3 || this.N2 || z2) {
                if (z2) {
                    sharedPreferences.edit().putBoolean("home_screen_refresh_flag", false).apply();
                }
                a5(ApiSource.Others);
            } else {
                H4();
            }
        }
        D4();
        this.C.setValue(new in.swiggy.android.commons.utils.l(new m0(new t(this, i2))));
        this.q3 = ((in.swiggy.android.discovery.datamanager.c) v4()).F;
        this.P3.f(false);
        this.p3 = false;
        io.reactivex.processors.b bVar = this.O;
        if (bVar == null) {
            Intrinsics.l("foregroundSubject");
            throw null;
        }
        bVar.onNext(Boolean.TRUE);
        ((in.swiggy.android.commons.utils.contextservice.b) Y3()).M(c0.class, this.f42192e.getString(in.swiggy.android.food.f.announce_home_page_content_description));
        if (this.M3) {
            p4().p(p4().t(str2, "-", "-", 9999));
        }
        this.C3.n();
        A4().p(true);
        r4().j();
        in.swiggy.android.overlay.handler.b bVarU4 = u4();
        u4();
        if (bVarU4.d().f61331f == 0 && bVarU4.d().f61332g != -1) {
            i2 = 1;
        }
        if (this.Q3.b || i2 != 0) {
            this.m4.setValue(Boolean.FALSE);
        }
    }

    @Override // in.swiggy.android.facets.a
    public final void V0(HashMap map, String str, Pair pair, boolean z, boolean z2) {
        map.getClass();
    }

    public final void V3() {
        if (((in.swiggy.android.discovery.datamanager.c) v4()).y) {
            this.y.setValue(new in.swiggy.android.commons.utils.l(((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) this.f42193f).f85010f.getValue()).f84864a));
        } else {
            ApiSource apiSource = ApiSource.Others;
            apiSource.getClass();
            a5(apiSource);
        }
    }

    /* JADX WARN: Code duplicated, block: B:140:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:142:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:145:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:147:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:150:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:151:0x0426  */
    /* JADX WARN: Code duplicated, block: B:156:0x043d  */
    /* JADX WARN: Code duplicated, block: B:167:0x0466  */
    /* JADX WARN: Code duplicated, block: B:169:0x0491  */
    /* JADX WARN: Code duplicated, block: B:171:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:173:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:175:0x04db  */
    /* JADX WARN: Code duplicated, block: B:177:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:179:0x04e5  */
    /* JADX WARN: Code duplicated, block: B:181:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:182:0x0510  */
    /* JADX WARN: Code duplicated, block: B:187:0x051f  */
    /* JADX WARN: Code duplicated, block: B:190:0x0533  */
    /* JADX WARN: Code duplicated, block: B:192:0x0537  */
    /* JADX WARN: Code duplicated, block: B:194:0x0549  */
    /* JADX WARN: Code duplicated, block: B:195:0x054d  */
    /* JADX WARN: Code duplicated, block: B:197:0x0550  */
    /* JADX WARN: Code duplicated, block: B:211:0x057f  */
    /* JADX WARN: Code duplicated, block: B:214:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:220:0x0630  */
    /* JADX WARN: Code duplicated, block: B:223:0x0641  */
    /* JADX WARN: Code duplicated, block: B:226:0x0682  */
    /* JADX WARN: Code duplicated, block: B:228:0x068a  */
    /* JADX WARN: Code duplicated, block: B:229:0x0692  */
    /* JADX WARN: Code duplicated, block: B:22:0x00af  */
    /* JADX WARN: Code duplicated, block: B:231:0x0696  */
    /* JADX WARN: Code duplicated, block: B:232:0x069e  */
    /* JADX WARN: Code duplicated, block: B:234:0x06a2  */
    /* JADX WARN: Code duplicated, block: B:235:0x06aa  */
    /* JADX WARN: Code duplicated, block: B:238:0x06af  */
    /* JADX WARN: Code duplicated, block: B:239:0x06bd  */
    /* JADX WARN: Code duplicated, block: B:243:0x06d7  */
    /* JADX WARN: Code duplicated, block: B:246:0x06e2  */
    /* JADX WARN: Code duplicated, block: B:251:0x0727 A[Catch: all -> 0x0739, TRY_LEAVE, TryCatch #0 {all -> 0x0739, blocks: (B:249:0x071b, B:251:0x0727), top: B:301:0x071b }] */
    /* JADX WARN: Code duplicated, block: B:257:0x0747 A[Catch: all -> 0x074f, TRY_LEAVE, TryCatch #1 {all -> 0x074f, blocks: (B:255:0x073d, B:257:0x0747), top: B:303:0x073d }] */
    /* JADX WARN: Code duplicated, block: B:262:0x0755  */
    /* JADX WARN: Code duplicated, block: B:269:0x0782  */
    /* JADX WARN: Code duplicated, block: B:301:0x071b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:308:0x044a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:309:0x0448 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:310:? A[LOOP:1: B:154:0x0437->B:310:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:312:0x0575 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:313:0x052d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:314:0x0519 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:315:0x0513 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v16, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [in.swiggy.android.pagination.d] */
    /* JADX WARN: Type inference failed for: r13v4, types: [in.swiggy.android.pagination.d] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r14v13, types: [java.util.concurrent.atomic.AtomicReference] */
    /* JADX WARN: Type inference failed for: r14v14 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r15v2, types: [androidx.databinding.ObservableInt] */
    /* JADX WARN: Type inference failed for: r16v14, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v23, types: [androidx.databinding.ObservableBoolean] */
    /* JADX WARN: Type inference failed for: r4v24, types: [androidx.databinding.ObservableBoolean] */
    /* JADX WARN: Type inference failed for: r4v25, types: [androidx.databinding.ObservableBoolean] */
    /* JADX WARN: Type inference failed for: r4v26, types: [androidx.databinding.ObservableBoolean] */
    /* JADX WARN: Type inference failed for: r4v32, types: [androidx.databinding.ObservableBoolean, androidx.databinding.a] */
    /* JADX WARN: Type inference failed for: r7v41, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r7v42, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r9v15, types: [boolean] */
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
    public final void V4(in.swiggy.android.tejas.f fVar, in.swiggy.koordinates.core.e eVar, in.swiggy.android.tejas.feature.home.model.configs.a aVar, ApiSource apiSource) {
        in.swiggy.android.tejas.feature.listing.l lVar;
        String str;
        ObservableBoolean observableBoolean;
        int i2;
        String str2;
        in.swiggy.android.pagination.d dVar;
        boolean z;
        MediatorLiveData mediatorLiveData;
        ObservableBoolean observableBoolean2;
        String str3;
        int i3;
        ?? r10;
        ?? r11;
        ApiSource apiSource2;
        ?? r13;
        in.swiggy.android.tejas.feature.listing.l lVar2;
        ObservableArrayList observableArrayList;
        Object obj;
        boolean z2;
        ?? r15;
        Iterator it;
        Object obj2;
        in.swiggy.android.discovery.helpers.c cVarX4;
        boolean z3;
        in.swiggy.android.analytics.impl.a aVar2;
        in.swiggy.koordinates.addressDefaulting.models.i iVar;
        String str4;
        HashMap mapE;
        dagger.a aVar3;
        in.swiggy.android.mvvm.base.a aVarB;
        ListingCardEntity listingCardEntity;
        in.swiggy.android.feature.listing.reminderbanner.a aVar4;
        dagger.a aVar5;
        in.swiggy.android.clusterwidget.k kVar;
        dagger.a aVar6;
        in.swiggy.android.listingkit.widgets.c cVar;
        dagger.a aVar7;
        Object next;
        LambdaSubscriber lambdaSubscriber;
        dagger.a aVar8;
        boolean zIsDisposed;
        ?? r14;
        Object next2;
        in.swiggy.android.tejas.feature.home.model.pageconfig.e eVar2;
        in.swiggy.android.tejas.feature.home.model.pageconfig.e eVar3;
        in.swiggy.android.tejas.feature.home.model.pageconfig.e eVar4;
        in.swiggy.android.tejas.feature.home.model.pageconfig.e eVar5;
        c0 c0Var = this;
        fVar.getClass();
        eVar.getClass();
        aVar.getClass();
        apiSource.getClass();
        in.swiggy.android.pagination.d dVar2 = c0Var.j3;
        String str5 = dVar2.f61615l;
        boolean z4 = str5 == null || StringsKt.T(str5);
        in.swiggy.android.commons.utils.l lVar3 = new in.swiggy.android.commons.utils.l(i4.f57302a);
        MediatorLiveData mediatorLiveData2 = c0Var.w;
        mediatorLiveData2.setValue(lVar3);
        boolean z5 = fVar instanceof in.swiggy.android.tejas.h;
        ObservableBoolean observableBoolean3 = c0Var.F3;
        ObservableBoolean observableBoolean4 = c0Var.l4;
        in.swiggy.android.logging.listing.a aVar9 = c0Var.N3;
        ObservableArrayList observableArrayList2 = c0Var.h3;
        ObservableBoolean observableBoolean5 = c0Var.V2;
        String str6 = c0Var.t;
        if (!z5) {
            boolean z6 = z4;
            if (!(fVar instanceof in.swiggy.android.tejas.g)) {
                androidx.work.impl.model.p.j();
                return;
            }
            in.swiggy.android.tejas.g gVar = (in.swiggy.android.tejas.g) fVar;
            in.swiggy.android.tejas.commons.error.s sVarA = gVar.a();
            sVarA.getClass();
            in.swiggy.android.discovery.helpers.c cVarX5 = c0Var.x4();
            cVarX5.getClass();
            if (cVarX5.g(apiSource)) {
                observableBoolean3.f(false);
                observableBoolean3.b();
                ObservableBoolean observableBoolean6 = c0Var.b3;
                observableBoolean6.f(false);
                observableBoolean6.b();
                in.swiggy.android.discovery.viewmodels.i iVarE4 = c0Var.e4();
                iVarE4.getClass();
                iVarE4.q0 = "";
                c0Var.e4().e0.f(false);
                c0Var.e4().l(false);
                observableArrayList2.clear();
                c0Var.A4().b(true);
                c0Var.r4().d(true);
            }
            if (!(sVarA instanceof in.swiggy.android.tejas.commons.error.r) || !(((in.swiggy.android.tejas.commons.error.r) sVarA).a() instanceof CancellationException)) {
                if (c0Var.m3) {
                    observableBoolean5.f(true);
                    c0Var.S4();
                    in.swiggy.android.viewmodelfactoryutils.error.e eVar6 = c0Var.g3;
                    if (eVar6 != null) {
                        in.swiggy.android.viewmodelfactoryutils.error.e.f(eVar6, sVarA, new in.swiggy.android.logging.error.a(str6, c0Var.u), null, false, 12);
                    }
                } else {
                    dVar2.c();
                }
                aVar9.b(!c0Var.m3, sVarA, p0.c());
            }
            c0Var.c5(gVar.e(), z6);
            if (z6) {
                in.swiggy.android.tejas.commons.error.s sVarA2 = gVar.a();
                sVarA2.getClass();
                if ((sVarA2 instanceof in.swiggy.android.tejas.commons.error.j) || (sVarA2 instanceof in.swiggy.android.tejas.commons.error.b)) {
                    observableBoolean4.f(false);
                    return;
                } else {
                    observableBoolean4.f(true);
                    return;
                }
            }
            return;
        }
        in.swiggy.android.tejas.h hVar = (in.swiggy.android.tejas.h) fVar;
        in.swiggy.android.tejas.feature.listing.l lVar4 = (in.swiggy.android.tejas.feature.listing.l) hVar.c();
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(c0Var), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new HomeDiscoveryFragmentViewModel$onMakeApiResponse$$inlined$ioScope$1(null, c0Var, aVar, lVar4, eVar), 2);
        if (!((in.swiggy.android.tejas.feature.listing.l) hVar.c()).i().isEmpty()) {
            in.swiggy.android.mndutils.d dVar3 = c0Var.a2;
            if (dVar3 == null) {
                Intrinsics.l("fullHomeScreenAnimationUtils");
                throw null;
            }
            if (dVar3.a()) {
                in.swiggy.android.mndutils.d dVar4 = c0Var.a2;
                if (dVar4 == null) {
                    Intrinsics.l("fullHomeScreenAnimationUtils");
                    throw null;
                }
                dVar4.b = true;
                mediatorLiveData2.setValue(new in.swiggy.android.commons.utils.l(new j3()));
            }
        }
        if (!((in.swiggy.android.tejas.feature.listing.l) hVar.c()).i().isEmpty()) {
            mediatorLiveData2.setValue(new in.swiggy.android.commons.utils.l(d4.f57251a));
        }
        c0Var.r4().w(lVar4, false, c0Var.x4().i(apiSource, lVar4));
        if (c0Var.m3) {
            observableBoolean = observableBoolean4;
            lVar = lVar4;
            c0Var.R = c0Var.X3().a(lVar4.f(), new t(c0Var, 7), in.swiggy.android.widget.list.label.di.a.n(str6, new HomeDiscoveryFragmentViewModel$applyCartCroutonBannerConfig$2(0, c0Var, c0.class, "isMroCartSession", "isMroCartSession()Z", 0)));
            str = null;
            c0Var.X3().e(CartCroutonPage.HOME, c0Var.R, null, c0Var);
        } else {
            lVar = lVar4;
            str = null;
            observableBoolean = observableBoolean4;
        }
        List listF = lVar.f();
        if (listF == null || listF.isEmpty()) {
            i2 = 6;
            str2 = str;
            dVar = dVar2;
            z = z4;
            mediatorLiveData = mediatorLiveData2;
            observableBoolean2 = observableBoolean3;
            str3 = r15;
            i3 = 2;
            r10 = 1;
            r11 = 0;
        } else {
            Long lJ = lVar.j();
            String strH = lVar.h();
            in.swiggy.android.feature.homevideopopup.c cVar2 = c0Var.p1;
            if (cVar2 == null) {
                ?? r7 = str;
                Intrinsics.l("videoDataManager");
                throw r7;
            }
            String str7 = strH;
            in.swiggy.android.fragments.p004dynamicwidget.k kVar2 = c0Var.x1;
            if (kVar2 == null) {
                ?? r8 = str;
                Intrinsics.l("dynamicWidgetDataManger");
                throw r8;
            }
            ?? r16 = str;
            in.swiggy.android.feature.dbbpopup.datamanager.d dVar5 = c0Var.A1;
            if (dVar5 == null) {
                Intrinsics.l("bottomBarPopupDataManager");
                throw r16;
            }
            in.swiggy.android.discovery.permissions.pushnotification.a aVar10 = c0Var.y1;
            if (aVar10 == null) {
                Intrinsics.l("multiCTAPopUpWidgetDataManager");
                throw r16;
            }
            in.swiggy.android.overlay.handler.b bVarU4 = c0Var.u4();
            c0Var.u4();
            if (str7 == null) {
                str7 = "null";
            }
            in.swiggy.android.feature.splash.a aVar11 = c0Var.e1;
            if (aVar11 == null) {
                Intrinsics.l("splashDataManager");
                throw r16;
            }
            boolean z7 = z4;
            String str8 = str7;
            mediatorLiveData = mediatorLiveData2;
            dVar = dVar2;
            observableBoolean2 = observableBoolean3;
            str3 = "";
            z = z7;
            in.swiggy.android.feature.home.c cVar3 = new in.swiggy.android.feature.home.c(listF, cVar2, kVar2, dVar5, aVar10, mediatorLiveData, c0Var.f42191d, bVarU4, this, 0, lJ, str8, aVar11, BusinessLine.Food, false, 32800);
            c0Var = this;
            c0Var.a4 = cVar3;
            i2 = 6;
            r11 = 0;
            r11 = 0;
            in.swiggy.android.clusterwidget.themedrop.c.l(c0Var.A4(), listF, false, 6);
            c0Var.e4().p(listF);
            str2 = null;
            i3 = 2;
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(c0Var), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new HomeDiscoveryFragmentViewModel$handleHomeConfigData$$inlined$delayOnUiThread$1(c0Var, null), 2);
            r10 = 1;
            r10 = 1;
            c0Var.s4().f(listF, true);
            Iterator it2 = listF.iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (!(((HomeConfig) next2) instanceof ContextualTrigger));
            HomeConfig homeConfig = (HomeConfig) next2;
            ContextualTrigger contextualTrigger = homeConfig instanceof ContextualTrigger ? (ContextualTrigger) homeConfig : null;
            c0Var.a4().init();
            c0Var.a4().e(c0Var.s4());
            c0Var.a4().j(contextualTrigger);
            if (c0Var.k4 && !c0Var.o3) {
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(c0Var), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new HomeDiscoveryFragmentViewModel$handleHomeConfigData$$inlined$delayOnUiThread$2(c0Var, null), 2);
            }
            in.swiggy.android.feature.home.c cVar4 = c0Var.a4;
            boolean zK = cVar4 != null ? cVar4.k() : false;
            ObservableBoolean observableBoolean7 = c0Var.Q3;
            observableBoolean7.f(zK);
            if (observableBoolean7.b) {
                mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.mndutils.navigation.j0.f57304a));
                in.swiggy.android.feature.home.c cVar5 = c0Var.a4;
                c0Var.R3.f((cVar5 == null || (eVar5 = cVar5.p) == null) ? null : eVar5.c());
                in.swiggy.android.feature.home.c cVar6 = c0Var.a4;
                c0Var.S3.f((cVar6 == null || (eVar4 = cVar6.p) == null) ? null : eVar4.b());
                in.swiggy.android.commons.utils.contextservice.c cVarY3 = c0Var.Y3();
                Lazy lazy = c0Var.W3;
                int iIntValue = ((Number) lazy.getF87262a()).intValue();
                int iIntValue2 = ((Number) lazy.getF87262a()).intValue();
                in.swiggy.android.feature.home.c cVar7 = c0Var.a4;
                c0Var.T3.f(in.swiggy.android.commons.utils.contextservice.c.l(cVarY3, iIntValue, iIntValue2, (cVar7 == null || (eVar3 = cVar7.p) == null) ? null : eVar3.d(), null, 56));
                in.swiggy.android.feature.home.c cVar8 = c0Var.a4;
                c0Var.U3 = (cVar8 == null || (eVar2 = cVar8.p) == null) ? null : eVar2.e();
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        c0Var.e3 = r11;
        String strH2 = lVar.h();
        in.swiggy.android.discovery.viewmodels.i iVarE5 = c0Var.e4();
        String str9 = strH2 == null ? "null" : strH2;
        iVarE5.getClass();
        iVarE5.s0 = str9;
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a aVar12 = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE;
        c0Var.p4.setValue(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.f(aVar12, strH2 == null ? "null" : strH2, str2, i3));
        if (strH2 == null) {
            strH2 = "null";
        }
        c0Var.Y3.postValue(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.f(aVar12, strH2, str2, i3));
        c0Var.Y2.f(r11);
        c0Var.W2.f(r11);
        c0Var.T2.f(r10);
        c0Var.S2.f(r10);
        in.swiggy.android.tejas.feature.home.model.m mVarG = lVar.g();
        if (mVarG != null) {
            List listI = lVar.i();
            in.swiggy.android.discovery.helpers.c cVarX6 = c0Var.x4();
            cVarX6.getClass();
            apiSource2 = apiSource;
            ?? r17 = dVar;
            r17.d(mVarG, listI, (cVarX6.g(apiSource2) ? 1 : 0) ^ r10);
            r13 = r17;
        } else {
            apiSource2 = apiSource;
            r13 = dVar;
        }
        in.swiggy.android.discovery.helpers.c cVarX7 = c0Var.x4();
        cVarX7.getClass();
        if (cVarX7.g(apiSource2) || !lVar.e()) {
            in.swiggy.android.discovery.helpers.c cVarX8 = c0Var.x4();
            cVarX8.getClass();
            if (cVarX8.g(apiSource2)) {
                ?? r4 = c0Var.a3;
                r4.f(r10);
                r4.b();
                lVar2 = lVar;
                if (c0Var.x4().j(apiSource2, lVar2)) {
                    in.swiggy.android.clusterwidget.k kVarC = c0Var.x4().c();
                    if (kVarC != null) {
                        observableArrayList = observableArrayList2;
                        j4.r(observableArrayList, r10);
                        obj = kVarC;
                    } else {
                        observableArrayList = observableArrayList2;
                        observableArrayList.clear();
                        obj = kVarC;
                    }
                } else {
                    observableArrayList = observableArrayList2;
                    observableArrayList.clear();
                    obj = str2;
                }
            }
            z2 = c0Var.m3;
            r15 = c0Var.w3;
            if (z2) {
                r15.f(-1);
                r15.f(r11);
                c0Var.n3 = r11;
                lambdaSubscriber = c0Var.O2;
                if (lambdaSubscriber != null) {
                    zIsDisposed = lambdaSubscriber.isDisposed();
                    r14 = lambdaSubscriber;
                    if (zIsDisposed) {
                        r14 = str2;
                    }
                    if (r14 != 0) {
                        SubscriptionHelper.cancel(r14);
                    }
                }
                aVar8 = c0Var.b2;
                if (aVar8 != null) {
                    ?? r12 = str2;
                    Intrinsics.l("listingRefreshUtils");
                    throw r12;
                }
                io.reactivex.disposables.b bVarL = io.reactivex.d.q(((in.swiggy.android.apputils.l) aVar8.get()).a(lVar2.c()), TimeUnit.SECONDS, c0Var.r3).l(new f(i2, new t(c0Var, 11)), new com.squareup.wire.a(new z(i3), 22));
                c0Var.O2 = (LambdaSubscriber) bVarL;
                c0Var.f2.b(bVarL);
                ObservableBoolean observableBoolean8 = c0Var.D3;
                observableBoolean8.f(true);
                observableBoolean8.b();
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(c0Var), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new HomeDiscoveryFragmentViewModel$handleListingResponse$lambda$0$$inlined$ioScope$1(null, lVar2, c0Var), i3);
            }
            it = lVar2.i().iterator();
            while (true) {
                if (it.hasNext()) {
                    obj2 = null;
                    break;
                }
                next = it.next();
                if (((ListingCardEntity) next) instanceof in.swiggy.android.tejas.feature.home.model.staggeredgrid.d) {
                    obj2 = next;
                    break;
                }
            }
            ListingCardEntity listingCardEntity2 = (ListingCardEntity) obj2;
            if (c0Var.m3 && listingCardEntity2 == null) {
                c0Var.d5();
            }
            for (ListingCardEntity listingCardEntity3 : lVar2.i()) {
                c0Var.n3++;
                mapE = p0.e(new Pair(kotlin.jvm.internal.q.a(RestaurantEntity.class), WidgetVariant.VARIANT_BIG_CARD));
                aVar3 = c0Var.I;
                if (aVar3 != null) {
                    Intrinsics.l("viewModelFactory");
                    throw null;
                }
                Object obj3 = aVar3.get();
                obj3.getClass();
                aVarB = in.swiggy.android.viewmodelfactoryutils.e.b((in.swiggy.android.viewmodelfactoryutils.e) obj3, c0Var.n3, listingCardEntity3, observableArrayList, mapE, null, null, null, 112);
                if (aVarB == null) {
                    aVar5 = c0Var.J;
                    if (aVar5 != null) {
                        Intrinsics.l("widgetRegistry");
                        throw null;
                    }
                    Object obj4 = aVar5.get();
                    obj4.getClass();
                    aVarB = in.swiggy.android.listingkit.widgets.c.b((in.swiggy.android.listingkit.widgets.c) obj4, c0Var.n3, listingCardEntity3, null, null, null, null, 60);
                    listingCardEntity = listingCardEntity3;
                    if (aVarB instanceof in.swiggy.android.clusterwidget.k) {
                        kVar = (in.swiggy.android.clusterwidget.k) aVarB;
                        if (obj == null) {
                            aVar6 = c0Var.J;
                            if (aVar6 != null) {
                                Intrinsics.l("widgetRegistry");
                                throw null;
                            }
                            Object obj5 = aVar6.get();
                            obj5.getClass();
                            cVar = (in.swiggy.android.listingkit.widgets.c) obj5;
                            aVar7 = c0Var.I;
                            if (aVar7 != null) {
                                Intrinsics.l("viewModelFactory");
                                throw null;
                            }
                            Object obj6 = aVar7.get();
                            obj6.getClass();
                            in.swiggy.android.clusterwidget.k.I0(kVar, cVar, (in.swiggy.android.viewmodelfactoryutils.l) obj6, mapE, (HashMap) c0Var.r4.getF87262a(), null, 112);
                        } else {
                            c0Var.x4().k(kVar);
                            aVarB = null;
                        }
                    }
                } else {
                    listingCardEntity = listingCardEntity3;
                }
                if (aVarB != null) {
                    observableArrayList.add(aVarB);
                    ((v1) c0Var.x4.getF87262a()).a(aVarB, listingCardEntity);
                    if (aVarB instanceof in.swiggy.android.feature.listing.reminderbanner.a) {
                        aVar4 = (in.swiggy.android.feature.listing.reminderbanner.a) aVarB;
                    } else {
                        aVar4 = null;
                    }
                    if (aVar4 != null) {
                        aVar4.D = jCurrentTimeMillis;
                    }
                    com.google.android.gms.ads.y.S(c0Var, aVarB);
                }
                if (!c0Var.m3 && (listingCardEntity instanceof in.swiggy.android.tejas.feature.home.model.staggeredgrid.d) && ((in.swiggy.android.tejas.feature.home.model.staggeredgrid.d) listingCardEntity).a().e().isEmpty()) {
                    c0Var.d5();
                }
            }
            if (c0Var.m3) {
                mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.mndutils.navigation.l.f57319a));
            }
            in.swiggy.android.commonapp.navigator.d dVar6 = new in.swiggy.android.commonapp.navigator.d(false);
            in.swiggy.android.mvvm.services.k kVar3 = c0Var.f42192e;
            in.swiggy.android.searchresults.e.b(observableArrayList, kVar3, null, dVar6, 4);
            c0Var.O3.f(c0Var.m3);
            in.swiggy.android.pagination.d.e(c0Var.j3, false, (String) ((ObservableField) c0Var.A4().r.getF87262a()).e(), 0, null, null, false, 0, 0, 0, 509);
            if (lVar2.i().isEmpty()) {
                aVar9.a(c0Var.m3, eVar, r13.f61615l, str3);
            }
            if (com.facebook.appevents.j.C(Boolean.valueOf(r13.f61614k)) || !observableArrayList.isEmpty()) {
                cVarX4 = c0Var.x4();
                cVarX4.getClass();
                if (cVarX4.g(apiSource2)) {
                    ObservableBoolean observableBoolean9 = observableBoolean2;
                    observableBoolean9.f(false);
                    observableBoolean9.b();
                    mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(new m2(in.swiggy.android.foodcommons.h.refresh_complete_sound)));
                    r15.f(0);
                    c0Var.x3.b();
                    observableBoolean5.f(true);
                    observableBoolean5.b();
                    c0Var.i4 = 0;
                    kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(c0Var), null, null, new HomeDiscoveryFragmentViewModel$handleListingResponseEnd$1(c0Var, null), 3);
                }
            } else {
                observableBoolean5.f(true);
                c0Var.S4();
                ((in.swiggy.android.viewmodelfactoryutils.f) c0Var.f3.getF87262a()).Y3(new in.swiggy.android.commonsui.model.c(in.swiggy.android.viewmodelfactoryutils.h.error_generic), kVar3.getString(in.swiggy.android.commonsui.ui.n.we_are_unable_to_load_page_data), kVar3.getString(in.swiggy.android.commonsui.ui.n.please_check_your_internet_connection), kVar3.getString(in.swiggy.android.w.retry), new b0(0, new w(c0Var, 18)));
            }
            if (c0Var.W3().f68074m) {
                iVar = c0Var.f42197j.f33063g;
                if (iVar instanceof in.swiggy.koordinates.addressDefaulting.models.d) {
                    str4 = ((in.swiggy.koordinates.addressDefaulting.models.d) iVar).f84788a.f85041a;
                } else if (iVar instanceof in.swiggy.koordinates.addressDefaulting.models.f) {
                    str4 = ((in.swiggy.koordinates.addressDefaulting.models.f) iVar).f84790a.f85041a;
                } else if (iVar instanceof in.swiggy.koordinates.addressDefaulting.models.g) {
                    str4 = ((in.swiggy.koordinates.addressDefaulting.models.g) iVar).f84792a.f85041a;
                } else {
                    str4 = null;
                }
                if (iVar instanceof in.swiggy.koordinates.addressDefaulting.models.f) {
                    mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(new b1(iVar)));
                } else {
                    mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(new z2(str4)));
                }
                c0Var.W3().f68074m = false;
            }
            if (!c0Var.f42200m.f64514f) {
                c0Var.A.setValue(Boolean.TRUE);
            }
            if (c0Var.m3) {
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(c0Var), null, null, new HomeDiscoveryFragmentViewModel$initOverlayUseCase$1(c0Var, null), 3);
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(c0Var), in.swiggy.android.commons.utils.f.c().plus(in.swiggy.android.commons.utils.f.b().getDefault()), null, new HomeDiscoveryFragmentViewModel$onMakeApiResponse$$inlined$defaultScope$1(null, c0Var, fVar), 2);
            }
            z3 = z;
            c0Var.c5(hVar.d(), z3);
            aVar2 = c0Var.V;
            if (aVar2 != null) {
                Intrinsics.l("mSwiggyEventLogger");
                throw null;
            }
            try {
                if (aVar2.a().f29959f.b()) {
                    in.swiggy.android.analytics.appsflyer.b bVarA = aVar2.a();
                    bVarA.getClass();
                    bVarA.a("af_home_page", new HashMap());
                }
            } catch (Throwable th) {
                in.swiggy.android.analytics.impl.a.i(th);
            }
            try {
                if (aVar2.c().y()) {
                    aVar2.c().B();
                }
            } catch (Throwable th2) {
                in.swiggy.android.analytics.impl.a.i(th2);
            }
            if (z3) {
                observableBoolean.f(!((in.swiggy.android.tejas.feature.listing.l) hVar.c()).l());
            }
            if (c0Var.m3 || !c0Var.s4().q(lVar2.f())) {
            }
            c0Var.s4().n();
            return;
        }
        observableArrayList2.clear();
        lVar2 = lVar;
        obj = str2;
        observableArrayList = observableArrayList2;
        z2 = c0Var.m3;
        r15 = c0Var.w3;
        if (z2) {
            r15.f(-1);
            r15.f(r11);
            c0Var.n3 = r11;
            lambdaSubscriber = c0Var.O2;
            if (lambdaSubscriber != null) {
                zIsDisposed = lambdaSubscriber.isDisposed();
                r14 = lambdaSubscriber;
                if (zIsDisposed) {
                    r14 = str2;
                }
                if (r14 != 0) {
                    SubscriptionHelper.cancel(r14);
                }
            }
            aVar8 = c0Var.b2;
            if (aVar8 != null) {
                ?? r18 = str2;
                Intrinsics.l("listingRefreshUtils");
                throw r18;
            }
            io.reactivex.disposables.b bVarL2 = io.reactivex.d.q(((in.swiggy.android.apputils.l) aVar8.get()).a(lVar2.c()), TimeUnit.SECONDS, c0Var.r3).l(new f(i2, new t(c0Var, 11)), new com.squareup.wire.a(new z(i3), 22));
            c0Var.O2 = (LambdaSubscriber) bVarL2;
            c0Var.f2.b(bVarL2);
            ObservableBoolean observableBoolean10 = c0Var.D3;
            observableBoolean10.f(true);
            observableBoolean10.b();
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(c0Var), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new HomeDiscoveryFragmentViewModel$handleListingResponse$lambda$0$$inlined$ioScope$1(null, lVar2, c0Var), i3);
        }
        it = lVar2.i().iterator();
        while (true) {
            if (it.hasNext()) {
                obj2 = null;
                break;
            }
            next = it.next();
            if (((ListingCardEntity) next) instanceof in.swiggy.android.tejas.feature.home.model.staggeredgrid.d) {
                obj2 = next;
                break;
            }
        }
        ListingCardEntity listingCardEntity4 = (ListingCardEntity) obj2;
        if (c0Var.m3) {
            c0Var.d5();
        }
        while (r3.hasNext()) {
            c0Var.n3++;
            mapE = p0.e(new Pair(kotlin.jvm.internal.q.a(RestaurantEntity.class), WidgetVariant.VARIANT_BIG_CARD));
            aVar3 = c0Var.I;
            if (aVar3 != null) {
                Intrinsics.l("viewModelFactory");
                throw null;
            }
            Object obj7 = aVar3.get();
            obj7.getClass();
            aVarB = in.swiggy.android.viewmodelfactoryutils.e.b((in.swiggy.android.viewmodelfactoryutils.e) obj7, c0Var.n3, listingCardEntity3, observableArrayList, mapE, null, null, null, 112);
            if (aVarB == null) {
                aVar5 = c0Var.J;
                if (aVar5 != null) {
                    Intrinsics.l("widgetRegistry");
                    throw null;
                }
                Object obj8 = aVar5.get();
                obj8.getClass();
                aVarB = in.swiggy.android.listingkit.widgets.c.b((in.swiggy.android.listingkit.widgets.c) obj8, c0Var.n3, listingCardEntity3, null, null, null, null, 60);
                listingCardEntity = listingCardEntity3;
                if (aVarB instanceof in.swiggy.android.clusterwidget.k) {
                    kVar = (in.swiggy.android.clusterwidget.k) aVarB;
                    if (obj == null) {
                        aVar6 = c0Var.J;
                        if (aVar6 != null) {
                            Intrinsics.l("widgetRegistry");
                            throw null;
                        }
                        Object obj9 = aVar6.get();
                        obj9.getClass();
                        cVar = (in.swiggy.android.listingkit.widgets.c) obj9;
                        aVar7 = c0Var.I;
                        if (aVar7 != null) {
                            Intrinsics.l("viewModelFactory");
                            throw null;
                        }
                        Object obj10 = aVar7.get();
                        obj10.getClass();
                        in.swiggy.android.clusterwidget.k.I0(kVar, cVar, (in.swiggy.android.viewmodelfactoryutils.l) obj10, mapE, (HashMap) c0Var.r4.getF87262a(), null, 112);
                    } else {
                        c0Var.x4().k(kVar);
                        aVarB = null;
                    }
                }
            } else {
                listingCardEntity = listingCardEntity3;
            }
            if (aVarB != null) {
                observableArrayList.add(aVarB);
                ((v1) c0Var.x4.getF87262a()).a(aVarB, listingCardEntity);
                if (aVarB instanceof in.swiggy.android.feature.listing.reminderbanner.a) {
                    aVar4 = (in.swiggy.android.feature.listing.reminderbanner.a) aVarB;
                } else {
                    aVar4 = null;
                }
                if (aVar4 != null) {
                    aVar4.D = jCurrentTimeMillis;
                }
                com.google.android.gms.ads.y.S(c0Var, aVarB);
            }
            if (!c0Var.m3) {
            }
        }
        if (c0Var.m3) {
            mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.mndutils.navigation.l.f57319a));
        }
        in.swiggy.android.commonapp.navigator.d dVar7 = new in.swiggy.android.commonapp.navigator.d(false);
        in.swiggy.android.mvvm.services.k kVar4 = c0Var.f42192e;
        in.swiggy.android.searchresults.e.b(observableArrayList, kVar4, null, dVar7, 4);
        c0Var.O3.f(c0Var.m3);
        in.swiggy.android.pagination.d.e(c0Var.j3, false, (String) ((ObservableField) c0Var.A4().r.getF87262a()).e(), 0, null, null, false, 0, 0, 0, 509);
        if (lVar2.i().isEmpty()) {
            aVar9.a(c0Var.m3, eVar, r13.f61615l, str3);
        }
        if (com.facebook.appevents.j.C(Boolean.valueOf(r13.f61614k))) {
            cVarX4 = c0Var.x4();
            cVarX4.getClass();
            if (cVarX4.g(apiSource2)) {
                ObservableBoolean observableBoolean11 = observableBoolean2;
                observableBoolean11.f(false);
                observableBoolean11.b();
                mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(new m2(in.swiggy.android.foodcommons.h.refresh_complete_sound)));
                r15.f(0);
                c0Var.x3.b();
                observableBoolean5.f(true);
                observableBoolean5.b();
                c0Var.i4 = 0;
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(c0Var), null, null, new HomeDiscoveryFragmentViewModel$handleListingResponseEnd$1(c0Var, null), 3);
            }
        } else {
            cVarX4 = c0Var.x4();
            cVarX4.getClass();
            if (cVarX4.g(apiSource2)) {
                ObservableBoolean observableBoolean12 = observableBoolean2;
                observableBoolean12.f(false);
                observableBoolean12.b();
                mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(new m2(in.swiggy.android.foodcommons.h.refresh_complete_sound)));
                r15.f(0);
                c0Var.x3.b();
                observableBoolean5.f(true);
                observableBoolean5.b();
                c0Var.i4 = 0;
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(c0Var), null, null, new HomeDiscoveryFragmentViewModel$handleListingResponseEnd$1(c0Var, null), 3);
            }
        }
        if (c0Var.W3().f68074m) {
            iVar = c0Var.f42197j.f33063g;
            if (iVar instanceof in.swiggy.koordinates.addressDefaulting.models.d) {
                str4 = ((in.swiggy.koordinates.addressDefaulting.models.d) iVar).f84788a.f85041a;
            } else if (iVar instanceof in.swiggy.koordinates.addressDefaulting.models.f) {
                str4 = ((in.swiggy.koordinates.addressDefaulting.models.f) iVar).f84790a.f85041a;
            } else if (iVar instanceof in.swiggy.koordinates.addressDefaulting.models.g) {
                str4 = ((in.swiggy.koordinates.addressDefaulting.models.g) iVar).f84792a.f85041a;
            } else {
                str4 = null;
            }
            if (iVar instanceof in.swiggy.koordinates.addressDefaulting.models.f) {
                mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(new b1(iVar)));
            } else {
                mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(new z2(str4)));
            }
            c0Var.W3().f68074m = false;
        }
        if (!c0Var.f42200m.f64514f) {
            c0Var.A.setValue(Boolean.TRUE);
        }
        if (c0Var.m3) {
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(c0Var), null, null, new HomeDiscoveryFragmentViewModel$initOverlayUseCase$1(c0Var, null), 3);
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(c0Var), in.swiggy.android.commons.utils.f.c().plus(in.swiggy.android.commons.utils.f.b().getDefault()), null, new HomeDiscoveryFragmentViewModel$onMakeApiResponse$$inlined$defaultScope$1(null, c0Var, fVar), 2);
        }
        z3 = z;
        c0Var.c5(hVar.d(), z3);
        aVar2 = c0Var.V;
        if (aVar2 != null) {
            Intrinsics.l("mSwiggyEventLogger");
            throw null;
        }
        if (aVar2.a().f29959f.b()) {
            in.swiggy.android.analytics.appsflyer.b bVarA2 = aVar2.a();
            bVarA2.getClass();
            bVarA2.a("af_home_page", new HashMap());
        }
        if (aVar2.c().y()) {
            aVar2.c().B();
        }
        if (z3) {
            observableBoolean.f(!((in.swiggy.android.tejas.feature.listing.l) hVar.c()).l());
        }
        if (c0Var.m3) {
        }
    }

    public final in.swiggy.android.utils.locationdefaulting.a W3() {
        in.swiggy.android.utils.locationdefaulting.a aVar = this.p2;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("addressReDefaultingUtil");
        throw null;
    }

    public final void W4() {
        k5();
    }

    public final in.swiggy.android.feature.landing.croutonbanner.b X3() {
        in.swiggy.android.feature.landing.croutonbanner.b bVar = this.Q;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("cartCroutonBannerUseCase");
        throw null;
    }

    public final void X4() {
        r4().u = true;
        if (r4().v.length() > 0) {
            r4().a(r4().v);
        }
        F4(this.f42197j.f33063g, e4().c());
        k5();
        this.A.setValue(Boolean.TRUE);
    }

    public final in.swiggy.android.commons.utils.contextservice.c Y3() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.G;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("contextService");
        throw null;
    }

    public final void Y4() {
        MutableLiveData mutableLiveData = this.e2;
        if (mutableLiveData == null) {
            Intrinsics.l("widgetLevelEventLiveData");
            throw null;
        }
        mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.listingkit.widgets.b.f55489a));
        f4().d4();
    }

    public final in.swiggy.android.discovery.contextualtrigger.triggers.d Z3() {
        in.swiggy.android.discovery.contextualtrigger.triggers.d dVar = this.m2;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.l("contextualTriggerMarginManager");
        throw null;
    }

    public final void Z4() {
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), this.n.R0(), null, new HomeDiscoveryFragmentViewModel$performDefaulting$1(this, null), 2);
    }

    public final in.swiggy.android.discovery.contextualtrigger.triggers.usecase.c a4() {
        in.swiggy.android.discovery.contextualtrigger.triggers.usecase.c cVar = this.n2;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("contextualTriggerUseCase");
        throw null;
    }

    public final void a5(ApiSource apiSource) {
        c0 c0Var;
        apiSource.getClass();
        this.B2 = false;
        this.C3.n = false;
        b4().removeCrouton();
        l5();
        this.R2.f(false);
        boolean zH = x4().h(apiSource);
        ObservableBoolean observableBoolean = this.S2;
        if (zH) {
            observableBoolean.f(true);
        } else {
            observableBoolean.f(false);
            this.T2.f(false);
            this.W2.f(true);
            this.Y2.f(false);
        }
        boolean z = in.swiggy.android.apputils.g0.f30329a;
        boolean z2 = in.swiggy.android.apputils.g0.f30330c;
        boolean z3 = in.swiggy.android.apputils.g0.f30331d;
        if (!z && !z2 && !z3 && ((in.swiggy.android.repositories.saveablecontexts.f) q4()).T()) {
            in.swiggy.android.analytics.impl.a aVar = this.V;
            if (aVar == null) {
                Intrinsics.l("mSwiggyEventLogger");
                throw null;
            }
            in.swiggy.koordinates.compass.core.b bVar = this.f42193f;
            bVar.getClass();
            in.swiggy.koordinates.compass.core.dataModels.q qVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) bVar).f85010f.getValue()).b;
            aVar.q(qVar instanceof in.swiggy.koordinates.compass.core.dataModels.l ? ((in.swiggy.koordinates.compass.core.dataModels.l) qVar).f84868a : null, in.swiggy.android.apputils.g0.f30336i, in.swiggy.android.apputils.g0.f30337j);
        }
        u1 u1Var = this.k3;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.j3.g();
        this.n3 = -1;
        this.m3 = true;
        this.V2.f(false);
        ObservableArrayList<in.swiggy.android.mvvm.base.a> observableArrayList = this.h3;
        for (in.swiggy.android.mvvm.base.a aVar2 : observableArrayList) {
            in.swiggy.android.mxn.grid.viewmodels.remotelottie.h hVar = aVar2 instanceof in.swiggy.android.mxn.grid.viewmodels.remotelottie.h ? (in.swiggy.android.mxn.grid.viewmodels.remotelottie.h) aVar2 : null;
            if (hVar != null) {
                hVar.r0();
            }
        }
        this.Q2 = false;
        this.a4 = null;
        in.swiggy.android.discovery.helpers.c cVarX4 = x4();
        cVarX4.getClass();
        if (!cVarX4.g(apiSource)) {
            observableArrayList.clear();
            this.R = new in.swiggy.android.feature.landing.croutonbanner.c();
            X3().e(CartCroutonPage.HOME, this.R, null, this);
            ((x0) this.v.getF87262a()).getClass();
            x0.b(observableArrayList);
            in.swiggy.android.discovery.viewmodels.i iVarE4 = e4();
            iVarE4.getClass();
            iVarE4.q0 = "";
            e4().e0.f(false);
            e4().l(false);
            in.swiggy.android.discovery.helpers.c cVarX5 = x4();
            cVarX5.getClass();
            in.swiggy.android.discovery.models.d dVar = cVarX5.f42004a;
            dVar.getClass();
            boolean z4 = (in.swiggy.android.menu.header.s.x(apiSource) && (dVar instanceof in.swiggy.android.discovery.models.c)) ? false : true;
            A4().b(z4);
            r4().d(z4);
        }
        x4().a(apiSource);
        I4();
        in.swiggy.android.discovery.renderer.a aVar3 = this.z3;
        if (aVar3 != null) {
            if (aVar3 == null) {
                Intrinsics.l("renderer");
                throw null;
            }
            aVar3.o(-1);
        }
        Response response = k4().b;
        if (k4().f57128c == null || k4().f57129d == null || !k4().b() || response == null || in.swiggy.android.menu.header.s.x(apiSource)) {
            c0Var = this;
            in.swiggy.koordinates.core.e eVar = c0Var.d3;
            if (eVar != null) {
                c0Var.O4(eVar, apiSource);
            }
        } else {
            in.swiggy.koordinates.core.e eVar2 = k4().f57128c;
            eVar2.getClass();
            in.swiggy.android.tejas.feature.home.model.configs.a aVar4 = k4().f57129d;
            aVar4.getClass();
            c0Var = this;
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new HomeDiscoveryFragmentViewModel$buildCachedResponse$$inlined$launch$1(null, c0Var, response, new w(this, 20), eVar2, aVar4), 2);
        }
        if (Intrinsics.e(c0Var.e4().Q.b, c0Var.f42192e.getString(in.swiggy.android.w.listing_toolbar_default_title))) {
            c0Var.e4().s();
        }
    }

    public final DiscoveryCardCroutonViewModel b4() {
        return (DiscoveryCardCroutonViewModel) this.y4.getF87262a();
    }

    public final void b5(Bitmap bitmap, String str) {
        str.getClass();
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), this.n.R0(), null, new HomeDiscoveryFragmentViewModel$saveImage$1(this, bitmap, str, null), 2);
    }

    public final LiveData c4() {
        return this.x;
    }

    public final void c5(Boolean bool, boolean z) {
        if (bool != null) {
            in.swiggy.android.analytics.newrelic.b bVarT4 = t4();
            Pair pair = new Pair("home_cached_response", bool);
            Pair pair2 = new Pair("home_first_page", Boolean.valueOf(z));
            j4();
            Boolean bool2 = Boolean.FALSE;
            Pair pair3 = new Pair("is_cached_from_splash", bool2);
            j4();
            bVarT4.a("home_v2_api_response_cache", p0.i(pair, pair2, pair3, new Pair("is_from_splash", bool2)));
        }
    }

    public final in.swiggy.android.clusterwidget.usecase.a d4() {
        return (in.swiggy.android.clusterwidget.usecase.a) this.C2.getF87262a();
    }

    public final void d5() {
        t4().a("empty_nav_tiles", p0.i(new Pair("is_Location_Changed", Boolean.valueOf(!M4())), new Pair("is_App_Launch", Boolean.valueOf(this.B2)), new Pair("should_Refresh", Boolean.valueOf(this.q3)), new Pair("screen_name", this.t)));
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void e0(PopupInfo popupInfo) {
        popupInfo.getClass();
        this.w.setValue(new in.swiggy.android.commons.utils.l(new w3(popupInfo, this.t, "")));
    }

    public final in.swiggy.android.discovery.viewmodels.i e4() {
        return (in.swiggy.android.discovery.viewmodels.i) this.v4.getF87262a();
    }

    public final void e5(boolean z) {
        this.k4 = z;
        if (z) {
            X3().b(CartCroutonPage.HOME, this.R, null, this);
        } else {
            X3().c(CartCroutonPage.HOME, this);
        }
    }

    public final in.swiggy.android.discovery.viewmodels.n f4() {
        return (in.swiggy.android.discovery.viewmodels.n) this.u4.getF87262a();
    }

    public final void f5(int i2) {
        e4().x.f(i2);
    }

    public final Set g4() {
        return this.G2;
    }

    public final boolean g5() {
        return l4().d();
    }

    public final IFeatureFlags h4() {
        IFeatureFlags iFeatureFlags = this.k2;
        if (iFeatureFlags != null) {
            return iFeatureFlags;
        }
        Intrinsics.l("featureFlags");
        throw null;
    }

    public final void h5() {
        in.swiggy.android.feature.home.c cVar;
        in.swiggy.android.feature.home.c cVar2 = this.a4;
        if (Intrinsics.e(cVar2 != null ? Boolean.valueOf(!cVar2.s.isEmpty()) : null, Boolean.TRUE)) {
            if (((this.p || K4()) && !u4().e()) || (cVar = this.a4) == null) {
                return;
            }
            u4();
            cVar.i(0);
        }
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void i3(String str) {
        str.getClass();
        ((x0) this.v.getF87262a()).getClass();
        x0.a(this.h3, str);
    }

    public final MutableLiveData i4() {
        return this.B;
    }

    public final void i5(in.swiggy.koordinates.addressDefaulting.models.i iVar, Function0 function0) {
        iVar.getClass();
        d0 d0Var = new d0(this, iVar, 2);
        com.facebook.appevents.codeless.i.f15996a = true;
        this.p = true;
        this.w.setValue(new in.swiggy.android.commons.utils.l(new v0(function0, d0Var, null)));
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        String string;
        MutableLiveData mutableLiveData = r4().D;
        MediatorLiveData mediatorLiveData = this.w;
        in.swiggy.android.utils.toolargetool.d.h(mutableLiveData, mediatorLiveData);
        in.swiggy.android.utils.toolargetool.d.h(e4().B, mediatorLiveData);
        boolean z = false;
        z = false;
        d4().f31291a.f(0);
        d4().b.f(64);
        Bundle bundle = this.f57508a;
        Boolean boolValueOf = bundle != null ? Boolean.valueOf(bundle.containsKey("launch_call_completed")) : null;
        Boolean bool = Boolean.TRUE;
        int i2 = 1;
        if (Intrinsics.e(boolValueOf, bool)) {
            Bundle bundle2 = this.f57508a;
            if (Intrinsics.e(bundle2 != null ? Boolean.valueOf(bundle2.getBoolean("launch_call_completed")) : null, bool)) {
                mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.mndutils.navigation.z1.f57436a));
            }
        } else {
            this.M2 = true;
            e4().getClass();
        }
        Bundle bundle3 = this.f57508a;
        String str = "";
        if (bundle3 != null && (string = bundle3.getString("launchReferrer", "")) != null) {
            str = string;
        }
        this.u = str;
        dagger.b bVar = this.Z;
        if (bVar == null) {
            Intrinsics.l("paginationDelegateMembersInjector");
            throw null;
        }
        bVar.injectMembers(this.j3);
        dagger.b bVar2 = this.c0;
        if (bVar2 == null) {
            Intrinsics.l("illustrationsVmMembersInjector");
            throw null;
        }
        Lazy lazy = this.f3;
        bVar2.injectMembers((in.swiggy.android.viewmodelfactoryutils.f) lazy.getF87262a());
        dagger.b bVar3 = this.p0;
        if (bVar3 == null) {
            Intrinsics.l("errorLoggerMembersInjector");
            throw null;
        }
        bVar3.injectMembers(this.N3);
        dagger.b bVar4 = this.T1;
        if (bVar4 == null) {
            Intrinsics.l("discoverySearchVmMembersInjector");
            throw null;
        }
        bVar4.injectMembers(f4());
        dagger.b bVar5 = this.U1;
        if (bVar5 == null) {
            Intrinsics.l("discoveryPageHeaderVmMembersInjector");
            throw null;
        }
        bVar5.injectMembers(e4());
        e4().k();
        in.swiggy.android.viewmodelfactoryutils.f fVar = (in.swiggy.android.viewmodelfactoryutils.f) lazy.getF87262a();
        w wVar = new w(this, 19);
        HomeDiscoveryFragmentViewModel$baseInit$2 homeDiscoveryFragmentViewModel$baseInit$2 = new HomeDiscoveryFragmentViewModel$baseInit$2(0, this, c0.class, "forceRefreshFromRetry", "forceRefreshFromRetry()V", 0);
        String str2 = this.t;
        in.swiggy.android.viewmodelfactoryutils.error.e eVar = new in.swiggy.android.viewmodelfactoryutils.error.e(fVar, wVar, homeDiscoveryFragmentViewModel$baseInit$2, str2);
        this.g3 = eVar;
        dagger.b bVar6 = this.A0;
        if (bVar6 == null) {
            Intrinsics.l("errorVmFactoryMembersInjector");
            throw null;
        }
        bVar6.injectMembers(eVar);
        in.swiggy.android.splashcommon.b bVar7 = this.f42200m;
        this.E3.f(!bVar7.f64512d);
        in.swiggy.android.repositories.interfaces.b bVar8 = this.c1;
        if (bVar8 == null) {
            Intrinsics.l("xpExperimentContext");
            throw null;
        }
        androidx.transition.o.w(bVar8);
        in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a aVar = this.K;
        if (aVar == null) {
            Intrinsics.l("locationEventManager");
            throw null;
        }
        in.swiggy.koordinates.compass.analytics.l lVarG = in.swiggy.android.widget.instamart.grid.di.a.g(this.f42197j);
        String str3 = ((in.swiggy.koordinates.compass.impl.c) this.f42193f).f85008d;
        lVarG.f84842i = str3;
        lVarG.f84841h = str3;
        ((in.swiggy.android.swiggylocation.utils.eventmanager.c) aVar).f64820a = lVarG;
        W3().a();
        in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a aVar2 = this.K;
        if (aVar2 == null) {
            Intrinsics.l("locationEventManager");
            throw null;
        }
        in.swiggy.android.analytics.interfaces.a aVarP4 = p4();
        dagger.a aVar3 = this.q2;
        if (aVar3 == null) {
            Intrinsics.l("addressDefaulting");
            throw null;
        }
        in.swiggy.android.apputils.n.f("ux4-home-page", aVar2, aVarP4, aVar3.get() instanceof in.swiggy.koordinates.addressDefaulting.impl.d);
        io.reactivex.processors.a aVar4 = e4().N;
        io.reactivex.s sVar = this.s3;
        io.reactivex.internal.operators.flowable.m0 m0VarP = aVar4.p(sVar);
        io.reactivex.android.schedulers.e eVar2 = this.r3;
        int i3 = 4;
        int i4 = 21;
        io.reactivex.disposables.b bVarL = m0VarP.i(eVar2).l(new f(i3, new t(this, i3)), new com.squareup.wire.a(new z(z ? 1 : 0), i4));
        io.reactivex.processors.c cVar = ((in.swiggy.android.discovery.datamanager.c) v4()).D;
        cVar.getClass();
        int i5 = 5;
        io.reactivex.disposables.b[] bVarArr = {bVarL, new io.reactivex.internal.operators.flowable.e0(cVar, i2).k(new f(i5, new t(this, i5)))};
        io.reactivex.disposables.a aVar5 = this.f2;
        aVar5.d(bVarArr);
        int i6 = 3;
        aVar5.d(((in.swiggy.android.repositories.saveablecontexts.f) q4()).O.p(sVar).i(eVar2).k(new f(i6, new t(this, i6))));
        this.f42198k.getClass();
        SharedPreferences sharedPreferences = this.f42191d;
        String string2 = sharedPreferences.getString("in_app_review_home_v2", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
        if (string2 != null ? Boolean.parseBoolean(string2) : false) {
            String value = h4().getValue("ux4_in_app_rating");
            if (value != null ? Boolean.parseBoolean(value) : false) {
                z = true;
            }
        }
        this.I3 = z;
        String string3 = sharedPreferences.getString("in_app_review_home_delay", "5");
        this.J3 = string3 != null ? Integer.parseInt(string3) : 5;
        in.swiggy.android.discovery.viewmodels.n nVarF4 = f4();
        nVarF4.getClass();
        nVarF4.E = str2;
        in.swiggy.android.discovery.viewmodels.i iVarE4 = e4();
        iVarE4.getClass();
        iVarE4.y = str2;
        e4().r();
        if (((in.swiggy.android.discovery.datamanager.c) v4()).j().h()) {
            f4().g4();
        }
        e4().getClass();
        dagger.a aVar6 = this.I;
        if (aVar6 == null) {
            Intrinsics.l("viewModelFactory");
            throw null;
        }
        Object obj = aVar6.get();
        obj.getClass();
        in.swiggy.android.viewmodelfactoryutils.l lVar = (in.swiggy.android.viewmodelfactoryutils.l) obj;
        in.swiggy.android.commons.utils.contextservice.c cVarY3 = Y3();
        w wVar2 = new w(this, 8);
        ObservableArrayList observableArrayList = this.h3;
        observableArrayList.getClass();
        ObservableInt observableInt = this.w3;
        observableInt.getClass();
        x xVar = this.u3;
        xVar.getClass();
        this.z3 = new in.swiggy.android.discovery.renderer.a(observableArrayList, observableInt, lVar, xVar, cVarY3, wVar2, null, null, null, null, 960);
        in.swiggy.android.swiggylocation.utils.locationRefreshUtils.a aVar7 = this.T;
        if (aVar7 == null) {
            Intrinsics.l("locationRefreshUtils");
            throw null;
        }
        if (aVar7 == null) {
            Intrinsics.l("locationRefreshUtils");
            throw null;
        }
        System.currentTimeMillis();
        mediatorLiveData.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.navigation.a0()));
        s4().i(new HomeDiscoveryFragmentViewModel$init$2(0, this, c0.class, "observeMatchState", "observeMatchState()V", 0));
        Boolean boolValueOf2 = Boolean.valueOf(bVar7.c());
        ObservableField observableField = this.X2;
        observableField.f(boolValueOf2);
        r4().u = !bVar7.f64514f;
        if (Intrinsics.e(observableField.b, bool)) {
            I4();
        }
        this.H2.c(this.F2, new w(this, i4), new w(this, 22), new w(this, 23));
    }

    @Override // in.swiggy.android.commonapp_kit.discovery.a
    public final String j() {
        return this.t;
    }

    public final in.swiggy.android.mndutils.f j4() {
        in.swiggy.android.mndutils.f fVar = this.Y1;
        if (fVar != null) {
            return fVar;
        }
        Intrinsics.l("homeDiscoveryCacheUtils");
        throw null;
    }

    public final void j5(in.swiggy.koordinates.addressDefaulting.models.i iVar) {
        boolean z = iVar instanceof in.swiggy.koordinates.addressDefaulting.models.f;
        boolean z2 = iVar instanceof in.swiggy.koordinates.addressDefaulting.models.c;
        if (((in.swiggy.android.repositories.saveablecontexts.f) q4()).G) {
            return;
        }
        if (((Boolean) this.n4.getF87262a()).booleanValue() && !z && !z2) {
            in.swiggy.koordinates.compass.core.dataModels.q qVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) this.f42193f).f85010f.getValue()).b;
            in.swiggy.koordinates.compass.core.dataModels.l lVar = qVar instanceof in.swiggy.koordinates.compass.core.dataModels.l ? (in.swiggy.koordinates.compass.core.dataModels.l) qVar : null;
            this.r = lVar != null ? lVar.f84868a : null;
            this.w.setValue(new in.swiggy.android.commons.utils.l(new p1()));
            return;
        }
        this.q = true;
        d0 d0Var = new d0(this, iVar, 1);
        if (!u4().e()) {
            d0Var.invoke();
            return;
        }
        in.swiggy.android.overlay.handler.b bVarU4 = u4();
        in.swiggy.android.overlay.handler.b bVarU5 = u4();
        OverlayType overlayType = OverlayType.LOCATION_HALF_CARD;
        int iC = bVarU5.c(overlayType);
        u4();
        bVarU4.a(new in.swiggy.android.overlay.data.c(new in.swiggy.android.overlay.data.b(iC, kotlin.collections.z.c(0), overlayType, (Function0) new a(d0Var, 2), (Function0) new w(this, 28), false, (String) null, 224)), false);
    }

    public final in.swiggy.android.mndutils.g k4() {
        in.swiggy.android.mndutils.g gVar = this.W1;
        if (gVar != null) {
            return gVar;
        }
        Intrinsics.l("homeNavigationCacheHandler");
        throw null;
    }

    public final void k5() {
        in.swiggy.android.feature.home.c cVar;
        if (e4().z0) {
            return;
        }
        if (!in.swiggy.android.utils.w.f68107g && (cVar = this.a4) != null) {
            cVar.j();
        }
        if (u4().e()) {
            h5();
        } else {
            if (this.f42195h.f47634e) {
                return;
            }
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new HomeDiscoveryFragmentViewModel$showMultiCTAPopUp$1(this, null), 3);
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new HomeDiscoveryFragmentViewModel$showVideoPopUp$1(this, null), 3);
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new HomeDiscoveryFragmentViewModel$showDynamicWidget$1(this, null), 3);
            h5();
        }
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void l0(boolean z) {
        r4().i();
    }

    public final in.swiggy.android.mndutils.theming.f l4() {
        return (in.swiggy.android.mndutils.theming.f) this.J2.getF87262a();
    }

    public final void l5() {
        in.swiggy.android.mxn.grid.nativemxn.u uVarX0;
        for (in.swiggy.android.mvvm.base.a aVar : this.h3) {
            if (in.swiggy.android.mxn.utils.g.a(aVar)) {
                aVar.getClass();
                in.swiggy.android.mxn.utils.g.c(aVar);
            }
            if (aVar != null && (aVar instanceof in.swiggy.android.mxn.grid.helpers.g) && (uVarX0 = ((in.swiggy.android.clusterwidget.k) ((in.swiggy.android.mxn.grid.helpers.g) aVar)).X0()) != null) {
                in.swiggy.android.mxn.utils.g.c(uVarX0);
            }
        }
    }

    public final MutableLiveData m4() {
        return this.Z3;
    }

    public final void m5() {
        this.p = false;
        this.w.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.navigation.b0(this.t)));
    }

    public final MediatorLiveData n4() {
        return this.D;
    }

    public final MutableLiveData o4() {
        return this.z;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        e4().e();
        ObservableArrayList observableArrayList = this.h3;
        Iterator<T> it = observableArrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) it.next();
            in.swiggy.android.mxn.grid.viewmodels.remotelottie.h hVar = aVar instanceof in.swiggy.android.mxn.grid.viewmodels.remotelottie.h ? (in.swiggy.android.mxn.grid.viewmodels.remotelottie.h) aVar : null;
            if (hVar != null) {
                hVar.r0();
            }
        }
        z1 z1Var = this.H2;
        z1Var.getClass();
        ObservableBoolean observableBoolean = this.F2;
        observableBoolean.getClass();
        in.swiggy.android.commonapp.search.compose.result.g0 g0Var = z1Var.f43049a;
        if (g0Var != null) {
            observableBoolean.y3(g0Var);
        }
        z1Var.f43049a = null;
        super.onCleared();
        this.d3 = null;
        ArrayList arrayList = new ArrayList();
        for (Object obj : observableArrayList) {
            if (obj instanceof in.swiggy.android.widget.multisizemxn.d) {
                arrayList.add(obj);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((in.swiggy.android.widget.multisizemxn.d) it2.next()).F0().f76004d = null;
        }
        this.f2.dispose();
        io.reactivex.internal.disposables.a aVar2 = this.h2;
        if (aVar2 == null) {
            Intrinsics.l("disposableContainer");
            throw null;
        }
        io.reactivex.disposables.a aVar3 = aVar2 instanceof io.reactivex.disposables.a ? (io.reactivex.disposables.a) aVar2 : null;
        if (aVar3 != null) {
            aVar3.dispose();
        }
        in.swiggy.android.discovery.permissions.pushnotification.c.f42287i = false;
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void onDestroy() {
        in.swiggy.android.landingkit.b bVar = this.N;
        if (bVar == null) {
            Intrinsics.l("landingCallbacksObservable");
            throw null;
        }
        bVar.w();
        this.d3 = null;
        l5();
        this.C3.l();
        ((x0) this.v.getF87262a()).getClass();
        x0.b(this.h3);
        a4().e(null);
        f4().Y3().a();
    }

    public final in.swiggy.android.analytics.interfaces.a p4() {
        in.swiggy.android.analytics.interfaces.a aVar = this.C0;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mSwiggyEventHandler");
        throw null;
    }

    public final in.swiggy.android.repositories.interfaces.a q4() {
        in.swiggy.android.repositories.interfaces.a aVar = this.U;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mUser");
        throw null;
    }

    @Override // in.swiggy.android.facets.a
    public final void r(List list, View view, HashMap map, boolean z) {
        list.getClass();
        view.getClass();
        map.getClass();
    }

    public final in.swiggy.android.clusterwidget.masthead.i r4() {
        return (in.swiggy.android.clusterwidget.masthead.i) this.K2.getF87262a();
    }

    public final in.swiggy.matchhours.viewmodel.b s4() {
        return (in.swiggy.matchhours.viewmodel.b) this.z4.getF87262a();
    }

    public final in.swiggy.android.analytics.newrelic.b t4() {
        in.swiggy.android.analytics.newrelic.b bVar = this.Y;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("newrelicPerformanceUtils");
        throw null;
    }

    public final in.swiggy.android.overlay.handler.b u4() {
        in.swiggy.android.overlay.handler.b bVar = this.g2;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("overlayUseCase");
        throw null;
    }

    public final in.swiggy.android.discovery.pageskeleton.datamanager.b v4() {
        in.swiggy.android.discovery.pageskeleton.datamanager.b bVar = this.V1;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("pageSkeletonDataManager");
        throw null;
    }

    public final in.swiggy.android.discovery.permissions.pushnotification.c w4() {
        in.swiggy.android.discovery.permissions.pushnotification.c cVar = this.A4;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("pnPermissionHelper");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void x0(String str, RequestMode requestMode) {
        requestMode.getClass();
        d4().d(str);
        a5(ApiSource.Others);
    }

    public final in.swiggy.android.discovery.helpers.c x4() {
        return (in.swiggy.android.discovery.helpers.c) this.I2.getF87262a();
    }

    public final String y4() {
        return this.i3;
    }

    public final MutableLiveData z4() {
        return this.m4;
    }
}
