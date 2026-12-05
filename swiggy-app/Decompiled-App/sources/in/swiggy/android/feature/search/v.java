package in.swiggy.android.feature.search;

import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.compose.foundation.lazy.layout.r1;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import in.juspay.hyper.constants.LogSubCategory;
import in.swiggy.android.commonapp.databinding.c2;
import in.swiggy.android.commons.discovery.LayoutType;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.ThemeCategories;
import in.swiggy.android.dagger.w1;
import in.swiggy.android.dagger.z2;
import in.swiggy.android.discovery.usecases.h1;
import in.swiggy.android.discovery.usecases.x0;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.feature.landing.viewmodel.k0;
import in.swiggy.android.filters_kit.FilterUiType;
import in.swiggy.android.fragments.SearchFragment;
import in.swiggy.android.instamart_tooltip_kit.e1;
import in.swiggy.android.instamart_tooltip_kit.y0;
import in.swiggy.android.mndutils.navigation.c4;
import in.swiggy.android.mndutils.navigation.f4;
import in.swiggy.android.mndutils.navigation.m1;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.IInstamartCartOperationsService;
import in.swiggy.android.searchcommons.SearchStackBehaviour;
import in.swiggy.android.searchresults.o0;
import in.swiggy.android.searchresultskit.BackSource;
import in.swiggy.android.searchutils.SearchEntryPoint;
import in.swiggy.android.tejas.commons.feature.home.model.dynamicinfov2.PopupInfo;
import in.swiggy.android.tejas.commons.feature.listing.restaurant.model.RestaurantEntity;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.ThemeType;
import in.swiggy.dls.componentkit.searchbar.hint.SearchQueryHintLayout;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class v extends in.swiggy.android.base.a implements in.swiggy.android.commonapp_kit.feature.srp.improductdescription.a, in.swiggy.android.listingkit.handlers.c {
    public static final /* synthetic */ int b4 = 0;
    public FilterUiType A0;
    public dagger.a A1;
    public final ObservableInt A2;
    public final Lazy A3;
    public final MutableLiveData B2;
    public final ObservableInt B3;
    public io.reactivex.processors.c C0;
    public dagger.a C1;
    public final String C2;
    public in.swiggy.android.searchlanding.pmm.b C3;
    public final in.swiggy.android.searchpagecommons.interfaces.a D;
    public final Lazy D2;
    public final Lazy D3;
    public final dagger.a E;
    public final Lazy E2;
    public final Lazy E3;
    public final dagger.a F;
    public final Lazy F2;
    public final Lazy F3;
    public final dagger.a G;
    public final MutableLiveData G2;
    public final Lazy G3;
    public final dagger.a H;
    public final MutableLiveData H2;
    public final Lazy H3;
    public final dagger.a I;
    public final Lazy I2;
    public final Lazy I3;
    public final dagger.a J;
    public final io.ktor.client.plugins.api.c J2;
    public final Lazy J3;
    public final dagger.a K;
    public final ObservableBoolean K2;
    public final Lazy K3;
    public final dagger.a L;
    public final ObservableInt L2;
    public final Lazy L3;
    public final dagger.a M;
    public final ObservableBoolean M2;
    public final Lazy M3;
    public final dagger.a N;
    public final ObservableBoolean N2;
    public final Lazy N3;
    public final dagger.a O;
    public u1 O2;
    public final Lazy O3;
    public final in.swiggy.android.commonsui.lifecycle.a P;
    public final ObservableArrayList P2;
    public final Lazy P3;
    public e0 Q;
    public final Lazy Q2;
    public final b0 Q3;
    public in.swiggy.android.searchpagecommons.o R;
    public final Lazy R2;
    public final Lazy R3;
    public in.swiggy.android.listingkit.c S;
    public final ObservableBoolean S2;
    public TextColor S3;
    public in.swiggy.android.listingkit.f T;
    public dagger.a T1;
    public final ObservableField T2;
    public TextStyleV2 T3;
    public in.swiggy.android.searchresults.flashanimation.b U;
    public dagger.a U1;
    public final Lazy U2;
    public TextColor U3;
    public in.swiggy.android.feature.search.instamart.f V;
    public dagger.a V1;
    public final Lazy V2;
    public int V3;
    public io.reactivex.processors.b W;
    public dagger.a W1;
    public final Lazy W2;
    public int W3;
    public IInstamartCartOperationsService X;
    public dagger.a X1;
    public final ObservableInt X2;
    public int X3;
    public in.swiggy.android.feature.landing.croutonbanner.b Y;
    public dagger.a Y1;
    public final Lazy Y2;
    public final Lazy Y3;
    public ICartServiceProvider Z;
    public dagger.a Z1;
    public final Lazy Z2;
    public final in.swiggy.android.dish.customisation.viewmodels.n Z3;
    public dagger.a a2;
    public final in.swiggy.android.mxn.grid.helpers.f a3;
    public final u a4;
    public in.swiggy.android.feature.search.screenname.a b2;
    public LambdaSubscriber b3;
    public in.swiggy.android.feature.landing.croutonbanner.c c0;
    public dagger.a c1;
    public dagger.a c2;
    public final ObservableBoolean c3;
    public dagger.a d2;
    public final ObservableInt d3;
    public io.reactivex.processors.c e1;
    public dagger.a e2;
    public final ObservableInt e3;
    public dagger.a f2;
    public final ObservableInt f3;
    public io.reactivex.processors.c g1;
    public dagger.a g2;
    public final ObservableInt g3;
    public dagger.a h2;
    public j h3;
    public dagger.a i2;
    public m i3;
    public dagger.a j2;
    public r1 j3;
    public dagger.a k2;
    public boolean k3;
    public dagger.a l2;
    public boolean l3;
    public dagger.a m2;
    public boolean m3;
    public dagger.a n2;
    public final Lazy n3;
    public dagger.a o2;
    public final Lazy o3;
    public boolean p0;
    public dagger.a p1;
    public dagger.a p2;
    public final Lazy p3;
    public dagger.a q2;
    public final Lazy q3;
    public dagger.a r2;
    public final Lazy r3;
    public dagger.a s2;
    public int s3;
    public dagger.a t2;
    public String t3;
    public u1 u2;
    public String u3;
    public in.swiggy.android.discovery.contextualtrigger.triggers.k v2;
    public String v3;
    public in.swiggy.android.mxn.instamart.pdp.a w2;
    public ArrayList w3;
    public dagger.b x1;
    public final ObservableBoolean x2;
    public final Lazy x3;
    public dagger.a y1;
    public final ObservableField y2;
    public final ObservableBoolean y3;
    public final com.google.android.gms.dynamic.d z2;
    public final Lazy z3;

    public v(in.swiggy.android.searchpagecommons.interfaces.a aVar, dagger.a aVar2, dagger.a aVar3, dagger.a aVar4, dagger.a aVar5, dagger.a aVar6, dagger.a aVar7, dagger.a aVar8, dagger.a aVar9, dagger.a aVar10, dagger.a aVar11, dagger.a aVar12, dagger.a aVar13, in.swiggy.android.commonsui.lifecycle.a aVar14) {
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        aVar4.getClass();
        aVar5.getClass();
        aVar6.getClass();
        aVar7.getClass();
        aVar8.getClass();
        aVar9.getClass();
        aVar10.getClass();
        aVar11.getClass();
        aVar12.getClass();
        aVar13.getClass();
        this.D = aVar;
        this.E = aVar2;
        this.F = aVar3;
        this.G = aVar4;
        this.H = aVar5;
        this.I = aVar6;
        this.J = aVar7;
        this.K = aVar9;
        this.L = aVar10;
        this.M = aVar11;
        this.N = aVar12;
        this.O = aVar13;
        this.P = aVar14;
        this.c0 = new in.swiggy.android.feature.landing.croutonbanner.c();
        int i2 = 0;
        this.x2 = new ObservableBoolean(false);
        this.y2 = new ObservableField();
        this.z2 = new com.google.android.gms.dynamic.d((byte) 0, 17);
        this.A2 = new ObservableInt(0);
        this.B2 = new MutableLiveData();
        this.C2 = "explore";
        int i3 = 4;
        this.D2 = LazyKt.lazy(new in.swiggy.android.feature.rating.sampling.ui.c(4));
        int i4 = 3;
        this.E2 = LazyKt.lazy(new n(this, i4));
        this.F2 = LazyKt.lazy(new n(this, 15));
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.G2 = mutableLiveData;
        this.H2 = mutableLiveData;
        this.I2 = LazyKt.lazy(new z(i4, this, aVar8));
        io.ktor.client.plugins.api.c cVar = new io.ktor.client.plugins.api.c(26);
        cVar.b = new ObservableField("#ffffffff");
        int i5 = 1;
        cVar.f85983c = new ObservableBoolean(true);
        cVar.f85984d = new ObservableBoolean(true);
        this.J2 = cVar;
        this.K2 = new ObservableBoolean(false);
        this.L2 = new ObservableInt(0);
        this.M2 = new ObservableBoolean(false);
        this.N2 = new ObservableBoolean(false);
        ObservableArrayList observableArrayList = new ObservableArrayList();
        this.P2 = observableArrayList;
        this.Q2 = LazyKt.lazy(new n(this, 19));
        this.R2 = LazyKt.lazy(new n(this, i5));
        this.S2 = new ObservableBoolean();
        this.T2 = new ObservableField(new Pair(null, -1));
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.U2 = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new n(this, 21));
        this.V2 = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new n(this, 22));
        this.W2 = LazyKt.lazy(new n(this, 23));
        this.X2 = new ObservableInt(0);
        this.Y2 = LazyKt.lazy(new n(this, 24));
        this.Z2 = LazyKt.lazy(new n(this, 12));
        this.a3 = new in.swiggy.android.mxn.grid.helpers.f(observableArrayList, null, null, null, 30);
        this.c3 = new ObservableBoolean(false);
        this.d3 = new ObservableInt(25);
        this.e3 = new ObservableInt(-10000);
        this.f3 = new ObservableInt(-11000);
        this.g3 = new ObservableInt(0);
        this.n3 = LazyKt.lazy(new n(this, 20));
        this.o3 = LazyKt.lazy(new n(this, 26));
        this.p3 = LazyKt.lazy(new n(this, 28));
        this.q3 = LazyKt.lazy(new n(this, 29));
        this.r3 = LazyKt.lazy(new q(this, i5));
        this.t3 = "";
        this.u3 = "";
        this.v3 = "";
        int i6 = 2;
        this.x3 = LazyKt.lazy(new q(this, i6));
        this.y3 = new ObservableBoolean(false);
        this.z3 = LazyKt.lazy(new q(this, i4));
        this.A3 = LazyKt.lazy(new q(this, i3));
        this.B3 = new ObservableInt(0);
        this.D3 = LazyKt.lazy(new n(this, i6));
        this.E3 = LazyKt.lazy(new n(this, i3));
        this.F3 = LazyKt.lazy(new n(this, 5));
        this.G3 = LazyKt.lazy(new n(this, 6));
        this.H3 = LazyKt.lazy(new n(this, 7));
        this.I3 = LazyKt.lazy(new n(this, 8));
        this.J3 = LazyKt.lazy(new n(this, 9));
        this.K3 = LazyKt.lazy(new n(this, 10));
        this.L3 = LazyKt.lazy(new n(this, 11));
        this.M3 = LazyKt.lazy(new n(this, 13));
        this.N3 = LazyKt.lazy(new n(this, 14));
        this.O3 = LazyKt.lazy(new n(this, 16));
        this.P3 = LazyKt.lazy(new n(this, 17));
        this.Q3 = new b0(this, i6);
        this.R3 = LazyKt.lazy(new n(this, 18));
        this.Y3 = LazyKt.lazy(new n(this, i2));
        this.Z3 = new in.swiggy.android.dish.customisation.viewmodels.n(this);
        this.a4 = new u(this, i2);
    }

    public static String W4(SearchEntryPoint searchEntryPoint) {
        int i2 = r.f50486a[searchEntryPoint.ordinal()];
        if (i2 != 1) {
            return i2 != 2 ? "explore" : "events_search";
        }
        return "DO-SEARCH";
    }

    public static boolean q5(String str) {
        Object failure;
        if (StringsKt.T(str)) {
            return false;
        }
        try {
            kotlin.k kVar = Result.b;
            failure = Boolean.valueOf(Intrinsics.e(Uri.parse(str).getQueryParameter("layout_type"), LayoutType.INSTAMART.getValue()));
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Object obj = Boolean.FALSE;
        if (failure instanceof Result.Failure) {
            failure = obj;
        }
        return ((Boolean) failure).booleanValue();
    }

    public static boolean r5(v vVar) {
        Bundle bundle = vVar.f57508a;
        String string = bundle != null ? bundle.getString("deeplink_uri") : null;
        if (string == null) {
            string = "";
        }
        vVar.getClass();
        return q5(string);
    }

    public final ObservableArrayList A4() {
        return this.P2;
    }

    public final void A5(boolean z) {
        if (s5()) {
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new SearchFragmentViewModel$toggleVideoPopup$1(this, z, null), 3);
        }
    }

    public final ObservableBoolean B4() {
        return this.S2;
    }

    public final void B5() {
        int iN;
        if (!s5() || this.m3) {
            return;
        }
        boolean z = this.k3;
        dagger.a aVar = this.I;
        if (z) {
            iN = ((in.swiggy.android.mvvm.services.k) aVar.get()).n(in.swiggy.android.commonsui.ui.g.dimen_170dp);
        } else {
            iN = this.l3 ? ((in.swiggy.android.mvvm.services.k) aVar.get()).n(in.swiggy.android.commonsui.ui.g.dimen_60dp) : 0;
        }
        c5().E0(iN);
    }

    public final ThemeType C4() {
        return (ThemeType) this.H3.getF87262a();
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void D3(String str, String str2, String str3, String str4, ArrayList arrayList) {
        str2.getClass();
        this.G2.setValue(new in.swiggy.android.commons.utils.l(new f4(str, str2, null, null, null, str3, str4, arrayList)));
    }

    public final ObservableInt D4() {
        return this.d3;
    }

    public final SearchEntryPoint E4() {
        return (SearchEntryPoint) this.F3.getF87262a();
    }

    public final ObservableBoolean F4() {
        return this.y3;
    }

    public final dagger.a G4() {
        dagger.a aVar = this.f2;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("featureFlags");
        throw null;
    }

    @Override // in.swiggy.android.commonapp_kit.feature.srp.improductdescription.a
    public final ObservableField H3() {
        return this.y2;
    }

    public final dagger.a H4() {
        dagger.a aVar = this.o2;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("floatyMarginManager");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void I2(in.swiggy.android.listingkit.actions.c cVar, in.swiggy.android.mvvm.base.a aVar) {
        cVar.getClass();
        aVar.getClass();
        boolean z = aVar instanceof in.swiggy.android.widget.rxcards.kit.contracts.g;
        int i2 = 3;
        Lazy lazy = this.x3;
        if (z) {
            if (cVar instanceof in.swiggy.android.listingkit.actions.a) {
                ((in.swiggy.android.feature.explicitSignals.helpers.d) lazy.getF87262a()).b(((in.swiggy.android.listingkit.actions.a) cVar).f55412a, (in.swiggy.android.widget.rxcards.kit.contracts.g) aVar);
            }
        } else if (aVar instanceof in.swiggy.android.feature.explicitSignals.viewmodels.d) {
            if (cVar instanceof in.swiggy.android.feature.explicitSignals.viewmodels.g) {
                ((in.swiggy.android.feature.explicitSignals.helpers.d) lazy.getF87262a()).o(((in.swiggy.android.feature.explicitSignals.viewmodels.g) cVar).f48701a, (in.swiggy.android.feature.explicitSignals.viewmodels.d) aVar);
            } else if (cVar instanceof in.swiggy.android.feature.explicitSignals.viewmodels.e) {
                ((in.swiggy.android.feature.explicitSignals.helpers.d) lazy.getF87262a()).a((in.swiggy.android.feature.explicitSignals.viewmodels.d) aVar);
            } else if (cVar instanceof in.swiggy.android.feature.explicitSignals.viewmodels.f) {
                ((in.swiggy.android.feature.explicitSignals.helpers.d) lazy.getF87262a()).l((in.swiggy.android.feature.explicitSignals.viewmodels.d) aVar);
            }
        } else if ((aVar instanceof in.swiggy.android.mxn.feature.stackedwidget.g) && (cVar instanceof in.swiggy.android.mxn.feature.stackedwidget.lazyload.a)) {
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new SearchFragmentViewModel$onItemAction$1(this, cVar, aVar, null), 3);
        }
        if (cVar instanceof in.swiggy.android.instamart_tooltip_kit.a) {
            if (aVar instanceof in.swiggy.android.listingkit.interfaces.t) {
                ((e1) this.F2.getF87262a()).b(((in.swiggy.android.instamart_tooltip_kit.a) cVar).f54315a, (in.swiggy.android.listingkit.interfaces.t) aVar, new in.swiggy.android.dosplitbill.presentation.ui.c(i2));
                return;
            }
            return;
        }
        if (cVar instanceof y0) {
            dagger.a aVar2 = this.n2;
            if (aVar2 != null) {
                ((in.swiggy.android.mndutils.interfaces.p) aVar2.get()).D(((y0) cVar).f54470a);
                return;
            } else {
                Intrinsics.l("clickActionNavigationService");
                throw null;
            }
        }
        if (cVar instanceof in.swiggy.android.instamart_tooltip_kit.e) {
            dagger.a aVar3 = this.n2;
            if (aVar3 != null) {
                ((in.swiggy.android.mndutils.interfaces.p) aVar3.get()).w();
            } else {
                Intrinsics.l("clickActionNavigationService");
                throw null;
            }
        }
    }

    public final in.swiggy.android.mxn.grid.helpers.f I4() {
        return this.a3;
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void J1(RestaurantEntity restaurantEntity, Map map, in.swiggy.koordinates.core.e eVar, Map map2, in.swiggy.android.widget.rxcards.viewmodels.l lVar) {
        restaurantEntity.getClass();
        eVar.getClass();
        this.G2.setValue(new in.swiggy.android.commons.utils.l(new m1(restaurantEntity, map, eVar, map2, lVar)));
    }

    public final TextColor J4() {
        TextColor textColor = this.S3;
        if (textColor != null) {
            return textColor;
        }
        Intrinsics.l("headerTextColor");
        throw null;
    }

    @Override // in.swiggy.android.base.g, in.swiggy.android.mvvm.aarch.a
    public final void K3(int i2, int i3, Intent intent) {
        o0 o0VarY;
        if (i3 == -1 && i2 == 145) {
            Bundle bundle = this.f57508a;
            if (!(bundle != null ? bundle.getBoolean("showIntentLocation", false) : false) || this.Q == null || (o0VarY = in.swiggy.android.widget.list.label.di.a.y(c5().q2)) == null) {
                return;
            }
            o0VarY.U = true;
            o0VarY.p5(o0VarY.N2, true, false);
        }
    }

    public final in.swiggy.android.feature.search.instamart.f K4() {
        return this.V;
    }

    @Override // in.swiggy.android.base.g, in.swiggy.android.mvvm.aarch.a
    public final void L3() {
        super.L3();
        this.J2.Z();
        this.a3.n();
        io.reactivex.processors.a aVar = Z3().f62836e;
        aVar.getClass();
        int i2 = 0;
        io.reactivex.disposables.b bVarK = Z3().f62836e.i(io.reactivex.android.schedulers.b.a()).k(new p(new o(this, i2), i2));
        this.b3 = (LambdaSubscriber) bVarK;
        this.v.b(bVarK);
    }

    public final ObservableInt L4() {
        return (ObservableInt) this.V2.getF87262a();
    }

    public final in.swiggy.android.commoninterfaces.k M4() {
        return this.a4;
    }

    @Override // in.swiggy.android.base.g, in.swiggy.android.base.h, in.swiggy.android.mvvm.aarch.a
    public final void N3() {
        this.y = false;
        this.a3.m();
        LambdaSubscriber lambdaSubscriber = this.b3;
        if (lambdaSubscriber != null) {
            SubscriptionHelper.cancel(lambdaSubscriber);
        }
    }

    public final in.swiggy.android.dish.customisation.viewmodels.n N4() {
        return this.Z3;
    }

    @Override // in.swiggy.android.base.g, in.swiggy.android.mvvm.aarch.a
    public final void O3() {
        this.z = false;
        ((in.swiggy.android.contextualtriggerkit.interfaces.a) y4().get()).l();
        io.reactivex.processors.b bVar = this.W;
        if (bVar == null) {
            Intrinsics.l("foregroundSubject");
            throw null;
        }
        bVar.onNext(Boolean.FALSE);
        if (this.y) {
            this.a3.m();
        }
        if (s5()) {
            ((h1) this.G.get()).h();
            if (this.Q != null) {
                c5().A0();
            }
        }
    }

    public final in.swiggy.matchhours.viewmodel.b O4() {
        return (in.swiggy.matchhours.viewmodel.b) this.Y3.getF87262a();
    }

    @Override // in.swiggy.android.base.a, in.swiggy.android.base.g, in.swiggy.android.mvvm.aarch.a
    public final void P3() {
        x xVar;
        in.swiggy.android.searchkit.l lVar;
        super.P3();
        if (this.Q != null && (lVar = (xVar = c5().p3).f50512f) != null) {
            xVar.a(lVar);
        }
        y5();
        ((in.swiggy.android.contextualtriggerkit.interfaces.a) y4().get()).f();
        io.reactivex.processors.b bVar = this.W;
        if (bVar == null) {
            Intrinsics.l("foregroundSubject");
            throw null;
        }
        bVar.onNext(Boolean.TRUE);
        if (this.y) {
            this.a3.n();
        }
        if (s5()) {
            ((h1) this.G.get()).i(ViewModelKt.getViewModelScope(this));
            if (this.Q != null) {
                c5().z0(null);
            }
        }
        if (((Boolean) this.M3.getF87262a()).booleanValue()) {
            c5().O1(in.swiggy.android.giftingCartKit.operations.e.f51701a);
            in.swiggy.android.giftingCart.crouton.b bVarA = ((in.swiggy.android.discovery.gifting.f) this.N.get()).a();
            bVarA.getClass();
            bVarA.a();
        }
    }

    public final int P4() {
        return this.W3;
    }

    public final TextColor Q4() {
        TextColor textColor = this.U3;
        if (textColor != null) {
            return textColor;
        }
        Intrinsics.l("noResultTextColor");
        throw null;
    }

    public final TextStyleV2 R4() {
        TextStyleV2 textStyleV2 = this.T3;
        if (textStyleV2 != null) {
            return textStyleV2;
        }
        Intrinsics.l("noResultTextStyle");
        throw null;
    }

    public final int S4() {
        return this.V3;
    }

    public final in.swiggy.android.searchlanding.g T4() {
        return (in.swiggy.android.searchlanding.g) this.I2.getF87262a();
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void U1(List list, boolean z, int i2, int i3, ObservableInt observableInt, int[] iArr, ObservableInt observableInt2, boolean z2) {
        ObservableInt observableInt3;
        list.getClass();
        observableInt.getClass();
        if (i2 >= list.size() || i2 < 0) {
            return;
        }
        in.swiggy.android.mxn.instamart.pdp.a aVar = this.w2;
        if (aVar != null) {
            aVar.j();
        }
        in.swiggy.android.mvvm.base.a aVar2 = (in.swiggy.android.mvvm.base.a) list.get(i2);
        if (z) {
            in.swiggy.android.mxn.instamart.pdp.a aVar3 = new in.swiggy.android.mxn.instamart.pdp.a(list);
            dagger.a aVar4 = this.e2;
            if (aVar4 == null) {
                Intrinsics.l("imPdpRendererMembersInjector");
                throw null;
            }
            ((dagger.b) aVar4.get()).injectMembers(aVar3);
            aVar3.h(observableInt, new ObservableInt(0), iArr, i2, aVar2, observableInt2, z2);
            this.w2 = aVar3;
            return;
        }
        in.swiggy.android.mxn.instamart.pdp.a aVar5 = new in.swiggy.android.mxn.instamart.pdp.a(this.P2);
        dagger.a aVar6 = this.e2;
        if (aVar6 == null) {
            Intrinsics.l("imPdpRendererMembersInjector");
            throw null;
        }
        ((dagger.b) aVar6.get()).injectMembers(aVar5);
        m mVar = this.i3;
        if (mVar == null || (observableInt3 = mVar.p) == null) {
            observableInt3 = new ObservableInt(0);
        }
        in.swiggy.android.mxn.instamart.pdp.a.i(aVar5, this.L2, observableInt3, iArr, i2, aVar2, this.A2, 128);
        this.w2 = aVar5;
    }

    @Override // in.swiggy.android.commonapp_kit.feature.srp.improductdescription.a
    public final ObservableBoolean U2() {
        return this.x2;
    }

    public final in.swiggy.android.searchlanding.pmm.b U4() {
        in.swiggy.android.searchlanding.pmm.b bVar = this.C3;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("preSearchPMMViewModel");
        throw null;
    }

    public final String V4() {
        return this.C2;
    }

    public final dagger.a X4() {
        dagger.a aVar = this.V1;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("screenNameProvider");
        throw null;
    }

    public final m Y4() {
        return this.i3;
    }

    public final ObservableInt Z4() {
        return this.g3;
    }

    public final ObservableInt a5() {
        return (ObservableInt) this.A3.getF87262a();
    }

    public final ObservableInt b5() {
        return this.B3;
    }

    public final e0 c5() {
        e0 e0Var = this.Q;
        if (e0Var != null) {
            return e0Var;
        }
        Intrinsics.l("searchItemsActionManager");
        throw null;
    }

    public final in.swiggy.android.searchpagecommons.o d5() {
        in.swiggy.android.searchpagecommons.o oVar = this.R;
        if (oVar != null) {
            return oVar;
        }
        Intrinsics.l("searchQueryViewModel");
        throw null;
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void e0(PopupInfo popupInfo) {
        popupInfo.getClass();
    }

    public final in.swiggy.android.searchresults.flashanimation.b e5() {
        in.swiggy.android.searchresults.flashanimation.b bVar = this.U;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("searchResultFlashViewModel");
        throw null;
    }

    public final in.swiggy.android.feature.search.screenname.a f5() {
        in.swiggy.android.feature.search.screenname.a aVar = this.b2;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("searchStateProvider");
        throw null;
    }

    public final io.ktor.client.plugins.api.c g5() {
        return this.J2;
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void h(in.swiggy.dls.componentkit.snackbar.datamodels.g gVar) {
        this.G2.setValue(new in.swiggy.android.commons.utils.l(new c4(gVar)));
    }

    public final ObservableInt h5() {
        return this.f3;
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void i3(String str) {
        str.getClass();
        ((x0) this.D2.getF87262a()).getClass();
        x0.a(this.P2, str);
    }

    public final ObservableInt i5() {
        return this.e3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v3, types: [java.lang.Throwable] */
    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        BusinessLine businessLine;
        BusinessLine businessLine2;
        in.swiggy.android.feature.search.facets.f hVar;
        AnalyticsData analyticsData;
        BusinessLine businessLine3;
        y5();
        boolean zS5 = s5();
        dagger.a aVar = this.G;
        if (zS5) {
            dagger.a aVar2 = this.c2;
            if (aVar2 == null) {
                Intrinsics.l("instamartSearchDataRepository");
                throw null;
            }
            in.swiggy.android.instamart.models.h hVarA = ((in.swiggy.android.instamart.repository.g) aVar2.get()).a();
            h1 h1Var = (h1) aVar.get();
            h1Var.getClass();
            h1Var.D = hVarA;
            ((h1) aVar.get()).E = new n(this, 25);
        }
        try {
            ((in.swiggy.android.tejas.feature.search.d) this.L.get()).b(new in.swiggy.android.tejas.feature.search.models.b(((in.swiggy.android.repositories.explore.a) Z3().f62836e.c()).f62793h));
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.h("SearchFragmentViewModel", e2.getMessage());
        }
        boolean isPreSearchRemoval = E4().getIsPreSearchRemoval();
        in.swiggy.android.searchpagecommons.interfaces.a aVar3 = this.D;
        if (isPreSearchRemoval) {
            in.swiggy.android.fragmentservices.impl.l lVar = (in.swiggy.android.fragmentservices.impl.l) aVar3;
            in.swiggy.android.mvvm.services.m mVar = (in.swiggy.android.mvvm.services.m) lVar.f12629a;
            if (mVar instanceof SearchFragment) {
                SearchFragment searchFragment = (SearchFragment) mVar;
                if (searchFragment.getView() != null) {
                    c2 c2Var = (c2) searchFragment.t1();
                    IFeatureFlags iFeatureFlags = lVar.q;
                    if (iFeatureFlags == null) {
                        Intrinsics.l("featureFlags");
                        throw null;
                    }
                    if (com.facebook.appevents.j.O(iFeatureFlags.getValue("android_enable_pre_search_transition_fix"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false))) {
                        View view = c2Var.f10142e;
                        view.getClass();
                        if (!view.isLaidOut() || view.isLayoutRequested()) {
                            view.addOnLayoutChangeListener(new com.google.android.material.bottomappbar.a(c2Var, 8));
                        } else {
                            view.setTranslationY(-view.getHeight());
                            view.animate().setDuration(300L).setInterpolator(new AccelerateDecelerateInterpolator()).translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setListener(new androidx.appcompat.widget.c(c2Var, 15));
                        }
                    } else {
                        View view2 = c2Var.f10142e;
                        view2.getClass();
                        view2.setY(-1000.0f);
                        view2.animate().setDuration(300L).setInterpolator(new AccelerateDecelerateInterpolator()).translationY(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO).setListener(new androidx.camera.view.n(c2Var, 17));
                    }
                }
            }
        }
        dagger.a aVar4 = this.I;
        this.s3 = ((in.swiggy.android.mvvm.services.k) aVar4.get()).n(in.swiggy.android.commonsui.ui.g.dimen_52dp);
        boolean zBooleanValue = ((Boolean) this.R3.getF87262a()).booleanValue();
        SearchEntryPoint searchEntryPointE4 = E4();
        searchEntryPointE4.getClass();
        int[] iArr = in.swiggy.android.searchutils.b.b;
        int i2 = iArr[searchEntryPointE4.ordinal()];
        if (i2 == 1) {
            businessLine = BusinessLine.Dineout;
        } else if (i2 == 2) {
            businessLine = BusinessLine.Events;
        } else if (i2 != 3) {
            businessLine = i2 != 5 ? BusinessLine.Food : BusinessLine.Gifting;
        } else {
            businessLine = BusinessLine.Instamart;
        }
        BusinessLine businessLine4 = businessLine;
        ObservableArrayList observableArrayList = this.P2;
        this.T = new in.swiggy.android.listingkit.f(observableArrayList, (in.swiggy.android.repositories.interfaces.b) null, (IFeatureFlags) null, (Integer) null, (Integer) null, businessLine4, this.P, zBooleanValue, 62);
        this.S = new in.swiggy.android.listingkit.c();
        in.swiggy.android.searchutils.a aVar5 = SearchEntryPoint.Companion;
        String str = this.t3;
        aVar5.getClass();
        SearchEntryPoint searchEntryPointA = in.swiggy.android.searchutils.a.a(str);
        SearchFragmentViewModel$init$4 searchFragmentViewModel$init$4 = new SearchFragmentViewModel$init$4(1, this, v.class, "onRecyclerDataChanged", "onRecyclerDataChanged(Lin/swiggy/android/searchcommons/SearchRecyclerData;)V", 0);
        SearchFragmentViewModel$init$5 searchFragmentViewModel$init$5 = new SearchFragmentViewModel$init$5(1, this, v.class, "scrollToPosition", "scrollToPosition(I)V", 0);
        io.reactivex.disposables.a aVar6 = this.v;
        aVar6.getClass();
        String str2 = this.u3;
        Object obj = y4().get();
        obj.getClass();
        in.swiggy.android.contextualtriggerkit.interfaces.a aVar7 = (in.swiggy.android.contextualtriggerkit.interfaces.a) obj;
        Object obj2 = v4().get();
        obj2.getClass();
        in.swiggy.android.searchresults.n nVar = (in.swiggy.android.searchresults.n) obj2;
        dagger.a aVar8 = this.E;
        Object obj3 = aVar8.get();
        obj3.getClass();
        in.swiggy.android.imCart.y yVar = (in.swiggy.android.imCart.y) obj3;
        dagger.a aVar9 = this.F;
        boolean zW = ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) aVar9.get())).w();
        ArrayList arrayList = this.w3;
        boolean zP5 = p5();
        boolean zC = ((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) aVar9.get())).C();
        boolean zBooleanValue2 = ((Boolean) this.q3.getF87262a()).booleanValue();
        ObservableBoolean observableBoolean = (ObservableBoolean) this.o3.getF87262a();
        ObservableBoolean observableBoolean2 = (ObservableBoolean) this.p3.getF87262a();
        SearchStackBehaviour searchStackBehaviour = (SearchStackBehaviour) this.r3.getF87262a();
        Object obj4 = w4().get();
        obj4.getClass();
        in.swiggy.android.listingkit.interfaces.k kVar = (in.swiggy.android.listingkit.interfaces.k) obj4;
        dagger.a aVar10 = this.p1;
        if (aVar10 == null) {
            Intrinsics.l("lynxSharedPreferences");
            throw null;
        }
        Object obj5 = aVar10.get();
        obj5.getClass();
        SharedPreferences sharedPreferences = (SharedPreferences) obj5;
        in.swiggy.android.searchlanding.g gVarT4 = T4();
        String str3 = (String) this.E3.getF87262a();
        HashMap map = (HashMap) this.Q2.getF87262a();
        searchEntryPointA.getClass();
        int i3 = iArr[searchEntryPointA.ordinal()];
        if (i3 == 1) {
            businessLine2 = BusinessLine.Dineout;
        } else if (i3 == 2) {
            businessLine2 = BusinessLine.Events;
        } else if (i3 != 3) {
            businessLine2 = i3 != 5 ? BusinessLine.Food : BusinessLine.Gifting;
        } else {
            businessLine2 = BusinessLine.Instamart;
        }
        BusinessLine businessLine5 = businessLine2;
        in.swiggy.android.dls.theme.ThemeType themeTypeK5 = k5();
        kotlinx.coroutines.d0 viewModelScope = ViewModelKt.getViewModelScope(this);
        in.swiggy.android.feature.search.decorations.a aVar11 = (in.swiggy.android.feature.search.decorations.a) this.R2.getF87262a();
        Object obj6 = this.O.get();
        obj6.getClass();
        in.swiggy.android.searchsuggestion.usecases.a aVar12 = (in.swiggy.android.searchsuggestion.usecases.a) obj6;
        dagger.a aVar13 = this.k2;
        if (aVar13 == null) {
            Intrinsics.l("appBuildDetails");
            throw null;
        }
        Object obj7 = aVar13.get();
        obj7.getClass();
        this.Q = new e0(this.D, searchFragmentViewModel$init$4, searchFragmentViewModel$init$5, aVar6, searchEntryPointA, str2, aVar7, yVar, zW, arrayList, zP5, zC, zBooleanValue2, observableBoolean, observableBoolean2, str3, searchStackBehaviour, kVar, sharedPreferences, gVarT4, map, businessLine5, themeTypeK5, viewModelScope, observableArrayList, this.L2, this.Q3, aVar11, aVar12, nVar, (in.swiggy.android.commons.utils.a) obj7, this.v3);
        dagger.b bVar = this.x1;
        if (bVar == null) {
            Intrinsics.l("searchItemsActionManagerMembersInjector");
            throw null;
        }
        bVar.injectMembers(c5());
        e0 e0VarC5 = c5();
        r1 r1Var = e0VarC5.q2;
        x xVar = e0VarC5.p3;
        if (e0VarC5.k2) {
            BusinessLine businessLine6 = BusinessLine.Food;
            FilterUiType filterUiType = e0VarC5.Z;
            if (filterUiType == null) {
                Intrinsics.l("filtersUiType");
                throw null;
            }
            hVar = new in.swiggy.android.discovery.viewmodels.e(null, businessLine6, filterUiType, "explore", null, 452);
            dagger.b bVar2 = e0VarC5.D;
            if (bVar2 == null) {
                Intrinsics.l("discoveryfacetviewmodelMembersinjector");
                throw null;
            }
            bVar2.injectMembers(hVar);
            analyticsData = null;
        } else {
            FilterUiType filterUiType2 = e0VarC5.Z;
            if (filterUiType2 == null) {
                Intrinsics.l("filtersUiType");
                throw null;
            }
            analyticsData = null;
            hVar = new in.swiggy.android.feature.search.facets.h(filterUiType2, null, e0VarC5.p2);
            hVar.o = (in.swiggy.android.smart_filters.j) e0VarC5.X().get();
        }
        e0VarC5.u2 = hVar;
        FilterUiType filterUiType3 = e0VarC5.Z;
        if (filterUiType3 == null) {
            ?? r18 = analyticsData;
            Intrinsics.l("filtersUiType");
            throw r18;
        }
        in.swiggy.android.feature.search.facets.h hVar2 = new in.swiggy.android.feature.search.facets.h(filterUiType3, analyticsData, e0VarC5.p2);
        hVar2.o = (in.swiggy.android.smart_filters.j) e0VarC5.X().get();
        dagger.a aVar14 = e0VarC5.Z1;
        if (aVar14 == null) {
            Intrinsics.l("filterSuggestionsViewModel");
            throw null;
        }
        hVar2.w = (in.swiggy.android.smart_filters.localsearch.c) aVar14.get();
        dagger.a aVar15 = e0VarC5.a2;
        if (aVar15 == null) {
            Intrinsics.l("smartFilterAnalyticsManager");
            throw null;
        }
        hVar2.q = (in.swiggy.android.smart_filters.g) aVar15.get();
        e0VarC5.v2 = hVar2;
        dagger.android.b bVar3 = e0VarC5.L;
        if (bVar3 == null) {
            Intrinsics.l("injector");
            throw null;
        }
        bVar3.inject(e0VarC5.O2);
        dagger.b bVar4 = e0VarC5.M;
        if (bVar4 == null) {
            Intrinsics.l("searchQueryViewModelInjector");
            throw null;
        }
        bVar4.injectMembers(e0VarC5.L());
        dagger.b bVar5 = e0VarC5.W;
        if (bVar5 == null) {
            Intrinsics.l("searchResultFlashViewModelMembersInjector");
            throw null;
        }
        bVar5.injectMembers(e0VarC5.T2);
        dagger.b bVar6 = e0VarC5.P;
        if (bVar6 == null) {
            Intrinsics.l("landingViewCartViewModelInjector");
            throw null;
        }
        bVar6.injectMembers(e0VarC5.R2);
        dagger.b bVar7 = e0VarC5.R;
        if (bVar7 == null) {
            Intrinsics.l("instamartViewCartViewModelInjector");
            throw null;
        }
        bVar7.injectMembers(e0VarC5.S2);
        dagger.b bVar8 = e0VarC5.S;
        if (bVar8 == null) {
            Intrinsics.l("searchTabViewModelInjector");
            throw null;
        }
        bVar8.injectMembers(e0VarC5.M());
        dagger.b bVar9 = e0VarC5.N;
        if (bVar9 == null) {
            Intrinsics.l("searchCategoriesViewModelInjector");
            throw null;
        }
        bVar9.injectMembers(e0VarC5.t2);
        dagger.b bVar10 = e0VarC5.V;
        if (bVar10 == null) {
            Intrinsics.l("facetsViewModelMembersInjector");
            throw null;
        }
        bVar10.injectMembers(e0VarC5.k());
        dagger.b bVar11 = e0VarC5.V;
        if (bVar11 == null) {
            Intrinsics.l("facetsViewModelMembersInjector");
            throw null;
        }
        bVar11.injectMembers(e0VarC5.l());
        dagger.b bVar12 = e0VarC5.X;
        if (bVar12 == null) {
            Intrinsics.l("instamartUIViewModelInjector");
            throw null;
        }
        bVar12.injectMembers(e0VarC5.v());
        dagger.b bVar13 = e0VarC5.A0;
        if (bVar13 == null) {
            Intrinsics.l("searchHelperInjector");
            throw null;
        }
        bVar13.injectMembers(xVar);
        dagger.b bVar14 = e0VarC5.T;
        if (bVar14 == null) {
            Intrinsics.l("instamartSearchTabUseInjector");
            throw null;
        }
        bVar14.injectMembers(e0VarC5.u());
        xVar.b(in.swiggy.android.searchkit.j.f63590c);
        io.reactivex.disposables.a aVar16 = xVar.b;
        io.reactivex.processors.c cVar = xVar.f50514h;
        if (cVar == null) {
            Intrinsics.l("searchStateProcessor");
            throw null;
        }
        int i4 = 9;
        aVar16.b(cVar.i(io.reactivex.android.schedulers.b.a()).k(new p(new a0(xVar, i4), i4)));
        switch (w.f50507a[xVar.f50509c.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                e0 e0Var = xVar.f50508a;
                e0Var.L().p();
                if (e0Var.e0()) {
                    dagger.a aVar17 = e0Var.W1;
                    if (aVar17 == null) {
                        Intrinsics.l("aiSearchLoaderImagePreloader");
                        throw null;
                    }
                    ((in.swiggy.android.searchresults.aisearchloader.g) aVar17.get()).a();
                }
                e0Var.O2.init();
                e0Var.R2.L();
                e0Var.S2.e();
                e0Var.M().e();
                e0Var.t2.getClass();
                break;
        }
        e0VarC5.k().d2 = e0VarC5;
        e0VarC5.l().d2 = e0VarC5;
        in.swiggy.android.searchpagecommons.o oVarL = e0VarC5.L();
        SearchItemsActionManager$initViewModels$4 searchItemsActionManager$initViewModels$4 = new SearchItemsActionManager$initViewModels$4(1, e0VarC5, e0.class, "showNextQueryPrediction", "showNextQueryPrediction(Z)V", 0);
        oVarL.getClass();
        oVarL.I = searchItemsActionManager$initViewModels$4;
        e0VarC5.L().J = r1Var;
        e0VarC5.f3.f(in.swiggy.android.commonapp.e.divider_color);
        e0VarC5.w0(r1Var.p());
        e0 e0VarC6 = c5();
        r1 r1Var2 = e0VarC6.q2;
        in.swiggy.android.searchlanding.y yVarX = in.swiggy.android.widget.list.label.di.a.x(r1Var2);
        Function0 function0 = (Function0) r1Var2.f4069c;
        Stack stack = (Stack) r1Var2.f4070d;
        if (yVarX == null) {
            in.swiggy.android.searchlanding.y yVar2 = e0VarC6.O2;
            yVar2.getClass();
            stack.add(0, yVar2);
            ((SearchItemsActionManager$stackManager$1) function0).invoke();
        }
        in.swiggy.koordinates.core.e eVar = e0VarC6.c3;
        in.swiggy.koordinates.core.e eVar2 = e0VarC6.d3;
        if (eVar2 != null && eVar != null && !Intrinsics.a(eVar.f85061a, Double.valueOf(eVar2.f85061a))) {
            double d2 = eVar.b;
            in.swiggy.koordinates.core.e eVar3 = e0VarC6.d3;
            if (!Intrinsics.a(d2, eVar3 != null ? Double.valueOf(eVar3.b) : null)) {
                r1Var2.p();
                if (stack.size() > 2) {
                    int size = stack.size() - 2;
                    int i5 = 1;
                    if (1 <= size) {
                        while (true) {
                            if (size < stack.size()) {
                                ((in.swiggy.android.searchcommons.s) stack.remove(size)).k4();
                            }
                            if (size != i5) {
                                size--;
                                i5 = 1;
                            }
                        }
                    }
                    ((SearchItemsActionManager$stackManager$1) function0).invoke();
                }
                in.swiggy.android.searchcommons.s sVarP = r1Var2.p();
                if (sVarP != null) {
                    sVarP.c4(eVar);
                }
                e0VarC6.d3 = eVar;
            }
        }
        this.B = ((in.swiggy.android.searchcommons.f) X4().get()).j();
        in.swiggy.android.searchpagecommons.o oVarL2 = c5().L();
        oVarL2.getClass();
        this.R = oVarL2;
        in.swiggy.android.searchresults.flashanimation.b bVar15 = c5().T2;
        bVar15.getClass();
        this.U = bVar15;
        this.V = c5().v();
        in.swiggy.android.searchlanding.pmm.b bVar16 = (in.swiggy.android.searchlanding.pmm.b) c5().O2.e1.getF87262a();
        bVar16.q = new n(this, 27);
        this.C3 = bVar16;
        io.reactivex.disposables.a aVar18 = this.v;
        io.reactivex.processors.a aVar19 = Z3().f62835d;
        int i6 = 2;
        p pVar = new p(new in.swiggy.android.feature.menuv2.viewmodel.c(4), i6);
        aVar19.getClass();
        io.reactivex.internal.operators.flowable.a0 a0VarI = new io.reactivex.internal.operators.flowable.c0(aVar19, pVar, i6).i(io.reactivex.android.schedulers.b.a());
        int i7 = 3;
        aVar18.b(a0VarI.l(new p(new o(this, i7), i7), new p(new in.swiggy.android.feature.menuv2.viewmodel.c(5), 4)));
        io.reactivex.disposables.a aVar20 = this.v;
        dagger.a aVar21 = this.m2;
        if (aVar21 == null) {
            Intrinsics.l(LogSubCategory.Action.USER);
            throw null;
        }
        int i8 = 5;
        aVar20.b(((in.swiggy.android.repositories.saveablecontexts.f) ((in.swiggy.android.repositories.interfaces.a) aVar21.get())).O.p(io.reactivex.schedulers.f.f86927c).i(io.reactivex.android.schedulers.b.a()).k(new p(new o(this, i8), i8)));
        io.reactivex.disposables.a aVar22 = this.v;
        io.reactivex.processors.c cVar2 = this.C0;
        if (cVar2 == null) {
            Intrinsics.l("searchSubmitFeedback");
            throw null;
        }
        int i9 = 7;
        aVar22.b(cVar2.i(io.reactivex.android.schedulers.b.a()).k(new p(new o(this, i9), i9)));
        io.reactivex.disposables.a aVar23 = this.v;
        io.reactivex.processors.c cVar3 = this.e1;
        if (cVar3 == null) {
            Intrinsics.l("hideRestoSubmitFeedback");
            throw null;
        }
        int i10 = 8;
        aVar23.b(cVar3.i(io.reactivex.android.schedulers.b.a()).k(new p(new o(this, i10), i10)));
        c5().v0();
        dagger.a aVar24 = this.H;
        com.google.android.play.core.appupdate.b.Q(60.0f, ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) aVar24.get())).f31949a);
        com.google.android.play.core.appupdate.b.Q(5.0f, ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) aVar24.get())).f31949a);
        c5().k().x.z(new androidx.databinding.b(this, 21));
        if (!o5()) {
            io.reactivex.disposables.a aVar25 = this.v;
            io.reactivex.processors.c cVar4 = this.g1;
            if (cVar4 == null) {
                Intrinsics.l("searchRecyclerViewBGColor");
                throw null;
            }
            int i11 = 6;
            aVar25.b(cVar4.i(io.reactivex.android.schedulers.b.a()).k(new p(new o(this, i11), i11)));
        }
        if (this.Q != null && s5()) {
            in.swiggy.android.imCart.e0 cart = ((in.swiggy.android.imCart.y) aVar8.get()).getCart();
            if (cart instanceof in.swiggy.android.imCart.c0) {
                this.k3 = !((in.swiggy.android.imCart.c0) cart).f52017a.b.isEmpty();
            }
            B5();
        }
        if (((in.swiggy.android.discovery.datamanager.c) ((in.swiggy.android.discovery.pageskeleton.datamanager.b) aVar9.get())).w()) {
            ((h1) aVar.get()).f(ViewModelKt.getViewModelScope(this));
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new SearchFragmentViewModel$listenForNativeImCartChanges$1(this, null), 3);
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new SearchFragmentViewModel$listenForNativeImCartChanges$2(this, null), 3);
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new SearchFragmentViewModel$listenForNativeImCartChanges$3(this, null), 3);
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new SearchFragmentViewModel$listenForNativeImCartChanges$4(this, null), 3);
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new SearchFragmentViewModel$listenForNativeImCartChanges$5(this, null), 3);
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new SearchFragmentViewModel$listenForNativeImCartChanges$6(this, null), 3);
        }
        if (E4() == SearchEntryPoint.GIFTING) {
            ((in.swiggy.android.discovery.gifting.f) this.N.get()).e(ViewModelKt.getViewModelScope(this));
            kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new SearchFragmentViewModel$listenForGiftingCartUpdates$1(this, null), 3);
        }
        if (c5().U2 == null && in.swiggy.android.network.interceptors.v.t(a4(), "next_query_view_enabled", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT)) {
            String strW4 = W4(E4());
            Object obj8 = w4().get();
            obj8.getClass();
            in.swiggy.android.listingkit.interfaces.k kVar2 = (in.swiggy.android.listingkit.interfaces.k) obj8;
            SearchEntryPoint searchEntryPointE5 = E4();
            searchEntryPointE5.getClass();
            int i12 = in.swiggy.android.searchutils.b.b[searchEntryPointE5.ordinal()];
            if (i12 == 1) {
                businessLine3 = BusinessLine.Dineout;
            } else if (i12 == 2) {
                businessLine3 = BusinessLine.Events;
            } else if (i12 != 3) {
                businessLine3 = i12 != 5 ? BusinessLine.Food : BusinessLine.Gifting;
            } else {
                businessLine3 = BusinessLine.Instamart;
            }
            aVar3.getClass();
            businessLine3.getClass();
            in.swiggy.android.feature.search.nextquery.a aVar26 = new in.swiggy.android.feature.search.nextquery.a(kVar2, aVar3, strW4, businessLine3);
            dagger.a aVar27 = this.c1;
            if (aVar27 == null) {
                Intrinsics.l("injectService");
                throw null;
            }
            w1 w1Var = (w1) ((in.swiggy.android.mvvm.e) aVar27.get()).f57536a;
            aVar26.f50465i = (in.swiggy.android.analytics.interfaces.a) w1Var.N.get();
            aVar26.f50466j = (in.swiggy.android.mvvm.e) w1Var.G5.get();
            aVar26.f50467k = (in.swiggy.android.commons.utils.contextservice.c) w1Var.t.get();
            aVar26.init();
            c5().U2 = aVar26;
        }
        boolean zO = com.facebook.appevents.j.O(((IFeatureFlags) G4().get()).getValue("xp_search_sticky_filter"), com.facebook.appevents.j.O(in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT, false));
        Object obj9 = aVar4.get();
        obj9.getClass();
        this.h3 = new j((in.swiggy.android.mvvm.services.k) obj9, c5().q2, zO);
        if (!s5()) {
            e0 e0VarC7 = c5();
            Object obj10 = G4().get();
            obj10.getClass();
            this.j3 = new r1(e0VarC7, aVar3, (IFeatureFlags) obj10);
        }
        Object obj11 = aVar4.get();
        obj11.getClass();
        in.swiggy.android.mvvm.services.k kVar3 = (in.swiggy.android.mvvm.services.k) obj11;
        int i13 = this.s3;
        e0 e0VarC8 = c5();
        j jVar = this.h3;
        Object obj12 = y4().get();
        obj12.getClass();
        in.swiggy.android.contextualtriggerkit.interfaces.a aVar28 = (in.swiggy.android.contextualtriggerkit.interfaces.a) obj12;
        in.swiggy.android.feature.search.screenname.a aVarF5 = f5();
        r1 r1Var3 = this.j3;
        Object obj13 = v4().get();
        obj13.getClass();
        this.i3 = new m(kVar3, i13, e0VarC8, jVar, this.g3, aVar28, aVarF5, r1Var3, searchEntryPointA, (in.swiggy.android.searchresults.n) obj13, zO);
        ((in.swiggy.android.contextualtriggerkit.interfaces.a) y4().get()).init();
        kotlinx.coroutines.n.w(ViewModelKt.getViewModelScope(this), null, null, new SearchFragmentViewModel$setupPreSearchOverlay$1(this, null), 3);
        O4().i(new SearchFragmentViewModel$init$7(0, this, v.class, "observeMatchState", "observeMatchState()V", 0));
        c5().a3 = new SearchFragmentViewModel$init$8(2, this, v.class, "onHomeConfigForMatchHour", "onHomeConfigForMatchHour(Ljava/util/List;Z)V", 0);
        dagger.a aVar29 = this.l2;
        if (aVar29 == null) {
            Intrinsics.l("differentialAppExperienceProvider");
            throw null;
        }
        ((in.swiggy.android.differentialapps.c) ((in.swiggy.android.differentialapps.b) aVar29.get())).getClass();
        TextColor textColor = TextColor.TEXT_COLOR_HIGH_EMPHASIS;
        textColor.getClass();
        this.S3 = textColor;
        TextStyleV2 textStyleV2 = TextStyleV2.BODY2_NEUTRAL_BOLD;
        textStyleV2.getClass();
        this.T3 = textStyleV2;
        TextColor textColor2 = TextColor.TEXT_COLOR_HIGHEST_EMPHASIS;
        textColor2.getClass();
        this.U3 = textColor2;
        this.W3 = ((in.swiggy.android.mvvm.services.k) aVar4.get()).n(in.swiggy.android.commonsui.ui.g.dimen_16dp);
        this.X3 = ((in.swiggy.android.mvvm.services.k) aVar4.get()).n(in.swiggy.android.commonsui.ui.g.dimen_16dp);
        this.V3 = ((in.swiggy.android.mvvm.services.k) aVar4.get()).n(in.swiggy.android.commonsui.ui.g.dimen_16dp);
    }

    public final ThemeCategories j5() {
        dagger.a aVar;
        if (((BusinessLine) this.G3.getF87262a()) == BusinessLine.Dineout && (aVar = this.g2) != null) {
            if (aVar == null) {
                Intrinsics.l("themeManager");
                throw null;
            }
            if (((in.swiggy.android.apputils.d0) aVar.get()).i()) {
                return ThemeCategories.THEME_DINEOUT_DARK;
            }
        }
        return ThemeCategories.THEME_DEFAULT;
    }

    public final in.swiggy.android.dls.theme.ThemeType k5() {
        BusinessLine businessLine;
        SearchEntryPoint searchEntryPointE4 = E4();
        searchEntryPointE4.getClass();
        int i2 = in.swiggy.android.searchutils.b.b[searchEntryPointE4.ordinal()];
        if (i2 == 1) {
            businessLine = BusinessLine.Dineout;
        } else if (i2 == 2) {
            businessLine = BusinessLine.Events;
        } else if (i2 != 3) {
            businessLine = i2 != 5 ? BusinessLine.Food : BusinessLine.Gifting;
        } else {
            businessLine = BusinessLine.Instamart;
        }
        String strW4 = W4(E4());
        dagger.a aVar = this.g2;
        if (aVar != null) {
            return ((in.swiggy.android.apputils.d0) aVar.get()).e(businessLine, E4(), strW4);
        }
        Intrinsics.l("themeManager");
        throw null;
    }

    @Override // in.swiggy.android.base.g
    public final void l4(Bundle bundle) {
        String string;
        String string2;
        String string3;
        if (bundle == null || (string = bundle.getString("screenSource")) == null) {
            string = "FOOD";
        }
        this.t3 = string;
        String str = "";
        if (bundle == null || (string2 = bundle.getString("launchReferrer")) == null) {
            string2 = "";
        }
        this.u3 = string2;
        if (bundle != null && (string3 = bundle.getString("autoSuggestLimit", "")) != null) {
            str = string3;
        }
        this.v3 = str;
        Serializable serializable = bundle != null ? bundle.getSerializable("parentData") : null;
        this.w3 = serializable instanceof ArrayList ? (ArrayList) serializable : null;
    }

    public final boolean l5() {
        String strL;
        F0();
        e0 e0VarC5 = c5();
        ObservableBoolean observableBoolean = e0VarC5.K2;
        r1 r1Var = e0VarC5.q2;
        e0VarC5.Y2.a();
        in.swiggy.android.fragments.scenesOnboarding.c cVar = e0VarC5.C1;
        if (cVar != null) {
            cVar.invoke();
        }
        e0VarC5.T2.b(false);
        e0VarC5.A.d();
        in.swiggy.android.fragmentservices.impl.l lVar = (in.swiggy.android.fragmentservices.impl.l) e0VarC5.f50234a;
        BackSource backSource = !lVar.u ? BackSource.HardwareBack : null;
        lVar.u = false;
        in.swiggy.android.searchcommons.s sVarP = r1Var.p();
        Stack stack = (Stack) r1Var.f4070d;
        if ((sVarP instanceof o0) || (e0VarC5.Z2 && stack.size() > 1)) {
            e0VarC5.L().O0.invoke(backSource);
            return true;
        }
        if (stack.size() == 1 && e0VarC5.f50244l.b && e0VarC5.y1 != null) {
            observableBoolean.f(true);
            observableBoolean.b();
            if (backSource == null) {
                return true;
            }
            in.swiggy.android.searchpagecommons.o oVarL = e0VarC5.L();
            in.swiggy.android.feature.search.instamart.e eVar = e0VarC5.L().r0;
            oVarL.v("click-back-button", backSource, Intrinsics.e(eVar != null ? (Boolean) eVar.invoke() : null, Boolean.TRUE));
            return true;
        }
        if (stack.size() == 1 && backSource != null) {
            observableBoolean.f(true);
            observableBoolean.b();
            in.swiggy.android.searchpagecommons.o oVarL2 = e0VarC5.L();
            in.swiggy.android.feature.search.instamart.e eVar2 = e0VarC5.L().r0;
            oVarL2.v("click-back-button", backSource, Intrinsics.e(eVar2 != null ? (Boolean) eVar2.invoke() : null, Boolean.TRUE));
        } else if (in.swiggy.android.widget.list.label.di.a.y(r1Var) != null && !e0VarC5.Z2 && (strL = e0VarC5.L().l()) != null && strL.length() != 0 && e0VarC5.o == SearchStackBehaviour.Requery) {
            in.swiggy.android.searchcommons.s sVarP2 = r1Var.p();
            if (sVarP2 != null) {
                sVarP2.R3();
            }
            String strL2 = e0VarC5.L().l();
            if (strL2 == null) {
                strL2 = "";
            }
            e0VarC5.m0(strL2, e0VarC5.L().L);
            return true;
        }
        e0VarC5.L().T.f(false);
        e0VarC5.v0();
        e0VarC5.F0();
        return false;
    }

    public final ObservableBoolean m5() {
        return this.N2;
    }

    @Override // in.swiggy.android.base.g
    public final void n4() {
        ((in.swiggy.android.analytics.interfaces.a) this.J.get()).h("explore");
    }

    public final ObservableBoolean n5() {
        return this.M2;
    }

    @Override // in.swiggy.android.commonapp_kit.feature.srp.improductdescription.a
    public final com.google.android.gms.dynamic.d o3() {
        return this.z2;
    }

    public final boolean o5() {
        return ((BusinessLine) this.G3.getF87262a()) == BusinessLine.Dineout;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.v2 = null;
        super.onCleared();
        if (this.C3 != null) {
            in.swiggy.android.searchlanding.pmm.b bVarU4 = U4();
            bVarU4.n = null;
            bVarU4.p = true;
        }
        ObservableArrayList observableArrayList = this.P2;
        ArrayList arrayList = new ArrayList();
        for (Object obj : observableArrayList) {
            if (obj instanceof in.swiggy.android.mxn.grid.viewmodels.itemcollection.f) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((in.swiggy.android.mxn.grid.viewmodels.itemcollection.f) it.next()).onDestroy();
        }
        dagger.a aVar = this.y1;
        if (aVar == null) {
            Intrinsics.l("saveRestaurantService");
            throw null;
        }
        in.swiggy.android.widget.restaurant.commons.services.i iVar = (in.swiggy.android.widget.restaurant.commons.services.i) aVar.get();
        if (!iVar.f77247g.b) {
            iVar.f77247g.dispose();
        }
        in.swiggy.android.mxn.instamart.pdp.a aVar2 = this.w2;
        if (aVar2 != null) {
            aVar2.j();
        }
        this.w2 = null;
    }

    @Override // in.swiggy.android.base.g, in.swiggy.android.base.h, in.swiggy.android.mvvm.aarch.a
    public final void onDestroy() {
        SearchQueryHintLayout searchQueryHintLayout;
        if (this.Q != null) {
            e0 e0VarC5 = c5();
            k0 k0Var = e0VarC5.R2;
            k0Var.e0();
            in.swiggy.android.feature.search.instamart.h hVar = e0VarC5.S2;
            hVar.a().removeInstamartCartChangedListener(hVar);
            k0Var.R();
            e0VarC5.O2.onCleared();
            o0 o0VarY = in.swiggy.android.widget.list.label.di.a.y(e0VarC5.q2);
            if (o0VarY != null) {
                o0VarY.onCleared();
            }
            dagger.a aVar = e0VarC5.Y1;
            if (aVar == null) {
                Intrinsics.l("searchFilterStateManager");
                throw null;
            }
            ((in.swiggy.android.smart_filters.f) aVar.get()).a();
            e0VarC5.M().i();
            e0VarC5.L().q();
        }
        io.reactivex.subjects.b bVar = in.swiggy.android.mxn.utils.g.f60107a;
        in.swiggy.android.mxn.utils.g.d(this.P2);
        dagger.a aVar2 = this.c2;
        if (aVar2 == null) {
            Intrinsics.l("instamartSearchDataRepository");
            throw null;
        }
        in.swiggy.android.instamart.repository.g gVar = (in.swiggy.android.instamart.repository.g) aVar2.get();
        if (gVar != null) {
            gVar.f54076a = new in.swiggy.android.instamart.models.h();
        }
        z2 z2Var = ((in.swiggy.android.fragmentservices.impl.l) this.D).f51575f;
        if (z2Var != null && (searchQueryHintLayout = (SearchQueryHintLayout) z2Var.f40678f) != null) {
            searchQueryHintLayout.o();
        }
        super.onDestroy();
    }

    public final ObservableInt p1() {
        return this.L2;
    }

    public final void p4() {
        int i2;
        in.swiggy.android.mvvm.services.k kVarF4 = f4();
        int i3 = in.swiggy.android.dls.f.colorBackgroundPrimary;
        in.swiggy.android.dls.theme.ThemeType themeTypeK5 = k5();
        int i4 = themeTypeK5 == null ? -1 : in.swiggy.android.dlsutils.g.b[themeTypeK5.ordinal()];
        if (i4 == 1) {
            i2 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark;
        } else if (i4 != 2) {
            i2 = i4 != 3 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
        } else {
            i2 = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
        }
        String strL = kVarF4.l(i3, i2);
        io.ktor.client.plugins.api.c cVar = this.J2;
        ObservableField observableField = (ObservableField) cVar.b;
        if (strL == null) {
            strL = "#F0F0F5";
        }
        observableField.f(strL);
        cVar.Z();
    }

    public final boolean p5() {
        return ((Boolean) this.n3.getF87262a()).booleanValue();
    }

    public final int q4(int i2) {
        int i3;
        in.swiggy.android.dls.theme.ThemeType themeTypeK5 = k5();
        int i4 = themeTypeK5 == null ? -1 : in.swiggy.android.dlsutils.g.b[themeTypeK5.ordinal()];
        if (i4 == 1) {
            i3 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark;
        } else if (i4 != 2) {
            i3 = i4 != 3 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
        } else {
            i3 = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
        }
        return f4().t(i2, i3);
    }

    public final in.swiggy.android.listingkit.c r4() {
        in.swiggy.android.listingkit.c cVar = this.S;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("analyticsClickHandler");
        throw null;
    }

    public final in.swiggy.android.listingkit.f s4() {
        in.swiggy.android.listingkit.f fVar = this.T;
        if (fVar != null) {
            return fVar;
        }
        Intrinsics.l("analyticsImpressionHandler");
        throw null;
    }

    public final boolean s5() {
        return ((Boolean) this.K3.getF87262a()).booleanValue();
    }

    public final ObservableField t4() {
        return (ObservableField) this.z3.getF87262a();
    }

    public final ObservableBoolean t5() {
        return this.c3;
    }

    public final ObservableInt u4() {
        return this.X2;
    }

    public final boolean u5() {
        return ((Boolean) this.E2.getF87262a()).booleanValue();
    }

    @Override // in.swiggy.android.listingkit.handlers.c
    public final void v0(in.swiggy.android.widget.instamart.item.grid.viewModel.e eVar) {
        BusinessLine businessLine;
        SearchEntryPoint searchEntryPointE4 = E4();
        searchEntryPointE4.getClass();
        int i2 = in.swiggy.android.searchutils.b.b[searchEntryPointE4.ordinal()];
        if (i2 == 1) {
            businessLine = BusinessLine.Dineout;
        } else if (i2 == 2) {
            businessLine = BusinessLine.Events;
        } else if (i2 != 3) {
            businessLine = i2 != 5 ? BusinessLine.Food : BusinessLine.Gifting;
        } else {
            businessLine = BusinessLine.Instamart;
        }
        this.G2.setValue(new in.swiggy.android.commons.utils.l(new in.swiggy.android.mndutils.navigation.k(eVar, businessLine)));
    }

    public final dagger.a v4() {
        dagger.a aVar = this.X1;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("backToTopUseCase");
        throw null;
    }

    public final void v5() {
        in.swiggy.matchhours.viewmodel.b bVarO4 = O4();
        bVarO4.g(new SearchFragmentViewModel$observeMatchState$1(1, this, v.class, "isActionable", "isActionable(Lin/swiggy/matchhours_kit/state/MatchState;)Z", 0), new SearchFragmentViewModel$observeMatchState$2(1, this, v.class, "updateMatchState", "updateMatchState(Lin/swiggy/matchhours_kit/state/MatchState;)V", 0), new in.swiggy.dls.componentkit.orderitemcard.ui.c(bVarO4, 8));
    }

    public final ObservableInt w3() {
        return this.A2;
    }

    public final dagger.a w4() {
        dagger.a aVar = this.C1;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("clickActionDelegate");
        throw null;
    }

    public final void w5() {
        e0 e0VarC5 = c5();
        r1 r1Var = e0VarC5.q2;
        if (e0VarC5.i2) {
            in.swiggy.android.searchlanding.y yVarX = in.swiggy.android.widget.list.label.di.a.x(r1Var);
            if (yVarX != null) {
                boolean z = yVarX.q.p() instanceof in.swiggy.android.searchlanding.y;
                yVarX.Q = !z;
                if (z) {
                    yVarX.r4();
                }
            }
            o0 o0VarY = in.swiggy.android.widget.list.label.di.a.y(r1Var);
            if (o0VarY != null) {
                o0VarY.t5();
            }
            in.swiggy.android.searchsuggestion.g0 g0VarU = in.swiggy.android.widget.list.label.di.a.u(r1Var);
            if (g0VarU != null) {
                g0VarU.x4();
            }
        }
    }

    public final dagger.a x4() {
        dagger.a aVar = this.a2;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("contextualTriggerAnalyticsHandler");
        throw null;
    }

    public final void x5(int i2, int i3) {
        if (i2 < 0) {
            i2 = 0;
        }
        ObservableArrayList observableArrayList = this.P2;
        int size = observableArrayList.size();
        if (i3 > size) {
            i3 = size;
        }
        while (i2 < i3) {
            T t = observableArrayList.get(i2);
            in.swiggy.android.mvvm.base.a aVar = t instanceof in.swiggy.android.mvvm.base.a ? (in.swiggy.android.mvvm.base.a) t : null;
            if (aVar != null) {
                aVar.onRelease();
            }
            i2++;
        }
    }

    public final dagger.a y4() {
        dagger.a aVar = this.W1;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("contextualTriggerUseCase");
        throw null;
    }

    public final void y5() {
        int i2;
        if (in.swiggy.android.menu.header.s.w(k5())) {
            io.ktor.client.plugins.api.c cVar = this.J2;
            ((ObservableField) cVar.b).f("#000000");
            ((ObservableBoolean) cVar.f85984d).f(false);
            ((ObservableBoolean) cVar.f85983c).f(false);
            cVar.Z();
            ((ObservableInt) this.Y2.getF87262a()).f(q4(in.swiggy.android.dls.f.colorBackgroundPrimary));
        } else if (o5()) {
            p4();
        }
        in.swiggy.android.dls.theme.ThemeType themeTypeK5 = k5();
        int i3 = themeTypeK5 == null ? -1 : in.swiggy.android.dlsutils.g.b[themeTypeK5.ordinal()];
        if (i3 == 1) {
            i2 = in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Dark;
        } else if (i3 != 2) {
            i2 = i3 != 3 ? in.swiggy.android.dls.q.Theme_Swiggy_Storefront_Light : in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Dark;
        } else {
            i2 = in.swiggy.android.dls.q.Theme_Swiggy_Dineout_Light;
        }
        this.X2.f(f4().t(in.swiggy.android.dls.f.textColorHighEmphasis, i2));
    }

    public final ObservableField z4() {
        return this.T2;
    }

    public final androidx.swiperefreshlayout.widget.l z5() {
        return new p(this, 1);
    }
}
