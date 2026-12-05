package in.swiggy.android.track.v4.viewmodels;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.google.common.collect.ImmutableMap;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import com.squareup.wire.AnyMessage;
import com.squareup.wire.ProtoAdapter;
import com.swiggy.gandalf.widgets.v2.ActionableInfoPanel;
import com.swiggy.gandalf.widgets.v2.Analytics;
import com.swiggy.gandalf.widgets.v2.CalloutWidget;
import com.swiggy.gandalf.widgets.v2.CardList;
import com.swiggy.gandalf.widgets.v2.CriticalCommsWidget;
import com.swiggy.gandalf.widgets.v2.FYIBanner;
import com.swiggy.gandalf.widgets.v2.FYIBannerGroup;
import com.swiggy.gandalf.widgets.v2.FaqsWidget;
import com.swiggy.gandalf.widgets.v2.MapWidget;
import com.swiggy.gandalf.widgets.v2.NBAWidget;
import com.swiggy.gandalf.widgets.v2.OrderItemsCalloutWidget;
import com.swiggy.gandalf.widgets.v2.RefreshView;
import com.swiggy.gandalf.widgets.v2.StatusCard;
import com.swiggy.gandalf.widgets.v2.TextInfoWidget;
import com.swiggy.gandalf.widgets.v2.TrackOrderItemsSummary;
import com.swiggy.gandalf.widgets.v2.TrackOrderOTPVerification;
import com.swiggy.gandalf.widgets.v2.TrackToolbarWidget;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsFeature.notification.ScreenStatus;
import in.swiggy.android.dagger.z2;
import in.swiggy.android.dls.button.ButtonType;
import in.swiggy.android.dls.theme.ThemeType;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.tejas.commons.feature.listing.ListingCardEntity;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopUpSource;
import in.swiggy.android.tejas.feature.relayvendor.RelayVendorRequest;
import in.swiggy.android.track.models.TrackRefreshType;
import in.swiggy.android.track.v4.data.immersiveads.model.TrackImmersiveMapTransition;
import in.swiggy.android.track.v4.data.mapwidget.model.MapOverlayCalloutStyle;
import in.swiggy.android.track.v4.data.mapwidget.model.MapSourceDestinationPolylineType;
import in.swiggy.android.track.v4.data.mapwidget.model.TrackDisplayState;
import in.swiggy.android.track.v4.data.mapwidget.model.TrackMapHeight;
import in.swiggy.android.track.v4.data.popups.TrackPopupState;
import in.swiggy.android.track.v4.navigation.a1;
import in.swiggy.android.track.v4.navigation.b1;
import in.swiggy.android.track.v4.navigation.c1;
import in.swiggy.android.track.v4.navigation.d1;
import in.swiggy.android.track.v4.navigation.e0;
import in.swiggy.android.track.v4.navigation.g1;
import in.swiggy.android.track.v4.navigation.h1;
import in.swiggy.android.track.v4.navigation.i0;
import in.swiggy.android.track.v4.navigation.k0;
import in.swiggy.android.track.v4.navigation.k1;
import in.swiggy.android.track.v4.navigation.l1;
import in.swiggy.android.track.v4.navigation.r0;
import in.swiggy.android.track.v4.navigation.s0;
import in.swiggy.android.track.v4.navigation.w0;
import in.swiggy.android.track.v4.navigation.y;
import in.swiggy.android.track.v4.navigation.y0;
import in.swiggy.android.track.v4.navigation.z0;
import in.swiggy.android.track.v4.network.TrackDlmUpdateRequest;
import in.swiggy.android.track.v4.repository.TrackOrderType;
import in.swiggy.android.track.v4.service.a0;
import in.swiggy.android.track.v4.viewmodels.widgetvm.d0;
import in.swiggy.android.track.v4.viewmodels.widgetvm.v;
import in.swiggy.android.track.v4.viewmodels.widgetvm.w;
import in.swiggy.android.track.v4.viewmodels.widgetvm.x;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.collections.x0;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.b0;
import kotlinx.coroutines.flow.c0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.u1;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: classes7.dex */
public final class p extends in.swiggy.android.mvvm.aarch.a implements in.swiggy.android.commons.utils.s, in.swiggy.android.crosspollination.feature.bottommediasheet.c, in.swiggy.android.crosspollination.feature.bottommediasheet.b, in.swiggy.android.crosspollination.feature.bottommediasheet.datamodel.b, in.swiggy.android.crosspollination.feature.productexpiryalert.a, in.swiggy.android.mxn.feature.floatingwidget.a {
    public ImmutableMap A;
    public final MutableLiveData A0;
    public final Lazy A1;
    public boolean A2;
    public dagger.a B;
    public u1 B2;
    public dagger.a C;
    public final MutableLiveData C0;
    public final MutableLiveData C1;
    public u1 C2;
    public dagger.a D;
    public String D2;
    public dagger.a E;
    public String E2;
    public io.reactivex.processors.b F;
    public Analytics F2;
    public in.swiggy.android.commonsFeature.notification.c G;
    public Boolean G2;
    public dagger.a H;
    public String H2;
    public dagger.a I;
    public in.swiggy.android.track.v4.data.mapwidget.model.c I2;
    public dagger.a J;
    public String J2;
    public dagger.a K;
    public final in.swiggy.android.track.v4.data.immersiveads.model.a K2;
    public in.swiggy.android.differentialapps.b L;
    public in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.c L2;
    public c0 M;
    public long M2;
    public c0 N;
    public final Lazy N2;
    public dagger.a O;
    public final Lazy O2;
    public dagger.a P;
    public boolean P2;
    public in.swiggy.android.track.v4.viewmodels.immersiveads.j Q;
    public final Lazy Q2;
    public in.swiggy.android.commons.utils.a R;
    public final Lazy R2;
    public in.swiggy.android.tejas.feature.overlay.a S;
    public final Lazy S2;
    public dagger.a T;
    public final MutableLiveData T1;
    public u1 T2;
    public final MutableLiveData U;
    public final Lazy U1;
    public u U2;
    public final MutableLiveData V;
    public final Lazy V1;
    public final in.swiggy.android.mvvm.viewmodels.j V2;
    public final MutableLiveData W;
    public final Lazy W1;
    public final ObservableField W2;
    public List X;
    public final Lazy X1;
    public final l X2;
    public final MutableLiveData Y;
    public final MutableLiveData Y1;
    public in.swiggy.android.crosspollination.feature.productexpiryalert.b Y2;
    public final MutableLiveData Z;
    public final Lazy Z1;
    public final ObservableField Z2;
    public final Lazy a2;
    public com.google.android.gms.ads.internal.client.r a3;
    public final MutableLiveData b2;
    public final ObservableField b3;
    public final int c0;
    public final int c1;
    public final MutableLiveData c2;
    public final ObservableField c3;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.track.v4.repository.j f67599d;
    public final Lazy d2;
    public final Lazy d3;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.track.v4.repository.e f67600e;
    public int e1;
    public final Lazy e2;
    public final l e3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.b f67601f;
    public final j f2;
    public boolean f3;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final IFeatureFlags f67602g;
    public int g1;
    public final ObservableArrayList g2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final z2 f67603h;
    public final MutableLiveData h2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f67604i;
    public final in.swiggy.android.mxn.grid.helpers.f i2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f67605j;
    public final ObservableBoolean j2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f67606k;
    public final Lazy k2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.track.v4.navigation.a f67607l;
    public final Lazy l2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.track.v4.navigation.b f67608m;
    public final MutableLiveData m2;
    public final in.swiggy.android.mndutils.interfaces.p n;
    public final MutableLiveData n2;
    public final dagger.a o;
    public final Lazy o2;
    public final dagger.a p;
    public final boolean p0;
    public TrackMapHeight p1;
    public final in.swiggy.android.listingkit.c p2;
    public final dagger.a q;
    public final in.swiggy.android.track.v4.repository.local.a q2;
    public final in.swiggy.android.commons.utils.s r;
    public in.swiggy.android.track.v4.repository.a r2;
    public final dagger.a s;
    public in.swiggy.android.dls.titleBar.delegate.f s2;
    public Function1 t;
    public u1 t2;
    public in.swiggy.android.tejas.feature.home.model.pageconfig.f u;
    public u1 u2;
    public dagger.a v;
    public u1 v2;
    public dagger.a w;
    public u1 w2;
    public in.swiggy.android.analytics.interfaces.a x;
    public final in.swiggy.android.track.v4.viewmodels.widgetvm.g x1;
    public in.swiggy.android.track.v4.performance.b x2;
    public dagger.a y;
    public final ObservableField y1;
    public final Lazy y2;
    public in.swiggy.android.viewmodelfactoryutils.b z;
    public u1 z2;

