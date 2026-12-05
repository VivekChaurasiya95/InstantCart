package in.swiggy.android.compose.mrocart;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import in.swiggy.android.deeplinks.processor.CollectionLinkProcessor;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import in.swiggy.android.repositories.cart.services.IFoodCartMetadataService;
import in.swiggy.android.repositories.cart.services.IMroCartService;
import in.swiggy.android.repositories.cart.services.MroCartEntry;
import in.swiggy.android.tejas.oldapi.models.cart.v0;
import in.swiggy.dls.componentkit.basecrouton.models.a0;
import in.swiggy.dls.componentkit.basecrouton.models.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.d0;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.u1;
import kotlinx.coroutines.w1;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class x {
    public static final /* synthetic */ int B = 0;
    public String A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ICartServiceProvider f33817a;
    public final IMroCartService b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f33818c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f33819d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f33820e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final j f33821f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f33822g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i f33823h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public w1 f33824i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public androidx.concurrent.futures.q f33825j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public u1 f33826k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final q0 f33827l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final e0 f33828m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public ThemeColorMode s;
    public final j0 t;
    public final d0 u;
    public final j0 v;
    public final d0 w;
    public final Lazy x;
    public List y;
    public a z;

    public x(ICartServiceProvider iCartServiceProvider, IMroCartService iMroCartService, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.commons.utils.contextservice.c cVar, j jVar, in.swiggy.android.analytics.interfaces.a aVar, i iVar2) {
        iCartServiceProvider.getClass();
        iMroCartService.getClass();
        kVar.getClass();
        iVar.getClass();
        cVar.getClass();
        jVar.getClass();
        aVar.getClass();
        iVar2.getClass();
        this.f33817a = iCartServiceProvider;
        this.b = iMroCartService;
        this.f33818c = kVar;
        this.f33819d = iVar;
        this.f33820e = cVar;
        this.f33821f = jVar;
        this.f33822g = aVar;
        this.f33823h = iVar2;
        w1 w1VarD = kotlinx.coroutines.n.d();
        this.f33824i = w1VarD;
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        this.f33825j = kotlinx.coroutines.n.a(kotlin.coroutines.g.c(w1VarD, kotlinx.coroutines.internal.m.f88127a.f87714d));
        q0 q0VarA = kotlinx.coroutines.flow.i.a(new t(false, null, null, false, false, ThemeColorMode.Light, false));
        this.f33827l = q0VarA;
        this.f33828m = kotlinx.coroutines.flow.i.d(q0VarA);
        this.s = ThemeColorMode.Light;
        j0 j0VarB = kotlinx.coroutines.flow.k.b(0, 1, null, 5);
        this.t = j0VarB;
        this.u = kotlinx.coroutines.flow.i.c(j0VarB);
        j0 j0VarB2 = kotlinx.coroutines.flow.k.b(0, 1, null, 5);
        this.v = j0VarB2;
        this.w = kotlinx.coroutines.flow.i.c(j0VarB2);
        this.x = LazyKt.lazy(new in.swiggy.android.commonsui.view.illustration.g(27));
        this.y = EmptyList.f87280a;
        this.z = new a();
        r();
    }

    public static String d(Map map) {
        Object failure;
        try {
            kotlin.k kVar = Result.b;
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : map.entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
            failure = JSONObjectInstrumentation.toString(jSONObject);
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA != null) {
            in.swiggy.android.commons.utils.w.l(ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, thA);
            failure = "";
        }
        return (String) failure;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0021  */
    public static String f(String str, String str2, boolean z) {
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
        return d(p0.f(pair, pair2, new Pair(CollectionLinkProcessor.QUERY_PARAM_REST_ID, str2)));
    }

    public static List g(List list) {
        List list2 = list;
        ArrayList arrayList = new ArrayList(b0.q(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((in.swiggy.android.mrocrouton.a) it.next()).f57477a);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!StringsKt.T((String) obj)) {
                arrayList2.add(obj);
            }
        }
        return CollectionsKt.E0(CollectionsKt.H0(arrayList2));
    }

    public static void p(x xVar, String str, String str2) {
        in.swiggy.android.analytics.interfaces.a aVar = xVar.f33822g;
        aVar.d(aVar.f(9999, xVar.f33823h.f33785a, str, "-", str2));
    }

    /* JADX WARN: Code duplicated, block: B:21:0x006b  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:46:0x00fc  */
    public final List a(List list) {
        String strL;
        double dI0;
        double dI1;
        if (list.isEmpty()) {
            return EmptyList.f87280a;
        }
        int iN = this.f33818c.n(in.swiggy.android.commonsui.ui.g.dimen_44dp);
        List<MroCartEntry> list2 = list;
        ArrayList arrayList = new ArrayList(b0.q(list2, 10));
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
                    strL = in.swiggy.android.commons.utils.contextservice.c.l(this.f33820e, iN, iN, str2, null, 56);
                } else {
                    strL = null;
                }
            }
            String strL2 = strL != null ? strL : "";
            if (StringsKt.T(strL2)) {
                strL2 = in.swiggy.android.commons.utils.contextservice.c.l(this.f33820e, iN, iN, "MRO/Placeholder_crouton.png", null, 56);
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
        return CollectionsKt.s0(new androidx.compose.animation.graphics.vector.d(21), arrayList);
    }

    public final boolean b() {
        ICartServiceProvider iCartServiceProvider = this.f33817a;
        if (!ICartServiceProvider.isMultiCartEnabledForScope$default(iCartServiceProvider, null, 1, null) || !this.r || this.y.isEmpty()) {
            return false;
        }
        List<MroCartEntry> activeCartEntries = iCartServiceProvider.getActiveCartEntries();
        ArrayList arrayList = new ArrayList(b0.q(activeCartEntries, 10));
        Iterator<T> it = activeCartEntries.iterator();
        while (it.hasNext()) {
            arrayList.add(((MroCartEntry) it.next()).getCartService());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            ICartService iCartService = (ICartService) obj;
            if (iCartService.getCart() != null && !iCartService.getCart().isEmpty() && iCartService.getCart().u() == com.facebook.appevents.f.b) {
                arrayList2.add(obj);
            }
        }
        return !arrayList2.isEmpty();
    }

    public final boolean c() {
        if (!this.n) {
            return false;
        }
        s(new in.swiggy.android.commonsui.view.illustration.g(26));
        return true;
    }

    public final String e() {
        Pair pair = new Pair("variant", "MRO_CART");
        Iterator it = this.y.iterator();
        double d2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        while (it.hasNext()) {
            d2 += ((in.swiggy.android.mrocrouton.a) it.next()).f57484i;
        }
        return d(p0.f(pair, new Pair("to_pay", Double.valueOf(d2))));
    }

    public final void h(List list) {
        String strE = e();
        i iVar = this.f33823h;
        String str = iVar.f33785a;
        in.swiggy.android.analytics.interfaces.a aVar = this.f33822g;
        aVar.d(aVar.f(9999, str, "click-view-cart", "checkout-all", strE));
        c();
        IFoodCartMetadataService.retainSelectedRestaurantIds$default(this.b, null, list, 1, null);
        j jVar = this.f33821f;
        jVar.b();
        jVar.c(p0.e(new Pair("cartSource", iVar.b), new Pair("cartEntry", iVar.f33786c)));
        o();
    }

    public final void i(String str) {
        Object next;
        c();
        Iterator<T> it = this.f33817a.getActiveCartEntries().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.e(((MroCartEntry) next).getContext().getRestaurantId(), str));
        MroCartEntry mroCartEntry = (MroCartEntry) next;
        if (mroCartEntry == null) {
            return;
        }
        in.swiggy.android.repositories.cart.interfaces.cart.a cart = mroCartEntry.getCart();
        o();
        String strG0 = cart.g0();
        strG0.getClass();
        boolean zG = cart.G();
        this.f33821f.a(strG0, this.f33823h.f33785a, zG);
    }

    public final void j(String str, String str2, String str3, boolean z) {
        str.getClass();
        str2.getClass();
        String strF = f(str2, str3, z);
        String str4 = this.f33823h.f33785a;
        in.swiggy.android.analytics.interfaces.a aVar = this.f33822g;
        aVar.d(aVar.f(9999, str4, "click-popup", str, strF));
    }

    public final void k(boolean z) {
        if (!((t) this.f33827l.getValue()).f33806a || this.y.isEmpty()) {
            return;
        }
        boolean z2 = this.n;
        i iVar = this.f33823h;
        if (!z) {
            if (z2 || this.o) {
                return;
            }
            String strE = e();
            String str = iVar.f33785a;
            in.swiggy.android.analytics.interfaces.a aVar = this.f33822g;
            aVar.a(aVar.f(9999, str, "impression-cart", "-", strE));
            this.o = true;
            return;
        }
        if (!z2 || this.p) {
            return;
        }
        Iterator it = this.y.iterator();
        double d2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        while (it.hasNext()) {
            d2 += ((in.swiggy.android.mrocrouton.a) it.next()).f57484i;
        }
        String strD = d(p0.f(new Pair("to_pay", Double.valueOf(d2))));
        String str2 = iVar.f33785a;
        in.swiggy.android.analytics.interfaces.a aVar2 = this.f33822g;
        aVar2.a(aVar2.f(9999, str2, "impression-expanded-cart-crouton", "-", strD));
        this.p = true;
    }

    public final void l(String str) {
        Object next;
        Iterator it = this.y.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.e(((in.swiggy.android.mrocrouton.a) next).f57477a, str));
        in.swiggy.android.mrocrouton.a aVar = (in.swiggy.android.mrocrouton.a) next;
        if (aVar != null) {
            p(this, "click-view-cart", d(p0.f(new Pair("rid", aVar.f57477a), new Pair("item_total", Double.valueOf(aVar.f57485j)))));
        }
        c();
        kotlinx.coroutines.n.w(this.f33825j, null, null, new MroCartViewModel$onMroViewCartClicked$3(this, str, null), 3);
    }

    public final void m(final List list, boolean z) {
        z zVarO;
        z zVar;
        in.swiggy.dls.componentkit.basecrouton.models.i iVarR;
        boolean zIsEmpty = list.isEmpty();
        q0 q0Var = this.f33827l;
        if (zIsEmpty) {
            t tVarA = t.a((t) q0Var.getValue(), false, null, z ? ((t) q0Var.getValue()).f33807c : null, false, false, null, false, 121);
            q0Var.getClass();
            q0Var.l(null, tVarA);
            return;
        }
        in.swiggy.android.mrocrouton.d dVar = in.swiggy.android.mrocrouton.b.f57486a;
        final int i2 = 0;
        final int i3 = 1;
        in.swiggy.android.mrocrouton.d dVarA = in.swiggy.android.mrocrouton.b.a(this.s != ThemeColorMode.Light);
        in.swiggy.android.commonsui.utils.dls.g gVarC = in.swiggy.android.commonsui.utils.dls.i.c(this.f33819d, 0, false, null, false, 31);
        z zVar2 = z ? ((t) q0Var.getValue()).f33807c : null;
        int size = list.size();
        final int i4 = 2;
        Lazy lazy = this.x;
        in.swiggy.android.mvvm.services.k kVar = this.f33818c;
        if (size == 1) {
            final in.swiggy.android.mrocrouton.a aVar = (in.swiggy.android.mrocrouton.a) CollectionsKt.U(list);
            iVarR = in.swiggy.android.discovery.b.r(aVar, dVarA, gVarC, ((Number) lazy.getF87262a()).intValue(), kVar, new Function0(this) { // from class: in.swiggy.android.compose.mrocart.v
                public final /* synthetic */ x b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i5 = i2;
                    in.swiggy.android.mrocrouton.a aVar2 = aVar;
                    x xVar = this.b;
                    switch (i5) {
                        case 0:
                            xVar.n(aVar2.f57477a);
                            break;
                        case 1:
                            xVar.l(aVar2.f57477a);
                            break;
                        default:
                            xVar.i(aVar2.f57477a);
                            break;
                    }
                    return Unit.f87273a;
                }
            }, new Function0(this) { // from class: in.swiggy.android.compose.mrocart.v
                public final /* synthetic */ x b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i5 = i3;
                    in.swiggy.android.mrocrouton.a aVar2 = aVar;
                    x xVar = this.b;
                    switch (i5) {
                        case 0:
                            xVar.n(aVar2.f57477a);
                            break;
                        case 1:
                            xVar.l(aVar2.f57477a);
                            break;
                        default:
                            xVar.i(aVar2.f57477a);
                            break;
                    }
                    return Unit.f87273a;
                }
            }, new Function0(this) { // from class: in.swiggy.android.compose.mrocart.v
                public final /* synthetic */ x b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i5 = i4;
                    in.swiggy.android.mrocrouton.a aVar2 = aVar;
                    x xVar = this.b;
                    switch (i5) {
                        case 0:
                            xVar.n(aVar2.f57477a);
                            break;
                        case 1:
                            xVar.l(aVar2.f57477a);
                            break;
                        default:
                            xVar.i(aVar2.f57477a);
                            break;
                    }
                    return Unit.f87273a;
                }
            });
            zVar = null;
        } else {
            in.swiggy.dls.componentkit.basecrouton.models.i iVarN = in.swiggy.android.discovery.b.n(list, dVarA, gVarC, ((Number) lazy.getF87262a()).intValue(), kVar, new q(this, i4), new Function0(this) { // from class: in.swiggy.android.compose.mrocart.u
                public final /* synthetic */ x b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i5 = i3;
                    List list2 = list;
                    x xVar = this.b;
                    switch (i5) {
                        case 0:
                            xVar.h(x.g(list2));
                            break;
                        default:
                            xVar.h(x.g(list2));
                            break;
                    }
                    return Unit.f87273a;
                }
            });
            if (zVar2 == null) {
                zVarO = in.swiggy.android.discovery.b.o(list, dVarA, gVarC, ((Number) lazy.getF87262a()).intValue(), this.f33818c, new Function1(this) { // from class: in.swiggy.android.compose.mrocart.w
                    public final /* synthetic */ x b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i5 = i2;
                        x xVar = this.b;
                        String str = (String) obj;
                        switch (i5) {
                            case 0:
                                str.getClass();
                                xVar.n(str);
                                break;
                            case 1:
                                str.getClass();
                                xVar.l(str);
                                break;
                            default:
                                str.getClass();
                                xVar.i(str);
                                break;
                        }
                        return Unit.f87273a;
                    }
                }, new Function1(this) { // from class: in.swiggy.android.compose.mrocart.w
                    public final /* synthetic */ x b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i5 = i3;
                        x xVar = this.b;
                        String str = (String) obj;
                        switch (i5) {
                            case 0:
                                str.getClass();
                                xVar.n(str);
                                break;
                            case 1:
                                str.getClass();
                                xVar.l(str);
                                break;
                            default:
                                str.getClass();
                                xVar.i(str);
                                break;
                        }
                        return Unit.f87273a;
                    }
                }, new Function1(this) { // from class: in.swiggy.android.compose.mrocart.w
                    public final /* synthetic */ x b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        int i5 = i4;
                        x xVar = this.b;
                        String str = (String) obj;
                        switch (i5) {
                            case 0:
                                str.getClass();
                                xVar.n(str);
                                break;
                            case 1:
                                str.getClass();
                                xVar.l(str);
                                break;
                            default:
                                str.getClass();
                                xVar.i(str);
                                break;
                        }
                        return Unit.f87273a;
                    }
                }, new q(this, 3), new Function0(this) { // from class: in.swiggy.android.compose.mrocart.u
                    public final /* synthetic */ x b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i5 = i2;
                        List list2 = list;
                        x xVar = this.b;
                        switch (i5) {
                            case 0:
                                xVar.h(x.g(list2));
                                break;
                            default:
                                xVar.h(x.g(list2));
                                break;
                        }
                        return Unit.f87273a;
                    }
                }, new q(this, i3));
            } else {
                zVarO = zVar2;
            }
            zVar = zVarO;
            iVarR = iVarN;
        }
        t tVarA2 = t.a((t) q0Var.getValue(), false, v(iVarR), zVar == null ? zVar2 : zVar, false, false, null, false, 121);
        q0Var.getClass();
        q0Var.l(null, tVarA2);
    }

    public final void n(String str) {
        Object next;
        Iterator it = this.y.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.e(((in.swiggy.android.mrocrouton.a) next).f57477a, str));
        in.swiggy.android.mrocrouton.a aVar = (in.swiggy.android.mrocrouton.a) next;
        in.swiggy.android.commons.utils.w.e(ComposeSessionReplayConstants.CacheKeys.DIMENSION_SEPARATOR, "MRO delete requested restaurantId=" + str + " bucketFound=" + (aVar != null));
        if (aVar == null) {
            return;
        }
        p(this, "click-delete-cart", d(p0.f(new Pair("rid", aVar.f57477a))));
        this.t.a(aVar);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0015  */
    /* JADX WARN: Code duplicated, block: B:13:0x0019  */
    public final void o() {
        String str = this.A;
        i iVar = this.f33823h;
        if (str == null) {
            str = iVar.f33787d;
            if (str == null) {
                str = iVar.f33785a;
            }
        } else {
            if (StringsKt.T(str)) {
                str = null;
            }
            if (str == null) {
                str = iVar.f33787d;
                if (str == null) {
                    str = iVar.f33785a;
                }
            }
        }
        this.f33822g.k(new in.swiggy.android.analytics.attribution.b(iVar.f33785a, "cart_crouton", (String) null, "cart_crouton", new in.swiggy.android.analytics.attribution.a(null, null, null, null, null, str, null, null, null, null, null, null, null, null, 16351), 36));
    }

    public final void q(a aVar) {
        aVar.getClass();
        if (Intrinsics.e(this.z, aVar)) {
            return;
        }
        this.z = aVar;
        q0 q0Var = this.f33827l;
        t tVar = (t) q0Var.getValue();
        in.swiggy.dls.componentkit.basecrouton.models.i iVar = ((t) q0Var.getValue()).b;
        t tVarA = t.a(tVar, false, iVar != null ? v(iVar) : null, null, false, false, null, false, 125);
        q0Var.getClass();
        q0Var.l(null, tVarA);
    }

    public final void r() {
        if (this.f33824i.isCancelled()) {
            w1 w1VarD = kotlinx.coroutines.n.d();
            this.f33824i = w1VarD;
            kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
            this.f33825j = kotlinx.coroutines.n.a(kotlin.coroutines.g.c(w1VarD, kotlinx.coroutines.internal.m.f88127a.f87714d));
        }
        u1 u1Var = this.f33826k;
        if (u1Var == null || !u1Var.a()) {
            this.f33826k = kotlinx.coroutines.n.w(this.f33825j, null, null, new MroCartViewModel$start$1(this, null), 3);
        }
    }

    public final void s(Function0 function0) {
        q0 q0Var = this.f33827l;
        z zVar = ((t) q0Var.getValue()).f33807c;
        if (!this.n || zVar == null) {
            function0.invoke();
            return;
        }
        this.q = true;
        t tVarA = t.a((t) q0Var.getValue(), false, null, z.a(zVar, new a0(function0, new MroCartViewModel$startMroExpandedSheetSlideOut$2(0, this, x.class, "completeMroExpandedSheetSlideOut", "completeMroExpandedSheetSlideOut()V", 0))), true, true, null, false, 99);
        q0Var.getClass();
        q0Var.l(null, tVarA);
    }

    public final void t(List list) {
        this.y = list;
        if (this.q) {
            m(list, true);
            return;
        }
        z zVar = ((t) this.f33827l.getValue()).f33807c;
        boolean z = this.n && (((zVar != null ? zVar.f80175a.size() : 0) == 2 && list.size() == 1) || list.isEmpty());
        m(list, z);
        if (z) {
            s(new in.swiggy.android.commonsui.view.illustration.g(26));
            return;
        }
        if (list.size() <= 1) {
            this.n = false;
        }
        u();
    }

    public final void u() {
        boolean zB = b();
        q0 q0Var = this.f33827l;
        if (zB) {
            t tVarA = t.a((t) q0Var.getValue(), true, null, null, false, false, null, false, 126);
            q0Var.getClass();
            q0Var.l(null, tVarA);
            return;
        }
        this.o = false;
        this.p = false;
        this.q = false;
        this.n = false;
        t tVarA2 = t.a((t) q0Var.getValue(), false, null, null, false, false, null, false, 112);
        q0Var.getClass();
        q0Var.l(null, tVarA2);
    }

    public final in.swiggy.dls.componentkit.basecrouton.models.i v(in.swiggy.dls.componentkit.basecrouton.models.i iVar) {
        in.swiggy.dls.componentkit.basecrouton.models.h hVar = this.z.f33773a;
        if (this.y.size() != 1 && !this.z.b) {
            hVar = null;
        }
        return in.swiggy.dls.componentkit.basecrouton.models.i.a(iVar, hVar);
    }
}
