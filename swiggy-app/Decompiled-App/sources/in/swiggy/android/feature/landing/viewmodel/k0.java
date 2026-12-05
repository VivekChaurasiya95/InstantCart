package in.swiggy.android.feature.landing.viewmodel;

import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.overlay.data.OverlayType;
import in.swiggy.android.repositories.cart.services.CartServiceProviderContext;
import in.swiggy.android.repositories.cart.services.CartServiceProviderExtensionsKt;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.IFoodCartMetadataService;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.repositories.cart.services.MroCartEntry;
import in.swiggy.android.tejas.commons.oldapi.models.listing.cards.CTAData;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItemInCart;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.MovComputationType;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import in.swiggy.android.tejas.oldapi.models.cart.CartType;
import in.swiggy.android.tejas.oldapi.models.cart.v0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.h1;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes.dex */
public final class k0 implements in.swiggy.android.repositories.cart.interfaces.a, in.swiggy.android.feature.cart.callbacks.a {
    public in.swiggy.android.commonsui.utils.dls.i A;
    public in.swiggy.dls.componentkit.basecrouton.models.h A0;
    public final q0 A1;
    public final ObservableBoolean A2;
    public in.swiggy.android.commonsui.utils.dls.j B;
    public final ObservableBoolean B2;
    public dagger.a C;
    public boolean C0;
    public final androidx.concurrent.futures.q C1;
    public long C2;
    public boolean D;
    public final ObservableBoolean D2;
    public boolean E;
    public final ObservableField E2;
    public in.swiggy.android.repositories.cart.interfaces.cart.a F;
    public final ObservableField F2;
    public final io.reactivex.disposables.a G;
    public final ObservableField G2;
    public final LinkedHashSet H;
    public final ObservableField H2;
    public final LinkedHashSet I;
    public final ObservableField I2;
    public ICartService J;
    public final ObservableField J2;
    public final ObservableBoolean K;
    public final ObservableBoolean K2;
    public final ObservableBoolean L;
    public final ObservableField L2;
    public final ObservableField M;
    public boolean M2;
    public final ObservableField N;
    public boolean N2;
    public final ObservableField O;
    public in.swiggy.android.activities.o O2;
    public final kotlinx.coroutines.flow.j0 P;
    public final Lazy P2;
    public final kotlinx.coroutines.flow.d0 Q;
    public final kotlinx.coroutines.flow.j0 R;
    public final kotlinx.coroutines.flow.d0 S;
    public final q0 T;
    public u1 T1;
    public u1 U;
    public FlowContext U1;
    public boolean V;
    public final ObservableBoolean V1;
    public String W;
    public final ObservableField W1;
    public String X;
    public final ObservableField X1;
    public boolean Y;
    public final ObservableField Y1;
    public boolean Z;
    public String Z1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f49384a;
    public boolean a2;
    public final boolean b;
    public final j0 b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function2 f49385c;
    public boolean c0;
    public final ObservableBoolean c1;
    public final j0 c2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Function0 f49386d;
    public final ObservableField d2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f49387e;
    public final ObservableField e1;
    public final ObservableField e2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f49388f;
    public final ObservableField f2;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f49389g;
    public boolean g1;
    public double g2;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ObservableBoolean f49390h;
    public final ObservableField h2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public dagger.a f49391i;
    public final ObservableField i2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public IMroCartService f49392j;
    public final ObservableBoolean j2;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ICartServiceProvider f49393k;
    public final ObservableBoolean k2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public dagger.a f49394l;
    public final ObservableField l2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.commons.utils.a f49395m;
    public final ObservableBoolean m2;
    public dagger.a n;
    public final ObservableField n2;
    public dagger.a o;
    public final ObservableField o2;
    public dagger.a p;
    public final Lazy p0;
    public final q0 p1;
    public final ObservableField p2;
    public dagger.a q;
    public final ObservableField q2;
    public dagger.a r;
    public final ObservableField r2;
    public dagger.a s;
    public final ObservableField s2;
    public dagger.a t;
    public final ObservableBoolean t2;
    public dagger.a u;
    public String u2;
    public in.swiggy.android.interfaces.b v;
    public String v2;
    public dagger.a w;
    public final Lazy w2;
    public dagger.a x;
    public final q0 x1;
    public String x2;
    public in.swiggy.android.commoninterfaces.f y;
    public final q0 y1;
    public final ObservableBoolean y2;
    public in.swiggy.android.repositories.interfaces.a z;
    public final ObservableBoolean z2;

    public k0(boolean z, String str, boolean z2, Function2 function2, Function0 function0, ObservableBoolean observableBoolean, int i2) {
        int i3 = 1;
        int i4 = 0;
        boolean z3 = (i2 & 32) == 0;
        boolean z4 = (i2 & 64) == 0;
        boolean z5 = (i2 & 128) == 0;
        observableBoolean = (i2 & 256) != 0 ? new ObservableBoolean(false) : observableBoolean;
        str.getClass();
        function2.getClass();
        function0.getClass();
        observableBoolean.getClass();
        this.f49384a = str;
        this.b = z2;
        this.f49385c = function2;
        this.f49386d = function0;
        this.f49387e = z3;
        this.f49388f = z4;
        this.f49389g = z5;
        this.f49390h = observableBoolean;
        this.G = new io.reactivex.disposables.a();
        this.H = new LinkedHashSet();
        this.I = new LinkedHashSet();
        this.K = new ObservableBoolean(false);
        this.L = new ObservableBoolean(false);
        this.M = new ObservableField();
        this.N = new ObservableField();
        this.O = new ObservableField();
        kotlinx.coroutines.flow.j0 j0VarB = kotlinx.coroutines.flow.k.b(0, 1, null, 5);
        this.P = j0VarB;
        this.Q = kotlinx.coroutines.flow.i.c(j0VarB);
        kotlinx.coroutines.flow.j0 j0VarB2 = kotlinx.coroutines.flow.k.b(0, 1, null, 5);
        this.R = j0VarB2;
        this.S = kotlinx.coroutines.flow.i.c(j0VarB2);
        this.T = kotlinx.coroutines.flow.i.a(EmptyList.f87280a);
        this.c0 = !z3;
        this.p0 = LazyKt.lazy(new in.swiggy.android.feature.featureFlags.v2.constants.d(2));
        this.c1 = new ObservableBoolean(false);
        this.e1 = new ObservableField();
        q0 q0VarA = kotlinx.coroutines.flow.i.a(new in.swiggy.dls.componentkit.basecrouton.ui.a(false));
        this.p1 = q0VarA;
        this.x1 = q0VarA;
        q0 q0VarA2 = kotlinx.coroutines.flow.i.a(new in.swiggy.dls.componentkit.basecrouton.ui.a(false));
        this.y1 = q0VarA2;
        this.A1 = q0VarA2;
        h1 h1VarD = in.swiggy.android.commons.utils.f.d();
        this.C1 = kotlinx.coroutines.n.a(com.airbnb.lottie.compose.a.u(h1VarD, h1VarD).plus(in.swiggy.android.commons.utils.f.b().w2()));
        this.V1 = new ObservableBoolean(false);
        this.W1 = new ObservableField(Integer.valueOf(in.swiggy.android.commonsui.ui.g.dimen_12dp));
        this.X1 = new ObservableField(0);
        this.Y1 = new ObservableField(0);
        this.b2 = new j0(this, i4);
        this.c2 = new j0(this, i3);
        this.d2 = new ObservableField();
        this.e2 = new ObservableField();
        this.f2 = new ObservableField("");
        this.h2 = new ObservableField();
        this.i2 = new ObservableField();
        this.j2 = new ObservableBoolean(false);
        this.k2 = new ObservableBoolean();
        this.l2 = new ObservableField();
        this.m2 = new ObservableBoolean();
        this.n2 = new ObservableField("");
        this.o2 = new ObservableField("");
        new HashMap();
        this.p2 = new ObservableField("0");
        this.q2 = new ObservableField();
        this.r2 = new ObservableField("0");
        this.s2 = new ObservableField("");
        this.t2 = new ObservableBoolean(false);
        this.w2 = LazyKt.lazy(new f0(this, i3));
        this.y2 = new ObservableBoolean(false);
        this.z2 = new ObservableBoolean(false);
        this.A2 = new ObservableBoolean(false);
        this.B2 = new ObservableBoolean(false);
        this.D2 = new ObservableBoolean(false);
        this.E2 = new ObservableField();
        this.F2 = new ObservableField();
        this.G2 = new ObservableField();
        TextColor.TEXT_COLOR_BUTTON_PRIMARY.getClass();
        this.H2 = new ObservableField("");
        this.I2 = new ObservableField("");
        this.J2 = new ObservableField("");
        this.K2 = new ObservableBoolean(false);
        this.L2 = new ObservableField("");
        this.P2 = LazyKt.lazy(new f0(this, 3));
    }