    public p(in.swiggy.android.track.v4.repository.j jVar, in.swiggy.android.track.v4.repository.e eVar, in.swiggy.android.repositories.interfaces.b bVar, IFeatureFlags iFeatureFlags, z2 z2Var, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.mvvm.services.k kVar, String str, in.swiggy.android.track.v4.navigation.a aVar, in.swiggy.android.track.v4.navigation.b bVar2, in.swiggy.android.mndutils.interfaces.p pVar, dagger.a aVar2, dagger.a aVar3, dagger.a aVar4, dagger.a aVar5) {
        eVar.getClass();
        bVar.getClass();
        iFeatureFlags.getClass();
        cVar.getClass();
        kVar.getClass();
        str.getClass();
        aVar.getClass();
        bVar2.getClass();
        pVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        aVar4.getClass();
        aVar5.getClass();
        in.swiggy.android.commons.utils.s sVarB = in.swiggy.android.commons.utils.f.b();
        sVarB.getClass();
        this.f67599d = jVar;
        this.f67600e = eVar;
        this.f67601f = bVar;
        this.f67602g = iFeatureFlags;
        this.f67603h = z2Var;
        this.f67604i = cVar;
        this.f67605j = kVar;
        this.f67606k = str;
        this.f67607l = aVar;
        this.f67608m = bVar2;
        this.n = pVar;
        this.o = aVar2;
        this.p = aVar3;
        this.q = aVar4;
        this.r = sVarB;
        this.s = aVar5;
        this.U = new MutableLiveData("");
        this.V = new MutableLiveData("");
        this.W = new MutableLiveData();
        this.X = EmptyList.f87280a;
        this.Y = new MutableLiveData();
        Boolean bool = Boolean.FALSE;
        this.Z = new MutableLiveData(bool);
        int iP = kVar.p();
        this.c0 = iP;
        int iN = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_56dp);
        boolean zE = Intrinsics.e(eVar.f66965c.f66968c, "TRACK_DISPLAY_STATE_IMMERSIVE_ADS");
        this.p0 = zE;
        this.A0 = new MutableLiveData(Boolean.valueOf(!zE));
        this.C0 = new MutableLiveData(bool);
        this.c1 = iN + iP;
        this.e1 = 4;
        this.g1 = 6;
        this.p1 = TrackMapHeight.INVALID;
        this.x1 = new in.swiggy.android.track.v4.viewmodels.widgetvm.g(cVar, kVar);
        this.y1 = new ObservableField();
        this.A1 = LazyKt.lazy(new k(this, 1));
        this.C1 = new MutableLiveData(Boolean.TRUE);
        this.T1 = new MutableLiveData(bool);
        this.U1 = LazyKt.lazy(new k(this, 2));
        this.V1 = LazyKt.lazy(new k(this, 4));
        this.W1 = LazyKt.lazy(new k(this, 5));
        this.X1 = LazyKt.lazy(new a0(3));
        this.Y1 = new MutableLiveData(bool);
        this.Z1 = LazyKt.lazy(new k(this, 6));
        this.a2 = LazyKt.lazy(new k(this, 7));
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.b2 = mutableLiveData;
        this.c2 = mutableLiveData;
        this.d2 = LazyKt.lazy(new k(this, 8));
        this.e2 = LazyKt.lazy(new k(this, 10));
        this.f2 = new j(this);
        ObservableArrayList observableArrayList = new ObservableArrayList();
        this.g2 = observableArrayList;
        this.h2 = new MutableLiveData(bool);
        in.swiggy.android.commons.utils.contextservice.b bVar3 = (in.swiggy.android.commons.utils.contextservice.b) cVar;
        this.i2 = new in.swiggy.android.mxn.grid.helpers.f(observableArrayList, "track_v4", Integer.valueOf(bVar3.b.c()), null, 16);
        this.j2 = new ObservableBoolean(false);
        this.k2 = LazyKt.lazy(new k(this, 9));
        this.l2 = LazyKt.lazy(new k(this, 12));
        this.m2 = new MutableLiveData("");
        this.n2 = new MutableLiveData("");
        this.o2 = LazyKt.lazy(new k(this, 13));
        this.p2 = new in.swiggy.android.listingkit.c();
        in.swiggy.android.track.v4.repository.local.a aVar6 = new in.swiggy.android.track.v4.repository.local.a();
        aVar6.f66979a = false;
        this.q2 = aVar6;
        this.y2 = LazyKt.lazy(new k(this, 14));
        this.D2 = "-";
        this.E2 = "";
        this.J2 = "-";
        in.swiggy.android.track.v4.data.immersiveads.model.a aVar7 = new in.swiggy.android.track.v4.data.immersiveads.model.a();
        aVar7.f66475a = false;
        aVar7.b = false;
        aVar7.f66476c = false;
        aVar7.f66477d = null;
        aVar7.f66478e = null;
        aVar7.f66479f = null;
        aVar7.f66480g = false;
        aVar7.f66481h = false;
        aVar7.f66482i = false;
        aVar7.f66483j = "NONE";
        this.K2 = aVar7;
        this.N2 = LazyKt.lazy(new k(this, 15));
        this.O2 = LazyKt.lazy(new k(this, 16));
        this.Q2 = LazyKt.lazy(new k(this, 17));
        this.R2 = LazyKt.lazy(new k(this, 18));
        this.S2 = LazyKt.lazy(new k(this, 19));
        this.U2 = s.f67620a;
        this.V2 = new in.swiggy.android.mvvm.viewmodels.j(this, 13);
        int iP2 = kVar.p();
        Context context = bVar3.f31949a;
        this.W2 = new ObservableField(Integer.valueOf(com.google.android.play.core.appupdate.b.Q(12.0f, context) + com.google.android.play.core.appupdate.b.Q(34.0f, context) + iP2));
        this.X2 = new l(this, 2);
        this.Z2 = new ObservableField();
        this.b3 = new ObservableField();
        this.c3 = new ObservableField();
        this.d3 = LazyKt.lazy(new k(this, 3));
        this.e3 = new l(this, 3);
    }

    public static void C4(p pVar, TrackRefreshType trackRefreshType, boolean z, in.swiggy.android.track.v4.instrumentation.d dVar, int i2) {
        in.swiggy.android.track.v4.performance.b bVar;
        com.wibmo.threeds2.sdk.impl.b bVar2;
        if ((i2 & 2) != 0) {
            z = false;
        }
        in.swiggy.android.track.v4.instrumentation.d dVar2 = (i2 & 4) != 0 ? null : dVar;
        MutableLiveData mutableLiveData = pVar.C1;
        in.swiggy.android.track.v4.repository.e eVar = pVar.f67600e;
        trackRefreshType.getClass();
        boolean z2 = z && trackRefreshType == TrackRefreshType.REGULAR && pVar.x2 != null;
        if (!z2 && (bVar = pVar.x2) != null && (bVar2 = bVar.f66925c) != null) {
            bVar.b(bVar2);
            ((j0) bVar2.f27225d).e(null);
        }
        in.swiggy.android.track.mxncards.factories.a aVar = (in.swiggy.android.track.mxncards.factories.a) pVar.n4().get();
        String str = eVar.f66964a;
        aVar.getClass();
        str.getClass();
        aVar.K = str;
        aVar.O = eVar.b;
        aVar.L = true;
        aVar.N = new k(pVar, 11);
        j jVar = pVar.f2;
        jVar.getClass();
        aVar.I = jVar;
        if (trackRefreshType == TrackRefreshType.REGULAR) {
            mutableLiveData.setValue(Boolean.TRUE);
            pVar.X3().S3(null, "-");
            pVar.U3();
            pVar.g2.clear();
        } else if (trackRefreshType == TrackRefreshType.SILENT_REFRESH_WITH_LOADER) {
            mutableLiveData.setValue(Boolean.TRUE);
            pVar.X3().S3(null, "-");
        }
        MutableLiveData mutableLiveData2 = pVar.T1;
        Boolean bool = Boolean.FALSE;
        mutableLiveData2.setValue(bool);
        in.swiggy.android.track.v4.viewmodels.widgetvm.g gVar = pVar.x1;
        gVar.f67700e.f(bool);
        gVar.f67699d = null;
        pVar.b2.setValue(new in.swiggy.android.commons.utils.l(y0.f66910a));
        u1 u1Var = pVar.u2;
        if (u1Var != null) {
            in.swiggy.android.commons.utils.p.c(u1Var);
        }
        pVar.U2 = s.f67620a;
        pVar.J4();
        pVar.u2 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(pVar), null, null, new TrackOrderFragmentV4ViewModel$initialiseTrackNetworkUseCase$2(pVar, z2, trackRefreshType, dVar2, null), 3);
        String.valueOf(pVar.f57508a);
    }

    public static void O4(p pVar, boolean z, int i2) {
        boolean z2 = (i2 & 2) == 0;
        boolean z3 = (i2 & 4) != 0;
        pVar.A0.setValue(Boolean.valueOf(z));
        in.swiggy.android.track.v4.viewmodels.immersiveads.h hVar = (in.swiggy.android.track.v4.viewmodels.immersiveads.h) pVar.y1.b;
        if (hVar != null) {
            ObservableField observableField = hVar.H;
            in.swiggy.android.track.v4.viewmodels.immersiveads.i iVar = hVar.M;
            if (iVar != null) {
                iVar.b.f(Boolean.valueOf(z));
            }
            ObservableArrayList observableArrayList = hVar.z;
            Integer num = (Integer) observableField.b;
            in.swiggy.android.track.v4.viewmodels.immersiveads.e eVar = (in.swiggy.android.track.v4.viewmodels.immersiveads.e) CollectionsKt.W(num != null ? num.intValue() : -1, observableArrayList);
            if (com.facebook.appevents.j.C(Boolean.valueOf(z)) && com.facebook.appevents.j.C(Boolean.valueOf(z2)) && eVar != null) {
                eVar.g(false);
            }
            hVar.f();
            if (!z) {
                Integer num2 = (Integer) observableField.b;
                hVar.k(num2 != null ? num2.intValue() : -1);
            }
            String str = hVar.b().f66964a;
            String strB = eVar != null ? eVar.b() : null;
            if (strB == null) {
                strB = "";
            }
            hVar.i(str, new in.swiggy.android.track.v4.repository.f(strB, String.valueOf(observableField.b), (z ? TrackDisplayState.TRACK_DISPLAY_STATE_MAPS : TrackDisplayState.TRACK_DISPLAY_STATE_IMMERSIVE_ADS).toString(), 8));
        }
        if (z && z3) {
            pVar.P4(true);
        }
    }

    public static String R3(String str, String str2) {
        str.getClass();
        if (str2 == null || StringsKt.T(str2)) {
            return str;
        }
        Uri uri = Uri.parse(str);
        if (uri.getQueryParameter("screen_name") != null) {
            return str;
        }
        String string = uri.buildUpon().appendQueryParameter("screen_name", str2).build().toString();
        string.getClass();
        return string;
    }

    public final void A4(in.swiggy.android.track.v4.data.toolbarwidget.model.d dVar, String str) {
        List listA;
        u tVar;
        ArrayList arrayList = dVar.f66690j;
        in.swiggy.android.tejas.commons.gradient.b bVar = dVar.b;
        String str2 = dVar.f66691k;
        String str3 = dVar.f66684d;
        this.X = arrayList;
        boolean z = true;
        this.Z.setValue(Boolean.valueOf(!arrayList.isEmpty()));
        String str4 = dVar.f66683c;
        MutableLiveData mutableLiveData = this.Y;
        if (str4 == null || StringsKt.T(str4) || str3 == null || StringsKt.T(str3)) {
            mutableLiveData.setValue(str2);
        } else {
            mutableLiveData.setValue(null);
            this.U.setValue(str4);
            this.V.setValue(str3);
        }
        this.W.setValue(Z3(dVar));
        in.swiggy.android.track.v4.navigation.a0 a0Var = new in.swiggy.android.track.v4.navigation.a0(dVar.f66682a);
        in.swiggy.android.track.v4.data.immersiveads.model.a aVar = this.K2;
        aVar.f66477d = a0Var;
        if (bVar == null || (listA = bVar.a()) == null) {
            listA = EmptyList.f87280a;
        }
        in.swiggy.android.track.v4.navigation.l lVar = new in.swiggy.android.track.v4.navigation.l(listA, in.swiggy.android.tejas.commons.gradient.c.a(bVar != null ? bVar.b() : null), dVar.f66685e);
        aVar.f66478e = lVar;
        boolean z2 = aVar.f66476c;
        MutableLiveData mutableLiveData2 = this.b2;
        if (!z2 && D4()) {
            mutableLiveData2.setValue(new in.swiggy.android.commons.utils.l(a0Var));
            mutableLiveData2.setValue(new in.swiggy.android.commons.utils.l(lVar));
        }
        if (dVar.f66687g.isEmpty() && dVar.f66690j.size() <= 1) {
            z = false;
        }
        if (z) {
            tVar = new t((str2 == null || StringsKt.T(str2)) ? 80.0f : 52.0f);
        } else {
            tVar = s.f67620a;
        }
        this.U2 = tVar;
        J4();
        if (z) {
            mutableLiveData2.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.track.v4.navigation.k(dVar, this.X2, str)));
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void B4(List list) {
        ListingCardEntity listingCardEntityW3;
        Object data;
        list.getClass();
        ((q0) m4()).k(EmptyList.f87280a);
        ArrayList<ListingCardEntity> arrayList = new ArrayList();
        for (Object obj : list) {
            if (!(((ListingCardEntity) obj) instanceof in.swiggy.android.tejas.feature.listing.rdg.model.c)) {
                arrayList.add(obj);
            }
        }
        if (T3(arrayList)) {
            return;
        }
        ObservableArrayList observableArrayList = this.g2;
        if (observableArrayList.size() != arrayList.size() + 1) {
            return;
        }
        int i2 = 0;
        for (ListingCardEntity listingCardEntity : arrayList) {
            int i3 = i2 + 1;
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) observableArrayList.get(i3);
            if (listingCardEntity instanceof in.swiggy.android.tejas.feature.trackv4.d) {
                if (aVar instanceof w) {
                    ListingCardEntity listingCardEntityW4 = W3(listingCardEntity);
                    if (listingCardEntityW4 == null) {
                        continue;
                    } else {
                        if (listingCardEntityW4 instanceof in.swiggy.android.track.v4.data.mapwidget.model.d) {
                            in.swiggy.android.track.v4.data.mapwidget.model.c cVar = ((in.swiggy.android.track.v4.data.mapwidget.model.d) listingCardEntityW4).f66500a;
                            String str = cVar.u;
                            if (!com.google.android.play.core.appupdate.b.v0(str)) {
                                str = null;
                            }
                            this.H2 = str;
                            Q4(cVar.n.intValue(), false, cVar.r == TrackDisplayState.TRACK_DISPLAY_STATE_MAPS_WITH_AUTO_SWITCH);
                            v4(cVar, false, false);
                        } else if (listingCardEntityW4 instanceof in.swiggy.android.track.v4.data.toolbarwidget.model.e) {
                            A4(((in.swiggy.android.track.v4.data.toolbarwidget.model.e) listingCardEntityW4).f66692a, this.J2);
                        }
                        in.swiggy.android.mvvm.base.a aVarO4 = o4(i2, listingCardEntityW4);
                        if (aVarO4 == null) {
                            continue;
                        } else {
                            in.swiggy.android.viewmodelfactoryutils.b bVar = this.z;
                            if (bVar == null) {
                                Intrinsics.l("entityInstrumentor");
                                throw null;
                            }
                            bVar.a(listingCardEntityW4, aVarO4, this.f67606k);
                            if (!(aVarO4 instanceof w)) {
                                observableArrayList.set(i3, aVarO4);
                            }
                        }
                    }
                } else if ((aVar instanceof in.swiggy.android.listingkit.interfaces.q) && (listingCardEntityW3 = W3(listingCardEntity)) != null && (data = listingCardEntityW3.getData()) != null) {
                    ((in.swiggy.android.listingkit.interfaces.q) aVar).v2(data);
                }
            } else if ((listingCardEntity instanceof in.swiggy.android.track.v4.data.c) && !(aVar instanceof w)) {
                in.swiggy.android.track.v4.viewmodels.widgetvm.q qVar = aVar instanceof in.swiggy.android.track.v4.viewmodels.widgetvm.q ? (in.swiggy.android.track.v4.viewmodels.widgetvm.q) aVar : null;
                if (qVar != null) {
                    qVar.onDestroy();
                }
                observableArrayList.set(i3, new w());
            }
            i2 = i3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean D4() {
        return Intrinsics.e((Boolean) this.A0.getValue(), Boolean.TRUE);
    }

    public final void E4() {
        in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.c cVar = this.L2;
        if (cVar != null) {
            dagger.a aVar = this.y;
            if (aVar == null) {
                Intrinsics.l("trackPageConfigProcessor");
                throw null;
            }
            in.swiggy.android.track.viewmodels.v3.pageconfigs.a aVar2 = (in.swiggy.android.track.viewmodels.v3.pageconfigs.a) aVar.get();
            aVar2.getClass();
            kotlin.jvm.internal.u.i(aVar2.f67857c).remove(cVar);
        }
        this.L2 = null;
    }

    public final void F4() {
        in.swiggy.android.analytics.interfaces.a aVarJ4 = j4();
        aVarJ4.d(aVarJ4.t(this.f67606k, "track-screen-back-button", this.f67600e.f66964a, 9999));
        this.b2.setValue(new in.swiggy.android.commons.utils.l(h1.f66871a));
    }

    public final void G4() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = this.M2;
        int i2 = (int) ((jCurrentTimeMillis - j2) / 1000);
        if (this.P2 && j2 > 0 && i2 > 0) {
            j4().a(j4().t(this.f67606k, "impression-track-foreground-time", this.f67600e.f66964a, i2));
            in.swiggy.android.commons.utils.w.e("TrackOrderFragmentV4ViewModel", "activity foreground time " + i2);
            this.P2 = false;
            this.M2 = 0L;
        }
        T4();
    }

    public final void H4(boolean z) {
        ObservableField observableField = this.y1;
        if (z) {
            in.swiggy.android.track.v4.viewmodels.immersiveads.h hVar = (in.swiggy.android.track.v4.viewmodels.immersiveads.h) observableField.b;
            if (hVar == null || !hVar.y.b) {
                return;
            }
            hVar.B.f(true);
            return;
        }
        in.swiggy.android.track.v4.viewmodels.immersiveads.h hVar2 = (in.swiggy.android.track.v4.viewmodels.immersiveads.h) observableField.b;
        if (hVar2 == null || !hVar2.y.b) {
            return;
        }
        hVar2.B.f(false);
    }

    public final void I4(Function1 function1) {
        this.t = function1;
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.g2) {
            if (obj instanceof d0) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((d0) it.next()).I = function1;
        }
    }

    public final void J4() {
        float f2;
        int iP = this.f67605j.p();
        u uVar = this.U2;
        if (Intrinsics.e(uVar, s.f67620a)) {
            f2 = 34.0f;
        } else {
            if (!(uVar instanceof t)) {
                androidx.work.impl.model.p.j();
                return;
            }
            f2 = ((t) uVar).f67621a;
        }
        in.swiggy.android.commons.utils.contextservice.b bVar = (in.swiggy.android.commons.utils.contextservice.b) this.f67604i;
        this.W2.f(Integer.valueOf(com.google.android.play.core.appupdate.b.Q(12.0f, bVar.f31949a) + com.google.android.play.core.appupdate.b.Q(f2, bVar.f31949a) + iP));
        if ((this.U2 instanceof t) && ((in.swiggy.android.track.v4.usecase.forceRefresh.b) l4().get()).f67345k.b) {
            q0 q0Var = ((in.swiggy.android.track.v4.usecase.forceRefresh.b) l4().get()).f67341g;
            q0Var.l(null, in.swiggy.android.track.v4.usecase.forceRefresh.a.a((in.swiggy.android.track.v4.usecase.forceRefresh.a) q0Var.getValue(), false, false, 1));
        }
    }

    @Override // in.swiggy.android.crosspollination.feature.bottommediasheet.c
    public final in.swiggy.android.crosspollination.feature.bottommediasheet.datamodel.a K0() {
        return (in.swiggy.android.crosspollination.feature.bottommediasheet.datamodel.a) this.c3.b;
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void K3(int i2, int i3, Intent intent) {
        if (i2 != 999) {
            if (i2 != 9104) {
                return;
            }
            T4();
            C4(this, TrackRefreshType.REGULAR, false, null, 6);
            return;
        }
        if (intent == null || !intent.getBooleanExtra("track_refresh_for_scratch_card", false)) {
            return;
        }
        if (i3 == 992) {
            C4(this, TrackRefreshType.SILENT_REFRESH_WITH_LOADER, false, null, 6);
        } else {
            C4(this, TrackRefreshType.SILENT_REFRESH, false, null, 6);
        }
    }

    public final void K4() {
        C4(this, TrackRefreshType.REGULAR, false, null, 6);
    }

    @Override // in.swiggy.android.commons.utils.s
    public final b0 L1() {
        return this.r.L1();
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void L3() {
        this.M2 = System.currentTimeMillis();
        this.P2 = true;
        S4(false);
    }

    public final boolean L4() {
        in.swiggy.android.track.v4.data.mapwidget.model.c cVar;
        if (((Boolean) this.y2.getF87262a()).booleanValue() && (cVar = this.I2) != null) {
            in.swiggy.android.track.v4.data.immersiveads.model.a aVar = this.K2;
            boolean z = aVar.f66475a && this.y1.b != null;
            if (D4() || z) {
                in.swiggy.android.commons.utils.l lVar = new in.swiggy.android.commons.utils.l(new in.swiggy.android.track.v4.navigation.q(new com.google.android.material.bottomsheet.e(this, 6), aVar.f66475a));
                MutableLiveData mutableLiveData = this.b2;
                mutableLiveData.setValue(lVar);
                if (D4()) {
                    u4();
                }
                v4(cVar, false, true);
                if (z && cVar.f66493g) {
                    mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(s0.f66898a));
                }
                return true;
            }
        }
        return false;
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void M3() {
        in.swiggy.android.track.v4.viewmodels.immersiveads.player.a aVar;
        in.swiggy.android.track.v4.viewmodels.immersiveads.h hVar = (in.swiggy.android.track.v4.viewmodels.immersiveads.h) this.y1.b;
        if (hVar != null && (aVar = hVar.P) != null) {
            ObservableArrayList observableArrayList = hVar.z;
            ArrayList arrayList = new ArrayList();
            for (Object obj : observableArrayList) {
                if (obj instanceof in.swiggy.android.track.v4.viewmodels.immersiveads.m) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((in.swiggy.android.track.v4.viewmodels.immersiveads.m) it.next()).onRelease();
            }
            if (!aVar.f67568c.get()) {
                aVar.b.a();
            }
        }
        U3();
    }

    public final void M4(String str) {
        String widgetId;
        str.getClass();
        int i2 = 0;
        for (in.swiggy.android.mvvm.base.a aVar : this.g2) {
            aVar.getClass();
            if (aVar instanceof d0) {
                widgetId = ((d0) aVar).Y;
            } else if (aVar instanceof v) {
                widgetId = ((v) aVar).f67801d.f66510a;
            } else if (aVar instanceof x) {
                widgetId = ((x) aVar).f67811d.f66583a;
            } else if (aVar instanceof in.swiggy.android.track.v4.viewmodels.widgetvm.p) {
                widgetId = ((in.swiggy.android.track.v4.viewmodels.widgetvm.p) aVar).f67769m;
            } else if (aVar instanceof in.swiggy.android.track.v4.viewmodels.widgetvm.c) {
                widgetId = ((in.swiggy.android.track.v4.viewmodels.widgetvm.c) aVar).f67658d.f66569a;
            } else {
                widgetId = aVar instanceof in.swiggy.android.mxn.grid.basevm.d ? ((in.swiggy.android.mxn.grid.basevm.d) aVar).f59351a.getWidgetId() : null;
            }
            if (Intrinsics.e(widgetId, str)) {
                this.b2.setValue(new in.swiggy.android.commons.utils.l(new y(i2)));
            }
            i2++;
        }
        i2 = -1;
        this.b2.setValue(new in.swiggy.android.commons.utils.l(new y(i2)));
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void N3() {
        G4();
    }

    public final void N4(in.swiggy.android.track.v4.performance.b bVar) {
        bVar.getClass();
        this.x2 = bVar;
    }

    @Override // in.swiggy.android.crosspollination.feature.bottommediasheet.c
    public final in.swiggy.android.crosspollination.feature.bottommediasheet.datamodel.a O(in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.a aVar) {
        aVar.getClass();
        return ((in.swiggy.android.crosspollination.feature.bottommediasheet.e) this.d3.getF87262a()).a(aVar);
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void O3() {
        io.reactivex.processors.b bVar = this.F;
        if (bVar == null) {
            Intrinsics.l("foregroundSubject");
            throw null;
        }
        bVar.onNext(Boolean.FALSE);
        this.i2.m();
        in.swiggy.android.track.v4.viewmodels.immersiveads.h hVar = (in.swiggy.android.track.v4.viewmodels.immersiveads.h) this.y1.b;
        if (hVar != null) {
            hVar.e(-1);
            u1 u1Var = hVar.E;
            if (u1Var != null) {
                in.swiggy.android.commons.utils.p.c(u1Var);
            }
        }
        in.swiggy.android.commonsFeature.notification.c cVar = this.G;
        if (cVar == null) {
            Intrinsics.l("screenVisibilityHelper");
            throw null;
        }
        ScreenStatus screenStatus = ScreenStatus.INACTIVE;
        screenStatus.getClass();
        cVar.f32077a = screenStatus;
        in.swiggy.android.commons.utils.w.e("ScreenVisibilityHelper", screenStatus.name());
        G4();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.mvvm.aarch.a
    public final void P3() {
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new TrackOrderFragmentV4ViewModel$shouldRefreshWhenBackFromAllVouchers$$inlined$ioScope$1(this, null), 2);
        boolean z = !D4() && com.facebook.appevents.j.C((Boolean) this.T1.getValue());
        this.b2.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.track.v4.navigation.c0(z)));
        if (z) {
            y4();
        }
        io.reactivex.processors.b bVar = this.F;
        if (bVar == null) {
            Intrinsics.l("foregroundSubject");
            throw null;
        }
        bVar.onNext(Boolean.TRUE);
        this.i2.n();
        in.swiggy.android.track.v4.viewmodels.immersiveads.h hVar = (in.swiggy.android.track.v4.viewmodels.immersiveads.h) this.y1.b;
        if (hVar != null) {
            hVar.c();
        }
        ((in.swiggy.android.commons.utils.contextservice.b) this.f67604i).M(p.class, this.f67605j.getString(in.swiggy.android.track.n.showing_track_screen));
        in.swiggy.android.commonsFeature.notification.c cVar = this.G;
        if (cVar == null) {
            Intrinsics.l("screenVisibilityHelper");
            throw null;
        }
        ScreenStatus screenStatus = ScreenStatus.ACTIVE;
        screenStatus.getClass();
        cVar.f32077a = screenStatus;
        in.swiggy.android.commons.utils.w.e("ScreenVisibilityHelper", screenStatus.name());
        this.M2 = System.currentTimeMillis();
        this.P2 = true;
        S4(false);
        Lazy lazy = this.e2;
        if (lazy.isInitialized()) {
            in.swiggy.android.track.v4.viewmodels.crosssell.a aVar = (in.swiggy.android.track.v4.viewmodels.crosssell.a) lazy.getF87262a();
            in.swiggy.android.track.v4.viewmodels.crosssell.c cVar2 = aVar.b;
            in.swiggy.android.track.v4.repository.local.crosssell.a aVar2 = aVar.f67484e;
            if (aVar2 != null) {
                in.swiggy.android.instamart_base.store.m mVar = aVar2.f66992a;
                ArrayList arrayList = mVar.f54253c;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj : arrayList) {
                    StoreType storeType = ((in.swiggy.android.instamart_base.store.l) obj).f54250h;
                    Object arrayList2 = linkedHashMap.get(storeType);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        linkedHashMap.put(storeType, arrayList2);
                    }
                    ((List) arrayList2).add(obj);
                }
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    Iterable iterable = (Iterable) entry.getValue();
                    ArrayList arrayList3 = new ArrayList(kotlin.collections.b0.q(iterable, 10));
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        arrayList3.add(((in.swiggy.android.instamart_base.store.l) it.next()).f54244a);
                    }
                    cVar2.f67495e.j(arrayList3, (StoreType) entry.getKey());
                }
                cVar2.f67492a.J(mVar, aVar2.b, "track_v4");
            }
        }
    }

    public final void P4(boolean z) {
        Object next;
        ObservableField observableField;
        Iterator<T> it = this.g2.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(((in.swiggy.android.mvvm.base.a) next) instanceof d0));
        in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) next;
        d0 d0Var = aVar instanceof d0 ? (d0) aVar : null;
        if (d0Var == null || (observableField = d0Var.Z) == null) {
            return;
        }
        observableField.f(Boolean.valueOf(z));
    }

    public final void Q4(int i2, boolean z, boolean z2) {
        if (z && z2 && i2 > 0 && this.K2.f66475a) {
            c0 c0Var = this.N;
            if (c0Var == null) {
                Intrinsics.l("trackImmersiveMapTransitionState");
                throw null;
            }
            ((q0) c0Var).k(TrackImmersiveMapTransition.IN_PROGRESS);
            return;
        }
        c0 c0Var2 = this.N;
        if (c0Var2 == null) {
            Intrinsics.l("trackImmersiveMapTransitionState");
            throw null;
        }
        ((q0) c0Var2).k(TrackImmersiveMapTransition.IDLE);
    }

    @Override // in.swiggy.android.commons.utils.s
    public final z R0() {
        return this.r.R0();
    }

    public final void R4(String str) {
        String string = this.f67605j.getString(in.swiggy.android.track.n.critical_comms_dlm_error_message);
        this.b2.setValue(new in.swiggy.android.commons.utils.l(new e0(string)));
        j4().a(j4().s("track_v4", "impression-lottie/loader-api-fail", str, 9999, "-", androidx.compose.ui.unit.a.q("message", string)));
    }

    @Override // in.swiggy.android.crosspollination.feature.productexpiryalert.a
    public final void S() {
        this.b2.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.track.v4.navigation.w.f66905a));
    }

    public final void S3(boolean z, boolean z2) {
        Object next;
        if (this.K2.f66480g) {
            Iterator<T> it = this.g2.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!(((in.swiggy.android.mvvm.base.a) next) instanceof d0));
            in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) next;
            d0 d0Var = aVar instanceof d0 ? (d0) aVar : null;
            if (d0Var != null) {
                d0Var.R3(z, z2);
            }
        }
    }

    public final void S4(boolean z) {
        u1 u1Var = this.z2;
        if (u1Var != null) {
            in.swiggy.android.commons.utils.p.c(u1Var);
        }
        this.z2 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new TrackOrderFragmentV4ViewModel$startWidgetPolling$1(this, null, z), 3);
    }

    public final boolean T3(List list) {
        if (!list.isEmpty() && !(list.get(0) instanceof in.swiggy.android.track.v4.data.a)) {
            return false;
        }
        this.f67599d.getClass();
        list.getClass();
        boolean zIsEmpty = list.isEmpty();
        MutableLiveData mutableLiveData = this.b2;
        if (!zIsEmpty && (list.get(0) instanceof in.swiggy.android.track.v4.data.a)) {
            Object obj = list.get(0);
            obj.getClass();
            in.swiggy.android.track.v4.data.a aVar = (in.swiggy.android.track.v4.data.a) obj;
            in.swiggy.android.tejas.commons.error.s sVar = aVar.f66415a;
            if ((sVar instanceof in.swiggy.android.tejas.commons.error.c) && ((in.swiggy.android.tejas.commons.error.c) sVar).a() == 501 && aVar.b) {
                in.swiggy.android.track.v4.repository.e eVar = this.f67600e;
                if (eVar.b != TrackOrderType.GIFTING) {
                    mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new k1(eVar.f66964a)));
                    return false;
                }
            }
        }
        this.C1.setValue(Boolean.FALSE);
        this.T1.setValue(Boolean.TRUE);
        X3().S3(null, "-");
        a4();
        if (ThemeType.DEFAULT == ThemeType.TOING) {
            MutableLiveData mutableLiveData2 = (MutableLiveData) this.V1.getF87262a();
            int i2 = in.swiggy.android.viewmodelfactoryutils.k.empty_home_response_title;
            in.swiggy.android.mvvm.services.k kVar = this.f67605j;
            mutableLiveData2.setValue(kVar.getString(i2));
            ((MutableLiveData) this.W1.getF87262a()).setValue(kVar.getString(in.swiggy.android.viewmodelfactoryutils.k.empty_home_response_subtitle));
            ((MutableLiveData) this.X1.getF87262a()).setValue(ButtonType.Primary);
            ((MutableLiveData) this.Z1.getF87262a()).setValue(Integer.valueOf((int) kVar.s(in.swiggy.android.commonsui.ui.g.dimen_200dp)));
            ((MutableLiveData) this.a2.getF87262a()).setValue(Integer.valueOf((int) kVar.s(in.swiggy.android.commonsui.ui.g.dimen_200dp)));
        }
        q4();
        mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.track.v4.navigation.p.f66892a));
        U3();
        this.g2.clear();
        ((in.swiggy.android.analytics.newrelic.b) this.o.get()).d(this.f67606k);
        return true;
    }

    public final void T4() {
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new TrackOrderFragmentV4ViewModel$stopWidgetPolling$$inlined$launch$1(this, null), 2);
    }

    public final void U3() {
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.g2) {
            if (obj instanceof in.swiggy.swiggy.mxn_kit.interfaces.b) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.swiggy.mxn_kit.interfaces.b) it.next()).onDestroy();
        }
    }

    public final void U4(TrackDlmUpdateRequest trackDlmUpdateRequest, String str) {
        str.getClass();
        u1 u1Var = this.t2;
        if (u1Var == null || !u1Var.a()) {
            String str2 = this.f67600e.f66964a;
            if (trackDlmUpdateRequest == null || !Intrinsics.e(trackDlmUpdateRequest.getOrderId(), str2)) {
                R4(str2);
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : this.g2) {
                if (obj instanceof in.swiggy.android.track.v4.viewmodels.widgetvm.q) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((in.swiggy.android.track.v4.viewmodels.widgetvm.q) it.next()).Y3(str);
            }
            this.t2 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new TrackOrderFragmentV4ViewModel$updateDlmIssue$2(this, trackDlmUpdateRequest, arrayList, null), 3);
        }
    }

    public final void V3() {
        this.t = null;
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.g2) {
            if (obj instanceof d0) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((d0) it.next()).I = null;
        }
    }

    public final void V4(in.swiggy.android.track.v4.data.toolbarwidget.model.b bVar) {
        String str = bVar.f66676d;
        int i2 = in.swiggy.android.commonsui.ui.g.dimen_36dp;
        in.swiggy.android.mvvm.services.k kVar = this.f67605j;
        int iN = kVar.n(i2);
        int iN2 = kVar.n(in.swiggy.android.commonsui.ui.g.dimen_34dp);
        this.m2.setValue(in.swiggy.android.commons.utils.contextservice.c.l(this.f67604i, iN2, iN, str, null, 56));
        this.n2.setValue(in.swiggy.android.commons.utils.contextservice.c.l(this.f67604i, iN2, iN, bVar.f66677e, null, 56));
    }

    public final ListingCardEntity W3(ListingCardEntity listingCardEntity) {
        if (!(listingCardEntity instanceof in.swiggy.android.tejas.feature.trackv4.d)) {
            return listingCardEntity;
        }
        AnyMessage anyMessageA = ((in.swiggy.android.tejas.feature.trackv4.d) listingCardEntity).a();
        this.f67599d.getClass();
        if (anyMessageA == null || anyMessageA.equals(new AnyMessage("", null, 2, null))) {
            return new in.swiggy.android.track.v4.data.c();
        }
        if (anyMessageA == null) {
            return null;
        }
        in.swiggy.android.track.v4.performance.c cVarA = ((in.swiggy.android.track.v4.performance.d) this.s.get()).a();
        boolean z = cVarA.f66927a && cVarA.f66929d;
        z2 z2Var = this.f67603h;
        in.swiggy.android.tejas.commons.transformers.c cVar = (in.swiggy.android.tejas.commons.transformers.c) z2Var.o;
        in.swiggy.android.tejas.commons.transformers.c cVar2 = (in.swiggy.android.tejas.commons.transformers.c) z2Var.n;
        in.swiggy.android.tejas.commons.transformers.c cVar3 = (in.swiggy.android.tejas.commons.transformers.c) z2Var.f40685m;
        in.swiggy.android.tejas.commons.transformers.c cVar4 = (in.swiggy.android.tejas.commons.transformers.c) z2Var.f40684l;
        in.swiggy.android.tejas.commons.transformers.c cVar5 = (in.swiggy.android.tejas.commons.transformers.c) z2Var.f40683k;
        in.swiggy.android.tejas.commons.transformers.c cVar6 = (in.swiggy.android.tejas.commons.transformers.c) z2Var.f40681i;
        in.swiggy.android.tejas.commons.transformers.c cVar7 = (in.swiggy.android.tejas.commons.transformers.c) z2Var.f40682j;
        in.swiggy.android.tejas.commons.transformers.c cVar8 = (in.swiggy.android.tejas.commons.transformers.c) z2Var.f40680h;
        in.swiggy.android.tejas.commons.transformers.c cVar9 = (in.swiggy.android.tejas.commons.transformers.c) z2Var.f40679g;
        in.swiggy.android.tejas.commons.transformers.c cVar10 = (in.swiggy.android.tejas.commons.transformers.c) z2Var.f40678f;
        in.swiggy.android.tejas.commons.transformers.c cVar11 = (in.swiggy.android.tejas.commons.transformers.c) z2Var.f40677e;
        in.swiggy.android.tejas.commons.transformers.c cVar12 = (in.swiggy.android.tejas.commons.transformers.c) z2Var.f40676d;
        boolean z2 = z;
        in.swiggy.android.tejas.commons.transformers.c cVar13 = (in.swiggy.android.tejas.commons.transformers.c) z2Var.f40675c;
        in.swiggy.android.tejas.commons.transformers.c cVar14 = (in.swiggy.android.tejas.commons.transformers.c) z2Var.b;
        in.swiggy.android.tejas.commons.transformers.c cVar15 = (in.swiggy.android.tejas.commons.transformers.c) z2Var.f40674a;
        if (!z2) {
            ProtoAdapter<TrackToolbarWidget> protoAdapter = TrackToolbarWidget.ADAPTER;
            if (anyMessageA.unpackOrNull(protoAdapter) != null) {
                return (ListingCardEntity) cVar15.transform(anyMessageA.unpack(protoAdapter));
            }
            ProtoAdapter<MapWidget> protoAdapter2 = MapWidget.ADAPTER;
            if (anyMessageA.unpackOrNull(protoAdapter2) != null) {
                return (ListingCardEntity) cVar14.transform(anyMessageA.unpack(protoAdapter2));
            }
            ProtoAdapter<NBAWidget> protoAdapter3 = NBAWidget.ADAPTER;
            if (anyMessageA.unpackOrNull(protoAdapter3) != null) {
                return (ListingCardEntity) cVar13.transform(anyMessageA.unpack(protoAdapter3));
            }
            ProtoAdapter<CriticalCommsWidget> protoAdapter4 = CriticalCommsWidget.ADAPTER;
            if (anyMessageA.unpackOrNull(protoAdapter4) != null) {
                return (ListingCardEntity) cVar12.transform(anyMessageA.unpack(protoAdapter4));
            }
            ProtoAdapter<ActionableInfoPanel> protoAdapter5 = ActionableInfoPanel.ADAPTER;
            if (anyMessageA.unpackOrNull(protoAdapter5) != null) {
                return (ListingCardEntity) cVar11.transform(anyMessageA.unpack(protoAdapter5));
            }
            ProtoAdapter<StatusCard> protoAdapter6 = StatusCard.ADAPTER;
            if (anyMessageA.unpackOrNull(protoAdapter6) != null) {
                return (ListingCardEntity) cVar10.transform(anyMessageA.unpack(protoAdapter6));
            }
            ProtoAdapter<FYIBanner> protoAdapter7 = FYIBanner.ADAPTER;
            if (anyMessageA.unpackOrNull(protoAdapter7) != null) {
                return (ListingCardEntity) cVar9.transform(anyMessageA.unpack(protoAdapter7));
            }
            ProtoAdapter<FYIBannerGroup> protoAdapter8 = FYIBannerGroup.ADAPTER;
            if (anyMessageA.unpackOrNull(protoAdapter8) != null) {
                return (ListingCardEntity) cVar8.transform(anyMessageA.unpack(protoAdapter8));
            }
            ProtoAdapter<TextInfoWidget> protoAdapter9 = TextInfoWidget.ADAPTER;
            if (anyMessageA.unpackOrNull(protoAdapter9) != null) {
                return (ListingCardEntity) cVar7.transform(anyMessageA.unpack(protoAdapter9));
            }
            ProtoAdapter<TrackOrderItemsSummary> protoAdapter10 = TrackOrderItemsSummary.ADAPTER;
            if (anyMessageA.unpackOrNull(protoAdapter10) != null) {
                return (ListingCardEntity) cVar6.transform(anyMessageA.unpack(protoAdapter10));
            }
            ProtoAdapter<CardList> protoAdapter11 = CardList.ADAPTER;
            if (anyMessageA.unpackOrNull(protoAdapter11) != null) {
                return (ListingCardEntity) cVar5.transform(new in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.e("", "", (CardList) anyMessageA.unpack(protoAdapter11)));
            }
            ProtoAdapter<CalloutWidget> protoAdapter12 = CalloutWidget.ADAPTER;
            if (anyMessageA.unpackOrNull(protoAdapter12) != null) {
                return (ListingCardEntity) cVar4.transform(anyMessageA.unpack(protoAdapter12));
            }
            ProtoAdapter<OrderItemsCalloutWidget> protoAdapter13 = OrderItemsCalloutWidget.ADAPTER;
            if (anyMessageA.unpackOrNull(protoAdapter13) != null) {
                return (ListingCardEntity) cVar3.transform(anyMessageA.unpack(protoAdapter13));
            }
            ProtoAdapter<TrackOrderOTPVerification> protoAdapter14 = TrackOrderOTPVerification.ADAPTER;
            if (anyMessageA.unpackOrNull(protoAdapter14) != null) {
                return (ListingCardEntity) cVar2.transform(anyMessageA.unpack(protoAdapter14));
            }
            ProtoAdapter<FaqsWidget> protoAdapter15 = FaqsWidget.ADAPTER;
            return anyMessageA.unpackOrNull(protoAdapter15) != null ? (ListingCardEntity) cVar.transform(anyMessageA.unpack(protoAdapter15)) : new in.swiggy.android.track.v4.data.b();
        }
        String typeUrl = anyMessageA.getTypeUrl();
        ProtoAdapter<TrackToolbarWidget> protoAdapter16 = TrackToolbarWidget.ADAPTER;
        if (Intrinsics.e(typeUrl, protoAdapter16.getTypeUrl())) {
            return (ListingCardEntity) cVar15.transform(anyMessageA.unpack(protoAdapter16));
        }
        ProtoAdapter<MapWidget> protoAdapter17 = MapWidget.ADAPTER;
        if (Intrinsics.e(typeUrl, protoAdapter17.getTypeUrl())) {
            return (ListingCardEntity) cVar14.transform(anyMessageA.unpack(protoAdapter17));
        }
        ProtoAdapter<NBAWidget> protoAdapter18 = NBAWidget.ADAPTER;
        if (Intrinsics.e(typeUrl, protoAdapter18.getTypeUrl())) {
            return (ListingCardEntity) cVar13.transform(anyMessageA.unpack(protoAdapter18));
        }
        ProtoAdapter<CriticalCommsWidget> protoAdapter19 = CriticalCommsWidget.ADAPTER;
        if (Intrinsics.e(typeUrl, protoAdapter19.getTypeUrl())) {
            return (ListingCardEntity) cVar12.transform(anyMessageA.unpack(protoAdapter19));
        }
        ProtoAdapter<ActionableInfoPanel> protoAdapter20 = ActionableInfoPanel.ADAPTER;
        if (Intrinsics.e(typeUrl, protoAdapter20.getTypeUrl())) {
            return (ListingCardEntity) cVar11.transform(anyMessageA.unpack(protoAdapter20));
        }
        ProtoAdapter<StatusCard> protoAdapter21 = StatusCard.ADAPTER;
        if (Intrinsics.e(typeUrl, protoAdapter21.getTypeUrl())) {
            return (ListingCardEntity) cVar10.transform(anyMessageA.unpack(protoAdapter21));
        }
        ProtoAdapter<FYIBanner> protoAdapter22 = FYIBanner.ADAPTER;
        if (Intrinsics.e(typeUrl, protoAdapter22.getTypeUrl())) {
            return (ListingCardEntity) cVar9.transform(anyMessageA.unpack(protoAdapter22));
        }
        ProtoAdapter<FYIBannerGroup> protoAdapter23 = FYIBannerGroup.ADAPTER;
        if (Intrinsics.e(typeUrl, protoAdapter23.getTypeUrl())) {
            return (ListingCardEntity) cVar8.transform(anyMessageA.unpack(protoAdapter23));
        }
        ProtoAdapter<TextInfoWidget> protoAdapter24 = TextInfoWidget.ADAPTER;
        if (Intrinsics.e(typeUrl, protoAdapter24.getTypeUrl())) {
            return (ListingCardEntity) cVar7.transform(anyMessageA.unpack(protoAdapter24));
        }
        ProtoAdapter<TrackOrderItemsSummary> protoAdapter25 = TrackOrderItemsSummary.ADAPTER;
        if (Intrinsics.e(typeUrl, protoAdapter25.getTypeUrl())) {
            return (ListingCardEntity) cVar6.transform(anyMessageA.unpack(protoAdapter25));
        }
        ProtoAdapter<CardList> protoAdapter26 = CardList.ADAPTER;
        if (Intrinsics.e(typeUrl, protoAdapter26.getTypeUrl())) {
            return (ListingCardEntity) cVar5.transform(new in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.e("", "", (CardList) anyMessageA.unpack(protoAdapter26)));
        }
        ProtoAdapter<CalloutWidget> protoAdapter27 = CalloutWidget.ADAPTER;
        if (Intrinsics.e(typeUrl, protoAdapter27.getTypeUrl())) {
            return (ListingCardEntity) cVar4.transform(anyMessageA.unpack(protoAdapter27));
        }
        ProtoAdapter<OrderItemsCalloutWidget> protoAdapter28 = OrderItemsCalloutWidget.ADAPTER;
        if (Intrinsics.e(typeUrl, protoAdapter28.getTypeUrl())) {
            return (ListingCardEntity) cVar3.transform(anyMessageA.unpack(protoAdapter28));
        }
        ProtoAdapter<TrackOrderOTPVerification> protoAdapter29 = TrackOrderOTPVerification.ADAPTER;
        if (Intrinsics.e(typeUrl, protoAdapter29.getTypeUrl())) {
            return (ListingCardEntity) cVar2.transform(anyMessageA.unpack(protoAdapter29));
        }
        ProtoAdapter<FaqsWidget> protoAdapter30 = FaqsWidget.ADAPTER;
        return Intrinsics.e(typeUrl, protoAdapter30.getTypeUrl()) ? (ListingCardEntity) cVar.transform(anyMessageA.unpack(protoAdapter30)) : new in.swiggy.android.track.v4.data.b();
    }

    public final void W4() {
        ArrayList arrayList;
        in.swiggy.android.track.v4.repository.j jVar = this.f67599d;
        jVar.getClass();
        in.swiggy.android.track.v4.repository.local.a aVar = this.q2;
        aVar.getClass();
        in.swiggy.android.track.v4.repository.a aVar2 = jVar.b;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = ((List) aVar2.f66961a).iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.track.v4.repository.local.b) it.next()).d(arrayList2, aVar);
        }
        ArrayList arrayListE = null;
        if (!arrayList2.isEmpty() && (arrayList = jVar.f66976f) != null) {
            arrayListE = jVar.e(arrayList, arrayList2);
        }
        if (arrayListE != null) {
            B4(arrayListE);
        }
    }

    public final in.swiggy.android.track.v4.viewmodels.widgetvm.a X3() {
        return (in.swiggy.android.track.v4.viewmodels.widgetvm.a) this.d2.getF87262a();
    }

    @Override // in.swiggy.android.mxn.feature.floatingwidget.a
    public final void Y2() {
        this.b2.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.track.v4.navigation.v.f66903a));
    }

    public final MutableLiveData Y3() {
        return this.Y1;
    }

    @Override // in.swiggy.android.commons.utils.s
    public final z Z2() {
        return this.r.Z2();
    }

    public final in.swiggy.android.track.v4.data.toolbarwidget.model.b Z3(in.swiggy.android.track.v4.data.toolbarwidget.model.d dVar) {
        Object next;
        ArrayList arrayList = dVar.f66690j;
        in.swiggy.android.track.v4.data.toolbarwidget.model.b bVar = dVar.f66686f;
        if (!arrayList.isEmpty()) {
            String str = this.f67600e.f66964a;
            Iterator it = dVar.f66690j.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.e(((in.swiggy.android.track.v4.data.toolbarwidget.model.c) next).f66678a, str));
            in.swiggy.android.track.v4.data.toolbarwidget.model.c cVar = (in.swiggy.android.track.v4.data.toolbarwidget.model.c) next;
            in.swiggy.android.track.v4.data.toolbarwidget.model.b bVar2 = cVar != null ? cVar.f66679c : null;
            if (bVar2 != null) {
                in.swiggy.android.track.v4.data.toolbarwidget.model.b bVar3 = bVar2.f66674a.isEmpty() ? null : bVar2;
                if (bVar3 != null) {
                    return bVar3;
                }
            }
        }
        return bVar;
    }

    public final in.swiggy.android.differentialapps.b a4() {
        in.swiggy.android.differentialapps.b bVar = this.L;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("differentialAppExperienceProvider");
        throw null;
    }

    public final MutableLiveData b4() {
        return this.T1;
    }

    public final in.swiggy.android.track.v4.data.immersiveads.model.a c4() {
        return this.K2;
    }

    public final dagger.a d4() {
        dagger.a aVar = this.B;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("mSharedPreferences");
        throw null;
    }

    public final Boolean e4() {
        return this.G2;
    }

    public final LiveData f4() {
        return this.n.f();
    }

    public final LiveData g4() {
        return this.f67608m.f66852a;
    }

    @Override // in.swiggy.android.commons.utils.s
    public final z getDefault() {
        return this.r.getDefault();
    }

    public final boolean h4() {
        Boolean boolValueOf;
        Object next;
        Iterator<T> it = this.g2.iterator();
        do {
            boolValueOf = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(((in.swiggy.android.mvvm.base.a) next) instanceof d0));
        in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) next;
        d0 d0Var = aVar instanceof d0 ? (d0) aVar : null;
        if (d0Var != null) {
            boolValueOf = Boolean.valueOf(d0Var.L.b == 0 || d0Var.M.b == 0);
        }
        return Intrinsics.e(boolValueOf, Boolean.TRUE);
    }

    public final in.swiggy.android.tejas.feature.overlay.a i4() {
        in.swiggy.android.tejas.feature.overlay.a aVar = this.S;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("overlayDataProvider");
        throw null;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        u1 u1Var = this.w2;
        if (u1Var != null) {
            u1Var.e(null);
        }
        kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(this);
        in.swiggy.android.commons.utils.s sVar = this.r;
        this.w2 = kotlinx.coroutines.n.w(viewModelScope, sVar.R0(), null, new TrackOrderFragmentV4ViewModel$init$1(this, null), 2);
        IFeatureFlags iFeatureFlags = this.f67602g;
        this.f67599d.f66978h = com.facebook.appevents.j.U(Long.parseLong("30000"), iFeatureFlags.getValue("track_widgetisation_order_poll_duration"));
        ((in.swiggy.android.track.v4.usecase.forceRefresh.b) l4().get()).f67345k.z(this.V2);
        C4(this, TrackRefreshType.REGULAR, ((in.swiggy.android.track.v4.performance.d) this.s.get()).a().a(), null, 4);
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new TrackOrderFragmentV4ViewModel$clearScratchCardCouponScratchedState$$inlined$ioScope$1(this, null), 2);
        int i2 = 0;
        if (com.facebook.appevents.j.O(iFeatureFlags.getValue("order_status_pn_force_refresh_parser_enforced"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false))) {
            u1 u1Var2 = this.v2;
            if (u1Var2 != null) {
                u1Var2.e(null);
            }
            this.v2 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), sVar.getDefault(), null, new TrackOrderFragmentV4ViewModel$subscribeOrderStatusPnForceRefresh$1(this, null), 2);
        }
        i4().g(new k(this, i2));
        i4().f(new l(this, 0));
    }

    public final in.swiggy.android.analytics.interfaces.a j4() {
        in.swiggy.android.analytics.interfaces.a aVar = this.x;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("swiggyEventHandler");
        throw null;
    }

    @Override // in.swiggy.android.crosspollination.feature.bottommediasheet.datamodel.b
    public final ObservableField k1() {
        return this.c3;
    }

    public final MutableLiveData k4() {
        return this.c2;
    }

    public final dagger.a l4() {
        dagger.a aVar = this.P;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("trackForceRefreshUseCase");
        throw null;
    }

    @Override // in.swiggy.android.crosspollination.feature.bottommediasheet.c
    public final int m0() {
        return 0;
    }

    public final c0 m4() {
        c0 c0Var = this.M;
        if (c0Var != null) {
            return c0Var;
        }
        Intrinsics.l("trackPopupState");
        throw null;
    }

    @Override // in.swiggy.android.crosspollination.feature.bottommediasheet.c
    public final void n3(in.swiggy.android.crosspollination.feature.bottommediasheet.datamodel.a aVar) {
        this.c3.f(aVar);
    }

    public final dagger.a n4() {
        dagger.a aVar = this.w;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("viewModelFactory");
        throw null;
    }

    public final in.swiggy.android.mvvm.base.a o4(int i2, ListingCardEntity listingCardEntity) {
        Object obj = n4().get();
        obj.getClass();
        a4();
        in.swiggy.android.mvvm.base.a aVarB = in.swiggy.android.viewmodelfactoryutils.e.b((in.swiggy.android.viewmodelfactoryutils.e) obj, i2, listingCardEntity, this.g2, null, BusinessLine.Food, null, null, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE);
        if (aVarB == null) {
            dagger.a aVar = this.v;
            if (aVar == null) {
                Intrinsics.l("widgetRegistry");
                throw null;
            }
            Object obj2 = aVar.get();
            obj2.getClass();
            aVarB = in.swiggy.android.listingkit.widgets.c.b((in.swiggy.android.listingkit.widgets.c) obj2, i2, listingCardEntity, null, null, null, null, 60);
        }
        if (!(aVarB instanceof in.swiggy.android.clusterwidget.k)) {
            if (aVarB instanceof in.swiggy.android.mxn.feature.habitforming.b) {
                ((in.swiggy.android.mxn.feature.habitforming.b) aVarB).I = new l(this, 1);
            }
            return aVarB;
        }
        in.swiggy.android.clusterwidget.k kVar = (in.swiggy.android.clusterwidget.k) aVarB;
        dagger.a aVar2 = this.v;
        if (aVar2 == null) {
            Intrinsics.l("widgetRegistry");
            throw null;
        }
        Object obj3 = aVar2.get();
        obj3.getClass();
        in.swiggy.android.listingkit.widgets.c cVar = (in.swiggy.android.listingkit.widgets.c) obj3;
        Set setB = x0.b(n4().get());
        ImmutableMap immutableMap = this.A;
        if (immutableMap == null) {
            Intrinsics.l("listingCardFactoryMap");
            throw null;
        }
        in.swiggy.android.viewmodelfactoryutils.b bVar = this.z;
        if (bVar == null) {
            Intrinsics.l("entityInstrumentor");
            throw null;
        }
        in.swiggy.android.clusterwidget.k.I0(kVar, cVar, new in.swiggy.android.viewmodelfactoryutils.l(setB, immutableMap, bVar, this.f67606k), p0.e(new Pair(kotlin.jvm.internal.q.a(in.swiggy.android.mxn.grid.nativemxn.u.class), WidgetVariant.VARIANT_TRACK_CROSS_SELL)), (HashMap) this.o2.getF87262a(), null, 112);
        kVar.n();
        return aVarB;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        i4().g(null);
        i4().f(null);
        ((in.swiggy.android.track.v4.usecase.forceRefresh.b) l4().get()).f67345k.y3(this.V2);
        in.swiggy.android.track.v4.usecase.forceRefresh.b bVar = (in.swiggy.android.track.v4.usecase.forceRefresh.b) l4().get();
        u1 u1Var = bVar.f67346l;
        if (u1Var != null) {
            u1Var.e(null);
        }
        kotlinx.coroutines.n.h(bVar.f67338d, null);
        super.onCleared();
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public final void onDestroy() {
        u1 u1Var = this.w2;
        if (u1Var != null) {
            u1Var.e(null);
        }
        u1 u1Var2 = this.t2;
        if (u1Var2 != null) {
            u1Var2.e(null);
        }
        in.swiggy.android.track.v4.viewmodels.immersiveads.h hVar = (in.swiggy.android.track.v4.viewmodels.immersiveads.h) this.y1.b;
        if (hVar != null) {
            hVar.onRelease();
        }
        T4();
        this.u = null;
    }

    public final void p4(RelayVendorRequest relayVendorRequest) {
        u1 u1Var = this.T2;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.T2 = kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new TrackOrderFragmentV4ViewModel$handleConnectToDoctor$1(this, relayVendorRequest, null), 3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void q4() {
        in.swiggy.android.track.v4.viewmodels.immersiveads.h hVar;
        MutableLiveData mutableLiveData = this.T1;
        Boolean bool = (Boolean) mutableLiveData.getValue();
        Boolean bool2 = Boolean.TRUE;
        boolean zE = Intrinsics.e(bool, bool2);
        ObservableField observableField = this.y1;
        if (zE) {
            in.swiggy.android.track.v4.viewmodels.immersiveads.h hVar2 = (in.swiggy.android.track.v4.viewmodels.immersiveads.h) observableField.b;
            if (hVar2 != null) {
                hVar2.e(-1);
                u1 u1Var = hVar2.E;
                if (u1Var != null) {
                    in.swiggy.android.commons.utils.p.c(u1Var);
                }
            }
        } else {
            in.swiggy.android.track.v4.viewmodels.immersiveads.h hVar3 = (in.swiggy.android.track.v4.viewmodels.immersiveads.h) observableField.b;
            if (hVar3 != null) {
                hVar3.c();
            }
        }
        if (D4()) {
            return;
        }
        this.b2.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.track.v4.navigation.c0(!Intrinsics.e((Boolean) mutableLiveData.getValue(), bool2))));
        if (!com.facebook.appevents.j.C((Boolean) mutableLiveData.getValue()) || (hVar = (in.swiggy.android.track.v4.viewmodels.immersiveads.h) observableField.b) == null) {
            return;
        }
        Integer num = (Integer) hVar.H.b;
        hVar.k(num != null ? num.intValue() : 0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object r4(boolean z, ContinuationImpl continuationImpl) {
        TrackOrderFragmentV4ViewModel$handleImmersiveAdsLottie$1 trackOrderFragmentV4ViewModel$handleImmersiveAdsLottie$1;
        ObservableField observableField;
        Integer num;
        if (continuationImpl instanceof TrackOrderFragmentV4ViewModel$handleImmersiveAdsLottie$1) {
            trackOrderFragmentV4ViewModel$handleImmersiveAdsLottie$1 = (TrackOrderFragmentV4ViewModel$handleImmersiveAdsLottie$1) continuationImpl;
            int i2 = trackOrderFragmentV4ViewModel$handleImmersiveAdsLottie$1.f67367d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                trackOrderFragmentV4ViewModel$handleImmersiveAdsLottie$1.f67367d = i2 - Integer.MIN_VALUE;
            } else {
                trackOrderFragmentV4ViewModel$handleImmersiveAdsLottie$1 = new TrackOrderFragmentV4ViewModel$handleImmersiveAdsLottie$1(this, continuationImpl);
            }
        } else {
            trackOrderFragmentV4ViewModel$handleImmersiveAdsLottie$1 = new TrackOrderFragmentV4ViewModel$handleImmersiveAdsLottie$1(this, continuationImpl);
        }
        Object obj = trackOrderFragmentV4ViewModel$handleImmersiveAdsLottie$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = trackOrderFragmentV4ViewModel$handleImmersiveAdsLottie$1.f67367d;
        if (i3 == 0) {
            kotlin.l.b(obj);
            CoroutineContext coroutineContextI = com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c());
            TrackOrderFragmentV4ViewModel$handleImmersiveAdsLottie$$inlined$ioWith$1 trackOrderFragmentV4ViewModel$handleImmersiveAdsLottie$$inlined$ioWith$1 = new TrackOrderFragmentV4ViewModel$handleImmersiveAdsLottie$$inlined$ioWith$1(2, null);
            trackOrderFragmentV4ViewModel$handleImmersiveAdsLottie$1.f67365a = z;
            trackOrderFragmentV4ViewModel$handleImmersiveAdsLottie$1.f67367d = 1;
            if (kotlinx.coroutines.n.D(coroutineContextI, trackOrderFragmentV4ViewModel$handleImmersiveAdsLottie$$inlined$ioWith$1, trackOrderFragmentV4ViewModel$handleImmersiveAdsLottie$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = trackOrderFragmentV4ViewModel$handleImmersiveAdsLottie$1.f67365a;
            kotlin.l.b(obj);
        }
        ObservableField observableField2 = this.y1;
        in.swiggy.android.track.v4.viewmodels.immersiveads.h hVar = (in.swiggy.android.track.v4.viewmodels.immersiveads.h) observableField2.b;
        int iIntValue = (hVar == null || (observableField = hVar.H) == null || (num = (Integer) observableField.b) == null) ? 0 : num.intValue();
        Object obj2 = observableField2.b;
        if (z) {
            in.swiggy.android.track.v4.viewmodels.immersiveads.h hVar2 = (in.swiggy.android.track.v4.viewmodels.immersiveads.h) obj2;
            if (hVar2 != null) {
                hVar2.d(-1);
            }
        } else {
            in.swiggy.android.track.v4.viewmodels.immersiveads.h hVar3 = (in.swiggy.android.track.v4.viewmodels.immersiveads.h) obj2;
            if (hVar3 != null) {
                hVar3.d(iIntValue);
            }
        }
        return Unit.f87273a;
    }

    public final void s4(boolean z) {
        ObservableField observableField = this.y1;
        if (!z) {
            in.swiggy.android.track.v4.viewmodels.immersiveads.h hVar = (in.swiggy.android.track.v4.viewmodels.immersiveads.h) observableField.b;
            if (hVar != null) {
                hVar.C = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                Integer num = (Integer) hVar.H.b;
                hVar.D = hVar.a(num != null ? num.intValue() : 0);
                hVar.h();
                return;
            }
            return;
        }
        in.swiggy.android.track.v4.viewmodels.immersiveads.h hVar2 = (in.swiggy.android.track.v4.viewmodels.immersiveads.h) observableField.b;
        if (hVar2 != null) {
            hVar2.C = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            hVar2.D = Integer.MAX_VALUE;
            u1 u1Var = hVar2.E;
            if (u1Var != null) {
                in.swiggy.android.commons.utils.p.c(u1Var);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object t4(boolean z, ContinuationImpl continuationImpl) {
        TrackOrderFragmentV4ViewModel$handleImmersiveAdsVideo$1 trackOrderFragmentV4ViewModel$handleImmersiveAdsVideo$1;
        if (continuationImpl instanceof TrackOrderFragmentV4ViewModel$handleImmersiveAdsVideo$1) {
            trackOrderFragmentV4ViewModel$handleImmersiveAdsVideo$1 = (TrackOrderFragmentV4ViewModel$handleImmersiveAdsVideo$1) continuationImpl;
            int i2 = trackOrderFragmentV4ViewModel$handleImmersiveAdsVideo$1.f67371d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                trackOrderFragmentV4ViewModel$handleImmersiveAdsVideo$1.f67371d = i2 - Integer.MIN_VALUE;
            } else {
                trackOrderFragmentV4ViewModel$handleImmersiveAdsVideo$1 = new TrackOrderFragmentV4ViewModel$handleImmersiveAdsVideo$1(this, continuationImpl);
            }
        } else {
            trackOrderFragmentV4ViewModel$handleImmersiveAdsVideo$1 = new TrackOrderFragmentV4ViewModel$handleImmersiveAdsVideo$1(this, continuationImpl);
        }
        Object obj = trackOrderFragmentV4ViewModel$handleImmersiveAdsVideo$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = trackOrderFragmentV4ViewModel$handleImmersiveAdsVideo$1.f67371d;
        if (i3 == 0) {
            kotlin.l.b(obj);
            CoroutineContext coroutineContextI = com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c());
            TrackOrderFragmentV4ViewModel$handleImmersiveAdsVideo$$inlined$ioWith$1 trackOrderFragmentV4ViewModel$handleImmersiveAdsVideo$$inlined$ioWith$1 = new TrackOrderFragmentV4ViewModel$handleImmersiveAdsVideo$$inlined$ioWith$1(2, null);
            trackOrderFragmentV4ViewModel$handleImmersiveAdsVideo$1.f67369a = z;
            trackOrderFragmentV4ViewModel$handleImmersiveAdsVideo$1.f67371d = 1;
            if (kotlinx.coroutines.n.D(coroutineContextI, trackOrderFragmentV4ViewModel$handleImmersiveAdsVideo$$inlined$ioWith$1, trackOrderFragmentV4ViewModel$handleImmersiveAdsVideo$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = trackOrderFragmentV4ViewModel$handleImmersiveAdsVideo$1.f67369a;
            kotlin.l.b(obj);
        }
        ObservableField observableField = this.y1;
        if (z) {
            in.swiggy.android.track.v4.viewmodels.immersiveads.h hVar = (in.swiggy.android.track.v4.viewmodels.immersiveads.h) observableField.b;
            if (hVar != null) {
                hVar.e(-1);
            }
        } else {
            in.swiggy.android.track.v4.viewmodels.immersiveads.h hVar2 = (in.swiggy.android.track.v4.viewmodels.immersiveads.h) observableField.b;
            if (hVar2 != null) {
                Integer num = (Integer) hVar2.H.b;
                hVar2.e(num != null ? num.intValue() : -1);
            }
        }
        return Unit.f87273a;
    }

    public final void u4() {
        this.b2.setValue(new in.swiggy.android.commons.utils.l(k0.f66881a));
        O4(this, true, 6);
        in.swiggy.android.track.v4.repository.e eVar = this.f67600e;
        in.swiggy.android.track.v4.repository.f fVar = eVar.f66965c;
        String string = TrackDisplayState.TRACK_DISPLAY_STATE_MAPS.toString();
        String str = fVar.f66967a;
        String str2 = fVar.b;
        long j2 = fVar.f66969d;
        str.getClass();
        str2.getClass();
        string.getClass();
        eVar.f66965c = new in.swiggy.android.track.v4.repository.f(j2, str, str2, string);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r25v0, types: [java.lang.Throwable, java.util.concurrent.CancellationException, kotlinx.coroutines.CoroutineStart] */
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
    public final void v4(in.swiggy.android.track.v4.data.mapwidget.model.c cVar, boolean z, boolean z2) {
        int debounce_duration;
        char c2;
        Object obj;
        List list;
        List list2;
        List list3;
        List list4;
        in.swiggy.android.track.v4.data.mapwidget.model.e eVar;
        in.swiggy.android.track.v4.data.mapwidget.model.e eVar2;
        this.I2 = cVar;
        this.p1 = cVar.f66497k;
        boolean z3 = cVar.f66493g;
        this.G2 = Boolean.valueOf(z3);
        in.swiggy.android.track.v4.usecase.forceRefresh.b bVar = (in.swiggy.android.track.v4.usecase.forceRefresh.b) l4().get();
        RefreshView refreshView = cVar.s;
        if (refreshView != null) {
            bVar.getClass();
            debounce_duration = refreshView.getDebounce_duration();
        } else {
            debounce_duration = 0;
        }
        bVar.f67344j = debounce_duration;
        bVar.f67345k.f(refreshView != null);
        HashMap mapE = p0.e(new Pair("id", cVar.f66488a));
        in.swiggy.android.track.v4.navigation.x xVar = in.swiggy.android.track.v4.navigation.x.f66907a;
        MutableLiveData mutableLiveData = this.b2;
        if (z3) {
            mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new d1(cVar.f66498l)));
            if ((z || this.e1 == 6) && D4()) {
                mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new g1(cVar.f66497k)));
            }
            if (z) {
                mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(xVar));
            }
            mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.track.v4.navigation.j0.f66877a));
            mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.track.v4.navigation.n.f66889a));
            mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new b1(cVar)));
            MapSourceDestinationPolylineType mapSourceDestinationPolylineType = cVar.f66492f;
            if (mapSourceDestinationPolylineType != MapSourceDestinationPolylineType.NONE) {
                mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new a1(mapSourceDestinationPolylineType)));
            } else {
                mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.track.v4.navigation.x0.f66908a));
            }
            if (cVar.f66495i) {
                mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new c1(cVar)));
            } else {
                mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(z0.f66912a));
            }
            if (!D4() && !z) {
                mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(w0.f66906a));
            }
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new TrackOrderFragmentV4ViewModel$handleMapWidget$$inlined$delayOnUiThread$default$1(null, z2, this, z), 2);
        } else {
            mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(y0.f66910a));
            mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.track.v4.navigation.o.f66891a));
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.q(in.swiggy.android.commons.utils.f.c()), null, new TrackOrderFragmentV4ViewModel$handleMapWidget$$inlined$delayOnUiThread$default$2(null, this, cVar), 2);
            mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new i0(cVar.f66494h)));
        }
        P4(D4() && z3);
        in.swiggy.android.track.v4.data.mapwidget.model.b bVar2 = cVar.f66499m;
        in.swiggy.android.track.v4.viewmodels.widgetvm.g gVar = this.x1;
        gVar.getClass();
        ObservableField observableField = gVar.f67700e;
        if (bVar2 == null || z3) {
            c2 = 2;
            observableField.f(Boolean.FALSE);
            obj = null;
            gVar.f67699d = null;
        } else {
            observableField.f(Boolean.TRUE);
            if (bVar2.equals(gVar.f67699d)) {
                c2 = 2;
            } else {
                gVar.f67699d = bVar2;
                in.swiggy.android.mvvm.services.k kVar = gVar.b;
                in.swiggy.android.commons.utils.contextservice.c cVar2 = gVar.f67697a;
                ObservableField observableField2 = gVar.f67707l;
                gVar.f67701f.f(androidx.camera.core.impl.utils.p.r(bVar2.f66487a));
                ObservableField observableField3 = gVar.f67702g;
                in.swiggy.android.commons.utils.contextservice.c cVar3 = gVar.f67697a;
                int i2 = gVar.f67698c;
                in.swiggy.android.track.v4.data.mapwidget.model.b bVar3 = gVar.f67699d;
                observableField3.f(in.swiggy.android.commons.utils.contextservice.c.l(cVar3, i2, i2, (bVar3 == null || (eVar2 = bVar3.f66487a) == null) ? null : eVar2.f66505f, null, 56));
                ObservableField observableField4 = gVar.f67703h;
                in.swiggy.android.track.v4.data.mapwidget.model.b bVar4 = gVar.f67699d;
                String str = (bVar4 == null || (eVar = bVar4.f66487a) == null) ? null : eVar.f66505f;
                observableField4.f(Boolean.valueOf(!(str == null || str.length() == 0)));
                in.swiggy.android.track.v4.data.mapwidget.model.b bVar5 = gVar.f67699d;
                Integer numValueOf = (bVar5 == null || (list4 = bVar5.b) == null) ? null : Integer.valueOf(list4.size());
                if (numValueOf != null && numValueOf.intValue() == 0) {
                    observableField2.f(MapOverlayCalloutStyle.NO_CALLOUT_STYLE);
                } else if (numValueOf != null && numValueOf.intValue() == 1) {
                    observableField2.f(MapOverlayCalloutStyle.VERTICAL_CALLOUT_STYLE);
                    in.swiggy.android.track.v4.data.mapwidget.model.b bVar6 = gVar.f67699d;
                    gVar.f67704i.f(new in.swiggy.android.track.v4.viewmodels.widgetvm.f((bVar6 == null || (list3 = bVar6.b) == null) ? null : (in.swiggy.android.track.v4.data.mapwidget.model.f) CollectionsKt.W(0, list3), cVar2, kVar));
                } else if (numValueOf == null) {
                    c2 = 2;
                } else {
                    c2 = 2;
                    if (numValueOf.intValue() == 2) {
                        observableField2.f(MapOverlayCalloutStyle.SIDE_BY_SIDE_CALLOUT_STYLE);
                        in.swiggy.android.track.v4.data.mapwidget.model.b bVar7 = gVar.f67699d;
                        gVar.f67705j.f(new in.swiggy.android.track.v4.viewmodels.widgetvm.f((bVar7 == null || (list2 = bVar7.b) == null) ? null : (in.swiggy.android.track.v4.data.mapwidget.model.f) CollectionsKt.W(0, list2), cVar2, kVar));
                        in.swiggy.android.track.v4.data.mapwidget.model.b bVar8 = gVar.f67699d;
                        gVar.f67706k.f(new in.swiggy.android.track.v4.viewmodels.widgetvm.f((bVar8 == null || (list = bVar8.b) == null) ? null : (in.swiggy.android.track.v4.data.mapwidget.model.f) CollectionsKt.W(1, list), cVar2, kVar));
                    }
                }
                obj = null;
                c2 = 2;
            }
            obj = null;
        }
        in.swiggy.android.track.v4.viewmodels.immersiveads.i iVar = (in.swiggy.android.track.v4.viewmodels.immersiveads.i) this.A1.getF87262a();
        String str2 = cVar.o;
        if (str2 != null) {
            iVar.f67563d.f(in.swiggy.android.commons.utils.contextservice.c.f(iVar.f67561a, 200, 200, str2, null, mapE, PayU3DS2ErrorConstants.TXN_ID_ERROR_CODE));
        } else {
            iVar.getClass();
        }
        if (z2) {
            return;
        }
        TrackDisplayState trackDisplayState = cVar.r;
        ?? r25 = obj;
        boolean z4 = cVar.f66493g;
        long jIntValue = cVar.n.intValue();
        String str3 = cVar.t;
        in.swiggy.android.track.v4.viewmodels.immersiveads.j jVar = this.Q;
        if (jVar == null) {
            Intrinsics.l("immersiveAdsHelper");
            throw r25;
        }
        jVar.b(trackDisplayState, z4, z, jIntValue, this.K2, D4(), this.y1, ViewModelKt.getViewModelScope(this));
        in.swiggy.android.track.v4.data.immersiveads.model.a aVar = this.K2;
        if (!aVar.f66475a && aVar.b) {
            mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(r0.f66896a));
        }
        if (!aVar.f66475a || trackDisplayState == null) {
            u4();
            return;
        }
        mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.track.v4.navigation.q0(z4)));
        if (z && !aVar.b && trackDisplayState == TrackDisplayState.TRACK_DISPLAY_STATE_MAPS) {
            u4();
            if (str3 == null) {
                str3 = "NONE";
            }
            aVar.f66483j = str3;
            return;
        }
        if (z4) {
            u1 u1Var = this.C2;
            if (u1Var != 0) {
                u1Var.e(r25);
            }
            kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(this);
            in.swiggy.android.commons.utils.s sVar = this.r;
            this.C2 = kotlinx.coroutines.n.w(viewModelScope, sVar.w2().plus(sVar.L1()), r25, new TrackOrderFragmentV4ViewModel$handleImmersiveAdsVisibility$1(this, z, trackDisplayState, jIntValue, str3, null), 2);
            return;
        }
        u4();
        u1 u1Var2 = this.C2;
        if (u1Var2 != null) {
            in.swiggy.android.commons.utils.p.c(u1Var2);
        }
        P4(false);
        mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(xVar));
    }

    @Override // in.swiggy.android.commons.utils.s
    public final z w2() {
        return this.r.w2();
    }

    public final void w4(in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.c cVar) {
        cVar.getClass();
        this.L2 = cVar;
        boolean z = cVar instanceof in.swiggy.android.tejas.feature.home.model.pageconfig.f;
        if (!z) {
            c0 c0VarM4 = m4();
            ArrayList arrayListG0 = CollectionsKt.G0((Collection) ((q0) m4()).getValue());
            arrayListG0.add(TrackPopupState.PARTIAL_VISIBLE);
            ((q0) c0VarM4).l(null, arrayListG0);
        }
        boolean z2 = cVar instanceof in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.a;
        MutableLiveData mutableLiveData = this.b2;
        if (z2) {
            mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.track.v4.navigation.g((in.swiggy.android.tejas.feature.home.model.pageconfig.bottommediasheet.a) cVar)));
            return;
        }
        if (cVar instanceof in.swiggy.android.tejas.oldapi.models.track.pageconfig.e) {
            mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.track.v4.navigation.i((in.swiggy.android.tejas.oldapi.models.track.pageconfig.e) cVar)));
            return;
        }
        if (!(cVar instanceof in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.b)) {
            if (cVar instanceof in.swiggy.android.tejas.feature.tracking.remindNudge.model.b) {
                mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.track.v4.navigation.d0((in.swiggy.android.tejas.feature.tracking.remindNudge.model.b) cVar, this.e3)));
                return;
            }
            if (z) {
                in.swiggy.android.tejas.feature.home.model.pageconfig.f fVar = (in.swiggy.android.tejas.feature.home.model.pageconfig.f) cVar;
                boolean z3 = fVar.getSource() == PopUpSource.POPUP_SOURCE_HABIT_FORMING;
                if (z3) {
                    this.u = fVar;
                }
                kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new TrackOrderFragmentV4ViewModel$handlePageConfig$2(this, cVar, z3, null), 3);
                return;
            }
            return;
        }
        in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.b bVar = (in.swiggy.android.tejas.commons.oldapi.models.track.pageconfig.b) cVar;
        mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.track.v4.navigation.h(bVar)));
        if (this.f3) {
            return;
        }
        dagger.a aVar = this.T;
        if (aVar == null) {
            Intrinsics.l("mUser");
            throw null;
        }
        String strG = ((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) aVar.get())).G();
        boolean zL = bVar.l();
        Object obj = d4().get();
        obj.getClass();
        if ((!zL || strG == null || StringsKt.T(strG)) ? false : !Intrinsics.e(((SharedPreferences) obj).getString("scratch_card_auto_open_prev_sid", null), strG)) {
            this.f3 = true;
            String link = bVar.b().getLink();
            if (link == null) {
                return;
            }
            String strR3 = R3(link, bVar.k());
            if (bVar.l() && !StringsKt.K(strR3, "isAutoOpen", false)) {
                strR3 = Uri.parse(strR3).buildUpon().appendQueryParameter("isAutoOpen", "true").build().toString();
                strR3.getClass();
            }
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c()), null, new TrackOrderFragmentV4ViewModel$handleScratchCardAutoOpen$$inlined$ioScope$1(null, this, strG, strR3), 2);
        }
    }

    public final void x4(in.swiggy.android.permission.j jVar) {
        jVar.getClass();
        if (jVar instanceof in.swiggy.android.permission.f) {
            return;
        }
        this.q2.f66979a = true;
        W4();
        this.b2.setValue(new in.swiggy.android.commons.utils.l(new l1(this.f67600e.b)));
    }

    @Override // in.swiggy.android.crosspollination.b
    public final void y1() {
        this.b2.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.track.v4.navigation.t.f66899a));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y4() {
        MutableLiveData mutableLiveData = this.C0;
        boolean zE = Intrinsics.e((Boolean) mutableLiveData.getValue(), Boolean.TRUE);
        MutableLiveData mutableLiveData2 = this.b2;
        MutableLiveData mutableLiveData3 = this.A0;
        if (zE && com.facebook.appevents.j.C((Boolean) mutableLiveData3.getValue())) {
            mutableLiveData2.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.track.v4.navigation.c0(false)));
            return;
        }
        if (com.facebook.appevents.j.C((Boolean) mutableLiveData.getValue()) && com.facebook.appevents.j.C((Boolean) mutableLiveData3.getValue())) {
            mutableLiveData2.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.track.v4.navigation.c0(true)));
            in.swiggy.android.track.v4.viewmodels.immersiveads.h hVar = (in.swiggy.android.track.v4.viewmodels.immersiveads.h) this.y1.b;
            if (hVar != null) {
                Integer num = (Integer) hVar.H.b;
                hVar.k(num != null ? num.intValue() : 0);
            }
        }
    }

    @Override // in.swiggy.android.crosspollination.feature.bottommediasheet.b
    public final void z3() {
        this.b2.setValue(new in.swiggy.android.commons.utils.l(in.swiggy.android.track.v4.navigation.u.f66901a));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object z4(boolean z, long j2, ContinuationImpl continuationImpl) {
        TrackOrderFragmentV4ViewModel$handleStatusCardGradientWithDelay$1 trackOrderFragmentV4ViewModel$handleStatusCardGradientWithDelay$1;
        if (continuationImpl instanceof TrackOrderFragmentV4ViewModel$handleStatusCardGradientWithDelay$1) {
            trackOrderFragmentV4ViewModel$handleStatusCardGradientWithDelay$1 = (TrackOrderFragmentV4ViewModel$handleStatusCardGradientWithDelay$1) continuationImpl;
            int i2 = trackOrderFragmentV4ViewModel$handleStatusCardGradientWithDelay$1.f67404d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                trackOrderFragmentV4ViewModel$handleStatusCardGradientWithDelay$1.f67404d = i2 - Integer.MIN_VALUE;
            } else {
                trackOrderFragmentV4ViewModel$handleStatusCardGradientWithDelay$1 = new TrackOrderFragmentV4ViewModel$handleStatusCardGradientWithDelay$1(this, continuationImpl);
            }
        } else {
            trackOrderFragmentV4ViewModel$handleStatusCardGradientWithDelay$1 = new TrackOrderFragmentV4ViewModel$handleStatusCardGradientWithDelay$1(this, continuationImpl);
        }
        Object obj = trackOrderFragmentV4ViewModel$handleStatusCardGradientWithDelay$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = trackOrderFragmentV4ViewModel$handleStatusCardGradientWithDelay$1.f67404d;
        if (i3 == 0) {
            kotlin.l.b(obj);
            CoroutineContext coroutineContextI = com.google.android.gms.internal.mlkit_genai_prompt.a.i(in.swiggy.android.commons.utils.f.c());
            TrackOrderFragmentV4ViewModel$handleStatusCardGradientWithDelay$$inlined$ioWith$1 trackOrderFragmentV4ViewModel$handleStatusCardGradientWithDelay$$inlined$ioWith$1 = new TrackOrderFragmentV4ViewModel$handleStatusCardGradientWithDelay$$inlined$ioWith$1(j2, null);
            trackOrderFragmentV4ViewModel$handleStatusCardGradientWithDelay$1.f67402a = z;
            trackOrderFragmentV4ViewModel$handleStatusCardGradientWithDelay$1.f67404d = 1;
            if (kotlinx.coroutines.n.D(coroutineContextI, trackOrderFragmentV4ViewModel$handleStatusCardGradientWithDelay$$inlined$ioWith$1, trackOrderFragmentV4ViewModel$handleStatusCardGradientWithDelay$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = trackOrderFragmentV4ViewModel$handleStatusCardGradientWithDelay$1.f67402a;
            kotlin.l.b(obj);
        }
        P4(z);
        return Unit.f87273a;
    }
}
