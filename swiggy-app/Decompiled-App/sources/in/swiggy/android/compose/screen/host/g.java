package in.swiggy.android.compose.screen.host;

import android.content.SharedPreferences;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import in.swiggy.android.tejas.commons.widgets.model.NudgeData;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class g implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34943a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f34944c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f34945d;

    public /* synthetic */ g(l6 l6Var, j1 j1Var, in.swiggy.android.widget.compose.kit.s1 s1Var, androidx.compose.runtime.h1 h1Var) {
        this.f34943a = 4;
        this.f34944c = j1Var;
        this.f34945d = s1Var;
        this.b = h1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object failure;
        int i2 = this.f34943a;
        int i3 = 2;
        final int i4 = 0;
        final int i5 = 1;
        Object obj2 = this.b;
        Object obj3 = this.f34945d;
        Object obj4 = this.f34944c;
        switch (i2) {
            case 0:
                j1 j1Var = (j1) obj4;
                ((androidx.compose.runtime.d0) obj).getClass();
                j1Var.j3 = (in.swiggy.android.foodcart.partialcart.e) obj3;
                return new i(i4, j1Var, (in.swiggy.android.partialcart.z) obj2);
            case 1:
                in.swiggy.android.partialcart.z zVar = (in.swiggy.android.partialcart.z) obj2;
                j1 j1Var2 = (j1) obj4;
                ((androidx.compose.runtime.d0) obj).getClass();
                if (Intrinsics.e((q7) ((androidx.compose.runtime.h1) obj3).getValue(), n7.f35304a)) {
                    ((in.swiggy.android.foodcart.partialcart.e) zVar).m();
                    a1 a1Var = (a1) j1Var2.S2.f87960a.getValue();
                    if (a1Var != null) {
                        zVar.b(a1Var.f34618a, a1Var.b);
                    }
                    in.swiggy.android.partialcart.b0 b0Var = (in.swiggy.android.partialcart.b0) j1Var2.U2.f87960a.getValue();
                    if (b0Var != null) {
                        zVar.j(b0Var);
                    }
                } else {
                    ((in.swiggy.android.foodcart.partialcart.e) zVar).e();
                }
                return new j(0);
            case 2:
                s2 s2Var = (s2) obj4;
                ComposeHostRoute composeHostRoute = (ComposeHostRoute) obj3;
                androidx.navigation3.runtime.f fVar = (androidx.navigation3.runtime.f) obj2;
                ((androidx.compose.runtime.d0) obj).getClass();
                h3 h3Var = s2Var.f35549a;
                h3Var.getClass();
                composeHostRoute.getClass();
                fVar.getClass();
                h3Var.f(composeHostRoute);
                u0 u0Var = h3Var.f34994c;
                String f33965g = composeHostRoute.getF33965g();
                u0Var.getClass();
                f33965g.getClass();
                LinkedHashMap linkedHashMap = u0Var.f35669a;
                androidx.navigation3.runtime.f fVar2 = (androidx.navigation3.runtime.f) linkedHashMap.get(f33965g);
                if (fVar2 != null && fVar2 != fVar) {
                    androidx.work.impl.model.p.g("A different child back stack is already attached to ".concat(f33965g));
                    return null;
                }
                linkedHashMap.put(f33965g, fVar);
                Iterable iterable = (List) u0Var.b.remove(f33965g);
                if (iterable == null) {
                    iterable = EmptyList.f87280a;
                }
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    fVar.f11132a.add((ComposeHostRoute) it.next());
                }
                return new q2(i5, s2Var, composeHostRoute, fVar);
            case 3:
                w2 w2Var = (w2) obj4;
                h3 h3Var2 = (h3) obj3;
                c2 c2Var = (c2) obj2;
                ((androidx.compose.runtime.d0) obj).getClass();
                h3Var2.getClass();
                h3 h3Var3 = w2Var.f35821a;
                if (h3Var3 == null || h3Var3 == h3Var2) {
                    w2Var.f35821a = h3Var2;
                    return new q2(i4, w2Var, h3Var2, c2Var);
                }
                defpackage.e.f("A different Compose navigation controller is already attached");
                return null;
            case 4:
                in.swiggy.android.widget.compose.kit.s1 s1Var = (in.swiggy.android.widget.compose.kit.s1) obj3;
                androidx.compose.runtime.h1 h1Var = (androidx.compose.runtime.h1) obj2;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                in.swiggy.android.analytics.interfaces.a aVar = ((j1) obj4).f35092i;
                if (zBooleanValue) {
                    aVar.d(aVar.f(9999, s1Var.f69963d, "click-explicit-hide-onboarding", "-", "Got it"));
                } else {
                    aVar.a(aVar.t(s1Var.f69963d, "impression-close-hide-onboarding", "-", 9999));
                }
                h1Var.setValue(null);
                return Unit.f87273a;
            case 5:
                final j1 j1Var3 = (j1) obj4;
                LifecycleOwner lifecycleOwner = (LifecycleOwner) obj3;
                final l6 l6Var = (l6) obj2;
                ((androidx.compose.runtime.d0) obj).getClass();
                j1Var3.F.r();
                LifecycleEventObserver lifecycleEventObserver = new LifecycleEventObserver() { // from class: in.swiggy.android.compose.screen.host.a6
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                        int i6 = i4;
                        Object obj5 = l6Var;
                        Object obj6 = j1Var3;
                        switch (i6) {
                            case 0:
                                j1 j1Var4 = (j1) obj6;
                                String str = j1Var4.U;
                                z5 z5Var = j1Var4.W;
                                q qVar = j1Var4.Q;
                                l6 l6Var2 = (l6) obj5;
                                lifecycleOwner2.getClass();
                                event.getClass();
                                int i7 = j6.f35105a[event.ordinal()];
                                if (i7 == 1) {
                                    SharedPreferences sharedPreferences = j1Var4.p;
                                    i3 i3Var = j1Var4.n;
                                    boolean z = j1Var4.N2;
                                    in.swiggy.android.analytics.gtm.b.d(str);
                                    j1Var4.O2 = true;
                                    j1Var4.E.f();
                                    in.swiggy.android.compose.mrocart.x xVar = j1Var4.F;
                                    xVar.r();
                                    if (!xVar.q) {
                                        xVar.t(xVar.a(xVar.f33817a.getActiveCartEntries()));
                                    }
                                    z5Var.f35966f = false;
                                    kotlinx.coroutines.flow.q0 q0Var = z5Var.f35964d;
                                    q0Var.l(null, in.swiggy.matchhours.ui.compose.i.a((in.swiggy.matchhours.ui.compose.i) q0Var.getValue(), false, false, 31));
                                    z5Var.c();
                                    z5Var.f35962a.k();
                                    qVar.b = true;
                                    if (qVar.f35424c) {
                                        qVar.f35424c = false;
                                        ((ComposeCollectionViewModel$contextRefreshController$2) qVar.f35423a).invoke();
                                    }
                                    androidx.browser.customtabs.d dVar = j1Var4.P;
                                    if (dVar.b) {
                                        kotlinx.coroutines.u1 u1Var = (kotlinx.coroutines.u1) dVar.f899f;
                                        if (u1Var != null) {
                                            u1Var.e(null);
                                        }
                                        dVar.f899f = kotlinx.coroutines.n.w((kotlinx.coroutines.d0) dVar.f896c, null, null, new CollectionCacheExpiryRefreshController$onResume$1(dVar, null), 3);
                                    }
                                    if (z) {
                                        j1Var4.O3().j();
                                        if (z && !j1Var4.b3) {
                                            Object obj7 = j1Var4.L.get();
                                            in.swiggy.android.mvvm.services.g gVar = obj7 instanceof in.swiggy.android.mvvm.services.g ? (in.swiggy.android.mvvm.services.g) obj7 : null;
                                            if (gVar != null) {
                                                j1Var4.b3 = true;
                                                gVar.f57937m = new ComposeCollectionViewModel$bindAipLimitListeners$1$1(1, j1Var4, j1.class, "onAipRestaurantLimitExceeded", "onAipRestaurantLimitExceeded(I)V", 0);
                                                gVar.n = new ComposeCollectionViewModel$bindAipLimitListeners$1$2(1, j1Var4, j1.class, "onAipItemLimitExceeded", "onAipItemLimitExceeded(Ljava/lang/String;)V", 0);
                                            }
                                        }
                                    }
                                    if (i3Var.f35039i) {
                                        j1Var4.r.c();
                                        if (!j1Var4.D2.isEmpty()) {
                                            j1Var4.Y3();
                                        }
                                    }
                                    boolean z2 = j1Var4.T;
                                    str.getClass();
                                    if (z2 || in.swiggy.android.analytics.gtm.b.b.equals("presearch")) {
                                        in.swiggy.android.analytics.gtm.b.d(str);
                                    }
                                    j1Var4.T = true;
                                    if (sharedPreferences.getBoolean("refresh_home_after_super_payment", false)) {
                                        sharedPreferences.edit().putBoolean("refresh_profile", true).apply();
                                    }
                                    String str2 = j1Var4.t2;
                                    if (str2 != null) {
                                        String str3 = str2.equals("-") ? null : str2;
                                        if (str3 != null) {
                                            in.swiggy.android.analytics.gtm.b.c(str3);
                                        }
                                    }
                                    in.swiggy.android.analytics.interfaces.a aVar2 = j1Var4.f35092i;
                                    aVar2.p(aVar2.t(str, "impression-collection-expanded", i3Var.f35035e, 9999));
                                    l6Var2.f35199j.f34619a.a(new y1(((Boolean) j1Var4.J2.f87960a.getValue()).booleanValue(), i3Var.f35043m == ThemeColorMode.GourmetDark));
                                    break;
                                } else if (i7 == 2) {
                                    j1Var4.O2 = false;
                                    qVar.b = false;
                                    z5Var.f35966f = true;
                                    kotlinx.coroutines.flow.q0 q0Var2 = z5Var.f35964d;
                                    q0Var2.l(null, in.swiggy.matchhours.ui.compose.i.a((in.swiggy.matchhours.ui.compose.i) q0Var2.getValue(), false, true, 31));
                                    z5Var.f35962a.t();
                                    in.swiggy.android.analytics.gtm.b.d(str);
                                    break;
                                }
                                break;
                            default:
                                androidx.compose.ui.focus.j jVar = (androidx.compose.ui.focus.j) obj6;
                                androidx.compose.ui.platform.f2 f2Var = (androidx.compose.ui.platform.f2) obj5;
                                lifecycleOwner2.getClass();
                                event.getClass();
                                if (event == Lifecycle.Event.ON_PAUSE) {
                                    ((androidx.compose.ui.focus.m) jVar).c(true);
                                    if (f2Var != null) {
                                        ((androidx.compose.ui.platform.j1) f2Var).a();
                                    }
                                }
                                break;
                        }
                    }
                };
                lifecycleOwner.getLifecycle().addObserver(lifecycleEventObserver);
                return new q2(i3, lifecycleOwner, lifecycleEventObserver, j1Var3);
            case 6:
                Restaurant restaurant = (Restaurant) obj4;
                z7 z7Var = (z7) obj3;
                kotlinx.coroutines.flow.q0 q0Var = z7Var.f35978k;
                NudgeData nudgeData = (NudgeData) obj2;
                in.swiggy.android.repositories.cart.interfaces.cart.a aVar2 = (in.swiggy.android.repositories.cart.interfaces.cart.a) obj;
                aVar2.getClass();
                String str = restaurant.mId;
                Restaurant restaurant2 = z7Var.p;
                if (!Intrinsics.e(str, restaurant2 != null ? restaurant2.mId : null) || !Intrinsics.e(aVar2.g0(), restaurant.mId) || aVar2.d() <= 0) {
                    return Unit.f87273a;
                }
                boolean zE = Intrinsics.e(nudgeData.getNudgeId(), z7Var.G);
                boolean z = !zE;
                try {
                    kotlin.k kVar = Result.b;
                    in.swiggy.android.dagger.n8 n8Var = z7Var.f35977j;
                    n8Var.getClass();
                    failure = n8Var.f40042a.a(nudgeData, z);
                    break;
                } catch (Throwable th) {
                    kotlin.k kVar2 = Result.b;
                    failure = new Result.Failure(th);
                }
                if (failure instanceof Result.Failure) {
                    failure = null;
                }
                in.swiggy.dls.common_component_kit.model.k kVar3 = (in.swiggy.dls.common_component_kit.model.k) failure;
                if (kVar3 == null) {
                    if (q0Var.getValue() instanceof n9) {
                        q0Var.l(null, p9.f35365a);
                    }
                    return Unit.f87273a;
                }
                if (!zE) {
                    z7Var.G = nudgeData.getNudgeId();
                }
                z7Var.j();
                z7Var.c();
                n9 n9Var = new n9(nudgeData.getNudgeId(), kVar3);
                q0Var.getClass();
                q0Var.l(null, n9Var);
                return Unit.f87273a;
            case 7:
                Function0 function0 = (Function0) obj3;
                Function0 function1 = (Function0) obj2;
                if (Float.intBitsToFloat((int) (((androidx.compose.ui.geometry.b) obj).f6991a >> 32)) < ((int) (((androidx.compose.ui.input.pointer.i0) ((androidx.compose.ui.input.pointer.v) obj4)).x >> 32)) / 2.0f) {
                    function0.invoke();
                } else {
                    function1.invoke();
                }
                return Unit.f87273a;
            case 8:
                LifecycleOwner lifecycleOwner2 = (LifecycleOwner) obj4;
                final androidx.compose.ui.focus.j jVar = (androidx.compose.ui.focus.j) obj3;
                final androidx.compose.ui.platform.f2 f2Var = (androidx.compose.ui.platform.f2) obj2;
                ((androidx.compose.runtime.d0) obj).getClass();
                LifecycleEventObserver lifecycleEventObserver2 = new LifecycleEventObserver() { // from class: in.swiggy.android.compose.screen.host.a6
                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner3, Lifecycle.Event event) {
                        int i6 = i5;
                        Object obj5 = f2Var;
                        Object obj6 = jVar;
                        switch (i6) {
                            case 0:
                                j1 j1Var4 = (j1) obj6;
                                String str2 = j1Var4.U;
                                z5 z5Var = j1Var4.W;
                                q qVar = j1Var4.Q;
                                l6 l6Var2 = (l6) obj5;
                                lifecycleOwner3.getClass();
                                event.getClass();
                                int i7 = j6.f35105a[event.ordinal()];
                                if (i7 == 1) {
                                    SharedPreferences sharedPreferences = j1Var4.p;
                                    i3 i3Var = j1Var4.n;
                                    boolean z2 = j1Var4.N2;
                                    in.swiggy.android.analytics.gtm.b.d(str2);
                                    j1Var4.O2 = true;
                                    j1Var4.E.f();
                                    in.swiggy.android.compose.mrocart.x xVar = j1Var4.F;
                                    xVar.r();
                                    if (!xVar.q) {
                                        xVar.t(xVar.a(xVar.f33817a.getActiveCartEntries()));
                                    }
                                    z5Var.f35966f = false;
                                    kotlinx.coroutines.flow.q0 q0Var2 = z5Var.f35964d;
                                    q0Var2.l(null, in.swiggy.matchhours.ui.compose.i.a((in.swiggy.matchhours.ui.compose.i) q0Var2.getValue(), false, false, 31));
                                    z5Var.c();
                                    z5Var.f35962a.k();
                                    qVar.b = true;
                                    if (qVar.f35424c) {
                                        qVar.f35424c = false;
                                        ((ComposeCollectionViewModel$contextRefreshController$2) qVar.f35423a).invoke();
                                    }
                                    androidx.browser.customtabs.d dVar = j1Var4.P;
                                    if (dVar.b) {
                                        kotlinx.coroutines.u1 u1Var = (kotlinx.coroutines.u1) dVar.f899f;
                                        if (u1Var != null) {
                                            u1Var.e(null);
                                        }
                                        dVar.f899f = kotlinx.coroutines.n.w((kotlinx.coroutines.d0) dVar.f896c, null, null, new CollectionCacheExpiryRefreshController$onResume$1(dVar, null), 3);
                                    }
                                    if (z2) {
                                        j1Var4.O3().j();
                                        if (z2 && !j1Var4.b3) {
                                            Object obj7 = j1Var4.L.get();
                                            in.swiggy.android.mvvm.services.g gVar = obj7 instanceof in.swiggy.android.mvvm.services.g ? (in.swiggy.android.mvvm.services.g) obj7 : null;
                                            if (gVar != null) {
                                                j1Var4.b3 = true;
                                                gVar.f57937m = new ComposeCollectionViewModel$bindAipLimitListeners$1$1(1, j1Var4, j1.class, "onAipRestaurantLimitExceeded", "onAipRestaurantLimitExceeded(I)V", 0);
                                                gVar.n = new ComposeCollectionViewModel$bindAipLimitListeners$1$2(1, j1Var4, j1.class, "onAipItemLimitExceeded", "onAipItemLimitExceeded(Ljava/lang/String;)V", 0);
                                            }
                                        }
                                    }
                                    if (i3Var.f35039i) {
                                        j1Var4.r.c();
                                        if (!j1Var4.D2.isEmpty()) {
                                            j1Var4.Y3();
                                        }
                                    }
                                    boolean z3 = j1Var4.T;
                                    str2.getClass();
                                    if (z3 || in.swiggy.android.analytics.gtm.b.b.equals("presearch")) {
                                        in.swiggy.android.analytics.gtm.b.d(str2);
                                    }
                                    j1Var4.T = true;
                                    if (sharedPreferences.getBoolean("refresh_home_after_super_payment", false)) {
                                        sharedPreferences.edit().putBoolean("refresh_profile", true).apply();
                                    }
                                    String str3 = j1Var4.t2;
                                    if (str3 != null) {
                                        String str4 = str3.equals("-") ? null : str3;
                                        if (str4 != null) {
                                            in.swiggy.android.analytics.gtm.b.c(str4);
                                        }
                                    }
                                    in.swiggy.android.analytics.interfaces.a aVar3 = j1Var4.f35092i;
                                    aVar3.p(aVar3.t(str2, "impression-collection-expanded", i3Var.f35035e, 9999));
                                    l6Var2.f35199j.f34619a.a(new y1(((Boolean) j1Var4.J2.f87960a.getValue()).booleanValue(), i3Var.f35043m == ThemeColorMode.GourmetDark));
                                    break;
                                } else if (i7 == 2) {
                                    j1Var4.O2 = false;
                                    qVar.b = false;
                                    z5Var.f35966f = true;
                                    kotlinx.coroutines.flow.q0 q0Var3 = z5Var.f35964d;
                                    q0Var3.l(null, in.swiggy.matchhours.ui.compose.i.a((in.swiggy.matchhours.ui.compose.i) q0Var3.getValue(), false, true, 31));
                                    z5Var.f35962a.t();
                                    in.swiggy.android.analytics.gtm.b.d(str2);
                                    break;
                                }
                                break;
                            default:
                                androidx.compose.ui.focus.j jVar2 = (androidx.compose.ui.focus.j) obj6;
                                androidx.compose.ui.platform.f2 f2Var2 = (androidx.compose.ui.platform.f2) obj5;
                                lifecycleOwner3.getClass();
                                event.getClass();
                                if (event == Lifecycle.Event.ON_PAUSE) {
                                    ((androidx.compose.ui.focus.m) jVar2).c(true);
                                    if (f2Var2 != null) {
                                        ((androidx.compose.ui.platform.j1) f2Var2).a();
                                    }
                                }
                                break;
                        }
                    }
                };
                lifecycleOwner2.getLifecycle().addObserver(lifecycleEventObserver2);
                return new i(i3, lifecycleOwner2, lifecycleEventObserver2);
            default:
                androidx.compose.ui.platform.f2 f2Var2 = (androidx.compose.ui.platform.f2) obj2;
                ((androidx.compose.foundation.text.f1) obj).getClass();
                ((Function0) obj4).invoke();
                ((androidx.compose.ui.focus.m) ((androidx.compose.ui.focus.j) obj3)).c(true);
                if (f2Var2 != null) {
                    ((androidx.compose.ui.platform.j1) f2Var2).a();
                }
                return Unit.f87273a;
        }
    }

    public /* synthetic */ g(int i2, Object obj, Object obj2, Object obj3) {
        this.f34943a = i2;
        this.f34944c = obj;
        this.f34945d = obj2;
        this.b = obj3;
    }

    public /* synthetic */ g(in.swiggy.android.partialcart.z zVar, j1 j1Var, androidx.compose.runtime.h1 h1Var) {
        this.f34943a = 1;
        this.b = zVar;
        this.f34944c = j1Var;
        this.f34945d = h1Var;
    }
}
