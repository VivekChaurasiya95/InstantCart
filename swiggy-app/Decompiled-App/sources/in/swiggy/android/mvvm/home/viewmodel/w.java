package in.swiggy.android.mvvm.home.viewmodel;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.util.ArrayMap;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.google.common.collect.ImmutableSet;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.squareup.wire.AnyMessage;
import com.swiggy.gandalf.widgets.v2.Card;
import com.swiggy.platform.shared.marketplace.v2.BusinessLine;
import com.swiggy.presentation.food.v2.TrackCrouton;
import com.swiggy.presentation.food.v2.TrackCroutonWidget;
import com.swiggy.sf.foundation.gateway.v1.OverlayResponse;
import in.juspay.hypersdk.core.PaymentConstants;
import in.swiggy.android.apputils.g0;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.deeplinks.resolver.DinersLinkResolver;
import in.swiggy.android.discovery.pageskeleton.request.SkeletonTrigger;
import in.swiggy.android.feature.appUpdate.AppUpdatePopupState;
import in.swiggy.android.feature.featureFlags.v2.model.ConfigSource;
import in.swiggy.android.feature.landing.viewmodel.k0;
import in.swiggy.android.inappupdate.InAppUpdateType;
import in.swiggy.android.mvvm.home.d1;
import in.swiggy.android.mvvm.home.f1;
import in.swiggy.android.mvvm.home.j0;
import in.swiggy.android.mvvm.home.m0;
import in.swiggy.android.mvvm.home.n0;
import in.swiggy.android.mvvm.home.r0;
import in.swiggy.android.mvvm.home.s0;
import in.swiggy.android.nux.feature.home.helpers.IdHelper$getLaunchHeaderFromSharedPref$$inlined$fromJson$1;
import in.swiggy.android.nux.loginlimit.LoginLimitErrorActivity;
import in.swiggy.android.overlay.data.OverlayRemovalState;
import in.swiggy.android.overlay.data.OverlayType;
import in.swiggy.android.repositories.cart.services.ICartOperationsService;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.MroCartEntry;
import in.swiggy.android.services.ChatBubbleService;
import in.swiggy.android.swiggylynx.plugins.payment.paymentcoreplugin.paymentpending.PaymentPendingRequestPayload;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.model.BottomBarInfo;
import in.swiggy.android.tejas.feature.launch.model.consumable.FeedbackLaunchItem;
import in.swiggy.android.tejas.feature.timeline.model.OrderInfo;
import in.swiggy.android.tejas.oldapi.models.order.Order;
import in.swiggy.android.tejas.oldapi.network.responses.FeedbackOrder;
import io.reactivex.internal.operators.flowable.e0;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.f0;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;
import okhttp3.HttpUrl;
import org.apache.commons.io.IOUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class w extends in.swiggy.android.commonsui.ui.base.a implements in.swiggy.android.commoninterfaces.h, in.swiggy.android.crosspollination.feature.bottommediasheet.c, in.swiggy.android.crosspollination.feature.bottommediasheet.datamodel.b, in.swiggy.android.crosspollination.feature.bottommediasheet.b {
    public final r A;
    public dagger.a A0;
    public dagger.a A1;
    public boolean A2;
    public final ObservableBoolean A3;
    public final Lazy A4;
    public final o A5;
    public dagger.a B;
    public boolean B2;
    public final ObservableBoolean B3;
    public final Lazy B4;
    public final v B5;
    public in.swiggy.android.apps.swiggy.a C;
    public dagger.a C0;
    public dagger.a C1;
    public final ObservableField C2;
    public final ObservableBoolean C3;
    public boolean C4;
    public final LinkedHashMap C5;
    public in.swiggy.android.feature.bottombar.a D;
    public final Lazy D2;
    public final Lazy D3;
    public boolean D4;
    public final r D5;
    public in.swiggy.android.feature.bottombar.a E;
    public in.swiggy.android.view.snowfall.d E2;
    public final ObservableBoolean E3;
    public final Lazy E4;
    public boolean E5;
    public in.swiggy.android.splashcommon.b F;
    public dagger.a F2;
    public final MutableLiveData F3;
    public dagger.a F4;
    public final s F5;
    public dagger.a G;
    public dagger.a G2;
    public final ObservableFloat G3;
    public dagger.a G4;
    public final ObservableField G5;
    public boolean H;
    public dagger.a H2;
    public final ObservableBoolean H3;
    public dagger.a H4;
    public final ObservableField H5;
    public dagger.a I;
    public dagger.a I2;
    public r I3;
    public dagger.a I4;
    public dagger.a J;
    public dagger.a J2;
    public r J3;
    public dagger.a J4;
    public in.swiggy.android.compass.defaulting.d K;
    public dagger.a K2;
    public Function0 K3;
    public dagger.a K4;
    public dagger.a L;
    public in.swiggy.android.overlay.handler.b L2;
    public final Lazy L3;
    public SharedPreferences L4;
    public dagger.a M;
    public in.swiggy.android.feature.home.bookinghud.j M2;
    public final Lazy M3;
    public dagger.a M4;
    public dagger.a N;
    public in.swiggy.android.apputils.d0 N2;
    public final ObservableInt N3;
    public in.swiggy.android.repositories.interfaces.b N4;
    public in.swiggy.android.analytics.gtm.b O;
    public dagger.a O2;
    public final ObservableInt O3;
    public dagger.a O4;
    public in.swiggy.android.analytics.gtm.b P;
    public dagger.a P2;
    public final Lazy P3;
    public in.swiggy.android.commons.utils.contextservice.c P4;
    public dagger.a Q;
    public dagger.a Q2;
    public final ObservableInt Q3;
    public dagger.a Q4;
    public dagger.a R;
    public dagger.a R2;
    public final ObservableInt R3;
    public in.swiggy.android.repositories.interfaces.a R4;
    public dagger.a S;
    public dagger.a S2;
    public final ObservableInt S3;
    public dagger.a S4;
    public dagger.a T;
    public dagger.a T1;
    public dagger.a T2;
    public final ObservableBoolean T3;
    public dagger.a T4;
    public in.swiggy.android.commonapp.helper.a U;
    public dagger.a U1;
    public dagger.a U2;
    public final ObservableBoolean U3;
    public in.swiggy.android.mndutils.f U4;
    public dagger.a V;
    public dagger.a V1;
    public in.swiggy.android.analytics.newrelic.b V2;
    public final io.reactivex.disposables.a V3;
    public in.swiggy.android.commoninterfaces.l V4;
    public in.swiggy.android.discovery.utils.cache.f W;
    public dagger.a W1;
    public dagger.a W2;
    public final ObservableField W3;
    public in.swiggy.android.mvvm.services.k W4;
    public dagger.a X;
    public dagger.a X1;
    public dagger.a X2;
    public final ObservableField X3;
    public IFeatureFlags X4;
    public dagger.a Y;
    public dagger.a Y1;
    public dagger.a Y2;
    public final ObservableInt Y3;
    public in.swiggy.android.swiggyats.a Y4;
    public dagger.a Z;
    public dagger.a Z1;
    public dagger.a Z2;
    public final MutableLiveData Z3;
    public dagger.a Z4;
    public dagger.a a2;
    public dagger.a a3;
    public final ObservableField a4;
    public dagger.a a5;
    public dagger.a b2;
    public dagger.a b3;
    public in.swiggy.android.feature.dbbpopup.view.viewmodel.f b4;
    public in.swiggy.android.mxn.launch.a b5;
    public dagger.a c0;
    public dagger.a c1;
    public dagger.a c2;
    public dagger.a c3;
    public LambdaSubscriber c4;
    public in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a c5;
    public dagger.a d2;
    public dagger.a d3;
    public int d4;
    public in.swiggy.android.repositories.saveablecontexts.g d5;
    public final MutableLiveData e1;
    public dagger.a e2;
    public dagger.a e3;
    public boolean e4;
    public dagger.a e5;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.nux.utils.c f57860f;
    public dagger.a f2;
    public dagger.a f3;
    public final MutableLiveData f4;
    public dagger.a f5;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.work.impl.model.c f57861g;
    public dagger.a g1;
    public dagger.a g2;
    public final Lazy g3;
    public final MutableLiveData g4;
    public in.swiggy.android.deeplink.interfaces.b g5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Application f57862h;
    public dagger.a h2;
    public final Lazy h3;
    public final MutableLiveData h4;
    public dagger.a h5;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dagger.a f57863i;
    public dagger.a i2;
    public final Lazy i3;
    public final MutableLiveData i4;
    public dagger.a i5;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final dagger.a f57864j;
    public in.swiggy.android.apputils.bottombar.d j2;
    public boolean j3;
    public final MutableLiveData j4;
    public dagger.a j5;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final dagger.a f57865k;
    public in.swiggy.android.utils.launcher.a k2;
    public final ObservableField k3;
    public SkeletonTrigger k4;
    public u1 k5;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final dagger.a f57866l;
    public in.swiggy.android.analytics.newrelic.b l2;
    public boolean l3;
    public final MutableLiveData l4;
    public boolean l5;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final dagger.a f57867m;
    public final Lazy m2;
    public final q0 m3;
    public final MutableLiveData m4;
    public final Lazy m5;
    public final Set n;
    public dagger.a n2;
    public final q0 n3;
    public final MutableLiveData n4;
    public final Lazy n5;
    public final dagger.a o;
    public dagger.a o2;
    public dagger.a o3;
    public final MutableLiveData o4;
    public final Lazy o5;
    public final dagger.a p;
    public dagger.a p0;
    public in.swiggy.android.dodineoutwidgets.viewmodels.h p1;
    public dagger.a p2;
    public in.swiggy.android.systemcheck.g p3;
    public final MutableLiveData p4;
    public final Lazy p5;
    public volatile boolean q;
    public dagger.a q2;
    public in.swiggy.android.splashcommon.models.a q3;
    public final MutableLiveData q4;
    public final Lazy q5;
    public boolean r;
    public u1 r2;
    public in.swiggy.android.differentialapps.b r3;
    public final ObservableBoolean r4;
    public final b r5;
    public final ObservableBoolean s;
    public u1 s2;
    public in.swiggy.android.commoninterfaces.d s3;
    public final MutableLiveData s4;
    public String s5;
    public u1 t;
    public u1 t2;
    public final ObservableInt t3;
    public final MutableLiveData t4;
    public final Lazy t5;
    public in.swiggy.android.activities.o u;
    public u1 u2;
    public final ObservableBoolean u3;
    public final Lazy u4;
    public final Lazy u5;
    public in.swiggy.android.activities.o v;
    public Boolean v2;
    public final ObservableBoolean v3;
    public final j v4;
    public final AtomicReference v5;
    public u1 w;
    public final ObservableBoolean w2;
    public final ObservableBoolean w3;
    public final z w4;
    public final c w5;
    public u1 x;
    public dagger.a x1;
    public dagger.a x2;
    public final ObservableBoolean x3;
    public final e x4;
    public final androidx.concurrent.futures.q x5;
    public u1 y;
    public dagger.a y1;
    public final Lazy y2;
    public final ObservableBoolean y3;
    public final Lazy y4;
    public u1 y5;
    public r z;
    public boolean z2;
    public final ObservableBoolean z3;
    public final Lazy z4;
    public boolean z5;

    /* JADX WARN: Type inference failed for: r1v98, types: [in.swiggy.android.mvvm.home.viewmodel.c] */
    public w(in.swiggy.android.nux.utils.c cVar, androidx.work.impl.model.c cVar2, Application application, dagger.a aVar, dagger.a aVar2, dagger.a aVar3, dagger.a aVar4, dagger.a aVar5, ImmutableSet immutableSet, dagger.a aVar6, dagger.a aVar7) {
        application.getClass();
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        aVar4.getClass();
        aVar5.getClass();
        immutableSet.getClass();
        aVar6.getClass();
        aVar7.getClass();
        this.f57860f = cVar;
        this.f57861g = cVar2;
        this.f57862h = application;
        this.f57863i = aVar;
        this.f57864j = aVar2;
        this.f57865k = aVar3;
        this.f57866l = aVar4;
        this.f57867m = aVar5;
        this.n = immutableSet;
        this.o = aVar6;
        this.p = aVar7;
        int i2 = 0;
        this.s = new ObservableBoolean(false);
        kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(this);
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        kotlinx.coroutines.n.w(viewModelScope, kotlinx.coroutines.internal.m.f88127a, null, new HomeActivityViewModel$1(this, null), 2);
        int i3 = 1;
        this.A = new r(this, i3);
        this.e1 = new MutableLiveData(AppUpdatePopupState.UNINITIALISED);
        int i4 = 24;
        this.m2 = LazyKt.lazy(new b(this, i4));
        this.w2 = new ObservableBoolean(false);
        this.y2 = LazyKt.lazy(new b(this, 7));
        this.C2 = new ObservableField();
        this.D2 = LazyKt.lazy(new in.swiggy.android.feature.featureFlags.v2.constants.d(i4));
        this.g3 = LazyKt.lazy(new b(this, i3));
        int i5 = 15;
        this.h3 = LazyKt.lazy(new b(this, i5));
        this.i3 = LazyKt.lazy(new b(this, 16));
        this.k3 = new ObservableField();
        q0 q0VarA = kotlinx.coroutines.flow.i.a(new in.swiggy.dls.componentkit.basecrouton.ui.a(false));
        this.m3 = q0VarA;
        this.n3 = q0VarA;
        this.t3 = new ObservableInt(-1);
        this.u3 = new ObservableBoolean(false);
        this.v3 = new ObservableBoolean(false);
        this.w3 = new ObservableBoolean(false);
        this.x3 = new ObservableBoolean(false);
        this.y3 = new ObservableBoolean(true);
        this.z3 = new ObservableBoolean(true);
        this.A3 = new ObservableBoolean(true);
        this.B3 = new ObservableBoolean(false);
        this.C3 = new ObservableBoolean(false);
        this.D3 = LazyKt.lazy(new b(this, 18));
        this.E3 = new ObservableBoolean(false);
        this.F3 = new MutableLiveData();
        this.G3 = new ObservableFloat();
        this.H3 = new ObservableBoolean(false);
        this.L3 = LazyKt.lazy(new b(this, 19));
        this.M3 = LazyKt.lazy(new b(this, 20));
        this.N3 = new ObservableInt(0);
        this.O3 = new ObservableInt(8);
        this.P3 = LazyKt.lazy(new b(this, 21));
        this.Q3 = new ObservableInt(8);
        this.R3 = new ObservableInt(0);
        this.S3 = new ObservableInt(8);
        this.T3 = new ObservableBoolean(false);
        this.U3 = new ObservableBoolean(false);
        this.V3 = new io.reactivex.disposables.a();
        this.W3 = new ObservableField(new in.swiggy.android.bottombar.e(EmptyList.f87280a, false, null, null));
        this.X3 = new ObservableField(new ArrayList());
        this.Y3 = new ObservableInt();
        Boolean bool = Boolean.FALSE;
        this.Z3 = new MutableLiveData(bool);
        this.a4 = new ObservableField();
        this.f4 = new MutableLiveData();
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.g4 = mutableLiveData;
        this.h4 = mutableLiveData;
        MutableLiveData mutableLiveData2 = new MutableLiveData();
        this.i4 = mutableLiveData2;
        this.j4 = mutableLiveData2;
        this.k4 = SkeletonTrigger.APP_STARTUP;
        this.l4 = new MutableLiveData();
        this.m4 = new MutableLiveData();
        MutableLiveData mutableLiveData3 = new MutableLiveData();
        this.n4 = mutableLiveData3;
        this.o4 = mutableLiveData3;
        MutableLiveData mutableLiveData4 = new MutableLiveData(bool);
        this.p4 = mutableLiveData4;
        this.q4 = mutableLiveData4;
        this.r4 = new ObservableBoolean(false);
        MutableLiveData mutableLiveData5 = new MutableLiveData();
        this.s4 = mutableLiveData5;
        this.t4 = mutableLiveData5;
        this.u4 = LazyKt.lazy(new b(this, 25));
        this.v4 = new j(new WeakReference(this), i2);
        this.w4 = new z(new WeakReference(this), i5);
        this.x4 = new e(this, i3);
        this.y4 = LazyKt.lazy(new b(this, 2));
        int i6 = 3;
        this.z4 = LazyKt.lazy(new b(this, i6));
        this.A4 = LazyKt.lazy(new b(this, 4));
        this.B4 = LazyKt.lazy(new in.swiggy.android.feature.featureFlags.v2.constants.d(23));
        this.E4 = LazyKt.lazy(new b(this, 5));
        this.m5 = LazyKt.lazy(new b(this, 6));
        this.n5 = LazyKt.lazy(new b(this, 8));
        this.o5 = LazyKt.lazy(new b(this, 9));
        this.p5 = LazyKt.lazy(new b(this, 11));
        this.q5 = LazyKt.lazy(new b(this, 12));
        this.r5 = new b(this, 13);
        this.t5 = LazyKt.lazy(new b(this, i2));
        this.u5 = LazyKt.lazy(new b(this, 14));
        this.v5 = new AtomicReference(null);
        this.w5 = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: in.swiggy.android.mvvm.home.viewmodel.c
            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
            public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                if (str != null && str.hashCode() == -1306649701 && str.equals("payment_config")) {
                    this.f57819a.Y5();
                }
            }
        };
        this.x5 = kotlinx.coroutines.n.a(new kotlinx.coroutines.c0("launch_headers"));
        this.A5 = new o(this);
        this.B5 = new v(this);
        this.C5 = new LinkedHashMap();
        this.D5 = new r(this, i6);
        this.F5 = new s(this);
        this.G5 = new ObservableField();
        this.H5 = new ObservableField();
    }

    public static final void V3(w wVar, in.swiggy.android.overlays.network.h hVar) {
        TrackCroutonWidget trackCroutonWidget;
        if (!(hVar instanceof in.swiggy.android.overlays.network.g)) {
            if (hVar instanceof in.swiggy.android.overlays.network.f) {
                dagger.a aVar = wVar.W2;
                if (aVar == null) {
                    Intrinsics.l("hasFoodOrder");
                    throw null;
                }
                ((in.swiggy.android.discovery.contextualtrigger.triggers.l) aVar.get()).c(false);
                dagger.a aVar2 = wVar.W2;
                if (aVar2 == null) {
                    Intrinsics.l("hasFoodOrder");
                    throw null;
                }
                ((in.swiggy.android.discovery.contextualtrigger.triggers.l) aVar2.get()).d(new HashSet());
                MutableLiveData mutableLiveData = in.swiggy.android.discovery.contextualtrigger.triggers.m.f41758a;
                in.swiggy.android.discovery.contextualtrigger.triggers.m.b(new HashSet());
                return;
            }
            return;
        }
        List list = ((in.swiggy.android.overlays.network.g) hVar).f61432a;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            f0.u(((OverlayResponse.PageOverlay) it.next()).getOverlays(), arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (Intrinsics.e(((OverlayResponse.Overlay) obj).getName(), OverlayResponse.OverlayName.OVERLAY_NAME_TRACK.INSTANCE)) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            f0.u(((OverlayResponse.Overlay) it2.next()).getCards(), arrayList3);
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : arrayList3) {
            AnyMessage card = ((Card) obj2).getCard();
            if ((card != null ? (TrackCroutonWidget) card.unpackOrNull(TrackCroutonWidget.ADAPTER) : null) != null) {
                arrayList4.add(obj2);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        Iterator it3 = arrayList4.iterator();
        while (it3.hasNext()) {
            AnyMessage card2 = ((Card) it3.next()).getCard();
            List<TrackCrouton> track = (card2 == null || (trackCroutonWidget = (TrackCroutonWidget) card2.unpack(TrackCroutonWidget.ADAPTER)) == null) ? null : trackCroutonWidget.getTrack();
            if (track != null) {
                arrayList5.add(track);
            }
        }
        ArrayList arrayList6 = new ArrayList();
        Iterator it4 = arrayList5.iterator();
        while (it4.hasNext()) {
            f0.u((List) it4.next(), arrayList6);
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList7 = new ArrayList();
        for (Object obj3 : arrayList6) {
            BusinessLine business_line = ((TrackCrouton) obj3).getBusiness_line();
            if (Intrinsics.e(business_line != null ? business_line.getId() : null, "FOOD")) {
                arrayList7.add(obj3);
            }
        }
        Iterator it5 = arrayList7.iterator();
        while (it5.hasNext()) {
            hashSet.add(((TrackCrouton) it5.next()).getOrder_id());
        }
        dagger.a aVar3 = wVar.W2;
        if (aVar3 == null) {
            Intrinsics.l("hasFoodOrder");
            throw null;
        }
        ((in.swiggy.android.discovery.contextualtrigger.triggers.l) aVar3.get()).c(!arrayList7.isEmpty());
        dagger.a aVar4 = wVar.W2;
        if (aVar4 == null) {
            Intrinsics.l("hasFoodOrder");
            throw null;
        }
        ((in.swiggy.android.discovery.contextualtrigger.triggers.l) aVar4.get()).d(hashSet);
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList8 = new ArrayList();
        for (Object obj4 : arrayList6) {
            BusinessLine business_line2 = ((TrackCrouton) obj4).getBusiness_line();
            if (Intrinsics.e(business_line2 != null ? business_line2.getId() : null, OrderInfo.JOB_TYPE_INSTAMART)) {
                arrayList8.add(obj4);
            }
        }
        Iterator it6 = arrayList8.iterator();
        while (it6.hasNext()) {
            hashSet2.add(((TrackCrouton) it6.next()).getOrder_id());
        }
        MutableLiveData mutableLiveData2 = in.swiggy.android.discovery.contextualtrigger.triggers.m.f41758a;
        in.swiggy.android.discovery.contextualtrigger.triggers.m.b(hashSet2);
    }

    public static final boolean W3(w wVar) {
        Integer intOrNull;
        ObservableBoolean observableBoolean = wVar.u3;
        observableBoolean.f(false);
        ObservableBoolean observableBoolean2 = wVar.v3;
        observableBoolean2.f(false);
        FeedbackOrder feedbackOrder = ((in.swiggy.android.launchApi.consumers.b) wVar.M4().get()).B;
        FeedbackLaunchItem feedbackLaunchItem = ((in.swiggy.android.launchApi.consumers.b) wVar.M4().get()).z;
        in.swiggy.android.tejas.feature.launch.model.consumable.a aVar = ((in.swiggy.android.launchApi.consumers.b) wVar.M4().get()).A;
        if (feedbackOrder == null) {
            if (aVar == null) {
                if (feedbackLaunchItem == null) {
                    return false;
                }
                ((in.swiggy.android.launchApi.consumers.b) wVar.M4().get()).k();
                observableBoolean.f(true);
                wVar.C5(true);
                return true;
            }
            if (!k.a.C(aVar)) {
                wVar.C5(true);
                return false;
            }
            observableBoolean.f(true);
            observableBoolean2.f(true);
            wVar.C5(true);
            return true;
        }
        String str = feedbackOrder.iconType;
        if (str != null && str.equalsIgnoreCase("BOLT")) {
            wVar.f4.setValue(wVar.k5().f(in.swiggy.android.commonapp.g.ic_bolt_rating_crouton));
        }
        ((in.swiggy.android.launchApi.consumers.b) wVar.M4().get()).k();
        observableBoolean.f(true);
        wVar.C5(true);
        in.swiggy.android.analytics.interfaces.a aVar2 = (in.swiggy.android.analytics.interfaces.a) wVar.a5().get();
        in.swiggy.android.analytics.interfaces.a aVar3 = (in.swiggy.android.analytics.interfaces.a) wVar.a5().get();
        String str2 = feedbackOrder.mOrderId;
        String str3 = feedbackOrder.mRestaurantId;
        aVar2.a(aVar3.t("restaurant-listing", "Impression-rating-crouton ", str2, (str3 == null || (intOrNull = StringsKt.toIntOrNull(str3)) == null) ? -1 : intOrNull.intValue()));
        dagger.a aVar4 = wVar.F2;
        if (aVar4 != null) {
            ((in.swiggy.android.feature.launch.a) aVar4.get()).b();
            return true;
        }
        Intrinsics.l("aggregatedLaunchLogger");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object X3(w wVar, in.swiggy.android.payment.utility.placeorder.f fVar, ContinuationImpl continuationImpl) {
        HomeActivityViewModel$initJuspaySdk$1 homeActivityViewModel$initJuspaySdk$1;
        if (continuationImpl instanceof HomeActivityViewModel$initJuspaySdk$1) {
            homeActivityViewModel$initJuspaySdk$1 = (HomeActivityViewModel$initJuspaySdk$1) continuationImpl;
            int i2 = homeActivityViewModel$initJuspaySdk$1.f57754d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                homeActivityViewModel$initJuspaySdk$1.f57754d = i2 - Integer.MIN_VALUE;
            } else {
                homeActivityViewModel$initJuspaySdk$1 = new HomeActivityViewModel$initJuspaySdk$1(wVar, continuationImpl);
            }
        } else {
            homeActivityViewModel$initJuspaySdk$1 = new HomeActivityViewModel$initJuspaySdk$1(wVar, continuationImpl);
        }
        Object obj = homeActivityViewModel$initJuspaySdk$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = homeActivityViewModel$initJuspaySdk$1.f57754d;
        if (i3 == 0) {
            kotlin.l.b(obj);
            String string = wVar.Z4().getString("android_juspay_sdk_initiate_delay", "1000");
            long j2 = string != null ? Long.parseLong(string) : 0L;
            homeActivityViewModel$initJuspaySdk$1.f57752a = fVar;
            homeActivityViewModel$initJuspaySdk$1.f57754d = 1;
            if (kotlinx.coroutines.n.l(j2, homeActivityViewModel$initJuspaySdk$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fVar = homeActivityViewModel$initJuspaySdk$1.f57752a;
            kotlin.l.b(obj);
        }
        wVar.G5(fVar);
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006a, code lost:
    
        if (kotlinx.coroutines.n.D(r2, r5, r0) == r1) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object Y3(w wVar, ContinuationImpl continuationImpl) {
        HomeActivityViewModel$performTamperCheck$1 homeActivityViewModel$performTamperCheck$1;
        if (continuationImpl instanceof HomeActivityViewModel$performTamperCheck$1) {
            homeActivityViewModel$performTamperCheck$1 = (HomeActivityViewModel$performTamperCheck$1) continuationImpl;
            int i2 = homeActivityViewModel$performTamperCheck$1.f57781c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                homeActivityViewModel$performTamperCheck$1.f57781c = i2 - Integer.MIN_VALUE;
            } else {
                homeActivityViewModel$performTamperCheck$1 = new HomeActivityViewModel$performTamperCheck$1(wVar, continuationImpl);
            }
        } else {
            homeActivityViewModel$performTamperCheck$1 = new HomeActivityViewModel$performTamperCheck$1(wVar, continuationImpl);
        }
        Object obj = homeActivityViewModel$performTamperCheck$1.f57780a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = homeActivityViewModel$performTamperCheck$1.f57781c;
        if (i3 == 0) {
            kotlin.l.b(obj);
            homeActivityViewModel$performTamperCheck$1.f57781c = 1;
            if (kotlinx.coroutines.n.l(1000L, homeActivityViewModel$performTamperCheck$1) != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i3 == 1) {
            kotlin.l.b(obj);
        } else {
            if (i3 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
        in.swiggy.android.systemcheck.g gVar = wVar.p3;
        if (gVar == null) {
            Intrinsics.l("detectTamper");
            throw null;
        }
        boolean zB = gVar.b();
        if (!zB) {
            in.swiggy.android.systemcheck.g gVar2 = wVar.p3;
            if (gVar2 == null) {
                Intrinsics.l("detectTamper");
                throw null;
            }
            gVar2.a();
        }
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        kotlinx.coroutines.android.d dVar = kotlinx.coroutines.internal.m.f88127a;
        HomeActivityViewModel$performTamperCheck$2 homeActivityViewModel$performTamperCheck$2 = new HomeActivityViewModel$performTamperCheck$2(wVar, zB, null);
        homeActivityViewModel$performTamperCheck$1.f57781c = 2;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0102  */
    /* JADX WARN: Code duplicated, block: B:62:0x011b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:? A[LOOP:0: B:54:0x00fc->B:64:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005a, code lost:
    
        if (in.swiggy.android.feature.home.a.a(r13, r14, r0) == r1) goto L58;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object Z3(w wVar, Map map, ContinuationImpl continuationImpl) {
        HomeActivityViewModel$saveToFeatureFlags$1 homeActivityViewModel$saveToFeatureFlags$1;
        Iterator it;
        Map<String, String> map2;
        int i2;
        IFeatureFlags iFeatureFlags;
        if (continuationImpl instanceof HomeActivityViewModel$saveToFeatureFlags$1) {
            homeActivityViewModel$saveToFeatureFlags$1 = (HomeActivityViewModel$saveToFeatureFlags$1) continuationImpl;
            int i3 = homeActivityViewModel$saveToFeatureFlags$1.f57793g;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                homeActivityViewModel$saveToFeatureFlags$1.f57793g = i3 - Integer.MIN_VALUE;
            } else {
                homeActivityViewModel$saveToFeatureFlags$1 = new HomeActivityViewModel$saveToFeatureFlags$1(wVar, continuationImpl);
            }
        } else {
            homeActivityViewModel$saveToFeatureFlags$1 = new HomeActivityViewModel$saveToFeatureFlags$1(wVar, continuationImpl);
        }
        Object obj = homeActivityViewModel$saveToFeatureFlags$1.f57791e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = homeActivityViewModel$saveToFeatureFlags$1.f57793g;
        if (i4 == 0) {
            kotlin.l.b(obj);
            if (map != null && !map.isEmpty()) {
                homeActivityViewModel$saveToFeatureFlags$1.f57788a = map;
                homeActivityViewModel$saveToFeatureFlags$1.f57793g = 1;
            }
            return Unit.f87273a;
        }
        if (i4 == 1) {
            map = homeActivityViewModel$saveToFeatureFlags$1.f57788a;
            kotlin.l.b(obj);
        } else {
            if (i4 != 2) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = homeActivityViewModel$saveToFeatureFlags$1.f57790d;
            it = homeActivityViewModel$saveToFeatureFlags$1.f57789c;
            map2 = homeActivityViewModel$saveToFeatureFlags$1.b;
            kotlin.l.b(obj);
        }
        while (it.hasNext()) {
            iFeatureFlags = (IFeatureFlags) it.next();
            homeActivityViewModel$saveToFeatureFlags$1.f57788a = null;
            homeActivityViewModel$saveToFeatureFlags$1.b = map2;
            homeActivityViewModel$saveToFeatureFlags$1.f57789c = it;
            homeActivityViewModel$saveToFeatureFlags$1.f57790d = i2;
            homeActivityViewModel$saveToFeatureFlags$1.f57793g = 2;
            if (iFeatureFlags.setValues(map2, homeActivityViewModel$saveToFeatureFlags$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return Unit.f87273a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (str2 != null) {
                int length = str2.length() - 1;
                int i5 = 0;
                boolean z = false;
                while (i5 <= length) {
                    boolean z2 = Intrinsics.f(str2.charAt(!z ? i5 : length), 32) <= 0;
                    if (z) {
                        if (!z2) {
                            break;
                        }
                        length--;
                    } else if (z2) {
                        i5++;
                    } else {
                        z = true;
                    }
                }
                if (com.google.android.play.core.appupdate.b.v0(str2.subSequence(i5, length + 1).toString())) {
                    linkedHashMap.put(str, str2);
                }
            }
        }
        wVar.z4();
        wVar.z4();
        if (StringsKt.K("release", "releaseDebuggable", true) && Boolean.parseBoolean(wVar.Z4().getString("prevent_launch_api_web_cart_url_override", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT))) {
            linkedHashMap.remove("web_cart_url");
        }
        it = wVar.n.iterator();
        map2 = linkedHashMap;
        i2 = 0;
        while (it.hasNext()) {
            iFeatureFlags = (IFeatureFlags) it.next();
            homeActivityViewModel$saveToFeatureFlags$1.f57788a = null;
            homeActivityViewModel$saveToFeatureFlags$1.b = map2;
            homeActivityViewModel$saveToFeatureFlags$1.f57789c = it;
            homeActivityViewModel$saveToFeatureFlags$1.f57790d = i2;
            homeActivityViewModel$saveToFeatureFlags$1.f57793g = 2;
            if (iFeatureFlags.setValues(map2, homeActivityViewModel$saveToFeatureFlags$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return Unit.f87273a;
    }

    public static final void a4(w wVar) {
        ObservableBoolean observableBoolean = wVar.v3;
        ObservableBoolean observableBoolean2 = wVar.u3;
        in.swiggy.android.tejas.feature.launch.model.consumable.a aVar = ((in.swiggy.android.launchApi.consumers.b) wVar.M4().get()).A;
        boolean z = false;
        boolean zC = aVar != null ? k.a.C(aVar) : false;
        if (observableBoolean2.b && observableBoolean.b && !zC) {
            HashMap map = new HashMap();
            map.put("showFeedBack", Boolean.valueOf(observableBoolean2.b));
            map.put("showImRatingV2", Boolean.valueOf(observableBoolean.b));
            map.put("dashFeedbackV2_isNull", Boolean.valueOf(aVar == null));
            map.put("dashFeedbackV2_isValid", Boolean.valueOf(zC));
            wVar.e5().a("rating_crouton_validation_failed", map);
        }
        if (observableBoolean2.b && observableBoolean.b && zC) {
            z = true;
        }
        wVar.H3.f(z);
    }

    public static LinkedHashMap l5() {
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.putAll(in.swiggy.android.apputils.x.c());
        arrayMap.putAll(in.swiggy.android.feature.featureFlags.b.f48705a.g());
        arrayMap.putAll(in.swiggy.android.apputils.x.d());
        arrayMap.putAll(in.swiggy.android.feature.featureFlags.d.f48706a.g());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : arrayMap.entrySet()) {
            String str = (String) entry.getKey();
            for (int i2 = 0; i2 < str.length(); i2++) {
                if (Character.isUpperCase(str.charAt(i2))) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                    break;
                }
            }
        }
        return linkedHashMap;
    }

    public final dagger.a A4() {
        dagger.a aVar = this.H4;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("cartOperationsService");
        throw null;
    }

    public final void A5() {
        u1 u1Var = this.r2;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.r2 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new HomeActivityViewModel$handleOverlaysApi$1(this, null), 3);
    }

    public final in.swiggy.android.commonapp.helper.a B4() {
        in.swiggy.android.commonapp.helper.a aVar = this.U;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("chatBubbleHelperImpl");
        throw null;
    }

    public final void B5(in.swiggy.koordinates.core.e eVar, SkeletonTrigger skeletonTrigger) {
        eVar.getClass();
        skeletonTrigger.getClass();
        this.k4 = skeletonTrigger;
        dagger.a aVar = this.X1;
        if (aVar == null) {
            Intrinsics.l("ozoneTokenFetchAndRefreshManager");
            throw null;
        }
        if (((in.swiggy.android.feature.ozone.c) ((in.swiggy.android.commons.ozone.a) aVar.get())).f49683a.e()) {
            kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(this);
            kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
            kotlinx.coroutines.scheduling.d dVar = kotlinx.coroutines.scheduling.d.f88225a;
            dagger.a aVar2 = this.X1;
            if (aVar2 == null) {
                Intrinsics.l("ozoneTokenFetchAndRefreshManager");
                throw null;
            }
            ((in.swiggy.android.feature.ozone.c) ((in.swiggy.android.commons.ozone.a) aVar2.get())).getClass();
            kotlinx.coroutines.n.w(viewModelScope, dVar.plus(new androidx.compose.ui.text.font.n(kotlinx.coroutines.a0.f87708a, 4)), null, new HomeActivityViewModelHelperKt$fetchAndRefreshTokens$1(this, null), 2);
        }
        if (in.swiggy.android.widgetlist.menufooter.di.a.s()) {
            return;
        }
        this.i4.setValue(new in.swiggy.android.commons.utils.l(eVar));
    }

    public final dagger.a C4() {
        dagger.a aVar = this.K4;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l(PaymentConstants.Category.CONFIG);
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:134:0x025d  */
    /* JADX WARN: Code duplicated, block: B:135:0x0262  */
    /* JADX WARN: Code duplicated, block: B:137:0x0268  */
    /* JADX WARN: Code duplicated, block: B:138:0x026d  */
    /* JADX WARN: Code duplicated, block: B:140:0x0273  */
    /* JADX WARN: Code duplicated, block: B:141:0x0278  */
    /* JADX WARN: Code duplicated, block: B:143:0x027e  */
    /* JADX WARN: Code duplicated, block: B:144:0x0283  */
    /* JADX WARN: Code duplicated, block: B:159:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:162:0x02c3 A[Catch: Exception -> 0x02b1, TryCatch #2 {Exception -> 0x02b1, blocks: (B:160:0x02b3, B:162:0x02c3, B:164:0x02cd, B:166:0x02d3, B:168:0x02d8, B:175:0x02ea, B:176:0x02ef), top: B:369:0x02b3 }] */
    /* JADX WARN: Code duplicated, block: B:164:0x02cd A[Catch: Exception -> 0x02b1, TryCatch #2 {Exception -> 0x02b1, blocks: (B:160:0x02b3, B:162:0x02c3, B:164:0x02cd, B:166:0x02d3, B:168:0x02d8, B:175:0x02ea, B:176:0x02ef), top: B:369:0x02b3 }] */
    /* JADX WARN: Code duplicated, block: B:178:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:183:0x0308  */
    /* JADX WARN: Code duplicated, block: B:185:0x0311  */
    /* JADX WARN: Code duplicated, block: B:209:0x036b  */
    /* JADX WARN: Code duplicated, block: B:247:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:369:0x02b3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x01a4  */
    public final void C5(boolean z) {
        Iterable iterable;
        String str;
        String title;
        String strT;
        HttpUrl httpUrlV;
        int length;
        int iQ;
        int i2;
        char cCharAt;
        String strSubstring;
        String str2;
        List<String> listPathSegments;
        Object next;
        boolean z2;
        boolean z3;
        boolean z4;
        int i3;
        List listJ;
        boolean z5;
        String strT2;
        List<String> listPathSegments2;
        BottomBarInfo bottomBarInfo;
        in.swiggy.android.tejas.feature.launch.model.consumable.a aVar;
        String str3 = ((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) d5().get())).b;
        boolean zE = w4().e();
        if (str3 == null) {
            str3 = "";
        }
        boolean zK = StringsKt.K(str3, "swiggy://home", false);
        boolean z6 = !zE ? !(zK || ((in.swiggy.android.launchApi.consumers.b) M4().get()).B != null || (((in.swiggy.android.launchApi.consumers.b) M4().get()).z == null && ((in.swiggy.android.launchApi.consumers.b) M4().get()).A == null)) : !((zK || ((in.swiggy.android.launchApi.consumers.b) M4().get()).z == null) && ((zK && ((in.swiggy.android.launchApi.consumers.b) M4().get()).z != null) || ((zK || ((in.swiggy.android.launchApi.consumers.b) M4().get()).A == null) && (!zK || ((in.swiggy.android.launchApi.consumers.b) M4().get()).A == null || ((aVar = ((in.swiggy.android.launchApi.consumers.b) M4().get()).A) != null && k.a.C(aVar))))));
        dagger.a aVar2 = this.N;
        if (aVar2 == null) {
            Intrinsics.l("mHudDebugTracking");
            throw null;
        }
        in.swiggy.android.analytics.interfaces.a aVar3 = ((in.swiggy.android.utils.croutons.a) aVar2.get()).f68009a;
        aVar3.a(aVar3.t("HUD-related_screen", "track_feedback_bu_specific_visibility", String.valueOf(z6), 9999));
        boolean zT = ((in.swiggy.android.repositories.saveablecontexts.f) b5()).T();
        ObservableBoolean observableBoolean = this.w3;
        boolean z7 = observableBoolean.b;
        ObservableBoolean observableBoolean2 = this.u3;
        boolean z8 = z7 || observableBoolean2.b;
        String str4 = ((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) d5().get())).b;
        if (str4 == null) {
            str4 = "";
        }
        String strH4 = h4();
        dagger.a aVar4 = this.F4;
        if (aVar4 == null) {
            Intrinsics.l("mapper");
            throw null;
        }
        int iA = ((in.swiggy.android.discovery.dynamicbottombar.d) aVar4.get()).a(str4);
        String title2 = (iA == -1 || (bottomBarInfo = (BottomBarInfo) CollectionsKt.W(iA, w4().b())) == null) ? null : bottomBarInfo.getTitle();
        boolean z9 = z6;
        if (StringsKt.T(strH4)) {
            if (kotlin.text.x.x(str4, "swiggy://", false)) {
                strT2 = kotlin.text.x.t(str4, "swiggy://", "https://www.swiggy.com/", false);
            } else if (kotlin.text.x.x(str4, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                strT2 = kotlin.text.x.t(str4, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
            } else if (kotlin.text.x.x(str4, "toing://", false)) {
                strT2 = kotlin.text.x.t(str4, "toing://", "https://www.swiggy.com/", false);
            } else {
                strT2 = kotlin.text.x.x(str4, "instamart://", false) ? kotlin.text.x.t(str4, "instamart://", "https://www.swiggy.com/", false) : str4;
            }
            HttpUrl httpUrlV2 = com.airbnb.lottie.compose.a.v(strT2, HttpUrl.INSTANCE);
            if (kotlin.text.x.x(str4, "swiggy://", false) || kotlin.text.x.x(str4, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || kotlin.text.x.x(str4, "instamart://", false) || kotlin.text.x.x(str4, "swiggydiners://", false) || kotlin.text.x.x(str4, "toing://", false)) {
                try {
                    int length2 = str4.length();
                    int iQ2 = StringsKt.Q(str4, ':', 0, 6);
                    int i4 = iQ2 + 2;
                    if (length2 > i4) {
                        char cCharAt2 = str4.charAt(iQ2 + 1);
                        char c2 = IOUtils.DIR_SEPARATOR_UNIX;
                        if (cCharAt2 == '/' && str4.charAt(i4) == '/') {
                            int i5 = iQ2 + 3;
                            int i6 = i5;
                            while (i6 < length2) {
                                char cCharAt3 = str4.charAt(i6);
                                if (cCharAt3 == '#' || cCharAt3 == c2 || cCharAt3 == '?' || cCharAt3 == '\\') {
                                    break;
                                }
                                i6++;
                                c2 = IOUtils.DIR_SEPARATOR_UNIX;
                            }
                            strSubstring = str4.substring(i5, i6);
                        } else {
                            strSubstring = "";
                        }
                    } else {
                        strSubstring = "";
                    }
                } catch (Exception unused) {
                }
            } else if (httpUrlV2 == null || (strSubstring = httpUrlV2.getHost()) == null) {
                strSubstring = "";
            }
            if (httpUrlV2 != null) {
                httpUrlV2.query();
            }
            if (httpUrlV2 == null || (listPathSegments2 = httpUrlV2.pathSegments()) == null) {
                kotlin.collections.a0.l(RemoteSettings.FORWARD_SLASH_STRING);
            } else {
                new ArrayList(listPathSegments2);
            }
            if (httpUrlV2 != null) {
                httpUrlV2.encodedPath();
            }
            str = str4;
            str2 = title2;
        } else {
            in.swiggy.android.activities.o oVar = this.v;
            if (oVar == null || (iterable = (List) oVar.invoke()) == null) {
                iterable = EmptyList.f87280a;
            }
            if (iterable != null) {
                Iterator it = iterable.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        str = str4;
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        str = str4;
                        if (Intrinsics.e(((BottomBarInfo) next).getCta().getLink(), strH4)) {
                            break;
                        } else {
                            str4 = str;
                        }
                    }
                }
                BottomBarInfo bottomBarInfo2 = (BottomBarInfo) next;
                if (bottomBarInfo2 != null) {
                    title = bottomBarInfo2.getTitle();
                }
                if (kotlin.text.x.x(strH4, "swiggy://", false)) {
                    strT = kotlin.text.x.t(strH4, "swiggy://", "https://www.swiggy.com/", false);
                } else if (kotlin.text.x.x(strH4, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                    strT = kotlin.text.x.t(strH4, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
                } else if (kotlin.text.x.x(strH4, "toing://", false)) {
                    strT = kotlin.text.x.t(strH4, "toing://", "https://www.swiggy.com/", false);
                } else if (kotlin.text.x.x(strH4, "instamart://", false)) {
                    strT = kotlin.text.x.t(strH4, "instamart://", "https://www.swiggy.com/", false);
                } else {
                    strT = strH4;
                }
                httpUrlV = com.airbnb.lottie.compose.a.v(strT, HttpUrl.INSTANCE);
                if (!kotlin.text.x.x(strH4, "swiggy://", false) || kotlin.text.x.x(strH4, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false) || kotlin.text.x.x(strH4, "instamart://", false) || kotlin.text.x.x(strH4, "swiggydiners://", false) || kotlin.text.x.x(strH4, "toing://", false)) {
                    try {
                        length = strH4.length();
                        iQ = StringsKt.Q(strH4, ':', 0, 6);
                        i2 = iQ + 2;
                        if (length > i2) {
                            cCharAt = strH4.charAt(iQ + 1);
                            char c3 = IOUtils.DIR_SEPARATOR_UNIX;
                            if (cCharAt == '/' || strH4.charAt(i2) != '/') {
                                strSubstring = "";
                            } else {
                                int i7 = iQ + 3;
                                int i8 = i7;
                                while (i8 < length) {
                                    char cCharAt4 = strH4.charAt(i8);
                                    if (cCharAt4 == '#' || cCharAt4 == c3 || cCharAt4 == '?' || cCharAt4 == '\\') {
                                        break;
                                    }
                                    i8++;
                                    c3 = IOUtils.DIR_SEPARATOR_UNIX;
                                }
                                strSubstring = strH4.substring(i7, i8);
                            }
                        } else {
                            strSubstring = "";
                        }
                    } catch (Exception unused2) {
                    }
                } else if (httpUrlV == null || (strSubstring = httpUrlV.getHost()) == null) {
                    strSubstring = "";
                }
                if (httpUrlV != null) {
                    httpUrlV.query();
                }
                if (httpUrlV != null || (listPathSegments = httpUrlV.pathSegments()) == null) {
                    kotlin.collections.a0.l(RemoteSettings.FORWARD_SLASH_STRING);
                } else {
                    new ArrayList(listPathSegments);
                }
                if (httpUrlV != null) {
                    httpUrlV.encodedPath();
                }
                str2 = title;
            } else {
                str = str4;
            }
            title = null;
            if (kotlin.text.x.x(strH4, "swiggy://", false)) {
                strT = kotlin.text.x.t(strH4, "swiggy://", "https://www.swiggy.com/", false);
            } else if (kotlin.text.x.x(strH4, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, false)) {
                strT = kotlin.text.x.t(strH4, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_PATH, DinersLinkResolver.SWIGGY_DINEOUT_LEGACY_APP_URL, false);
            } else if (kotlin.text.x.x(strH4, "toing://", false)) {
                strT = kotlin.text.x.t(strH4, "toing://", "https://www.swiggy.com/", false);
            } else if (kotlin.text.x.x(strH4, "instamart://", false)) {
                strT = kotlin.text.x.t(strH4, "instamart://", "https://www.swiggy.com/", false);
            } else {
                strT = strH4;
            }
            httpUrlV = com.airbnb.lottie.compose.a.v(strT, HttpUrl.INSTANCE);
            if (kotlin.text.x.x(strH4, "swiggy://", false)) {
                length = strH4.length();
                iQ = StringsKt.Q(strH4, ':', 0, 6);
                i2 = iQ + 2;
                if (length > i2) {
                    cCharAt = strH4.charAt(iQ + 1);
                    char c4 = IOUtils.DIR_SEPARATOR_UNIX;
                    if (cCharAt == '/') {
                        strSubstring = "";
                    } else {
                        strSubstring = "";
                    }
                } else {
                    strSubstring = "";
                }
            } else {
                length = strH4.length();
                iQ = StringsKt.Q(strH4, ':', 0, 6);
                i2 = iQ + 2;
                if (length > i2) {
                    cCharAt = strH4.charAt(iQ + 1);
                    char c5 = IOUtils.DIR_SEPARATOR_UNIX;
                    if (cCharAt == '/') {
                        strSubstring = "";
                    } else {
                        strSubstring = "";
                    }
                } else {
                    strSubstring = "";
                }
            }
            if (httpUrlV != null) {
                httpUrlV.query();
            }
            if (httpUrlV != null) {
                kotlin.collections.a0.l(RemoteSettings.FORWARD_SLASH_STRING);
            } else {
                kotlin.collections.a0.l(RemoteSettings.FORWARD_SLASH_STRING);
            }
            if (httpUrlV != null) {
                httpUrlV.encodedPath();
            }
            str2 = title;
        }
        String strConcat = (title2 == null || title2.length() == 0) ? "unknown-".concat(strSubstring) : defpackage.w.m(title2, "-", strSubstring);
        ObservableBoolean observableBoolean3 = this.s;
        if (zT) {
            String str5 = ((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) d5().get())).b;
            boolean zD = com.facebook.appevents.cloudbridge.c.D(str5);
            boolean z10 = com.facebook.appevents.cloudbridge.c.C(str5) && (com.facebook.appevents.cloudbridge.c.C(h4()) || h4().equals(""));
            if ((zD || z10) && observableBoolean3.b) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        if (K5() && z) {
            z5(strSubstring);
            in.swiggy.android.discovery.pageviewmodels.r.b(this);
        }
        if (K5()) {
            in.swiggy.android.feature.groupcart.c cVarP4 = P4();
            boolean z11 = cVarP4 != null && cVarP4.c();
            if (v5().k2.b || v5().K.b) {
                z5 = true;
            } else {
                dagger.a aVar5 = this.G4;
                if (aVar5 == null) {
                    Intrinsics.l("cartServiceProvider");
                    throw null;
                }
                List<MroCartEntry> activeCartEntries = ((ICartServiceProvider) aVar5.get()).getActiveCartEntries();
                if (!(activeCartEntries instanceof Collection) || !activeCartEntries.isEmpty()) {
                    Iterator<T> it2 = activeCartEntries.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (!((MroCartEntry) it2.next()).getCart().isEmpty()) {
                                z5 = true;
                            }
                        }
                    }
                }
                z5 = false;
            }
            boolean zQ = ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) h5().get())).q();
            if (z11 || z5 || zQ) {
                z3 = false;
            } else {
                z3 = true;
            }
        } else {
            z3 = true;
        }
        in.swiggy.android.overlays.trackCrouton.e eVarU5 = u5();
        boolean z12 = zT && N5() && observableBoolean3.b && z3;
        boolean z13 = z2 && z3;
        boolean z14 = z2 && z3;
        String str6 = str;
        eVarU5.n(new in.swiggy.android.overlays.trackCrouton.f(z12, z13, z14, strConcat, zT, observableBoolean3.b, false, false, !z3, N5()));
        if (zT && N5() && observableBoolean3.b) {
            u5().b().f();
        } else {
            u5().b().d();
        }
        String str7 = ((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) d5().get())).b;
        if (str7 == null) {
            str7 = "";
        }
        if (StringsKt.K(str7, "swiggy://home", false)) {
            in.swiggy.android.overlays.trackCrouton.analytics.a aVar6 = u5().f61471c;
            aVar6.getClass();
            aVar6.f61454a = "ux4-home-page";
        } else if (M5()) {
            in.swiggy.android.overlays.trackCrouton.analytics.a aVar7 = u5().f61471c;
            aVar7.getClass();
            aVar7.f61454a = "food-page";
        }
        if (!K5()) {
            z5(strSubstring);
        }
        boolean z15 = zT && z8 && N5() && z9 && !u5().g();
        boolean z16 = u5().f61478j.getValue() instanceof in.swiggy.android.overlays.k;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isLoggedIn", ((in.swiggy.android.repositories.saveablecontexts.f) b5()).T());
            jSONObject.put("showCrouton", observableBoolean.b);
            jSONObject.put("showFeedBack", observableBoolean2.b);
            jSONObject.put("showOverlaysTrack", z16);
            if (str2 != null) {
                jSONObject.put("selectedTabTitle", str2);
            }
            jSONObject.put("selectedTab", strSubstring);
            dagger.a aVar8 = this.N;
            if (aVar8 == null) {
                Intrinsics.l("mHudDebugTracking");
                throw null;
            }
            ((in.swiggy.android.utils.croutons.a) aVar8.get()).a(JSONObjectInstrumentation.toString(jSONObject), ViewModelKt.getViewModelScope(this));
            Z5(0);
            this.Z3.postValue(Boolean.valueOf(z15));
            if (!z15) {
                OverlayType overlayType = OverlayType.FEEDBACK_OVERLAY;
                overlayType.getClass();
                if (g5().e()) {
                    z4 = false;
                    g5().a(new in.swiggy.android.overlay.data.g(overlayType, OverlayRemovalState.ALL_SCREENS), false);
                } else {
                    z4 = false;
                }
                this.y3.f(!observableBoolean2.b);
                this.x3.f(z4);
                y5();
                in.swiggy.android.discovery.pageviewmodels.r.b(this);
            } else if (observableBoolean2.b) {
                OverlayType overlayType2 = OverlayType.FEEDBACK_OVERLAY;
                overlayType2.getClass();
                in.swiggy.android.overlays.trackCrouton.dataSource.a aVar9 = u5().n;
                String str8 = aVar9 != null ? aVar9.f61458a : null;
                in.swiggy.android.overlays.trackCrouton.dataSource.a aVar10 = u5().n;
                boolean zE2 = Intrinsics.e(aVar10 != null ? aVar10.f61463g.getId() : null, in.swiggy.android.tejas.extensions.a.a(com.swiggy.locationplatform.shared.v1.BusinessLine.BUSINESS_LINE_FOOD.INSTANCE));
                FeedbackOrder feedbackOrder = ((in.swiggy.android.launchApi.consumers.b) M4().get()).B;
                String str9 = feedbackOrder != null ? feedbackOrder.mOrderId : null;
                FeedbackLaunchItem feedbackLaunchItem = ((in.swiggy.android.launchApi.consumers.b) M4().get()).z;
                Long lValueOf = feedbackLaunchItem != null ? Long.valueOf(feedbackLaunchItem.getOrderJobId()) : null;
                in.swiggy.android.tejas.feature.launch.model.consumable.a aVar11 = ((in.swiggy.android.launchApi.consumers.b) M4().get()).A;
                String orderId = aVar11 != null ? aVar11.getOrderId() : null;
                StringBuilder sbW = defpackage.w.w("orderId  = ", str8, ", foodFeedbackOrderId = ", str9, ",dashTrackableOrderId = ");
                sbW.append(lValueOf);
                sbW.append("dashTrackableOrderIdV2 = ");
                sbW.append(orderId);
                String string = sbW.toString();
                if (g5().e()) {
                    in.swiggy.android.overlay.handler.b bVarG5 = g5();
                    int iC = g5().c(overlayType2);
                    if (!w4().e() || zE2) {
                        g5();
                        g5();
                        i3 = 1;
                        listJ = kotlin.collections.a0.j(0, 1);
                    } else {
                        g5();
                        listJ = kotlin.collections.z.c(0);
                        i3 = 1;
                    }
                    bVarG5.a(new in.swiggy.android.overlay.data.c(new in.swiggy.android.overlay.data.b(iC, listJ, overlayType2, (Function0) new in.swiggy.android.discovery.pageviewmodels.q(this, i3), (Function0) new in.swiggy.android.discovery.pageviewmodels.q(this, 2), true, string, zE2)), false);
                } else {
                    d6();
                }
            }
            if (z) {
                if (K5()) {
                    T4().f4(((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) d5().get())).b, h4());
                } else {
                    D5();
                }
            }
            if (StringsKt.K(str6, "swiggy://home", false) && s5().f68337i) {
                s5().f68334f.f(true);
            } else {
                s5().f68334f.f(false);
            }
            R4().a(in.swiggy.android.mvvm.home.q0.f57603a);
        } catch (JSONException e2) {
            in.swiggy.android.commons.utils.w.l("HomeActivityViewModel", e2);
        }
    }

    public final in.swiggy.android.commons.utils.contextservice.c D4() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.P4;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("contextService");
        throw null;
    }

    public final void D5() {
        i4();
        v4().b();
        if (K5()) {
            C5(true);
        } else {
            in.swiggy.android.discovery.pageviewmodels.r.b(this);
            T4().f4(((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) d5().get())).b, h4());
        }
    }

    public final ObservableInt E4() {
        return this.N3;
    }

    public final void E5() {
        u1 u1Var = this.s2;
        if (u1Var != null) {
            u1Var.e(null);
        }
        if (((in.swiggy.android.repositories.saveablecontexts.f) b5()).T()) {
            this.s2 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), in.swiggy.android.commons.utils.f.b().R0(), null, new HomeActivityViewModel$initOverlaysApiPolling$1(this, null), 2);
        }
    }

    public final ObservableBoolean F4() {
        return this.B3;
    }

    public final void F5(boolean z, in.swiggy.android.payment.utility.placeorder.f fVar) {
        fVar.getClass();
        in.swiggy.android.payment.services.eligibility.f fVar2 = (in.swiggy.android.payment.services.eligibility.f) J4().get();
        in.swiggy.android.payment.utility.eligibility.a aVar = new in.swiggy.android.payment.utility.eligibility.a(z);
        n nVar = new n(this);
        fVar2.getClass();
        Iterator it = fVar2.f61770d.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.payment.services.eligibility.d) it.next()).c(fVar2.b, aVar, nVar);
        }
    }

    public final in.swiggy.android.differentialapps.b G4() {
        in.swiggy.android.differentialapps.b bVar = this.r3;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("differentialAppExperienceProvider");
        throw null;
    }

    public final void G5(in.swiggy.android.payment.utility.placeorder.f fVar) {
        if (fVar != null) {
            io.reactivex.processors.c cVar = ((in.swiggy.android.repositories.saveablecontexts.f) b5()).O;
            final in.swiggy.android.dls.span.d dVar = new in.swiggy.android.dls.span.d(25, this, fVar);
            final int i2 = 0;
            io.reactivex.functions.b bVar = new io.reactivex.functions.b() { // from class: in.swiggy.android.mvvm.home.viewmodel.d
                @Override // io.reactivex.functions.b
                public final void accept(Object obj) {
                    int i3 = i2;
                    Function1 function1 = dVar;
                    switch (i3) {
                        case 0:
                            ((in.swiggy.android.dls.span.d) function1).invoke(obj);
                            break;
                        default:
                            ((in.swiggy.android.menupage.viewmodel.q) function1).invoke(obj);
                            break;
                    }
                }
            };
            final in.swiggy.android.menupage.viewmodel.q qVar = new in.swiggy.android.menupage.viewmodel.q(9);
            final int i3 = 1;
            this.V3.b(cVar.l(bVar, new io.reactivex.functions.b() { // from class: in.swiggy.android.mvvm.home.viewmodel.d
                @Override // io.reactivex.functions.b
                public final void accept(Object obj) {
                    int i4 = i3;
                    Function1 function1 = qVar;
                    switch (i4) {
                        case 0:
                            ((in.swiggy.android.dls.span.d) function1).invoke(obj);
                            break;
                        default:
                            ((in.swiggy.android.menupage.viewmodel.q) function1).invoke(obj);
                            break;
                    }
                }
            }));
            if (((in.swiggy.android.repositories.saveablecontexts.f) b5()).T()) {
                H5(((in.swiggy.android.repositories.saveablecontexts.f) b5()).H, fVar);
                ((in.swiggy.android.repositories.saveablecontexts.f) b5()).H = false;
            }
        }
    }

    public final ObservableInt H4() {
        return this.O3;
    }

    public final void H5(boolean z, in.swiggy.android.payment.utility.placeorder.f fVar) {
        boolean zContains = Z4().contains("payment_config");
        c cVar = this.w5;
        AtomicReference atomicReference = this.v5;
        if (zContains) {
            atomicReference.set(null);
            Z4().unregisterOnSharedPreferenceChangeListener(cVar);
            F5(z, fVar);
        } else {
            atomicReference.set(new k(z, fVar));
            Z4().registerOnSharedPreferenceChangeListener(cVar);
            Y5();
        }
    }

    public final ObservableInt I4() {
        return this.S3;
    }

    public final u1 I5(boolean z, in.swiggy.android.payment.utility.placeorder.f fVar, Function1 function1) {
        kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(this);
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        return kotlinx.coroutines.n.w(viewModelScope, kotlinx.coroutines.scheduling.d.f88225a, null, new HomeActivityViewModel$initiateSequentialSdks$1(z, this, fVar, function1, null), 2);
    }

    public final dagger.a J4() {
        dagger.a aVar = this.J2;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eligibilityService");
        throw null;
    }

    public final boolean J5() {
        in.swiggy.android.feature.groupcart.c cVarP4;
        in.swiggy.dls.componentkit.basecrouton.ui.c cVar = (in.swiggy.dls.componentkit.basecrouton.ui.c) v5().x1.getValue();
        cVar.getClass();
        if (!(cVar instanceof in.swiggy.dls.componentkit.basecrouton.ui.b)) {
            in.swiggy.dls.componentkit.basecrouton.ui.c cVar2 = (in.swiggy.dls.componentkit.basecrouton.ui.c) v5().A1.getValue();
            cVar2.getClass();
            if (!(cVar2 instanceof in.swiggy.dls.componentkit.basecrouton.ui.b)) {
                in.swiggy.dls.componentkit.basecrouton.ui.c cVar3 = (in.swiggy.dls.componentkit.basecrouton.ui.c) i5().w.getValue();
                cVar3.getClass();
                if (!(cVar3 instanceof in.swiggy.dls.componentkit.basecrouton.ui.b) && !i5().i()) {
                    in.swiggy.dls.componentkit.basecrouton.ui.c cVar4 = (in.swiggy.dls.componentkit.basecrouton.ui.c) r4().n.getValue();
                    cVar4.getClass();
                    if (!(cVar4 instanceof in.swiggy.dls.componentkit.basecrouton.ui.b) && (((Boolean) this.D3.getF87262a()).booleanValue() || (cVarP4 = P4()) == null || !cVarP4.c())) {
                        in.swiggy.dls.componentkit.basecrouton.ui.c cVar5 = (in.swiggy.dls.componentkit.basecrouton.ui.c) this.n3.getValue();
                        cVar5.getClass();
                        if (!(cVar5 instanceof in.swiggy.dls.componentkit.basecrouton.ui.b)) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }

    @Override // in.swiggy.android.crosspollination.feature.bottommediasheet.c
    public final in.swiggy.android.crosspollination.feature.bottommediasheet.datamodel.a K0() {
        return (in.swiggy.android.crosspollination.feature.bottommediasheet.datamodel.a) this.C2.b;
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void K3(int i2, int i3, Intent intent) {
        int i4 = LoginLimitErrorActivity.J;
        in.swiggy.android.feature.egregiouscart.d.N();
        if (i2 == 23 && i3 == 0 && intent != null) {
            in.swiggy.android.feature.egregiouscart.d.P();
            if (intent.hasExtra("navigateToAccount")) {
                in.swiggy.android.feature.egregiouscart.d.P();
                if (intent.getBooleanExtra("navigateToAccount", false)) {
                    R4().a(j0.f57585a);
                }
            }
        }
        if (i3 == -1 && i2 == 307) {
            String stringExtra = intent != null ? intent.getStringExtra("trackOrderJson") : null;
            Order orderX = (stringExtra == null || !com.bumptech.glide.d.e0(stringExtra)) ? null : in.swiggy.android.widget.rxcards.viewmodels.rdg.h.x(stringExtra);
            if (orderX != null) {
                R4().a(new in.swiggy.android.mvvm.home.b0(orderX));
            }
        }
        if (i3 == -1 && i2 == 22) {
            if (intent == null || "true".equals(intent.getStringExtra("shouldRefresh"))) {
                this.u3.f(false);
            }
            if ((intent != null ? intent.getStringExtra("rating") : null) != null) {
                dagger.a aVar = this.A1;
                if (aVar == null) {
                    Intrinsics.l("ratingLessThanFourUtility");
                    throw null;
                }
                ((in.swiggy.android.ratingkit.a) aVar.get()).a(intent);
                dagger.a aVar2 = this.C1;
                if (aVar2 == null) {
                    Intrinsics.l("ratingLauncherUtility");
                    throw null;
                }
                in.swiggy.android.ratingkit.interfaces.a aVar3 = (in.swiggy.android.ratingkit.interfaces.a) aVar2.get();
                String stringExtra2 = intent.getStringExtra("rating");
                if (stringExtra2 == null) {
                    stringExtra2 = "";
                }
                ((in.swiggy.android.feature.rating.b) aVar3).e(stringExtra2);
                R4().a(new in.swiggy.android.mvvm.home.d(intent.getStringExtra("rating")));
            }
            if ((intent != null ? intent.getStringExtra("ratingDE") : null) != null) {
                dagger.a aVar4 = this.C1;
                if (aVar4 == null) {
                    Intrinsics.l("ratingLauncherUtility");
                    throw null;
                }
                in.swiggy.android.ratingkit.interfaces.a aVar5 = (in.swiggy.android.ratingkit.interfaces.a) aVar4.get();
                String stringExtra3 = intent.getStringExtra("ratingDE");
                ((in.swiggy.android.feature.rating.b) aVar5).d(stringExtra3 != null ? stringExtra3 : "");
            }
        }
        if (i3 == -1 && i2 == 1201) {
            String stringExtra4 = intent != null ? intent.getStringExtra("movetoAccount") : null;
            if (stringExtra4 == null || !stringExtra4.equalsIgnoreCase("true")) {
                return;
            }
            R4().a(in.swiggy.android.mvvm.home.q.f57602a);
        }
    }

    public final in.swiggy.android.analytics.gtm.b K4() {
        in.swiggy.android.analytics.gtm.b bVar = this.P;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("exploreDataProvider");
        throw null;
    }

    public final boolean K5() {
        return ((Boolean) this.E4.getF87262a()).booleanValue();
    }

    public final IFeatureFlags L4() {
        IFeatureFlags iFeatureFlags = this.X4;
        if (iFeatureFlags != null) {
            return iFeatureFlags;
        }
        Intrinsics.l("featureFlags");
        throw null;
    }

    public final boolean L5() {
        in.swiggy.android.feature.groupcart.c cVarP4;
        if (!O5() && !u5().g() && (((cVarP4 = P4()) == null || !cVarP4.c()) && !this.C3.b && this.B3.b && !i5().j() && !v5().k2.b)) {
            in.swiggy.dls.componentkit.basecrouton.ui.c cVar = (in.swiggy.dls.componentkit.basecrouton.ui.c) r4().n.getValue();
            cVar.getClass();
            if (!(cVar instanceof in.swiggy.dls.componentkit.basecrouton.ui.b) && !this.D4) {
                return false;
            }
        }
        return true;
    }

    public final dagger.a M4() {
        dagger.a aVar = this.n2;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("feedbackViewModel");
        throw null;
    }

    public final boolean M5() {
        String str = ((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) d5().get())).b;
        String strH4 = h4();
        if (!com.facebook.appevents.cloudbridge.c.C(str)) {
            return false;
        }
        if (StringsKt.T(strH4)) {
            return true;
        }
        return com.facebook.appevents.cloudbridge.c.C(strH4);
    }

    public final in.swiggy.android.discovery.utils.cache.f N4() {
        in.swiggy.android.discovery.utils.cache.f fVar = this.W;
        if (fVar != null) {
            return fVar;
        }
        Intrinsics.l("foodDiscoveryCacheUtils");
        throw null;
    }

    public final boolean N5() {
        boolean zC;
        String str = ((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) d5().get())).b;
        if (str != null) {
            if (!StringsKt.K(str, "swiggy://home", false)) {
                String strH4 = h4();
                if (com.facebook.appevents.cloudbridge.c.C(str)) {
                    zC = StringsKt.T(strH4) ? true : com.facebook.appevents.cloudbridge.c.C(strH4);
                } else {
                    zC = false;
                }
                if (zC) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // in.swiggy.android.crosspollination.feature.bottommediasheet.c
    public final in.swiggy.android.crosspollination.feature.bottommediasheet.datamodel.a O(in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.a aVar) {
        aVar.getClass();
        return ((in.swiggy.android.crosspollination.feature.bottommediasheet.e) this.u5.getF87262a()).a(aVar);
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void O3() {
        u5().b().d();
        u1 u1Var = this.r2;
        if (u1Var != null) {
            u1Var.e(null);
        }
    }

    public final in.swiggy.android.feature.dbbpopup.view.viewmodel.f O4() {
        return this.b4;
    }

    public final boolean O5() {
        in.swiggy.dls.componentkit.basecrouton.ui.c cVar = (in.swiggy.dls.componentkit.basecrouton.ui.c) this.n3.getValue();
        cVar.getClass();
        if (cVar instanceof in.swiggy.dls.componentkit.basecrouton.ui.b) {
            return true;
        }
        return this.x3.b && this.v3.b && this.H3.b;
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void P3() {
        i4();
        v4().b();
        ((in.swiggy.android.launchApi.consumers.b) M4().get()).e("SWIGGY_HOMEPAGE", "ux4-home-page");
        R4().a(new in.swiggy.android.mvvm.home.o0());
        if (!f1.f57570f && ((in.swiggy.android.repositories.saveablecontexts.f) b5()).T()) {
            if (((Boolean) this.q5.getF87262a()).booleanValue()) {
                B4();
                in.swiggy.android.feature.chatbubble.v2.manager.b.b(null);
            } else {
                R4().a(s0.f57607a);
            }
        }
        if (Z4().getBoolean("fire_launch_api_after_order_placed", false)) {
            E5();
            A5();
        }
        u1 u1Var = this.r2;
        if (u1Var == null || !u1Var.a()) {
            A5();
        }
        if (Z4().getBoolean("sendWidgetImpressionEvent", false)) {
            if (this.C == null) {
                Intrinsics.l("widgetUpdateHelper");
                throw null;
            }
            Object obj = a5().get();
            obj.getClass();
            in.swiggy.android.widget.grid.meals.view.di.a.I((in.swiggy.android.analytics.interfaces.a) obj);
            Z4().edit().remove("sendWidgetImpressionEvent").apply();
        }
        u5().b().f();
        kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(this);
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        kotlinx.coroutines.n.w(viewModelScope, kotlinx.coroutines.scheduling.d.f88225a, null, new HomeActivityViewModel$handleCustomFlowCart$1(this, null), 2);
    }

    public final in.swiggy.android.feature.groupcart.c P4() {
        return (in.swiggy.android.feature.groupcart.c) this.i3.getF87262a();
    }

    public final void P5() {
        String strValueOf;
        if (((in.swiggy.android.commons.utils.contextservice.b) D4()).H()) {
            FeedbackOrder feedbackOrder = ((in.swiggy.android.launchApi.consumers.b) M4().get()).B;
            FeedbackLaunchItem feedbackLaunchItem = ((in.swiggy.android.launchApi.consumers.b) M4().get()).z;
            if (feedbackLaunchItem != null) {
                R4().a(new in.swiggy.android.mvvm.home.s(((in.swiggy.android.launchApi.consumers.b) M4().get()).z, 0));
                strValueOf = String.valueOf(feedbackLaunchItem.getOrderJobId());
            } else if (feedbackOrder != null) {
                R4().a(new in.swiggy.android.mvvm.home.y(feedbackOrder, 0));
                strValueOf = feedbackOrder.mOrderId;
            } else {
                strValueOf = "";
            }
            this.u3.f(false);
            Object obj = M4().get();
            obj.getClass();
            in.swiggy.android.launchApi.consumers.b.g((in.swiggy.android.launchApi.consumers.b) obj, false, 2);
            in.swiggy.android.analytics.gtm.c cVarT = ((in.swiggy.android.analytics.interfaces.a) a5().get()).t("restaurant-listing", "click-rating-scale", strValueOf, (int) this.G3.b);
            cVarT.getClass();
            ((in.swiggy.android.analytics.interfaces.a) a5().get()).d(cVarT);
        }
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void Q3() {
        R4().a(new in.swiggy.android.mvvm.home.p(false));
        ((f1) this.o5.getF87262a()).b();
    }

    public final in.swiggy.android.feature.header.e Q4() {
        dagger.a aVar = this.I;
        if (aVar == null) {
            Intrinsics.l("_headerWidgetUseCase");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        return (in.swiggy.android.feature.header.e) obj;
    }

    public final void Q5() {
        u1 u1Var = this.x;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.x = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new HomeActivityViewModel$listenForCroutonsAndToggleDivider$1(this, null), 3);
    }

    public final d1 R4() {
        return (d1) this.u4.getF87262a();
    }

    public final void R5() {
        u1 u1Var = this.w;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.w = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new HomeActivityViewModel$listenForTrackCroutonVisibilityAndToggleBottomBarShadow$1(this, null), 3);
    }

    public final in.swiggy.android.mndutils.f S4() {
        in.swiggy.android.mndutils.f fVar = this.U4;
        if (fVar != null) {
            return fVar;
        }
        Intrinsics.l("homeDiscoveryCacheUtils");
        throw null;
    }

    public final void S5(String str, LinkedHashMap linkedHashMap) {
        HashMap map = new HashMap();
        if (linkedHashMap != null) {
            map.putAll(linkedHashMap);
        }
        if (str.equals("web")) {
            e5().a("web-payments-confirm-order-api-call-for-app-suspended-case", map);
        } else if (str.equals("native")) {
            e5().a("confirm-order-api-call-for-app-suspended-case", map);
        }
    }

    public final c0 T4() {
        return (c0) this.m5.getF87262a();
    }

    public final void T5(String str) {
        in.swiggy.android.analytics.gtm.c cVarT = ((in.swiggy.android.analytics.interfaces.a) a5().get()).t("notification", str, "", 9999);
        cVarT.getClass();
        ((in.swiggy.android.analytics.interfaces.a) a5().get()).d(cVarT);
    }

    public final in.swiggy.android.discovery.helpers.a U4() {
        return (in.swiggy.android.discovery.helpers.a) this.n5.getF87262a();
    }

    public final void U5() {
        if (V4().f68041c) {
            synchronized (this) {
                if (V4().f68041c) {
                    V4().f68041c = false;
                    kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), in.swiggy.android.commons.utils.f.c().plus(in.swiggy.android.commons.utils.f.b().getDefault()), null, new HomeActivityViewModel$postLauncherGenericEvents$lambda$0$$inlined$defaultScope$1(this, null), 2);
                }
            }
        }
    }

    public final in.swiggy.android.utils.launcher.a V4() {
        in.swiggy.android.utils.launcher.a aVar = this.k2;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("launcherSession");
        throw null;
    }

    public final void V5(long j2) {
        ((in.swiggy.android.analytics.interfaces.a) a5().get()).k(new in.swiggy.android.analytics.attribution.b((String) null, (String) null, String.valueOf(j2), "push_notification", (in.swiggy.android.analytics.attribution.a) null, 32));
    }

    public final in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a W4() {
        in.swiggy.android.swiggylocation.utils.eventmanager.interfaces.a aVar = this.c5;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("locationEventManager");
        throw null;
    }

    public final void W5(boolean z) {
        FeedbackOrder feedbackOrder = ((in.swiggy.android.launchApi.consumers.b) M4().get()).B;
        ObservableBoolean observableBoolean = this.v3;
        if (feedbackOrder != null) {
            observableBoolean.f(false);
            ((in.swiggy.android.launchApi.consumers.b) M4().get()).h(z);
        } else {
            this.u3.f(false);
            observableBoolean.f(false);
            Object obj = M4().get();
            obj.getClass();
            in.swiggy.android.launchApi.consumers.b.g((in.swiggy.android.launchApi.consumers.b) obj, z, 1);
        }
        ((in.swiggy.android.launchApi.consumers.b) M4().get()).v = null;
    }

    public final dagger.a X4() {
        dagger.a aVar = this.Q4;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mLocationContext");
        throw null;
    }

    public final void X5() {
        this.E5 = false;
        this.p4.setValue(Boolean.FALSE);
        this.r4.f(false);
        u5().l(false);
        i5().o.f(false);
        T4().g4();
    }

    public final dagger.a Y4() {
        dagger.a aVar = this.B;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mRestaurantsContext");
        throw null;
    }

    public final void Y5() {
        k kVar;
        if (((in.swiggy.android.repositories.saveablecontexts.f) b5()).T() && Z4().contains("payment_config") && (kVar = (k) this.v5.getAndSet(null)) != null) {
            Z4().unregisterOnSharedPreferenceChangeListener(this.w5);
            F5(kVar.b(), kVar.a());
        }
    }

    public final SharedPreferences Z4() {
        SharedPreferences sharedPreferences = this.L4;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.l("mSharedPreferences");
        throw null;
    }

    public final void Z5(int i2) {
        in.swiggy.android.feature.groupcart.c cVarP4;
        boolean z = i2 == 0 && !Z4().getBoolean("app_update_cancelled", false) && N5() && this.q && !u5().g() && ((cVarP4 = P4()) == null || !cVarP4.c());
        this.Z3.postValue(Boolean.valueOf(z));
        ObservableBoolean observableBoolean = this.C3;
        if (!z) {
            if (observableBoolean.b) {
                this.z3.f(true ^ this.q);
                if (g5().e()) {
                    g5().a(new in.swiggy.android.overlay.data.g(OverlayType.IN_APP_UPDATE_CROUTON_OVERLAY, OverlayRemovalState.ALL_SCREENS), false);
                }
                this.C3.f(false);
                return;
            }
            return;
        }
        if (observableBoolean.b) {
            return;
        }
        observableBoolean.f(true);
        if (observableBoolean.b) {
            in.swiggy.android.analytics.interfaces.a aVar = (in.swiggy.android.analytics.interfaces.a) a5().get();
            z4();
            in.swiggy.android.analytics.gtm.c cVarT = aVar.t("ux4-home-page", "impression-in-app-update-available", String.valueOf(1895), 9999);
            cVarT.getClass();
            ((in.swiggy.android.analytics.interfaces.a) a5().get()).a(cVarT);
        }
    }

    public final dagger.a a5() {
        dagger.a aVar = this.M;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mSwiggyEventHandler");
        throw null;
    }

    public final void a6(in.swiggy.android.payment.utility.placeorder.f fVar) {
        kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(this);
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        kotlinx.coroutines.n.w(viewModelScope, kotlinx.coroutines.scheduling.d.f88225a, null, new HomeActivityViewModel$setPlaceOrderUtility$1(this, fVar, null), 2);
    }

    public final void b4(boolean z) {
        int i2;
        String strH4 = h4();
        if (StringsKt.T(strH4) && (strH4 = ((in.swiggy.android.discovery.dynamicbottombar.b) ((in.swiggy.android.deeplink.interfaces.a) d5().get())).b) == null) {
            strH4 = "";
        }
        in.swiggy.android.deeplink.interfaces.b bVar = this.g5;
        if (bVar == null) {
            Intrinsics.l("deeplinkPreProcessor");
            throw null;
        }
        in.swiggy.android.commons.utils.imageutil.BusinessLine businessLineO = com.bumptech.glide.e.O(bVar, strH4);
        if (businessLineO == in.swiggy.android.commons.utils.imageutil.BusinessLine.Dineout || businessLineO == in.swiggy.android.commons.utils.imageutil.BusinessLine.Events) {
            i2 = in.swiggy.android.commonsui.ui.f.transparent;
        } else {
            i2 = z ? in.swiggy.android.commonsui.ui.f.white40 : in.swiggy.android.commonsui.ui.f.blackGrape10;
        }
        ((ObservableField) this.P3.getF87262a()).f(Integer.valueOf(k5().a(i2)));
    }

    public final in.swiggy.android.repositories.interfaces.a b5() {
        in.swiggy.android.repositories.interfaces.a aVar = this.R4;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mUser");
        throw null;
    }

    public final void b6() {
        this.s.f(true);
        B4();
        in.swiggy.android.feature.chatbubble.v2.manager.b.f47913k = true;
        in.swiggy.koordinates.core.e eVar = ((in.swiggy.koordinates.compass.core.dataModels.j) ((in.swiggy.koordinates.compass.impl.c) ((in.swiggy.koordinates.compass.core.b) X4().get())).f85010f.getValue()).f84864a;
        eVar.getClass();
        if (eVar.f85061a == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && eVar.b == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            B5(com.facebook.internal.x.X(Z4()).f84864a, SkeletonTrigger.APP_STARTUP);
        } else {
            B5(eVar, SkeletonTrigger.APP_STARTUP);
        }
        R4().a(new in.swiggy.android.mvvm.home.p(false));
    }

    public final void c4(in.swiggy.android.payment.utility.placeorder.f fVar) {
        w wVar;
        fVar.getClass();
        in.swiggy.android.repositories.interfaces.b bVar = this.N4;
        if (bVar == null) {
            Intrinsics.l("xpExperimentContext");
            throw null;
        }
        if ("true".equals(((in.swiggy.android.repositories.saveablecontexts.h) bVar).b("web_payment_interface", "true")) && Z4().contains("payment_pending")) {
            String string = Z4().getString("payment_pending", "");
            if (string == null || string.length() == 0) {
                wVar = this;
            } else {
                Object objA = kotlin.jvm.internal.m.t().a(string, PaymentPendingRequestPayload.class);
                objA.getClass();
                PaymentPendingRequestPayload paymentPendingRequestPayload = (PaymentPendingRequestPayload) objA;
                String strM = defpackage.w.m(paymentPendingRequestPayload.getF65901d().getB(), RemoteSettings.FORWARD_SLASH_STRING, paymentPendingRequestPayload.getF65901d().getF65904c());
                dagger.a aVar = this.U1;
                if (aVar == null) {
                    Intrinsics.l("defaultHeaders");
                    throw null;
                }
                Object obj = aVar.get();
                obj.getClass();
                HashMap mapA = in.swiggy.android.swiggylynx.headers.b.a((in.swiggy.android.swiggylynx.headers.b) obj, this.f57860f.c(), null, null, 6);
                mapA.putAll(paymentPendingRequestPayload.getF65901d().getF65905d());
                wVar = this;
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new HomeActivityViewModel$checkAndCallConfirmOrderForUPIFlow$1(wVar, strM, mapA, paymentPendingRequestPayload, null), 3);
            }
            if (wVar.Z4().contains("payment_pending")) {
                wVar.Z4().edit().remove("payment_pending").apply();
                return;
            }
            return;
        }
        in.swiggy.android.repositories.interfaces.b bVar2 = this.N4;
        if (bVar2 == null) {
            Intrinsics.l("xpExperimentContext");
            throw null;
        }
        if ("true".equals(((in.swiggy.android.repositories.saveablecontexts.h) bVar2).b("web_payment_interface", "true"))) {
            return;
        }
        dagger.a aVar2 = this.c1;
        if (aVar2 == null) {
            Intrinsics.l("lynxSharedPreferences");
            throw null;
        }
        if (((SharedPreferences) aVar2.get()).contains("upi_payment_vpa_flow_started_time_v2")) {
            int iS = com.facebook.appevents.j.S(5, Z4().getString("upi_vpa_payment_call_confirm_order_fallback_time", String.valueOf(5)));
            dagger.a aVar3 = this.c1;
            if (aVar3 == null) {
                Intrinsics.l("lynxSharedPreferences");
                throw null;
            }
            String string2 = ((SharedPreferences) aVar3.get()).getString("upi_payment_vpa_flow_started_time_v2", "0");
            if (System.currentTimeMillis() - (string2 != null ? Long.parseLong(string2) : 0L) < ((long) (iS * 60)) * 1000) {
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new HomeActivityViewModel$checkAndCallConfirmOrderForUPIFlow$2(this, null), 3);
                return;
            }
            dagger.a aVar4 = this.c1;
            if (aVar4 != null) {
                androidx.compose.ui.unit.a.s((SharedPreferences) aVar4.get(), "upi_payment_vpa_flow_started_time_v2");
            } else {
                Intrinsics.l("lynxSharedPreferences");
                throw null;
            }
        }
    }

    public final ObservableField c5() {
        return this.X3;
    }

    public final boolean c6() {
        in.swiggy.android.feature.groupcart.c cVarP4;
        in.swiggy.android.feature.dbbpopup.view.viewmodel.f fVar;
        if (in.swiggy.android.network.interceptors.v.t(Z4(), "bad_food_order_crouton_enabled", "true")) {
            boolean z = O5() || u5().g() || ((cVarP4 = P4()) != null && cVarP4.c()) || this.C3.b || !this.B3.b || v5().k2.b || this.D4 || i5().j() || i5().k() || ((fVar = this.b4) != null && fVar.a().b);
            if (this.s.b && N5() && ((in.swiggy.android.repositories.saveablecontexts.f) b5()).T() && (g5().e() || !z)) {
                return true;
            }
        }
        return false;
    }

    public final void d4() {
        kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(this);
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        kotlinx.coroutines.n.w(viewModelScope, kotlinx.coroutines.scheduling.d.f88225a, null, new HomeActivityViewModel$checkForTamper$1(this, null), 2);
    }

    public final dagger.a d5() {
        dagger.a aVar = this.W1;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("navigator");
        throw null;
    }

    public final void d6() {
        String orderId;
        Pair pair;
        String str;
        in.swiggy.android.tejas.feature.launch.model.consumable.a aVar;
        FeedbackLaunchItem feedbackLaunchItem;
        String str2 = "";
        if (this.u3.b) {
            if (((in.swiggy.android.launchApi.consumers.b) M4().get()).z == null || (feedbackLaunchItem = ((in.swiggy.android.launchApi.consumers.b) M4().get()).z) == null || (orderId = String.valueOf(feedbackLaunchItem.getOrderJobId())) == null) {
                orderId = "";
            }
            if (((in.swiggy.android.launchApi.consumers.b) M4().get()).A != null && ((aVar = ((in.swiggy.android.launchApi.consumers.b) M4().get()).A) == null || (orderId = aVar.getOrderId()) == null)) {
                orderId = "";
            }
            FeedbackOrder feedbackOrder = ((in.swiggy.android.launchApi.consumers.b) M4().get()).B;
            if ((feedbackOrder != null ? feedbackOrder.mOrderId : null) != null) {
                FeedbackOrder feedbackOrder2 = ((in.swiggy.android.launchApi.consumers.b) M4().get()).B;
                if (feedbackOrder2 != null && (str = feedbackOrder2.mOrderId) != null) {
                    str2 = str;
                }
                orderId = str2;
            }
            pair = new Pair(orderId, OverlayType.FEEDBACK_OVERLAY);
        } else {
            in.swiggy.android.overlays.trackCrouton.dataSource.a aVar2 = u5().n;
            pair = new Pair(aVar2 != null ? aVar2.f61458a : "", OverlayType.TRACK_OVERLAY);
        }
        String str3 = (String) pair.f87263a;
        OverlayType overlayType = (OverlayType) pair.b;
        dagger.a aVar3 = this.Z4;
        if (aVar3 == null) {
            Intrinsics.l("croutonAnimationHelper");
            throw null;
        }
        Object obj = aVar3.get();
        obj.getClass();
        this.y3.f(in.swiggy.android.feature.landing.viewmodel.g.a((in.swiggy.android.feature.landing.viewmodel.g) obj, true, overlayType, str3, true, false, 16));
        this.x3.f(true);
        y5();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00e9  */
    public final boolean e4() {
        boolean zEquals;
        boolean zA;
        boolean zA2;
        int iIndexOf;
        dagger.a aVar = this.o;
        if (this.s.b) {
            try {
                z4();
                in.swiggy.android.apputils.g gVar = new in.swiggy.android.apputils.g(String.valueOf(1895), Build.VERSION.RELEASE, Build.MANUFACTURER, Build.MODEL);
                String strB = ((in.swiggy.android.utils.appupdates.b) aVar.get()).b();
                if (com.bumptech.glide.d.e0(strB)) {
                    List list = (List) kotlin.jvm.internal.m.t().b(strB, new TypeToken<List<? extends in.swiggy.android.apputils.g>>() { // from class: in.swiggy.android.mvvm.home.viewmodel.HomeActivityViewModel$processForceUpdateForVersion$type$1
                    }.getType());
                    List list2 = list;
                    if (list2 != null && !list2.isEmpty() && (iIndexOf = list.indexOf(gVar)) >= 0) {
                        in.swiggy.android.apputils.g gVar2 = (in.swiggy.android.apputils.g) list.get(iIndexOf);
                        SharedPreferences.Editor editorEdit = Z4().edit();
                        editorEdit.putString("android_consumer_force_version_update_data", kotlin.jvm.internal.m.t().d(gVar2));
                        editorEdit.putBoolean("android_consumer_force_version_update_flag", true);
                        editorEdit.apply();
                    }
                }
            } catch (Exception e2) {
                in.swiggy.android.commons.utils.w.l("HomeActivityViewModel", e2);
            }
            IFeatureFlags iFeatureFlagsL4 = L4();
            G4();
            String value = iFeatureFlagsL4.getValue("enable_new_app_update_popup_flow");
            boolean z = value != null && Boolean.parseBoolean(value);
            if (Z4().getBoolean("android_consumer_force_version_update_flag", false)) {
                String string = Z4().getString("android_consumer_force_version_update_data", null);
                if (com.bumptech.glide.d.e0(string)) {
                    try {
                        z4();
                        in.swiggy.android.apputils.g gVar3 = new in.swiggy.android.apputils.g(String.valueOf(1895), Build.VERSION.RELEASE, Build.MANUFACTURER, Build.MODEL);
                        Object objA = kotlin.jvm.internal.m.t().a(string, in.swiggy.android.apputils.g.class);
                        objA.getClass();
                        zEquals = gVar3.equals((in.swiggy.android.apputils.g) objA);
                        Z4().edit().putBoolean("android_consumer_force_version_update_flag", zEquals).apply();
                    } catch (Exception e3) {
                        in.swiggy.android.commons.utils.w.l("HomeActivityViewModel", e3);
                        zEquals = false;
                    }
                } else {
                    zEquals = false;
                }
            } else {
                zEquals = false;
            }
            if (zEquals) {
                in.swiggy.android.discovery.pageviewmodels.r.a(this, z, true);
            } else if (f4()) {
                R4().a(in.swiggy.android.mvvm.home.g.f57575a);
            } else {
                if (((in.swiggy.android.utils.appupdates.b) aVar.get()).d()) {
                    dagger.a aVar2 = this.M4;
                    if (aVar2 == null) {
                        Intrinsics.l("inAppUpdateFrequencyCappingHelper");
                        throw null;
                    }
                    in.swiggy.android.inappupdate.e eVar = (in.swiggy.android.inappupdate.e) aVar2.get();
                    InAppUpdateType inAppUpdateType = InAppUpdateType.FORCE;
                    String value2 = L4().getValue("android_force_update_frequency");
                    if (value2 == null) {
                        value2 = "{\"maxCount\":1,\"windowDays\":1}";
                    }
                    zA = eVar.a(inAppUpdateType, value2);
                } else {
                    zA = false;
                }
                if (zA) {
                    in.swiggy.android.discovery.pageviewmodels.r.a(this, z, true);
                } else {
                    if (((in.swiggy.android.utils.appupdates.b) aVar.get()).c()) {
                        dagger.a aVar3 = this.M4;
                        if (aVar3 == null) {
                            Intrinsics.l("inAppUpdateFrequencyCappingHelper");
                            throw null;
                        }
                        in.swiggy.android.inappupdate.e eVar2 = (in.swiggy.android.inappupdate.e) aVar3.get();
                        InAppUpdateType inAppUpdateType2 = InAppUpdateType.OPTIONAL;
                        String value3 = L4().getValue("android_optional_update_frequency");
                        zA2 = eVar2.a(inAppUpdateType2, value3 != null ? value3 : "{\"maxCount\":1,\"windowDays\":1}");
                    } else {
                        zA2 = false;
                    }
                    if (zA2) {
                        in.swiggy.android.discovery.pageviewmodels.r.a(this, z, false);
                    }
                }
            }
            return !z;
        }
        return false;
    }

    public final in.swiggy.android.analytics.newrelic.b e5() {
        in.swiggy.android.analytics.newrelic.b bVar = this.V2;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("newrelicPerformanceUtils");
        throw null;
    }

    public final void e6() {
        this.V3.b(((in.swiggy.android.repositories.saveablecontexts.f) b5()).O.e(200L).i(io.reactivex.android.schedulers.b.a()).l(new f(0, new HomeActivityViewModel$subscribeAndSendLoginEvent$1(1, this, w.class, "onLoginChanged", "onLoginChanged(Ljava/lang/Boolean;)V", 0)), new f(8, new in.swiggy.android.analytics.newrelic.h(26))));
        kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(this);
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        kotlinx.coroutines.n.w(viewModelScope, kotlinx.coroutines.internal.m.f88127a, null, new HomeActivityViewModel$subscribeAndSendLoginEvent$3(this, null), 2);
    }

    public final boolean f4() {
        boolean zA = ((in.swiggy.android.config.c) ((in.swiggy.android.commoninterfaces.e) C4().get())).a("android_in_app_update", false);
        in.swiggy.android.commons.utils.w.e("HomeActivityViewModel", "APP_UPDATE_KEY" + zA);
        return zA;
    }

    public final in.swiggy.android.tejas.feature.launch.model.network.d f5() {
        String string = Z4().getString("launch_headers", null);
        in.swiggy.android.commons.utils.gson.c cVarT = kotlin.jvm.internal.m.t();
        cVarT.getClass();
        in.swiggy.android.tejas.feature.launch.model.network.d dVar = (in.swiggy.android.tejas.feature.launch.model.network.d) cVarT.b(string, new IdHelper$getLaunchHeaderFromSharedPref$$inlined$fromJson$1().getType());
        androidx.concurrent.futures.q qVar = this.x5;
        if (dVar == null) {
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            kotlinx.coroutines.n.w(qVar, kotlinx.coroutines.scheduling.d.f88225a, null, new HomeActivityViewModel$getOrStoreLaunchHeaders$2(this, null), 2);
            return null;
        }
        in.swiggy.android.nux.utils.c cVar = this.f57860f;
        cVar.getClass();
        List listJ = ((Boolean) cVar.f61020e.getF87262a()).booleanValue() ? kotlin.collections.a0.j(dVar.getFirebaseId(), dVar.getAndroidId(), dVar.getAppSetId(), dVar.getAppsFlyerId(), dVar.getAdvertisingId()) : kotlin.collections.a0.j(dVar.getFirebaseId(), dVar.getAndroidId(), dVar.getAppSetId());
        if (!(listJ instanceof Collection) || !listJ.isEmpty()) {
            Iterator it = listJ.iterator();
            while (it.hasNext()) {
                if (((String) it.next()).length() == 0) {
                    kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
                    kotlinx.coroutines.n.w(qVar, kotlinx.coroutines.scheduling.d.f88225a, null, new HomeActivityViewModel$getOrStoreLaunchHeaders$3(dVar, this, null), 2);
                    break;
                }
            }
        }
        return dVar;
    }

    public final void g4(boolean z) {
        if (z) {
            dagger.a aVar = this.I4;
            if (aVar == null) {
                Intrinsics.l("giftingCartService");
                throw null;
            }
            ((ICartService) aVar.get()).wipe();
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new HomeActivityViewModel$clearGiftingCart$1(this, null), 3);
            dagger.a aVar2 = this.d3;
            if (aVar2 == null) {
                Intrinsics.l("giftingCartState");
                throw null;
            }
            ((in.swiggy.android.giftingCart.e) aVar2.get()).f();
        } else {
            ((ICartOperationsService) A4().get()).clearAllFoodCartsForAllScopes();
        }
        SharedPreferences.Editor editorEdit = Z4().edit();
        editorEdit.remove("order_confirmed_pending_cart_clear");
        editorEdit.apply();
        this.l5 = true;
    }

    public final in.swiggy.android.overlay.handler.b g5() {
        in.swiggy.android.overlay.handler.b bVar = this.L2;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("overlayUseCase");
        throw null;
    }

    public final String h4() {
        in.swiggy.android.activities.o oVar = this.u;
        return oVar != null ? (String) oVar.invoke() : "";
    }

    public final dagger.a h5() {
        dagger.a aVar = this.L;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("pageSkeletonDataManager");
        throw null;
    }

    public final void i4() {
        in.swiggy.android.feature.home.bookinghud.j jVarV4 = v4();
        in.swiggy.android.feature.bottombar.a aVarP4 = p4();
        b bVar = new b(this, 10);
        b bVar2 = new b(this, 17);
        ObservableBoolean observableBoolean = j5().f46800k;
        ObservableBoolean observableBoolean2 = j5().f46799j;
        ObservableInt observableInt = this.O3;
        observableInt.getClass();
        observableBoolean.getClass();
        observableBoolean2.getClass();
        jVarV4.f49018f = observableInt;
        jVarV4.f49019g = aVarP4;
        jVarV4.f49020h = bVar;
        jVarV4.f49021i = bVar2;
        jVarV4.f49022j = observableBoolean;
        jVarV4.f49023k = observableBoolean2;
        in.swiggy.android.feature.home.bookinghud.i iVar = jVarV4.w;
        if (jVarV4.f49024l) {
            return;
        }
        jVarV4.f49024l = true;
        observableBoolean.z(iVar);
        ObservableBoolean observableBoolean3 = jVarV4.f49023k;
        if (observableBoolean3 != null) {
            observableBoolean3.z(iVar);
        }
    }

    public final in.swiggy.android.mvvm.viewmodels.a0 i5() {
        return (in.swiggy.android.mvvm.viewmodels.a0) this.z4.getF87262a();
    }

    /* JADX WARN: Type inference failed for: r2v5, types: [in.swiggy.android.mvvm.home.a] */
    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        String strC;
        dagger.a aVar = this.f5;
        if (aVar == null) {
            Intrinsics.l("deferredDeepLinkHelper");
            throw null;
        }
        final in.swiggy.android.mvvm.home.b bVar = (in.swiggy.android.mvvm.home.b) aVar.get();
        ((SharedPreferences) bVar.f57556c.get()).edit().putString("deferred_deeplink", null).apply();
        bVar.f57557d = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: in.swiggy.android.mvvm.home.a
            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
            public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                b bVar2 = bVar;
                dagger.a aVar2 = bVar2.b;
                if ("deeplink".equals(str)) {
                    String string = sharedPreferences != null ? sharedPreferences.getString(str, null) : null;
                    in.swiggy.android.analytics.gtm.c cVarF = ((in.swiggy.android.analytics.interfaces.a) aVar2.get()).f(9999, "nux", "firebase-ddl-triggered", string, "");
                    cVarF.getClass();
                    ((in.swiggy.android.analytics.interfaces.a) aVar2.get()).a(cVarF);
                    ((SharedPreferences) bVar2.f57556c.get()).edit().putString("deferred_deeplink", string).apply();
                }
            }
        };
        SharedPreferences sharedPreferences = (SharedPreferences) bVar.f57555a.get();
        if (sharedPreferences != null) {
            sharedPreferences.registerOnSharedPreferenceChangeListener(bVar.f57557d);
        }
        Bundle bundle = this.f57508a;
        int i2 = 0;
        if (bundle != null) {
            if ("support".equalsIgnoreCase(bundle.getString("conversationType")) || "decx".equalsIgnoreCase(bundle.getString("conversationType"))) {
                f1.f57570f = bundle.getBoolean("from_notification");
            } else {
                f1.f57570f = false;
            }
        }
        Bundle bundle2 = this.f57508a;
        if (bundle2 != null) {
            String string = bundle2.getString("launchReferrer");
            if (string == null) {
                string = "";
            }
            this.s5 = string;
        }
        z4();
        this.d4 = 1895;
        Bundle bundle3 = this.f57508a;
        if (bundle3 != null) {
            in.swiggy.android.mxn.launch.a aVar2 = this.b5;
            if (aVar2 == null) {
                Intrinsics.l("launchIntentHandler");
                throw null;
            }
            aVar2.a(bundle3);
        }
        this.s.f(false);
        this.T3.f(false);
        this.U3.f(false);
        this.O3.f(8);
        int i3 = 2;
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), o0.f88175a, null, new HomeActivityViewModel$init$3(this, null), 2);
        kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(this);
        kotlinx.coroutines.scheduling.d dVar = kotlinx.coroutines.scheduling.d.f88225a;
        kotlinx.coroutines.n.w(viewModelScope, dVar, null, new HomeActivityViewModel$init$4(this, null), 2);
        int i4 = 1;
        g0.f30329a = true;
        int i5 = 3;
        if (!e4()) {
            if (Z4().getBoolean("is_first_run", true)) {
                Z4().edit().putBoolean("is_first_run", false).apply();
            }
            if (((in.swiggy.android.repositories.saveablecontexts.f) b5()).G) {
                int iR = ((in.swiggy.android.repositories.saveablecontexts.f) b5()).r();
                Object obj = X4().get();
                obj.getClass();
                double dT = com.bumptech.glide.e.t((in.swiggy.koordinates.compass.core.b) obj);
                Object obj2 = X4().get();
                obj2.getClass();
                this.n4.setValue(new in.swiggy.android.mvvm.home.models.a(iR, dT, com.bumptech.glide.e.u((in.swiggy.koordinates.compass.core.b) obj2)));
            }
            io.reactivex.disposables.b bVarL = ((in.swiggy.android.repositories.saveablecontexts.f) b5()).Q.i(io.reactivex.android.schedulers.b.a()).l(new f(6, new e(this, i5)), new f(7, new in.swiggy.android.analytics.newrelic.h(27)));
            io.reactivex.disposables.a aVar3 = this.V3;
            aVar3.b(bVarL);
            e6();
            in.swiggy.android.swiggyats.a aVar4 = this.Y4;
            if (aVar4 == null) {
                Intrinsics.l("atsService");
                throw null;
            }
            in.swiggy.android.mxn.swiggyats.c cVar = aVar4.f64714e;
            if (cVar != null && (strC = cVar.c()) != null && strC.length() != 0) {
                in.swiggy.android.swiggyats.a aVar5 = this.Y4;
                if (aVar5 == null) {
                    Intrinsics.l("atsService");
                    throw null;
                }
                in.swiggy.android.mxn.swiggyats.c cVar2 = aVar5.f64714e;
                R4().a(new in.swiggy.android.mvvm.home.m(cVar2 != null ? cVar2.c() : null));
            }
            if (y.c(this)) {
                d1 d1VarR4 = R4();
                in.swiggy.android.splashcommon.b bVar2 = this.F;
                if (bVar2 == null) {
                    Intrinsics.l("splashRevampUseCase");
                    throw null;
                }
                d1VarR4.a(new in.swiggy.android.mvvm.home.d0(bVar2.c()));
                this.B2 = true;
                ((in.swiggy.android.mvvm.viewmodels.nux.b) this.p5.getF87262a()).S3();
            } else if (n4().f33062f) {
                z4();
            } else {
                z4();
                Bundle bundle4 = this.f57508a;
                if (bundle4 == null || !bundle4.getBoolean("is_seo_flow", false)) {
                    this.u2 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new HomeActivityViewModel$performDefaulting$1(this, null), 3);
                }
            }
            ObservableFloat observableFloat = this.G3;
            r rVar = this.D5;
            observableFloat.y3(rVar);
            observableFloat.z(rVar);
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), dVar, null, new HomeActivityViewModel$subscribeForCartChanges$1(this, null), 2);
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), dVar, null, new HomeActivityViewModel$subscribeFirstItemAdded$1(this, null), 2);
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), dVar, null, new HomeActivityViewModel$addloggedinShortcuts$1(this, null), 2);
            io.reactivex.processors.c cVar3 = ((in.swiggy.android.repositories.saveablecontexts.f) b5()).U;
            cVar3.getClass();
            aVar3.b(new e0(cVar3, i4).p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a()).l(new f(i4, new e(this, i2)), new f(i3, new in.swiggy.android.analytics.newrelic.h(24))));
            r rVar2 = this.I3;
            ObservableBoolean observableBoolean = this.u3;
            if (rVar2 != null) {
                observableBoolean.y3(rVar2);
            }
            r rVar3 = this.J3;
            ObservableBoolean observableBoolean2 = this.v3;
            if (rVar3 != null) {
                observableBoolean2.y3(rVar3);
            }
            r rVar4 = new r(this, 4);
            observableBoolean.z(rVar4);
            this.I3 = rVar4;
            r rVar5 = new r(this, 5);
            observableBoolean2.z(rVar5);
            this.J3 = rVar5;
        }
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), dVar, null, new HomeActivityViewModel$sendDefaultAppLanguageEvent$1(this, null), 2);
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), dVar, null, new HomeActivityViewModel$listenViewModelObservableCroutons$1(this, null), 2);
        if (com.facebook.appevents.j.O(L4().getValue("order_status_pn_force_refresh_parser_enforced"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false))) {
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), in.swiggy.android.commons.utils.f.b().getDefault(), null, new HomeActivityViewModel$subscribeOrderStatusPnForceRefresh$1(this, null), 2);
        }
        if (((Boolean) this.D3.getF87262a()).booleanValue()) {
            return;
        }
        kotlinx.coroutines.flow.i.o(new kotlinx.coroutines.flow.q(((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) h5().get())).C, new HomeActivityViewModelHelperKt$observeBottomBarStateForHeader$1(this, null), i5), ViewModelKt.getViewModelScope(this));
    }

    public final void j4() {
        ArrayList arrayList;
        Set setKeySet;
        if (this.B2) {
            return;
        }
        this.A5.j(Boolean.valueOf(g5().e()));
        LinkedHashMap linkedHashMap = new LinkedHashMap(l5());
        Object obj = C4().get();
        obj.getClass();
        if (in.swiggy.android.utils.m.f((in.swiggy.android.commoninterfaces.e) obj).a() && (setKeySet = linkedHashMap.keySet()) != null) {
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                linkedHashMap.put((String) it.next(), "");
            }
        }
        in.swiggy.android.tejas.oldapi.network.requests.n nVar = new in.swiggy.android.tejas.oldapi.network.requests.n(linkedHashMap);
        ArrayMap arrayMap = new ArrayMap();
        arrayMap.putAll(in.swiggy.android.apputils.x.a());
        arrayMap.putAll(in.swiggy.android.feature.featureFlags.b.f48705a.h());
        arrayMap.putAll(in.swiggy.android.feature.featureFlags.d.f48706a.h());
        try {
            arrayList = new ArrayList(arrayMap.keySet());
        } catch (Exception unused) {
            arrayList = new ArrayList();
        }
        dagger.a aVar = this.b3;
        if (aVar == null) {
            Intrinsics.l("appConfigProcessorUseCase");
            throw null;
        }
        in.swiggy.android.feature.featureFlags.v2.usecase.a aVar2 = (in.swiggy.android.feature.featureFlags.v2.usecase.a) aVar.get();
        ConfigSource configSource = ConfigSource.LAUNCH;
        List listB = aVar2.b(configSource);
        if (listB != null) {
            arrayList.addAll(listB);
        }
        nVar.a(CollectionsKt.E0(CollectionsKt.H0(arrayList)));
        dagger.a aVar3 = this.b3;
        if (aVar3 == null) {
            Intrinsics.l("appConfigProcessorUseCase");
            throw null;
        }
        in.swiggy.android.tejas.oldapi.network.requests.e eVar = new in.swiggy.android.tejas.oldapi.network.requests.e(nVar, ((in.swiggy.android.feature.featureFlags.v2.usecase.a) aVar3.get()).a(configSource));
        boolean z = false;
        if (Z4().contains("check_fup_breach_at_launch_api") && ((in.swiggy.android.repositories.saveablecontexts.f) b5()).T() && !Z4().getBoolean("nuxLocationSetupInProgress", false)) {
            z = true;
        }
        u1 u1Var = this.t2;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.t2 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), o0.f88175a, null, new HomeActivityViewModel$fireLaunchApi$1(this, eVar, z, null), 2);
    }

    public final in.swiggy.android.dodineoutwidgets.viewmodels.h j5() {
        in.swiggy.android.dodineoutwidgets.viewmodels.h hVar = this.p1;
        if (hVar != null) {
            return hVar;
        }
        Intrinsics.l("paymentSuccessCroutonViewModel");
        throw null;
    }

    @Override // in.swiggy.android.crosspollination.feature.bottommediasheet.datamodel.b
    public final ObservableField k1() {
        return this.C2;
    }

    public final void k4(Context context, boolean z) {
        context.getClass();
        kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(this);
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        kotlinx.coroutines.n.w(viewModelScope, kotlinx.coroutines.scheduling.d.f88225a, null, new HomeActivityViewModel$fireMultiChatApi$1(this, z, context, null), 2);
    }

    public final in.swiggy.android.mvvm.services.k k5() {
        in.swiggy.android.mvvm.services.k kVar = this.W4;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    public final ObservableBoolean l4() {
        return this.U3;
    }

    @Override // in.swiggy.android.crosspollination.feature.bottommediasheet.c
    public final int m0() {
        if (w4().b().size() > 1) {
            return k5().n(in.swiggy.android.commonsui.ui.g.dimen_56dp);
        }
        return 0;
    }

    public final dagger.a m4() {
        dagger.a aVar = this.q2;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("appBuildDetails");
        throw null;
    }

    public final boolean m5() {
        return ((Boolean) this.L3.getF87262a()).booleanValue();
    }

    @Override // in.swiggy.android.crosspollination.feature.bottommediasheet.c
    public final void n3(in.swiggy.android.crosspollination.feature.bottommediasheet.datamodel.a aVar) {
        this.C2.f(aVar);
    }

    public final in.swiggy.android.compass.defaulting.d n4() {
        in.swiggy.android.compass.defaulting.d dVar = this.K;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.l("appDefaultingContext");
        throw null;
    }

    public final ObservableBoolean n5() {
        return this.w3;
    }

    public final ObservableBoolean o4() {
        return this.C3;
    }

    public final ObservableBoolean o5() {
        return v4().f49017e;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        r rVar = this.z;
        if (rVar != null) {
            v5().k2.y3(rVar);
        }
        this.z = null;
        v5().K.y3(this.A);
        u1 u1Var = this.y;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.y = null;
        this.v5.set(null);
        Z4().unregisterOnSharedPreferenceChangeListener(this.w5);
        ((in.swiggy.android.launchApi.consumers.b) M4().get()).getClass();
        super.onCleared();
        this.V3.dispose();
        kotlinx.coroutines.n.h(this.x5, null);
        v5().R();
        ((in.swiggy.android.launchApi.consumers.b) M4().get()).getClass();
        T4().X3().onCleared();
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void onDestroy() {
        dagger.a aVar = this.V1;
        if (aVar == null) {
            Intrinsics.l("similarRestaurantsDriver");
            throw null;
        }
        in.swiggy.android.widget.commons.relevance.b bVar = (in.swiggy.android.widget.commons.relevance.b) aVar.get();
        bVar.a();
        bVar.f69626f.clear();
        bVar.f69624d = 0;
        B4();
        in.swiggy.android.tejas.apiServices.f fVar = ChatBubbleService.y;
        if (fVar != null) {
            fVar.l();
        }
        ChatBubbleService.y = null;
        ChatBubbleService.z = null;
        dagger.a aVar2 = this.Z4;
        if (aVar2 == null) {
            Intrinsics.l("croutonAnimationHelper");
            throw null;
        }
        ((in.swiggy.android.feature.landing.viewmodel.g) aVar2.get()).b.clear();
        ((in.swiggy.android.payment.services.eligibility.f) J4().get()).a();
        this.C4 = false;
        v5().e0();
        com.facebook.internal.x.e0(v5(), true, true);
        g5().d().f61330e = false;
        ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) h5().get())).F(false);
        V4().b = false;
        in.swiggy.android.feature.home.bookinghud.j jVarV4 = v4();
        in.swiggy.android.feature.home.bookinghud.i iVar = jVarV4.w;
        jVarV4.f49025m = false;
        jVarV4.f49017e.f(false);
        jVarV4.f49016d.f(null);
        jVarV4.a();
        jVarV4.c();
        if (jVarV4.f49024l) {
            ObservableBoolean observableBoolean = jVarV4.f49022j;
            if (observableBoolean != null) {
                observableBoolean.y3(iVar);
            }
            ObservableBoolean observableBoolean2 = jVarV4.f49023k;
            if (observableBoolean2 != null) {
                observableBoolean2.y3(iVar);
            }
            jVarV4.f49024l = false;
        }
        jVarV4.f49018f = null;
        jVarV4.f49019g = null;
        jVarV4.f49020h = null;
        jVarV4.f49021i = null;
        jVarV4.f49022j = null;
        jVarV4.f49023k = null;
        this.K3 = null;
    }

    public final in.swiggy.android.feature.bottombar.a p4() {
        in.swiggy.android.feature.bottombar.a aVar = this.E;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("asyncDineoutBottomBarViewModel");
        throw null;
    }

    public final ObservableBoolean p5() {
        return this.v3;
    }

    public final in.swiggy.android.feature.bottombar.a q4() {
        in.swiggy.android.feature.bottombar.a aVar = this.D;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("asyncFoodBottomBarViewModel");
        throw null;
    }

    public final ObservableBoolean q5() {
        return this.H3;
    }

    public final in.swiggy.android.mvvm.viewmodels.c r4() {
        return (in.swiggy.android.mvvm.viewmodels.c) this.A4.getF87262a();
    }

    public final ObservableBoolean r5() {
        return this.x3;
    }

    public final dagger.a s4() {
        dagger.a aVar = this.Z;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("blPathwaysLastTabInteractor");
        throw null;
    }

    public final in.swiggy.android.view.snowfall.d s5() {
        in.swiggy.android.view.snowfall.d dVar = this.E2;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.l("snowfallHandler");
        throw null;
    }

    public final int t4() {
        in.swiggy.android.apputils.d0 d0Var = this.N2;
        if (d0Var != null) {
            return d0Var.b();
        }
        Intrinsics.l("themeManager");
        throw null;
    }

    public final ObservableBoolean t5() {
        return this.w2;
    }

    public final ObservableField u4() {
        return v4().f49016d;
    }

    public final in.swiggy.android.overlays.trackCrouton.e u5() {
        return (in.swiggy.android.overlays.trackCrouton.e) this.g3.getF87262a();
    }

    public final in.swiggy.android.feature.home.bookinghud.j v4() {
        in.swiggy.android.feature.home.bookinghud.j jVar = this.M2;
        if (jVar != null) {
            return jVar;
        }
        Intrinsics.l("bookingHudUseCase");
        throw null;
    }

    public final k0 v5() {
        return (k0) this.y4.getF87262a();
    }

    public final in.swiggy.android.apputils.bottombar.d w4() {
        in.swiggy.android.apputils.bottombar.d dVar = this.j2;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.l("bottomBarHelper");
        throw null;
    }

    public final void w5(in.swiggy.koordinates.compass.core.dataModels.j jVar) {
        in.swiggy.android.perfmetrics.b bVar = in.swiggy.android.perfmetrics.h.f62120a;
        in.swiggy.android.perfmetrics.h.b(new in.swiggy.android.perfmetrics.c("extra-splash-time"));
        Boolean boolO = in.swiggy.android.widget.instamart.grid.di.a.o(n4());
        in.swiggy.koordinates.core.e eVar = jVar.f84864a;
        eVar.getClass();
        if (eVar.f85061a == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE && eVar.b == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            return;
        }
        if (!Intrinsics.e(boolO, Boolean.TRUE) || n4().f33062f) {
            b6();
            return;
        }
        if (!this.s.b) {
            S4().f57126e = false;
            N4().f43143f = false;
            in.swiggy.android.feature.egregiouscart.d.n0(false);
            this.e4 = true;
            B5(jVar.f84864a, SkeletonTrigger.APP_STARTUP);
            u1 u1Var = this.k5;
            if (u1Var != null) {
                u1Var.e(null);
            }
            this.k5 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), in.swiggy.android.commons.utils.f.b().R0(), null, new HomeActivityViewModel$handleAppLaunchSplash$1(jVar, this, null), 2);
            R4().a(r0.f57605a);
        }
        R4().a(new in.swiggy.android.mvvm.home.p(true));
    }

    public final ObservableBoolean x4() {
        return this.T3;
    }

    public final void x5() {
        if (c6()) {
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new HomeActivityViewModel$handleBadFoodOrderCroutonVisibility$$inlined$ioScope$1(this, null), 2);
        } else {
            r4().e();
        }
    }

    @Override // in.swiggy.android.crosspollination.b
    public final void y1() {
        R4().a(m0.f57593a);
    }

    public final ObservableInt y4() {
        return this.Q3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y5() {
        boolean z = this.u3.b;
        q0 q0Var = this.m3;
        ObservableField observableField = this.k3;
        int i2 = 0;
        if (!z || this.v3.b || !this.x3.b || !this.B3.b) {
            observableField.f(null);
            in.swiggy.dls.componentkit.basecrouton.ui.a aVar = new in.swiggy.dls.componentkit.basecrouton.ui.a(this.l3);
            q0Var.getClass();
            q0Var.l(null, aVar);
            this.l3 = false;
            return;
        }
        dagger.a aVar2 = this.o3;
        if (aVar2 == null) {
            Intrinsics.l("croutonProvider");
            throw null;
        }
        in.swiggy.android.croutonFramework.a aVar3 = (in.swiggy.android.croutonFramework.a) aVar2.get();
        String str = (String) ((in.swiggy.android.launchApi.consumers.b) M4().get()).t.getValue();
        if (str == null) {
            str = "";
        }
        in.swiggy.dls.componentkit.basecrouton.models.i iVarA = aVar3.a(new in.swiggy.dls.componentkit.basecrouton.models.n(str, k5().getString(in.swiggy.dls.componentkit.l.dls_ck_rating_crouton_subtitle), in.swiggy.dls.componentkit.basecrouton.models.v.f80159c, new h(this, i2), new h(this, 1)));
        observableField.f(iVarA);
        if (iVarA != null) {
            q0Var.getClass();
            q0Var.l(null, in.swiggy.dls.componentkit.basecrouton.ui.b.f80207a);
        } else {
            in.swiggy.dls.componentkit.basecrouton.ui.a aVar4 = new in.swiggy.dls.componentkit.basecrouton.ui.a(false);
            q0Var.getClass();
            q0Var.l(null, aVar4);
            this.l3 = false;
        }
    }

    @Override // in.swiggy.android.crosspollination.feature.bottommediasheet.b
    public final void z3() {
        R4().a(n0.f57598a);
    }

    public final in.swiggy.android.commoninterfaces.d z4() {
        in.swiggy.android.commoninterfaces.d dVar = this.s3;
        if (dVar != null) {
            return dVar;
        }
        Intrinsics.l("buildConfigDataProvider");
        throw null;
    }

    public final void z5(String str) {
        in.swiggy.android.feature.groupcart.c cVarP4;
        in.swiggy.android.feature.groupcart.c cVarP5 = P4();
        if (cVarP5 == null) {
            return;
        }
        boolean zT = ((in.swiggy.android.repositories.saveablecontexts.f) b5()).T();
        in.swiggy.android.feature.dbbpopup.view.viewmodel.f fVar = this.b4;
        boolean z = false;
        boolean z2 = fVar != null ? fVar.a().b : false;
        boolean zK5 = K5();
        ObservableBoolean observableBoolean = this.u3;
        ObservableBoolean observableBoolean2 = this.s;
        if (!zK5 ? !(!zT || !N5() || !observableBoolean2.b || (u5().f61478j.getValue() instanceof in.swiggy.android.overlays.k) || observableBoolean.b || z2) : !(!zT || !N5() || !observableBoolean2.b || observableBoolean.b || z2)) {
            z = true;
        }
        if (z && (cVarP4 = P4()) != null && !this.j3) {
            this.j3 = true;
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), in.swiggy.android.commons.utils.f.b().R0(), null, new HomeActivityViewModel$ensureGroupCartCroutonInitialized$1(cVarP4, null), 2);
        }
        cVarP5.n = new in.swiggy.android.overlays.groupOrderCrouton.ui.e(str, z, zT, observableBoolean2.b);
        cVarP5.d();
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new HomeActivityViewModel$handleGroupCartVisibility$$inlined$ioScope$1(null, this, cVarP5, zT, str), 2);
    }
}