    public static List B(List list) {
        List list2 = list;
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((in.swiggy.android.mrocrouton.a) it.next()).b());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!StringsKt.T((String) obj)) {
                arrayList2.add(obj);
            }
        }
        return CollectionsKt.E0(CollectionsKt.H0(arrayList2));
    }

    public static void H(k0 k0Var, boolean z) {
        in.swiggy.android.activities.o oVar;
        ObservableBoolean observableBoolean = k0Var.K2;
        ObservableField observableField = k0Var.L2;
        if (!z) {
            observableBoolean.f(false);
            observableField.f("");
            k0Var.M2 = false;
            return;
        }
        if (!k0Var.N2 && (oVar = k0Var.O2) != null) {
            oVar.invoke();
            k0Var.N2 = true;
        }
        in.swiggy.android.repositories.interfaces.a aVar = k0Var.z;
        if (aVar == null) {
            Intrinsics.l("mUser");
            throw null;
        }
        dagger.a aVar2 = k0Var.x;
        if (aVar2 == null) {
            Intrinsics.l("featureFlags");
            throw null;
        }
        Object obj = aVar2.get();
        obj.getClass();
        observableField.f(in.swiggy.android.restaurantlistingpage.repeatitems.e.n(aVar, (IFeatureFlags) obj));
        observableBoolean.f(true);
    }

    public static void I(final k0 k0Var, final boolean z, ArrayList arrayList, int i2) {
        in.swiggy.android.repositories.cart.interfaces.cart.a cart;
        final int i3 = 0;
        if ((i2 & 1) != 0) {
            z = false;
        }
        if ((i2 & 2) != 0) {
            arrayList = k0Var.G();
        }
        k0Var.getClass();
        if (k0Var.Z) {
            return;
        }
        List listS = k0Var.s(arrayList);
        final int i4 = 1;
        k0Var.D2.f(listS.size() <= 1);
        ICartService iCartService = (ICartService) CollectionsKt.firstOrNull(listS);
        if (iCartService != null && (cart = iCartService.getCart()) != null) {
            k0Var.F = cart;
        }
        if (listS.isEmpty() || !k0Var.D) {
            if (k0Var.k2.b) {
                com.facebook.internal.x.e0(k0Var, z, listS.isEmpty());
            }
        } else {
            if (!((in.swiggy.android.overlay.handler.b) k0Var.D().get()).e() || !k0Var.b) {
                k0Var.c0(z);
                return;
            }
            Object obj = k0Var.D().get();
            obj.getClass();
            in.swiggy.android.overlay.handler.b bVar = (in.swiggy.android.overlay.handler.b) k0Var.D().get();
            OverlayType overlayType = OverlayType.CART_OVERLAY;
            int iC = bVar.c(overlayType);
            ((in.swiggy.android.overlay.handler.b) k0Var.D().get()).getClass();
            ((in.swiggy.android.overlay.handler.b) k0Var.D().get()).getClass();
            ((in.swiggy.android.overlay.handler.b) obj).a(new in.swiggy.android.overlay.data.c(new in.swiggy.android.overlay.data.b(iC, kotlin.collections.a0.j(0, 1), overlayType, new Function0(k0Var) { // from class: in.swiggy.android.feature.landing.viewmodel.o
                public final /* synthetic */ k0 b;

                {
                    this.b = k0Var;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i5 = i3;
                    boolean z2 = z;
                    k0 k0Var2 = this.b;
                    switch (i5) {
                        case 0:
                            if (k0Var2.q().isEmpty() || !k0Var2.D) {
                                k0Var2.J(z2, false);
                            } else {
                                k0Var2.c0(z2);
                            }
                            break;
                        default:
                            k0Var2.J(z2, false);
                            break;
                    }
                    return Unit.f87273a;
                }
            }, new Function0(k0Var) { // from class: in.swiggy.android.feature.landing.viewmodel.o
                public final /* synthetic */ k0 b;

                {
                    this.b = k0Var;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i5 = i4;
                    boolean z2 = z;
                    k0 k0Var2 = this.b;
                    switch (i5) {
                        case 0:
                            if (k0Var2.q().isEmpty() || !k0Var2.D) {
                                k0Var2.J(z2, false);
                            } else {
                                k0Var2.c0(z2);
                            }
                            break;
                        default:
                            k0Var2.J(z2, false);
                            break;
                    }
                    return Unit.f87273a;
                }
            }, true, (String) null, 192)), false);
        }
    }

    public static void Z(k0 k0Var, String str, String str2) {
        ((in.swiggy.android.analytics.interfaces.a) k0Var.w().get()).d(((in.swiggy.android.analytics.interfaces.a) k0Var.w().get()).f(9999, k0Var.v(), str, "-", str2));
    }

    public static String n(Map map) {
        Object failure;
        try {
            kotlin.k kVar = Result.b;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (value instanceof Boolean) {
                    kotlinx.serialization.json.d0 d0VarA = kotlinx.serialization.json.m.a((Boolean) value);
                    str.getClass();
                    d0VarA.getClass();
                } else if (value instanceof Number) {
                    kotlinx.serialization.json.d0 d0VarB = kotlinx.serialization.json.m.b((Number) value);
                    str.getClass();
                    d0VarB.getClass();
                } else {
                    kotlinx.serialization.json.d0 d0VarC = kotlinx.serialization.json.m.c(value.toString());
                    str.getClass();
                    d0VarC.getClass();
                }
            }
            failure = new kotlinx.serialization.json.z(linkedHashMap).toString();
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA != null) {
            in.swiggy.android.commons.utils.w.l("LandingViewCartViewModel", thA);
            failure = "";
        }
        return (String) failure;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0023  */
    public static String z(String str, String str2, boolean z) {
        Pair pair = new Pair("multi_cart", z ? "TRUE" : "FALSE");
        Pair pair2 = new Pair("popup_header", str);
        if (str2 == null) {
            str2 = "-";
        } else {
            if (StringsKt.T(str2)) {
                str2 = null;
            }
            if (str2 == null) {
                str2 = "-";
            }
        }
        return n(p0.f(pair, pair2, new Pair(CollectionLinkProcessor.QUERY_PARAM_REST_ID, str2)));
    }

    public final ObservableField A() {
        return this.O;
    }

    public final d0 C() {
        return (d0) this.P2.getF87262a();
    }

    public final dagger.a D() {
        dagger.a aVar = this.s;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("overlayUseCase");
        throw null;
    }

    public final dagger.a E() {
        dagger.a aVar = this.f49391i;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("resourceService");
        throw null;
    }

    public final ObservableBoolean F() {
        return this.V1;
    }

    public final ArrayList G() {
        ArrayList arrayListP = p();
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListP) {
            ICartService iCartService = (ICartService) obj;
            if (iCartService.getCart() != null && !iCartService.getCart().isEmpty() && iCartService.getCart().u() == com.facebook.appevents.f.b) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final void J(boolean z, boolean z2) {
        ObservableBoolean observableBoolean = this.k2;
        if (observableBoolean.b) {
            dagger.a aVar = this.t;
            if (aVar == null) {
                Intrinsics.l("croutonAnimationHelper");
                throw null;
            }
            Object obj = aVar.get();
            obj.getClass();
            this.m2.f(g.a((g) obj, z, OverlayType.CART_OVERLAY, null, this.f49387e, z2, 4));
        }
        observableBoolean.f(false);
        boolean z3 = this.g1;
        in.swiggy.dls.componentkit.basecrouton.ui.a aVar2 = new in.swiggy.dls.componentkit.basecrouton.ui.a(z3);
        q0 q0Var = this.p1;
        q0Var.getClass();
        q0Var.l(null, aVar2);
        in.swiggy.dls.componentkit.basecrouton.ui.a aVar3 = new in.swiggy.dls.componentkit.basecrouton.ui.a(z3);
        q0 q0Var2 = this.y1;
        q0Var2.getClass();
        q0Var2.l(null, aVar3);
        this.V = false;
        this.W = null;
        this.Y = false;
        this.Z = false;
        this.L.f(false);
        this.e1.f(null);
        this.g1 = false;
        if (this.F == null || !q().isEmpty()) {
            return;
        }
        dagger.a aVar4 = this.t;
        if (aVar4 == null) {
            Intrinsics.l("croutonAnimationHelper");
            throw null;
        }
        Object obj2 = aVar4.get();
        obj2.getClass();
        OverlayType overlayType = OverlayType.CART_OVERLAY;
        overlayType.getClass();
        ((g) obj2).b.remove(overlayType + "--");
    }

    public final void K(String str) {
        ((in.swiggy.android.analytics.interfaces.a) w().get()).a(((in.swiggy.android.analytics.interfaces.a) w().get()).v(9999, str, "impression-cart", q().g0(), in.swiggy.android.discovery.viewmodels.l.v(String.valueOf(q().N()))));
    }

    public final void L() {
        io.reactivex.d<List<MroCartEntry>> zVar;
        ObservableBoolean observableBoolean;
        in.swiggy.android.commons.utils.a aVar = this.f49395m;
        if (aVar == null) {
            Intrinsics.l("appBuildDetails");
            throw null;
        }
        boolean zH0 = com.bumptech.glide.d.h0(((in.swiggy.android.dependencyconfig.d) aVar).a());
        ObservableBoolean observableBoolean2 = this.y2;
        ObservableBoolean observableBoolean3 = this.B2;
        ObservableBoolean observableBoolean4 = this.z2;
        ObservableBoolean observableBoolean5 = this.A2;
        if (zH0) {
            observableBoolean5.f(false);
            observableBoolean2.f(false);
            observableBoolean4.f(false);
            observableBoolean3.f(true);
        } else {
            dagger.a aVar2 = this.u;
            if (aVar2 == null) {
                Intrinsics.l("differentialAppExperienceProvider");
                throw null;
            }
            ((in.swiggy.android.differentialapps.b) aVar2.get()).getClass();
            if (Intrinsics.e(this.f49384a, "explore")) {
                observableBoolean2.f(false);
                observableBoolean4.f(true);
                observableBoolean5.f(false);
                observableBoolean3.f(false);
            } else {
                observableBoolean2.f(true);
                observableBoolean4.f(false);
                observableBoolean5.f(false);
                observableBoolean3.f(false);
            }
        }
        u1 u1Var = this.U;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.U = kotlinx.coroutines.n.w(this.C1, null, null, new LandingViewCartViewModel$initMroCartCrouton$1(this, null), 3);
        ICartService defaultCartService = CartServiceProviderExtensionsKt.getDefaultCartService(y());
        if (this.H.add(defaultCartService)) {
            defaultCartService.setOnCartChangedListener(this);
        }
        if (this.f49393k != null) {
            zVar = r().subscribeActiveCartEntries();
        } else {
            io.reactivex.d<Unit> dVarSubscribeActiveCartChanges = y().subscribeActiveCartChanges();
            androidx.activity.f0 f0Var = new androidx.activity.f0(new i0(this, 0), 27);
            dVarSubscribeActiveCartChanges.getClass();
            zVar = new io.reactivex.internal.operators.flowable.z(dVarSubscribeActiveCartChanges, f0Var);
        }
        this.G.b(zVar.l(new androidx.activity.f0(new i0(this, 1), 28), new androidx.activity.f0(new in.swiggy.android.analytics.newrelic.h(20), 29)));
        W();
        C().init();
        ObservableBoolean observableBoolean6 = this.k2;
        j0 j0Var = this.b2;
        observableBoolean6.z(j0Var);
        this.f49390h.z(this.c2);
        in.swiggy.android.menu.componentviewmodel.pop.c cVarP4 = C().p4();
        if (cVarP4 != null && (observableBoolean = cVarP4.C) != null) {
            observableBoolean.z(j0Var);
        }
        in.swiggy.android.commons.utils.a aVar3 = this.f49395m;
        if (aVar3 == null) {
            Intrinsics.l("appBuildDetails");
            throw null;
        }
        AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) aVar3).a();
        appTypeA.getClass();
        this.W1.f(Integer.valueOf(com.bumptech.glide.d.h0(appTypeA) ? in.swiggy.android.dls.f.cornerRadiusXXL : in.swiggy.android.commonsui.ui.g.dimen_12dp));
        in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) E().get();
        in.swiggy.android.commons.utils.a aVar4 = this.f49395m;
        if (aVar4 == null) {
            Intrinsics.l("appBuildDetails");
            throw null;
        }
        AppType appTypeA2 = ((in.swiggy.android.dependencyconfig.d) aVar4).a();
        appTypeA2.getClass();
        com.google.android.gms.internal.mlkit_genai_prompt.a.n(kVar, com.bumptech.glide.d.h0(appTypeA2) ? in.swiggy.android.commonsui.ui.g.dimen_16dp : in.swiggy.android.commonsui.ui.g.dimen_12dp, this.X1);
        in.swiggy.android.mvvm.services.k kVar2 = (in.swiggy.android.mvvm.services.k) E().get();
        in.swiggy.android.commons.utils.a aVar5 = this.f49395m;
        if (aVar5 == null) {
            Intrinsics.l("appBuildDetails");
            throw null;
        }
        AppType appTypeA3 = ((in.swiggy.android.dependencyconfig.d) aVar5).a();
        appTypeA3.getClass();
        com.google.android.gms.internal.mlkit_genai_prompt.a.n(kVar2, com.bumptech.glide.d.h0(appTypeA3) ? in.swiggy.android.commonsui.ui.g.dimen_7dp : in.swiggy.android.commonsui.ui.g.dimen_10dp, this.Y1);
    }

    public final void M(List list) {
        ((in.swiggy.android.analytics.interfaces.a) w().get()).d(((in.swiggy.android.analytics.interfaces.a) w().get()).f(9999, v(), "click-view-cart", "checkout-all", x()));
        i();
        ICartService iCartService = (ICartService) CollectionsKt.firstOrNull(G());
        if (iCartService != null) {
            if (this.f49393k != null) {
                ICartServiceProvider.retainSelectedRestaurantIds$default(r(), null, list, 1, null);
            } else if (this.f49392j != null) {
                IFoodCartMetadataService.retainSelectedRestaurantIds$default(y(), null, list, 1, null);
            }
            O(iCartService);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:30:0x0090  */
    /* JADX WARN: Code duplicated, block: B:32:0x0094  */
    public final void N() {
        in.swiggy.android.tejas.oldapi.models.cart.m0 m0VarO;
        FlowContext flowContextT;
        HashMap mapE = p0.e(new Pair("cartSource", ""), new Pair("cartEntry", ""));
        if (this.U1 != null && this.F != null && (flowContextT = q().T()) != null) {
            mapE.put("flowContext", flowContextT);
        }
        switch (this.f49384a) {
            case "content-story":
                mapE.put("cartSource", "Curations");
                mapE.put("cartEntry", "Curations");
                break;
            case "explore":
                mapE.put("cartSource", "Search");
                mapE.put("cartEntry", "Cart_Crouton_Searchpage");
                break;
            case "food-page":
                mapE.put("cartSource", "HP_FP");
                mapE.put("cartEntry", "Cart_Crouton_HP_FP");
                break;
            case "offer_zone_page":
                mapE.put("cartSource", "Quicks_Offer_Zone");
                mapE.put("cartEntry", "Quicks_Offer_Zone");
                break;
            case "reorder":
                mapE.put("cartSource", "Quicks");
                mapE.put("cartEntry", "Quicks");
                break;
            default:
                String str = this.u2;
                if (str != null && !StringsKt.T(str)) {
                    mapE.put("cartSource", String.valueOf(this.u2));
                    mapE.put("cartEntry", String.valueOf(this.u2));
                }
                break;
        }
        String str2 = this.v2;
        if (Intrinsics.e(str2, CTAData.TYPE_FAVORITES)) {
            mapE.put("cartSource", "Favourites_Accounts");
            mapE.put("cartEntry", "Favourites_Accounts");
        } else if (Intrinsics.e(str2, "collection-hidden")) {
            mapE.put("cartSource", "Collection_Hidden_Accounts");
            mapE.put("cartEntry", "Collection_Hidden_Accounts");
        }
        if (this.F != null) {
            mapE.put("selected_restaurant_id", q().g0());
            e();
            if (this.t2.b) {
                Y("click-checkout-button", true);
            }
            l();
            ICartService defaultCartService = CartServiceProviderExtensionsKt.getDefaultCartService(y());
            if (this.C2 > 0) {
                in.swiggy.android.repositories.cart.interfaces.cart.a cart = defaultCartService.getCart();
                if (((cart == null || (m0VarO = cart.o()) == null) ? 0L : m0VarO.occasionDate) > 0) {
                    in.swiggy.android.repositories.cart.interfaces.cart.a cart2 = defaultCartService.getCart();
                    in.swiggy.android.tejas.oldapi.models.cart.m0 m0VarA = in.swiggy.android.tejas.oldapi.models.cart.m0.a(cart2 != null ? cart2.o() : null, this.C2);
                    in.swiggy.android.repositories.cart.interfaces.cart.a cart3 = defaultCartService.getCart();
                    if (cart3 != null) {
                        cart3.h(m0VarA);
                    }
                }
            }
            dagger.a aVar = this.n;
            if (aVar == null) {
                Intrinsics.l("clickActionDelegate");
                throw null;
            }
            Object obj = aVar.get();
            obj.getClass();
            in.swiggy.android.listingkit.interfaces.k.v((in.swiggy.android.listingkit.interfaces.k) obj, "web_cart", null, mapE, 2);
            in.swiggy.android.commoninterfaces.f fVar = this.y;
            if (fVar == null) {
                Intrinsics.l("screenNameProvider");
                throw null;
            }
            ((in.swiggy.android.analytics.interfaces.a) w().get()).d(((in.swiggy.android.analytics.interfaces.a) w().get()).v(9999, fVar.R(), "click-checkout-cart", q().g0(), in.swiggy.android.discovery.viewmodels.l.v(String.valueOf(q().N()))));
        }
    }

    public final void O(ICartService iCartService) {
        in.swiggy.android.repositories.cart.interfaces.cart.a cart;
        ICartService defaultCartService = CartServiceProviderExtensionsKt.getDefaultCartService(y());
        if (iCartService == defaultCartService) {
            cart = defaultCartService.getCart();
        } else {
            cart = (this.f49392j == null || !y().copyToDefaultCartService(iCartService)) ? null : defaultCartService.getCart();
        }
        if (cart != null) {
            this.F = cart;
            N();
        }
    }

    public final void P(in.swiggy.android.repositories.cart.interfaces.cart.a aVar) {
        this.F = aVar;
        e();
        String strG0 = q().g0();
        strG0.getClass();
        this.f49385c.invoke(strG0, Boolean.valueOf(q().G()));
        ((in.swiggy.android.analytics.interfaces.a) w().get()).d(((in.swiggy.android.analytics.interfaces.a) w().get()).v(9999, this.f49384a, "click-view-full-menu", q().g0(), in.swiggy.android.discovery.viewmodels.l.v(String.valueOf(q().N()))));
    }

    public final void Q(String str) {
        Object next;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart;
        Iterator it = G().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.e(((ICartService) next).getCart().g0(), str));
        ICartService iCartService = (ICartService) next;
        if (iCartService == null || (cart = iCartService.getCart()) == null) {
            return;
        }
        if (i()) {
            this.V = true;
            this.W = v();
        }
        P(cart);
    }

    public final void R() {
        ObservableBoolean observableBoolean;
        j0 j0Var = this.b2;
        try {
            u1 u1Var = this.U;
            if (u1Var != null) {
                u1Var.e(null);
            }
            C().onCleared();
            e0();
            this.k2.y3(j0Var);
            this.f49390h.y3(this.c2);
            in.swiggy.android.menu.componentviewmodel.pop.c cVarP4 = C().p4();
            if (cVarP4 != null && (observableBoolean = cVarP4.C) != null) {
                observableBoolean.y3(j0Var);
            }
            u1 u1Var2 = this.T1;
            if (u1Var2 != null) {
                u1Var2.e(null);
            }
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("LandingViewCartViewModel", e2);
        }
    }

    public final void S(String str, String str2, String str3, boolean z) {
        str.getClass();
        str2.getClass();
        ((in.swiggy.android.analytics.interfaces.a) w().get()).d(((in.swiggy.android.analytics.interfaces.a) w().get()).f(9999, v(), "click-popup", str, z(str2, str3, z)));
    }

    public final void T(boolean z) {
        if (this.c0 && this.K.b) {
            q0 q0Var = this.T;
            if (((List) q0Var.getValue()).isEmpty()) {
                return;
            }
            ObservableBoolean observableBoolean = this.L;
            if (z) {
                if (!observableBoolean.b || this.Y) {
                    return;
                }
                Iterator it = ((Iterable) q0Var.getValue()).iterator();
                double dC = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
                while (it.hasNext()) {
                    dC += ((in.swiggy.android.mrocrouton.a) it.next()).c();
                }
                ((in.swiggy.android.analytics.interfaces.a) w().get()).a(((in.swiggy.android.analytics.interfaces.a) w().get()).f(9999, v(), "impression-expanded-cart-crouton", "-", n(p0.f(new Pair("to_pay", Double.valueOf(dC))))));
                this.Y = true;
                return;
            }
            String strV = v();
            if (observableBoolean.b) {
                return;
            }
            if (this.V && Intrinsics.e(this.W, strV)) {
                return;
            }
            ((in.swiggy.android.analytics.interfaces.a) w().get()).a(((in.swiggy.android.analytics.interfaces.a) w().get()).f(9999, v(), "impression-cart", "-", x()));
            this.V = true;
            this.W = strV;
        }
    }

    public final void U(String str) {
        Object next;
        Iterator it = ((Iterable) this.T.getValue()).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.e(((in.swiggy.android.mrocrouton.a) next).b(), str));
        in.swiggy.android.mrocrouton.a aVar = (in.swiggy.android.mrocrouton.a) next;
        if (aVar != null) {
            Z(this, "click-view-cart", n(p0.f(new Pair("rid", aVar.b()), new Pair("item_total", Double.valueOf(aVar.a())))));
        }
        i();
        kotlinx.coroutines.n.w(this.C1, null, null, new LandingViewCartViewModel$onMroViewCartClicked$3(this, str, null), 3);
    }

    public final void V(List list, boolean z) {
        boolean zIsEmpty = list.isEmpty();
        ObservableField observableField = this.O;
        ObservableField observableField2 = this.N;
        ObservableField observableField3 = this.M;
        if (zIsEmpty) {
            observableField3.f(null);
            observableField2.f(null);
            if (z) {
                return;
            }
            observableField.f(null);
            return;
        }
        in.swiggy.android.mrocrouton.d dVar = in.swiggy.android.mrocrouton.b.f57486a;
        in.swiggy.android.mrocrouton.d dVarA = in.swiggy.android.mrocrouton.b.a(this.f49390h.b);
        in.swiggy.android.commonsui.utils.dls.i iVar = this.A;
        if (iVar == null) {
            Intrinsics.l("dlsImageLoader");
            throw null;
        }
        in.swiggy.android.commonsui.utils.dls.g gVarC = in.swiggy.android.commonsui.utils.dls.i.c(iVar, 0, false, null, false, 31);
        Object obj = E().get();
        obj.getClass();
        in.swiggy.android.mvvm.services.k kVar = (in.swiggy.android.mvvm.services.k) obj;
        int size = list.size();
        final int i2 = 2;
        final int i3 = 0;
        Lazy lazy = this.p0;
        final int i4 = 1;
        if (size != 1) {
            observableField3.f(null);
            observableField2.f(j0(in.swiggy.android.discovery.b.n(list, dVarA, gVarC, ((Number) lazy.getF87262a()).intValue(), kVar, new f0(this, i3), new androidx.compose.animation.core.d(15, this, list)), this.C0));
            if (z) {
                return;
            }
            observableField.f(in.swiggy.android.discovery.b.o(list, dVarA, gVarC, ((Number) lazy.getF87262a()).intValue(), kVar, new Function1(this) { // from class: in.swiggy.android.feature.landing.viewmodel.g0
                public final /* synthetic */ k0 b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    int i5 = i3;
                    k0 k0Var = this.b;
                    String str = (String) obj2;
                    switch (i5) {
                        case 0:
                            str.getClass();
                            k0Var.X(str);
                            break;
                        case 1:
                            str.getClass();
                            k0Var.U(str);
                            break;
                        default:
                            str.getClass();
                            k0Var.Q(str);
                            break;
                    }
                    return Unit.f87273a;
                }
            }, new Function1(this) { // from class: in.swiggy.android.feature.landing.viewmodel.g0
                public final /* synthetic */ k0 b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    int i5 = i4;
                    k0 k0Var = this.b;
                    String str = (String) obj2;
                    switch (i5) {
                        case 0:
                            str.getClass();
                            k0Var.X(str);
                            break;
                        case 1:
                            str.getClass();
                            k0Var.U(str);
                            break;
                        default:
                            str.getClass();
                            k0Var.Q(str);
                            break;
                    }
                    return Unit.f87273a;
                }
            }, new Function1(this) { // from class: in.swiggy.android.feature.landing.viewmodel.g0
                public final /* synthetic */ k0 b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    int i5 = i2;
                    k0 k0Var = this.b;
                    String str = (String) obj2;
                    switch (i5) {
                        case 0:
                            str.getClass();
                            k0Var.X(str);
                            break;
                        case 1:
                            str.getClass();
                            k0Var.U(str);
                            break;
                        default:
                            str.getClass();
                            k0Var.Q(str);
                            break;
                    }
                    return Unit.f87273a;
                }
            }, new h0(this, i3), new in.swiggy.android.feature.home.b(7, this, list), new h0(this, i4)));
            return;
        }
        final in.swiggy.android.mrocrouton.a aVar = (in.swiggy.android.mrocrouton.a) CollectionsKt.U(list);
        observableField3.f(j0(in.swiggy.android.discovery.b.r(aVar, dVarA, gVarC, ((Number) lazy.getF87262a()).intValue(), kVar, new Function0(this) { // from class: in.swiggy.android.feature.landing.viewmodel.e0
            public final /* synthetic */ k0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i4;
                in.swiggy.android.mrocrouton.a aVar2 = aVar;
                k0 k0Var = this.b;
                switch (i5) {
                    case 0:
                        k0Var.Q(aVar2.b());
                        break;
                    case 1:
                        k0Var.X(aVar2.b());
                        break;
                    default:
                        k0Var.U(aVar2.b());
                        break;
                }
                return Unit.f87273a;
            }
        }, new Function0(this) { // from class: in.swiggy.android.feature.landing.viewmodel.e0
            public final /* synthetic */ k0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i2;
                in.swiggy.android.mrocrouton.a aVar2 = aVar;
                k0 k0Var = this.b;
                switch (i5) {
                    case 0:
                        k0Var.Q(aVar2.b());
                        break;
                    case 1:
                        k0Var.X(aVar2.b());
                        break;
                    default:
                        k0Var.U(aVar2.b());
                        break;
                }
                return Unit.f87273a;
            }
        }, new Function0(this) { // from class: in.swiggy.android.feature.landing.viewmodel.e0
            public final /* synthetic */ k0 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i3;
                in.swiggy.android.mrocrouton.a aVar2 = aVar;
                k0 k0Var = this.b;
                switch (i5) {
                    case 0:
                        k0Var.Q(aVar2.b());
                        break;
                    case 1:
                        k0Var.X(aVar2.b());
                        break;
                    default:
                        k0Var.U(aVar2.b());
                        break;
                }
                return Unit.f87273a;
            }
        }), true));
        observableField2.f(null);
        if (z) {
            return;
        }
        observableField.f(null);
    }

    public final void W() {
        ArrayList arrayList;
        MenuItem menuItemM;
        ArrayList<ICartService> arrayListP = p();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayListP) {
            ICartService iCartService = (ICartService) obj;
            if (iCartService.getCart() != null && !iCartService.getCart().isEmpty() && iCartService.getCart().u() == com.facebook.appevents.f.b) {
                arrayList2.add(obj);
            }
        }
        for (ICartService iCartService2 : arrayListP) {
            if (this.H.add(iCartService2)) {
                iCartService2.setOnCartChangedListener(this);
            }
        }
        f0(arrayListP);
        h0(f(this.f49393k != null ? r().getActiveCartEntries() : this.f49392j != null ? IMroCartService.getActiveCartEntries$default(y(), null, 1, null) : EmptyList.f87280a));
        int i2 = 0;
        I(this, false, arrayList2, 1);
        g0(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            in.swiggy.android.repositories.cart.interfaces.cart.a cart = ((ICartService) it.next()).getCart();
            if (cart != null) {
                arrayList3.add(cart);
            }
        }
        if (arrayList3.size() > 1) {
            arrayList = new ArrayList();
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                String strF = ((in.swiggy.android.repositories.cart.interfaces.cart.a) it2.next()).f();
                if (strF != null) {
                    arrayList.add(strF);
                }
            }
        } else {
            in.swiggy.android.repositories.cart.interfaces.cart.a aVar = (in.swiggy.android.repositories.cart.interfaces.cart.a) CollectionsKt.firstOrNull(arrayList3);
            if (aVar != null) {
                ArrayList<MenuItemInCart> arrayListB = aVar.B();
                ArrayList arrayList4 = new ArrayList();
                for (MenuItemInCart menuItemInCart : arrayListB) {
                    String str = (menuItemInCart == null || (menuItemM = menuItemInCart.m()) == null) ? null : menuItemM.mImagePath;
                    if (str != null) {
                        arrayList4.add(str);
                    }
                }
                arrayList = arrayList4;
            } else {
                arrayList = null;
            }
        }
        ObservableField observableField = this.H2;
        observableField.f("");
        ObservableField observableField2 = this.I2;
        observableField2.f("");
        ObservableField observableField3 = this.J2;
        observableField3.f("");
        if (arrayList != null) {
            ArrayList arrayList5 = new ArrayList();
            for (Object obj2 : arrayList) {
                if (((String) obj2).length() > 0) {
                    arrayList5.add(obj2);
                }
            }
            for (Object obj3 : arrayList5) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    kotlin.collections.a0.p();
                    throw null;
                }
                String str2 = (String) obj3;
                if (i2 == 0) {
                    Object obj4 = u().get();
                    obj4.getClass();
                    observableField.f(in.swiggy.android.commons.utils.contextservice.c.l((in.swiggy.android.commons.utils.contextservice.c) obj4, ((in.swiggy.android.mvvm.services.k) E().get()).n(in.swiggy.android.commonsui.ui.g.dimen_44dp), ((in.swiggy.android.mvvm.services.k) E().get()).n(in.swiggy.android.commonsui.ui.g.dimen_44dp), str2, null, 56));
                    observableField2.f("");
                    observableField3.f("");
                } else if (i2 == 1) {
                    Object obj5 = u().get();
                    obj5.getClass();
                    observableField2.f(in.swiggy.android.commons.utils.contextservice.c.l((in.swiggy.android.commons.utils.contextservice.c) obj5, ((in.swiggy.android.mvvm.services.k) E().get()).n(in.swiggy.android.commonsui.ui.g.dimen_44dp), ((in.swiggy.android.mvvm.services.k) E().get()).n(in.swiggy.android.commonsui.ui.g.dimen_44dp), str2, null, 56));
                    observableField3.f("");
                } else if (i2 == 2) {
                    Object obj6 = u().get();
                    obj6.getClass();
                    observableField3.f(in.swiggy.android.commons.utils.contextservice.c.l((in.swiggy.android.commons.utils.contextservice.c) obj6, ((in.swiggy.android.mvvm.services.k) E().get()).n(in.swiggy.android.commonsui.ui.g.dimen_44dp), ((in.swiggy.android.mvvm.services.k) E().get()).n(in.swiggy.android.commonsui.ui.g.dimen_44dp), str2, null, 56));
                }
                i2 = i3;
            }
        }
        in.swiggy.android.repositories.cart.interfaces.cart.a aVar2 = (in.swiggy.android.repositories.cart.interfaces.cart.a) CollectionsKt.firstOrNull(arrayList3);
        if (!this.A2.b || aVar2 == null || aVar2.B().size() != 0 || aVar2.I().size() <= 0) {
            return;
        }
        observableField.f("");
        observableField2.f("");
        observableField3.f("");
    }

    public final void X(String str) {
        Object next;
        Iterator it = ((Iterable) this.T.getValue()).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.e(((in.swiggy.android.mrocrouton.a) next).b(), str));
        in.swiggy.android.mrocrouton.a aVar = (in.swiggy.android.mrocrouton.a) next;
        if (aVar == null) {
            return;
        }
        Z(this, "click-delete-cart", n(p0.f(new Pair("rid", aVar.b()))));
        this.P.a(aVar);
    }

    public final void Y(String str, boolean z) {
        Integer num;
        String strValueOf = String.valueOf(this.p2.b);
        HashMap map = (HashMap) this.q2.b;
        ObservableField observableField = this.r2;
        in.swiggy.android.analytics.gtm.c cVarQ = ((in.swiggy.android.analytics.interfaces.a) w().get()).q("content-item-detail", str, strValueOf, (map == null || (num = (Integer) map.get(String.valueOf(observableField.b))) == null) ? null : String.valueOf(num.intValue()), in.swiggy.android.searchutils.c.d(in.swiggy.android.searchutils.c.d("{}", "collection_id", String.valueOf(this.s2.b)), CollectionLinkProcessor.QUERY_PARAM_REST_ID, String.valueOf(observableField.b)));
        if (z) {
            ((in.swiggy.android.analytics.interfaces.a) w().get()).d(cVarQ);
        } else {
            ((in.swiggy.android.analytics.interfaces.a) w().get()).a(cVarQ);
        }
    }

    @Override // in.swiggy.android.feature.cart.callbacks.a
    public final void a(in.swiggy.android.feature.cart.clear.c cVar) {
        ((in.swiggy.android.analytics.interfaces.a) w().get()).d(((in.swiggy.android.analytics.interfaces.a) w().get()).f(9999, this.f49384a, "click-popup", "no", t(cVar)));
    }

    public final void a0(in.swiggy.dls.componentkit.basecrouton.models.h hVar, boolean z) {
        if (Intrinsics.e(this.A0, hVar) && z == this.C0) {
            return;
        }
        this.A0 = hVar;
        this.C0 = z;
        ObservableField observableField = this.M;
        in.swiggy.dls.componentkit.basecrouton.models.i iVar = (in.swiggy.dls.componentkit.basecrouton.models.i) observableField.b;
        if (iVar != null) {
            observableField.f(j0(iVar, true));
        }
        ObservableField observableField2 = this.N;
        in.swiggy.dls.componentkit.basecrouton.models.i iVar2 = (in.swiggy.dls.componentkit.basecrouton.models.i) observableField2.b;
        if (iVar2 != null) {
            observableField2.f(j0(iVar2, this.C0));
        }
    }

    @Override // in.swiggy.android.feature.cart.callbacks.a
    public final String b() {
        String strF0 = q().f0();
        strF0.getClass();
        return strF0;
    }

    public final void b0(boolean z, boolean z2) {
        this.E = z;
        f0(p());
        i0();
        I(this, z2, null, 2);
    }

    @Override // in.swiggy.android.feature.cart.callbacks.a
    public final void c(in.swiggy.android.feature.cart.clear.c cVar) {
        ((in.swiggy.android.analytics.interfaces.a) w().get()).a(((in.swiggy.android.analytics.interfaces.a) w().get()).f(9999, this.f49384a, "impression-popup", "-", t(cVar)));
    }

    public final void c0(boolean z) {
        if (this.F == null) {
            return;
        }
        ObservableBoolean observableBoolean = this.t2;
        boolean z2 = observableBoolean.b;
        ObservableBoolean observableBoolean2 = this.k2;
        if (z2 && !observableBoolean2.b) {
            Y("impression-checkout-button", false);
        }
        if (!observableBoolean2.b) {
            dagger.a aVar = this.t;
            if (aVar == null) {
                Intrinsics.l("croutonAnimationHelper");
                throw null;
            }
            Object obj = aVar.get();
            obj.getClass();
            this.m2.f(g.a((g) obj, z, OverlayType.CART_OVERLAY, null, this.f49387e, false, 20));
        }
        g0(G());
        observableBoolean2.f(true);
        ObservableBoolean observableBoolean3 = this.K;
        boolean z3 = observableBoolean3.b;
        in.swiggy.dls.componentkit.basecrouton.ui.b bVar = in.swiggy.dls.componentkit.basecrouton.ui.b.f80207a;
        q0 q0Var = this.y1;
        q0 q0Var2 = this.p1;
        if (z3) {
            observableBoolean3.f(true);
            observableBoolean2.f(true);
            in.swiggy.dls.componentkit.basecrouton.ui.a aVar2 = new in.swiggy.dls.componentkit.basecrouton.ui.a(false);
            q0Var2.getClass();
            q0Var2.l(null, aVar2);
            q0Var.getClass();
            q0Var.l(null, bVar);
            T(false);
            return;
        }
        if (!observableBoolean2.b || (!(this.f49387e || this.f49389g) || (!(this.y2.b || this.z2.b || this.B2.b || observableBoolean.b) || z3 || this.e1.b == null))) {
            in.swiggy.dls.componentkit.basecrouton.ui.a aVar3 = new in.swiggy.dls.componentkit.basecrouton.ui.a(false);
            q0Var2.getClass();
            q0Var2.l(null, aVar3);
            return;
        }
        in.swiggy.dls.componentkit.basecrouton.ui.c cVar = (in.swiggy.dls.componentkit.basecrouton.ui.c) this.x1.getValue();
        cVar.getClass();
        boolean z4 = cVar instanceof in.swiggy.dls.componentkit.basecrouton.ui.b;
        observableBoolean3.f(false);
        in.swiggy.dls.componentkit.basecrouton.ui.a aVar4 = new in.swiggy.dls.componentkit.basecrouton.ui.a(false);
        q0Var.getClass();
        q0Var.l(null, aVar4);
        this.V = false;
        this.W = null;
        this.Y = false;
        this.Z = false;
        this.L.f(false);
        q0Var2.getClass();
        q0Var2.l(null, bVar);
        String strV = v();
        if (this.c0) {
            if (z4 && Intrinsics.e(this.X, strV)) {
                return;
            }
            K(strV);
            this.X = strV;
        }
    }

    @Override // in.swiggy.android.feature.cart.callbacks.a
    public final void d(in.swiggy.android.feature.cart.clear.c cVar) {
        Object next;
        this.g1 = true;
        J(true, true);
        String strT = t(cVar);
        ArrayList arrayList = in.swiggy.android.constants.f.f39056d;
        arrayList.clear();
        l();
        ICartService defaultCartService = this.J;
        if (defaultCartService == null && (defaultCartService = (ICartService) CollectionsKt.firstOrNull(G())) == null) {
            defaultCartService = CartServiceProviderExtensionsKt.getDefaultCartService(y());
        }
        arrayList.clear();
        l();
        Iterator it = o().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((MroCartEntry) next).getCartService() != defaultCartService);
        MroCartEntry mroCartEntry = (MroCartEntry) next;
        if (mroCartEntry == null) {
            defaultCartService.wipe();
            defaultCartService.subscribeToFlushCart().onNext(Boolean.TRUE);
            defaultCartService.switchCart(CartType.REGULAR);
        } else if (this.f49393k != null) {
            r().clearFoodCart(new CartServiceProviderContext(mroCartEntry.getContext().getRestaurantId(), mroCartEntry.getContext().getScope()));
        } else if (this.f49392j != null) {
            y().clearCart(mroCartEntry.getContext());
        }
        this.J = null;
        ((in.swiggy.android.analytics.interfaces.a) w().get()).d(((in.swiggy.android.analytics.interfaces.a) w().get()).f(9999, this.f49384a, "click-popup", "yes", strT));
    }

    public final void d0(Function0 function0) {
        ObservableField observableField = this.O;
        in.swiggy.dls.componentkit.basecrouton.models.z zVar = (in.swiggy.dls.componentkit.basecrouton.models.z) observableField.b;
        if (!this.L.b || zVar == null) {
            function0.invoke();
        } else {
            this.Z = true;
            observableField.f(in.swiggy.dls.componentkit.basecrouton.models.z.a(zVar, new in.swiggy.dls.componentkit.basecrouton.models.a0(function0, new LandingViewCartViewModel$startMroExpandedSheetSlideOut$2(this))));
        }
    }

    public final void e() {
        String str = this.Z1;
        if (!this.a2) {
            str = null;
        }
        String str2 = this.x2;
        if (str2 == null) {
            str2 = this.f49384a;
        }
        ((in.swiggy.android.analytics.interfaces.a) w().get()).k(new in.swiggy.android.analytics.attribution.b(this.f49384a, "cart_crouton", (String) null, "cart_crouton", new in.swiggy.android.analytics.attribution.a(null, null, null, null, null, str2, null, null, null, null, null, null, null, str != null ? p0.e(new Pair("pathway_tab_name", str)) : null, 8159), 36));
    }

    public final void e0() {
        LinkedHashSet linkedHashSet = this.H;
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            ((ICartService) it.next()).removeOnCartChangedListener(this);
        }
        linkedHashSet.clear();
        this.G.e();
        u1 u1Var = this.U;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.U = null;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x007c  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:46:0x0117  */
    public final List f(List list) {
        String strL;
        double dI0;
        double dI1;
        if (list.isEmpty()) {
            return EmptyList.f87280a;
        }
        int iN = ((in.swiggy.android.mvvm.services.k) E().get()).n(in.swiggy.android.commonsui.ui.g.dimen_44dp);
        List<MroCartEntry> list2 = list;
        ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list2, 10));
        for (MroCartEntry mroCartEntry : list2) {
            String restaurantId = mroCartEntry.getContext().getRestaurantId();
            String strF0 = mroCartEntry.getCart().f0();
            String str = strF0 == null ? "" : strF0;
            String strF = mroCartEntry.getCart().f();
            if (strF == null) {
                strL = null;
            } else {
                String str2 = !StringsKt.T(strF) ? strF : null;
                if (str2 != null) {
                    Object obj = u().get();
                    obj.getClass();
                    strL = in.swiggy.android.commons.utils.contextservice.c.l((in.swiggy.android.commons.utils.contextservice.c) obj, iN, iN, str2, null, 56);
                } else {
                    strL = null;
                }
            }
            String strL2 = strL != null ? strL : "";
            if (StringsKt.T(strL2)) {
                Object obj2 = u().get();
                obj2.getClass();
                strL2 = in.swiggy.android.commons.utils.contextservice.c.l((in.swiggy.android.commons.utils.contextservice.c) obj2, iN, iN, "MRO/Placeholder_crouton.png", null, 56);
            }
            long createdAt = mroCartEntry.getCreatedAt();
            int iS = mroCartEntry.getCart().S();
            double dI2 = mroCartEntry.getCart().i0();
            boolean zG = mroCartEntry.getCart().G();
            String strP = in.swiggy.android.discovery.b.p(mroCartEntry.getCart().i0(), mroCartEntry.getCart().S(), false);
            v0 v0VarJ0 = mroCartEntry.getCart().j0();
            if (v0VarJ0 != null) {
                double d2 = v0VarJ0.mOrderTotal;
                Double dValueOf = Double.valueOf(d2);
                if (d2 <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    dValueOf = null;
                }
                if (dValueOf != null) {
                    dI0 = dValueOf.doubleValue();
                } else {
                    dI0 = mroCartEntry.getCart().i0();
                }
            } else {
                dI0 = mroCartEntry.getCart().i0();
            }
            double d3 = dI0;
            v0 v0VarJ1 = mroCartEntry.getCart().j0();
            if (v0VarJ1 != null) {
                double d4 = v0VarJ1.mCartTotal;
                Double dValueOf2 = d4 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? Double.valueOf(d4) : null;
                if (dValueOf2 != null) {
                    dI1 = dValueOf2.doubleValue();
                } else {
                    dI1 = mroCartEntry.getCart().i0();
                }
            } else {
                dI1 = mroCartEntry.getCart().i0();
            }
            arrayList.add(new in.swiggy.android.mrocrouton.a(restaurantId, str, strL2, iS, dI2, zG, strP, createdAt, d3, dI1));
        }
        return CollectionsKt.s0(new in.swiggy.android.feature.address.a(3), arrayList);
    }

    public final void f0(ArrayList arrayList) {
        boolean z;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            in.swiggy.android.repositories.cart.interfaces.cart.a cart = ((ICartService) it.next()).getCart();
            if (cart != null) {
                arrayList2.add(cart);
            }
        }
        if (!arrayList2.isEmpty()) {
            Iterator it2 = arrayList2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z = false;
                    break;
                } else if (((in.swiggy.android.repositories.cart.interfaces.cart.a) it2.next()).u() == com.facebook.appevents.f.b) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        this.D = this.E && z;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    public final void g(boolean z, Double d2, MovComputationType movComputationType, String str, String str2) {
        ICartService defaultCartService;
        str.getClass();
        String string = str2 != null ? StringsKt.u0(str2).toString() : null;
        if (string == null) {
            string = "";
        }
        if (StringsKt.T(string)) {
            defaultCartService = this.J;
            if (defaultCartService == null && (defaultCartService = (ICartService) CollectionsKt.firstOrNull(G())) == null) {
                defaultCartService = CartServiceProviderExtensionsKt.getDefaultCartService(y());
            }
        } else if (this.f49393k != null) {
            defaultCartService = CartServiceProviderExtensionsKt.getCartServiceForRestaurant(r(), string);
        } else if (this.f49392j != null) {
            defaultCartService = CartServiceProviderExtensionsKt.getCartServiceForRestaurant(y(), string);
        } else {
            defaultCartService = this.J;
            if (defaultCartService == null) {
                defaultCartService = CartServiceProviderExtensionsKt.getDefaultCartService(y());
            }
        }
        in.swiggy.android.widget.grid.rxcards.view.di.b.G(defaultCartService, new androidx.navigation.internal.f(d2, movComputationType, z, this, str, 2));
    }

    /* JADX WARN: Code duplicated, block: B:61:0x02d2  */
    public final void g0(ArrayList arrayList) {
        double dI0;
        boolean z;
        in.swiggy.android.dls.imageloading.e eVar;
        ArrayList<ICartService> arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            ICartService iCartService = (ICartService) obj;
            if (iCartService.getCart() != null && !iCartService.getCart().isEmpty()) {
                arrayList2.add(obj);
            }
        }
        boolean zIsEmpty = arrayList2.isEmpty();
        q0 q0Var = this.p1;
        ObservableBoolean observableBoolean = this.D2;
        ObservableField observableField = this.e1;
        in.swiggy.dls.componentkit.basecrouton.models.i iVarA = null;
        if (zIsEmpty) {
            this.J = null;
            observableBoolean.f(false);
            observableField.f(null);
            if (!this.Z) {
                this.K.f(false);
                in.swiggy.dls.componentkit.basecrouton.ui.a aVar = new in.swiggy.dls.componentkit.basecrouton.ui.a(false);
                q0 q0Var2 = this.y1;
                q0Var2.getClass();
                q0Var2.l(null, aVar);
                this.V = false;
                this.W = null;
                this.Y = false;
                this.Z = false;
                this.L.f(false);
            }
            in.swiggy.dls.componentkit.basecrouton.ui.a aVar2 = new in.swiggy.dls.componentkit.basecrouton.ui.a(false);
            q0Var.getClass();
            q0Var.l(null, aVar2);
            return;
        }
        for (ICartService iCartService2 : arrayList2) {
            if (this.H.add(iCartService2)) {
                iCartService2.setOnCartChangedListener(this);
            }
        }
        observableBoolean.f(arrayList2.size() == 1);
        if (arrayList2.size() > 1) {
            this.J = null;
            observableField.f(null);
            in.swiggy.dls.componentkit.basecrouton.ui.a aVar3 = new in.swiggy.dls.componentkit.basecrouton.ui.a(this.g1);
            q0Var.getClass();
            q0Var.l(null, aVar3);
            this.g1 = false;
            return;
        }
        ICartService iCartService3 = (ICartService) CollectionsKt.U(arrayList2);
        this.J = iCartService3;
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = iCartService3.getCart();
        cart.getClass();
        this.F = cart;
        Object obj2 = u().get();
        obj2.getClass();
        this.l2.f(in.swiggy.android.commons.utils.contextservice.c.l((in.swiggy.android.commons.utils.contextservice.c) obj2, ((in.swiggy.android.mvvm.services.k) E().get()).n(in.swiggy.android.commonsui.ui.g.dimen_48dp), ((in.swiggy.android.mvvm.services.k) E().get()).n(in.swiggy.android.commonsui.ui.g.dimen_48dp), q().f(), null, 56));
        String strJ = ((in.swiggy.android.mvvm.services.k) E().get()).j(in.swiggy.android.foodcartcommons.e.num_items, q().S());
        ObservableField observableField2 = this.e2;
        observableField2.f(strJ);
        Object obj3 = observableField2.b;
        ObservableField observableField3 = this.d2;
        observableField3.f(obj3);
        in.swiggy.android.repositories.cart.interfaces.cart.a aVarQ = q();
        if (iCartService3.getIsFromReorder().booleanValue()) {
            dI0 = 0.0d;
            for (MenuItemInCart menuItemInCart : aVarQ.B()) {
                if (menuItemInCart != null && menuItemInCart.m() != null && !menuItemInCart.m().z()) {
                    float fE = (float) menuItemInCart.e();
                    if (menuItemInCart.m().x() && menuItemInCart.m().variantsV2PriceInRupees == null) {
                        fE = (float) menuItemInCart.f();
                    }
                    dI0 += (double) fE;
                }
            }
        } else {
            dI0 = aVarQ.i0();
        }
        this.g2 = dI0;
        ObservableField observableField4 = this.f2;
        observableField4.f("");
        com.google.android.gms.internal.mlkit_genai_prompt.a.n((in.swiggy.android.mvvm.services.k) E().get(), in.swiggy.android.commonsui.ui.g.dimen_120dp, this.E2);
        com.google.android.gms.internal.mlkit_genai_prompt.a.n((in.swiggy.android.mvvm.services.k) E().get(), in.swiggy.android.dls.h.spacing_medium, this.F2);
        com.google.android.gms.internal.mlkit_genai_prompt.a.n((in.swiggy.android.mvvm.services.k) E().get(), in.swiggy.android.dls.h.spacing_medium, this.G2);
        double d2 = this.g2;
        if (d2 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            observableField4.f(in.swiggy.android.dish.dishviewmodels.s.q(d2));
            observableField3.f(observableField2.b + " " + ((in.swiggy.android.mvvm.services.k) E().get()).getString(in.swiggy.android.foodcartcommons.f.search_restaurant_header_separator) + " " + observableField4.b);
        }
        String strF0 = q().f0();
        ObservableField observableField5 = this.h2;
        observableField5.f(strF0);
        this.n2.f(((in.swiggy.android.mvvm.services.k) E().get()).getString(in.swiggy.android.foodcartcommons.f.view_full_menu) + " " + ((in.swiggy.android.mvvm.services.k) E().get()).getString(in.swiggy.android.foodcartcommons.f.accessibility_for) + " " + observableField5.b);
        Object obj4 = observableField2.b;
        String string = ((in.swiggy.android.mvvm.services.k) E().get()).getString(in.swiggy.android.foodcartcommons.f.accessibility_from);
        Object obj5 = observableField5.b;
        String string2 = ((in.swiggy.android.mvvm.services.k) E().get()).getString(in.swiggy.android.foodcartcommons.f.accessibility_in_cart);
        String string3 = ((in.swiggy.android.mvvm.services.k) E().get()).getString(in.swiggy.android.foodcartcommons.f.accessibility_total_amount_is);
        Object obj6 = observableField4.b;
        StringBuilder sb = new StringBuilder();
        sb.append(obj4);
        sb.append(" ");
        sb.append(string);
        sb.append(" ");
        sb.append(obj5);
        androidx.compose.ui.unit.a.z(sb, " ", string2, ", ", string3);
        sb.append(" ");
        sb.append(obj6);
        sb.append(", ");
        this.o2.f(sb.toString());
        if (q().N()) {
            dagger.a aVar4 = this.x;
            if (aVar4 == null) {
                Intrinsics.l("featureFlags");
                throw null;
            }
            Object obj7 = aVar4.get();
            obj7.getClass();
            if (in.swiggy.android.apputils.g0.f((IFeatureFlags) obj7)) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        ObservableBoolean observableBoolean2 = this.j2;
        observableBoolean2.f(z);
        int i2 = 2;
        if (q().N()) {
            dagger.a aVar5 = this.x;
            if (aVar5 == null) {
                Intrinsics.l("featureFlags");
                throw null;
            }
            Object obj8 = aVar5.get();
            obj8.getClass();
            if (in.swiggy.android.apputils.g0.f((IFeatureFlags) obj8)) {
                String strK = defpackage.w.k("   ", ((in.swiggy.android.mvvm.services.k) E().get()).getString(in.swiggy.dls.componentkit.l.dls_ck_pocket_hero_offer_text));
                float fT = ((in.swiggy.android.commons.utils.contextservice.b) ((in.swiggy.android.commons.utils.contextservice.c) u().get())).t();
                SpannableString spannableString = new SpannableString(strK);
                Drawable drawableF = ((in.swiggy.android.mvvm.services.k) E().get()).f(in.swiggy.dls.componentkit.f.pocket_hero_black);
                drawableF.setBounds(0, 0, kotlin.math.c.b(77.0f * fT), kotlin.math.c.b(15.0f * fT));
                spannableString.setSpan(new ImageSpan(drawableF, 2), 0, 1, 17);
                this.i2.f(spannableString);
            }
        }
        if (this.F != null) {
            String strF = q().f();
            if (strF == null) {
                strF = "";
            }
            if (StringsKt.T(strF)) {
                strF = null;
            }
            if (strF != null) {
                in.swiggy.android.commonsui.utils.dls.j jVar = this.B;
                if (jVar == null) {
                    Intrinsics.l("dlsImageUrlBuilder");
                    throw null;
                }
                in.swiggy.android.commonsui.utils.dls.a aVarB = in.swiggy.android.commonsui.utils.dls.j.b(jVar, false, null, null, false, false, 511);
                in.swiggy.android.commonsui.utils.dls.i iVar = this.A;
                if (iVar == null) {
                    Intrinsics.l("dlsImageLoader");
                    throw null;
                }
                eVar = new in.swiggy.android.dls.imageloading.e(strF, aVarB, in.swiggy.android.commonsui.utils.dls.i.c(iVar, com.bumptech.glide.d.Q(), false, BucketKey$BucketKeyValue.MODERATE_HIGH, false, 26));
            } else {
                eVar = null;
            }
            String string4 = observableBoolean2.b ? ((in.swiggy.android.mvvm.services.k) E().get()).getString(in.swiggy.dls.componentkit.l.dls_ck_pocket_hero_offer_text) : null;
            dagger.a aVar6 = this.C;
            if (aVar6 == null) {
                Intrinsics.l("croutonProvider");
                throw null;
            }
            in.swiggy.android.croutonFramework.a aVar7 = (in.swiggy.android.croutonFramework.a) aVar6.get();
            String str = (String) observableField5.b;
            String str2 = str == null ? "" : str;
            String string5 = ((in.swiggy.android.mvvm.services.k) E().get()).getString(in.swiggy.dls.componentkit.l.dls_ck_food_cart_subtitle_text);
            String str3 = (String) observableField3.b;
            iVarA = aVar7.a(new in.swiggy.dls.componentkit.basecrouton.models.m(str2, string5, in.swiggy.dls.componentkit.basecrouton.models.v.f80159c, new h0(this, i2), new h0(this, 3), new h0(this, 4), eVar, Integer.valueOf(com.bumptech.glide.d.Q()), string4, str3 == null ? "" : str3, ((in.swiggy.android.mvvm.services.k) E().get()).getString(in.swiggy.dls.componentkit.l.dls_ck_food_cart_checkout_text)));
        }
        observableField.f(iVarA);
    }

    public final void h() {
        HashMap mapE = p0.e(new Pair("clear_cart_callback", this));
        dagger.a aVar = this.n;
        if (aVar == null) {
            Intrinsics.l("clickActionDelegate");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        in.swiggy.android.listingkit.interfaces.k.v((in.swiggy.android.listingkit.interfaces.k) obj, "clear_cart_popup", null, mapE, 2);
        in.swiggy.android.commoninterfaces.f fVar = this.y;
        if (fVar == null) {
            Intrinsics.l("screenNameProvider");
            throw null;
        }
        ((in.swiggy.android.analytics.interfaces.a) w().get()).d(((in.swiggy.android.analytics.interfaces.a) w().get()).v(9999, fVar.R(), "click-delete-cart", q().g0(), in.swiggy.android.discovery.viewmodels.l.v(String.valueOf(q().N()))));
    }

    public final void h0(List list) {
        this.T.k(list);
        boolean z = this.Z;
        LinkedHashSet linkedHashSet = this.I;
        if (z) {
            V(list, true);
            if (list.isEmpty()) {
                linkedHashSet.clear();
                return;
            }
            return;
        }
        in.swiggy.dls.componentkit.basecrouton.models.z zVar = (in.swiggy.dls.componentkit.basecrouton.models.z) this.O.b;
        int size = zVar != null ? zVar.f80175a.size() : 0;
        ObservableBoolean observableBoolean = this.L;
        boolean z2 = observableBoolean.b && ((size == 2 && list.size() == 1) || list.isEmpty());
        V(list, z2);
        if (list.isEmpty()) {
            linkedHashSet.clear();
        }
        if (z2) {
            d0(new in.swiggy.android.feature.collection.compose.a(17));
            return;
        }
        if (list.size() <= 1) {
            observableBoolean.f(false);
        }
        i0();
        I(this, false, null, 3);
    }

    public final boolean i() {
        if (!this.L.b) {
            return false;
        }
        if (!this.Z) {
            d0(new in.swiggy.android.feature.collection.compose.a(17));
        }
        return true;
    }

    public final void i0() {
        boolean zIsMultiCartEnabledForScope$default;
        ArrayList arrayListG = G();
        if (this.f49393k != null) {
            zIsMultiCartEnabledForScope$default = ICartServiceProvider.isMultiCartEnabledForScope$default(r(), null, 1, null);
        } else {
            zIsMultiCartEnabledForScope$default = this.f49392j != null && IMroCartService.isMultiCartEnabledForScope$default(y(), null, 1, null);
        }
        boolean z = zIsMultiCartEnabledForScope$default && this.D && !((Collection) this.T.getValue()).isEmpty() && !s(arrayListG).isEmpty();
        ObservableBoolean observableBoolean = this.K;
        observableBoolean.f(z);
        if (z) {
            return;
        }
        observableBoolean.f(false);
        in.swiggy.dls.componentkit.basecrouton.ui.a aVar = new in.swiggy.dls.componentkit.basecrouton.ui.a(false);
        q0 q0Var = this.y1;
        q0Var.getClass();
        q0Var.l(null, aVar);
        this.V = false;
        this.W = null;
        this.Y = false;
        this.Z = false;
        this.L.f(false);
    }

    public final void j(String str) {
        str.getClass();
        kotlinx.coroutines.n.w(this.C1, null, null, new LandingViewCartViewModel$confirmDeleteMroCart$1(this, str, null), 3);
    }

    public final in.swiggy.dls.componentkit.basecrouton.models.i j0(in.swiggy.dls.componentkit.basecrouton.models.i iVar, boolean z) {
        return in.swiggy.dls.componentkit.basecrouton.models.i.a(iVar, z ? this.A0 : null);
    }

    public final void k() {
        if (this.Z) {
            return;
        }
        if (this.L.b && this.O.b != null) {
            d0(new LandingViewCartViewModel$confirmMroClearAll$1(this));
        } else {
            kotlinx.coroutines.n.w(this.C1, null, null, new LandingViewCartViewModel$clearAllMroCarts$1(this, null), 3);
        }
    }

    public final void l() {
        dagger.a aVar = this.q;
        if (aVar == null) {
            Intrinsics.l("sharedPreferences");
            throw null;
        }
        ((SharedPreferences) aVar.get()).edit().remove("MenuProgressBarCacheData").apply();
        in.swiggy.android.feature.menuprogressbar.a.b();
    }

    public final void m() {
        boolean z = this.Z;
        this.Z = false;
        this.L.f(false);
        this.Y = false;
        if (z) {
            V((List) this.T.getValue(), false);
        }
    }

    public final List o() {
        return this.f49393k != null ? r().getActiveCartEntries() : IMroCartService.getActiveCartEntries$default(y(), null, 1, null);
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.a
    public final void onCartChanged() {
        dagger.a aVar = this.q;
        if (aVar == null) {
            Intrinsics.l("sharedPreferences");
            throw null;
        }
        Object obj = aVar.get();
        obj.getClass();
        if (Boolean.valueOf(((SharedPreferences) obj).getBoolean("IS_MENU_ON_PAUSE", false)).booleanValue()) {
            dagger.a aVar2 = this.q;
            if (aVar2 == null) {
                Intrinsics.l("sharedPreferences");
                throw null;
            }
            Object obj2 = aVar2.get();
            obj2.getClass();
            SharedPreferences.Editor editorEdit = ((SharedPreferences) obj2).edit();
            editorEdit.putBoolean("CART_CHANGED", true);
            editorEdit.putBoolean("IS_CART_CHANGED_FROM_MENU", false);
            editorEdit.apply();
        }
        W();
    }

    public final ArrayList p() {
        Iterable iterable;
        if (this.f49393k == null && this.f49392j == null) {
            iterable = EmptyList.f87280a;
        } else {
            List listO = o();
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(listO, 10));
            Iterator it = listO.iterator();
            while (it.hasNext()) {
                arrayList.add(((MroCartEntry) it.next()).getCartService());
            }
            iterable = arrayList;
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : iterable) {
            if (hashSet.add(Integer.valueOf(System.identityHashCode((ICartService) obj)))) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public final in.swiggy.android.repositories.cart.interfaces.cart.a q() {
        in.swiggy.android.repositories.cart.interfaces.cart.a aVar = this.F;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("cart");
        throw null;
    }

    public final ICartServiceProvider r() {
        ICartServiceProvider iCartServiceProvider = this.f49393k;
        if (iCartServiceProvider != null) {
            return iCartServiceProvider;
        }
        Intrinsics.l("cartServiceProvider");
        throw null;
    }

    public final List s(List list) {
        String string;
        if (this.t2.b) {
            boolean zIsEmpty = list.isEmpty();
            LinkedHashSet linkedHashSet = this.I;
            if (zIsEmpty) {
                linkedHashSet.clear();
                this.L.f(false);
                return EmptyList.f87280a;
            }
            String str = (String) this.r2.b;
            String str2 = null;
            if (str != null && (string = StringsKt.u0(str).toString()) != null && !StringsKt.T(string) && !string.equals("0")) {
                str2 = string;
            }
            if (str2 == null) {
                return EmptyList.f87280a;
            }
            List list2 = list;
            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    String strG0 = ((ICartService) it.next()).getCart().g0();
                    strG0.getClass();
                    if (Intrinsics.e(StringsKt.u0(strG0).toString(), str2)) {
                        linkedHashSet.add(str2);
                        break;
                    }
                }
            }
            if (!linkedHashSet.contains(str2)) {
                return EmptyList.f87280a;
            }
        }
        return list;
    }

    public final String t(in.swiggy.android.feature.cart.clear.c cVar) {
        try {
            cVar.a(q().g0());
            kotlinx.serialization.json.r rVar = in.swiggy.android.commons.utils.t.f32023a;
            rVar.getClass();
            return rVar.d(in.swiggy.android.feature.cart.clear.c.Companion.serializer(), cVar);
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("LandingViewCartViewModel", e2);
            return "";
        }
    }

    public final dagger.a u() {
        dagger.a aVar = this.o;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("contextService");
        throw null;
    }

    public final String v() {
        Object failure;
        try {
            kotlin.k kVar = Result.b;
            in.swiggy.android.commoninterfaces.f fVar = this.y;
            if (fVar == null) {
                Intrinsics.l("screenNameProvider");
                throw null;
            }
            failure = fVar.R();
            if (failure instanceof Result.Failure) {
                failure = null;
            }
            String str = (String) failure;
            if (str != null) {
                String str2 = StringsKt.T(str) ? null : str;
                if (str2 != null) {
                    return str2;
                }
            }
            return this.f49384a;
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
    }

    public final dagger.a w() {
        dagger.a aVar = this.f49394l;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("eventHandler");
        throw null;
    }

    public final String x() {
        Pair pair = new Pair("variant", "MRO_CART");
        Iterator it = ((Iterable) this.T.getValue()).iterator();
        double dC = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        while (it.hasNext()) {
            dC += ((in.swiggy.android.mrocrouton.a) it.next()).c();
        }
        return n(p0.f(pair, new Pair("to_pay", Double.valueOf(dC))));
    }

    public final IMroCartService y() {
        IMroCartService iMroCartService = this.f49392j;
        if (iMroCartService != null) {
            return iMroCartService;
        }
        Intrinsics.l("mroCartService");
        throw null;
    }
}
