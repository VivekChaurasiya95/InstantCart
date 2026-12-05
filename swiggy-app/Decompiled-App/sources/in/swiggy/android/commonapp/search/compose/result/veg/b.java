package in.swiggy.android.commonapp.search.compose.result.veg;

import android.app.Application;
import androidx.compose.foundation.lazy.layout.r1;
import androidx.databinding.ObservableBoolean;
import androidx.work.impl.model.p;
import in.swiggy.android.accounts.fragmentservices.impl.e;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.commonapp.search.compose.result.r;
import in.swiggy.android.commonapp.search.compose.result.r0;
import in.swiggy.android.commons.utils.AppType;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.compose.search.core.b1;
import in.swiggy.android.compose.search.core.c1;
import in.swiggy.android.compose.search.core.e1;
import in.swiggy.android.compose.search.result.b0;
import in.swiggy.android.compose.search.result.k0;
import in.swiggy.android.compose.search.result.veg.SearchVegModeSelection;
import in.swiggy.android.compose.search.result.veg.f;
import in.swiggy.android.compose.search.result.z;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.mvvm.l;
import in.swiggy.android.tejas.feature.home.model.VegModeSelectType;
import in.swiggy.dls.componentkit.vegmode.VegModeToggleState;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements AutoCloseable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f31702a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public e f31703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public e1 f31704d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f31705e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.clusterwidget.usecase.a f31706f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public VegModeSelectType f31707g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.pageconfigs.d f31708h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final q0 f31709i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final e0 f31710j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final androidx.databinding.b f31711k;

    public b(Application application, in.swiggy.android.commons.utils.a aVar, in.swiggy.android.analytics.interfaces.a aVar2, c0 c0Var, boolean z) {
        application.getClass();
        aVar.getClass();
        aVar2.getClass();
        c0Var.getClass();
        l lVar = new l(application);
        this.f31702a = lVar;
        this.f31704d = b1.f36082a;
        this.f31706f = new in.swiggy.android.clusterwidget.usecase.a();
        AppType appTypeA = ((in.swiggy.android.dependencyconfig.d) aVar).a();
        SearchVegModeBridge$useCase$1 searchVegModeBridge$useCase$1 = new SearchVegModeBridge$useCase$1(1, this, b.class, "showSelectionPopup", "showSelectionPopup(Lin/swiggy/android/tejas/feature/home/model/primaryfilter/VegModeFilterItem;)V", 0);
        r1 r1Var = new r1(aVar2, z);
        appTypeA.getClass();
        int[] iArr = in.swiggy.android.feature.search.util.a.f50506a;
        float f2 = iArr[appTypeA.ordinal()] == 1 ? 1.4f : 0.875f;
        int i2 = iArr[appTypeA.ordinal()] == 1 ? g.dimen_49dp : 0;
        int iN = i2 != 0 ? lVar.n(i2) : 0;
        TextStyleV2 textStyleV2 = iArr[appTypeA.ordinal()] == 1 ? TextStyleV2.OVERLINE_NEUTRAL_BLACK : TextStyleV2.OVERLINE_NEUTRAL_BOLD;
        int iN2 = lVar.n(iArr[appTypeA.ordinal()] == 1 ? g.dimen_1dp : g.dimen_3dp);
        Integer numValueOf = iArr[appTypeA.ordinal()] == 1 ? null : Integer.valueOf(g.dimen_54dp);
        in.swiggy.android.pageconfigs.d dVar = new in.swiggy.android.pageconfigs.d(searchVegModeBridge$useCase$1, new coil3.disk.a(this, 25), r1Var, new in.swiggy.android.accounts.components.ui.header.c(this, 20), null, f2, iN, iN2, textStyleV2, numValueOf != null ? Integer.valueOf(lVar.n(numValueOf.intValue())) : null, c0Var.c(), 192);
        this.f31708h = dVar;
        q0 q0VarA = i.a(r());
        this.f31709i = q0VarA;
        this.f31710j = i.d(q0VarA);
        androidx.databinding.b bVar = new androidx.databinding.b(this, 6);
        this.f31711k = bVar;
        dVar.o.z(bVar);
        dVar.v.z(bVar);
        dVar.p.z(bVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(ContinuationImpl continuationImpl) {
        SearchVegModeBridge$collectWhileResumed$1 searchVegModeBridge$collectWhileResumed$1;
        if (continuationImpl instanceof SearchVegModeBridge$collectWhileResumed$1) {
            searchVegModeBridge$collectWhileResumed$1 = (SearchVegModeBridge$collectWhileResumed$1) continuationImpl;
            int i2 = searchVegModeBridge$collectWhileResumed$1.f31700c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                searchVegModeBridge$collectWhileResumed$1.f31700c = i2 - Integer.MIN_VALUE;
            } else {
                searchVegModeBridge$collectWhileResumed$1 = new SearchVegModeBridge$collectWhileResumed$1(this, continuationImpl);
            }
        } else {
            searchVegModeBridge$collectWhileResumed$1 = new SearchVegModeBridge$collectWhileResumed$1(this, continuationImpl);
        }
        Object obj = searchVegModeBridge$collectWhileResumed$1.f31699a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = searchVegModeBridge$collectWhileResumed$1.f31700c;
        if (i3 == 0) {
            kotlin.l.b(obj);
            e eVar = this.f31703c;
            if (eVar == null || !e(eVar)) {
                eVar = null;
            }
            if (eVar == null) {
                return Unit.f87273a;
            }
            e0 e0Var = in.swiggy.android.vegmode.e.f68135d;
            com.bureau.base.extensions.a aVar = new com.bureau.base.extensions.a(3, this, eVar);
            searchVegModeBridge$collectWhileResumed$1.f31700c = 1;
            if (e0Var.f87960a.collect(aVar, searchVegModeBridge$collectWhileResumed$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        p.e();
        return null;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        AutoCloseable autoCloseable;
        boolean zIsTerminated;
        if (this.b) {
            return;
        }
        e eVar = this.f31703c;
        if (eVar != null && (autoCloseable = (c) eVar.f29600e) != null) {
            if (autoCloseable instanceof AutoCloseable) {
                autoCloseable.close();
            } else {
                if (!(autoCloseable instanceof ExecutorService)) {
                    kotlinx.io.a.w();
                    return;
                }
                ExecutorService executorService = (ExecutorService) autoCloseable;
                if (executorService != ForkJoinPool.commonPool() && !(zIsTerminated = executorService.isTerminated())) {
                    executorService.shutdown();
                    boolean z = false;
                    while (!zIsTerminated) {
                        try {
                            zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                        } catch (InterruptedException unused) {
                            if (!z) {
                                executorService.shutdownNow();
                                z = true;
                            }
                        }
                    }
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }
        this.f31703c = null;
        in.swiggy.android.pageconfigs.d dVar = this.f31708h;
        dVar.d();
        this.b = true;
        this.f31705e = false;
        this.f31707g = null;
        ObservableBoolean observableBoolean = dVar.o;
        androidx.databinding.b bVar = this.f31711k;
        observableBoolean.y3(bVar);
        dVar.v.y3(bVar);
        dVar.p.y3(bVar);
    }

    public final void d(b0 b0Var, r0 r0Var) {
        in.swiggy.android.tejas.feature.listing.l lVar;
        b0Var.getClass();
        r0Var.getClass();
        if (this.b) {
            return;
        }
        z zVar = (z) CollectionsKt.firstOrNull(b0Var.f36569l);
        if (Intrinsics.e(zVar != null ? zVar.b : null, "FOOD") && (lVar = r0Var.f31690a) != null) {
            String strH = lVar.h();
            in.swiggy.android.pageconfigs.d dVar = this.f31708h;
            dVar.getClass();
            if (strH == null) {
                strH = "null";
            }
            dVar.t = strH;
            e0 e0Var = in.swiggy.android.vegmode.e.b;
            VegModeSelectType vegModeSelectType = (VegModeSelectType) e0Var.f87960a.getValue();
            dVar.b(lVar.f());
            u();
            q();
            if (this.f31707g == vegModeSelectType) {
                this.f31707g = (VegModeSelectType) e0Var.f87960a.getValue();
            }
        }
    }

    public final boolean e(e eVar) {
        return !this.b && this.f31703c == eVar && ((Boolean) ((r) eVar.f29598c).invoke()).booleanValue() && this.f31703c == eVar;
    }

    public final void k(e1 e1Var) {
        e1Var.getClass();
        if (this.b) {
            return;
        }
        this.f31704d = e1Var;
        if (e1Var.equals(c1.f36085a)) {
            u();
        } else {
            this.f31708h.d();
        }
        q();
    }

    public final void q() {
        if (this.b) {
            return;
        }
        f fVarR = r();
        q0 q0Var = this.f31709i;
        q0Var.getClass();
        q0Var.l(null, fVarR);
    }

    public final f r() {
        SearchVegModeSelection searchVegModeSelection;
        in.swiggy.android.pageconfigs.d dVar = this.f31708h;
        Object obj = dVar.v.b;
        if (obj == null) {
            com.google.gson.internal.c.t("Required value was null.");
            return null;
        }
        in.swiggy.dls.componentkit.vegmode.a aVar = (in.swiggy.dls.componentkit.vegmode.a) obj;
        VegModeToggleState vegModeToggleState = aVar.f82253a;
        boolean z = dVar.o.b;
        String str = aVar.b;
        String string = this.f31702a.getString(vegModeToggleState == VegModeToggleState.NONE ? in.swiggy.dls.componentkit.l.dls_ck_veg_mode_accessibility_hint : in.swiggy.dls.componentkit.l.dls_ck_veg_mode_accessibility_click_to_disable);
        int i2 = vegModeToggleState == VegModeToggleState.PURE_VEG ? in.swiggy.dls.componentkit.f.dls_ck_pure_veg : in.swiggy.android.dls.i.dls_ic_veg_16dp;
        int i3 = a.f31701a[vegModeToggleState.ordinal()];
        if (i3 == 1) {
            searchVegModeSelection = SearchVegModeSelection.Off;
        } else if (i3 == 2) {
            searchVegModeSelection = SearchVegModeSelection.Veg;
        } else {
            if (i3 != 3) {
                p.j();
                return null;
            }
            searchVegModeSelection = SearchVegModeSelection.PureVeg;
        }
        return new f(z, str, string, i2, searchVegModeSelection, dVar.n, dVar.p.b, aVar.f82258g, aVar.f82259h, aVar.f82262k, aVar.f82261j, aVar.f82260i);
    }

    public final void s(e eVar) {
        if (e(eVar)) {
            ((k0) eVar.f29599d).invoke();
            if (this.b || this.f31703c != eVar) {
                return;
            }
            this.f31707g = (VegModeSelectType) in.swiggy.android.vegmode.e.b.f87960a.getValue();
            in.swiggy.android.vegmode.e.d(in.swiggy.android.vegmode.d.f68132a);
            in.swiggy.android.vegmode.e.d(in.swiggy.android.vegmode.f.f68137a);
        }
    }

    public final void u() {
        boolean zE = Intrinsics.e(this.f31704d, c1.f36085a);
        in.swiggy.android.pageconfigs.d dVar = this.f31708h;
        if (zE && this.f31705e) {
            dVar.e();
        } else {
            dVar.o.f(false);
        }
    }
}
