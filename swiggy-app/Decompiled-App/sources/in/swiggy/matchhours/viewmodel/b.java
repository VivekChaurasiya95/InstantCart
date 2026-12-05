package in.swiggy.matchhours.viewmodel;

import androidx.lifecycle.MutableLiveData;
import com.swiggy.gandalf.widgets.v2.IplFloatyWidget;
import com.swiggy.platform.shared.marketplace.v1.BusinessLine;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.discovery.viewmodels.l;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.d;
import in.swiggy.matchhours.data.ObserveState;
import in.swiggy.matchhours.state.c;
import in.swiggy.matchhours_kit.state.f;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.internal.m;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.e;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements in.swiggy.matchhours.ui.interaction.a, in.swiggy.matchhours_kit.domain.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.matchhours.data.b f85332a;
    public final d0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f85333c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.a f85334d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f85335e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final dagger.a f85336f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final IFeatureFlags f85337g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f85338h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final k f85339i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f85340j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Function1 f85341k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Function1 f85342l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.matchhours.utils.c f85343m;
    public final in.swiggy.android.cappingsdk.b n;
    public final Function0 o;
    public final Function1 p;
    public in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.a q;
    public in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.c r;
    public in.swiggy.matchhours.state.a s;
    public String t;
    public final MutableLiveData u;
    public u1 v;
    public IplFloatyWidget.FloatyType w;

    public b(d0 d0Var, String str, dagger.a aVar, c cVar, dagger.a aVar2, IFeatureFlags iFeatureFlags, in.swiggy.android.commons.utils.contextservice.c cVar2, k kVar, in.swiggy.android.listingkit.interfaces.k kVar2, Function1 function1, Function1 function2, in.swiggy.matchhours.utils.c cVar3, in.swiggy.android.cappingsdk.b bVar, Function0 function0, Function1 function3) {
        d0Var.getClass();
        str.getClass();
        aVar.getClass();
        cVar.getClass();
        aVar2.getClass();
        iFeatureFlags.getClass();
        cVar2.getClass();
        kVar.getClass();
        kVar2.getClass();
        cVar3.getClass();
        bVar.getClass();
        this.f85332a = new in.swiggy.matchhours.data.b();
        this.b = d0Var;
        this.f85333c = str;
        this.f85334d = aVar;
        this.f85335e = cVar;
        this.f85336f = aVar2;
        this.f85337g = iFeatureFlags;
        this.f85338h = cVar2;
        this.f85339i = kVar;
        this.f85340j = kVar2;
        this.f85341k = function1;
        this.f85342l = function2;
        this.f85343m = cVar3;
        this.n = bVar;
        this.o = function0;
        this.p = function3;
        this.u = new MutableLiveData(ObserveState.FALSE);
    }

    public static in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.a d(List list) {
        HomeConfig homeConfig;
        Object next;
        if (list != null) {
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!(((HomeConfig) next) instanceof in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.a));
            homeConfig = (HomeConfig) next;
        } else {
            homeConfig = null;
        }
        if (homeConfig instanceof in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.a) {
            return (in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.a) homeConfig;
        }
        return null;
    }

    public static void s(b bVar, d dVar, int i2) {
        in.swiggy.matchhours_kit.data.a aVar;
        if ((i2 & 1) != 0) {
            in.swiggy.matchhours.state.a aVar2 = bVar.s;
            dVar = (aVar2 == null || (aVar = ((in.swiggy.matchhours.state.b) aVar2).f85142c) == null) ? null : aVar.f85345c;
        }
        bVar.r(dVar, false, null);
    }

    @Override // in.swiggy.matchhours_kit.domain.a
    public final boolean a() {
        return this.f85332a.a();
    }

    @Override // in.swiggy.matchhours_kit.domain.a
    public final void b(boolean z) {
        this.f85332a.b(z);
    }

    @Override // in.swiggy.matchhours_kit.domain.a
    public final void c(in.swiggy.android.discovery.contextualtrigger.triggers.usecase.b bVar) {
        this.f85332a.c(bVar);
    }

    public final f e() {
        in.swiggy.matchhours.state.a aVar = this.s;
        if (aVar != null) {
            return ((in.swiggy.matchhours.state.b) aVar).f85141a;
        }
        return null;
    }

    public final void f(List list, boolean z) {
        Object failure;
        HomeConfig homeConfig;
        Object next;
        try {
            kotlin.k kVar = Result.b;
            this.q = d(list);
            if (list != null) {
                Iterator it = list.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!(((HomeConfig) next) instanceof in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.c));
                homeConfig = (HomeConfig) next;
            } else {
                homeConfig = null;
            }
            this.r = homeConfig instanceof in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.c ? (in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.c) homeConfig : null;
            String str = (String) CollectionsKt.V(in.swiggy.matchhours.utils.a.a(list));
            this.t = str;
            if (str != null) {
                in.swiggy.matchhours.state.a aVarA = this.f85335e.a(str);
                this.s = aVarA;
                ((in.swiggy.matchhours.state.b) aVarA).f85143d = true;
                if (((in.swiggy.matchhours.state.b) aVarA).f85146g) {
                    return;
                }
                w.n("MatchHourHandler", "Using event-specific state manager for: " + str);
            }
            boolean z2 = (this.q == null && this.r == null) ? false : true;
            IFeatureFlags iFeatureFlags = this.f85337g;
            iFeatureFlags.getClass();
            if (l.b == null) {
                String value = iFeatureFlags.getValue("android_ipl_2025_config");
                try {
                    kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
                    if (value == null) {
                        value = "";
                    }
                    aVar.getClass();
                    l.b = (in.swiggy.matchhours.utils.f) aVar.b(value, in.swiggy.matchhours.utils.f.Companion.serializer());
                } catch (Exception unused) {
                    l.b = null;
                }
            }
            in.swiggy.matchhours.utils.f fVar = l.b;
            boolean z3 = fVar != null ? fVar.f85309a : false;
            in.swiggy.matchhours.utils.a.b(this.f85343m, this.f85333c, list);
            in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.a aVar2 = this.q;
            if (aVar2 != null) {
                this.n.c(CappingMode.VIEW, new in.swiggy.android.cappingsdk.a(aVar2.e(), aVar2.getEntityType(), aVar2.getFrequencyCapping(), false));
            }
            if (z2 && z3) {
                MutableLiveData mutableLiveData = this.u;
                T value2 = mutableLiveData.getValue();
                ObserveState observeState = ObserveState.TRUE;
                if (value2 != observeState) {
                    mutableLiveData.postValue(observeState);
                }
                in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.a aVar3 = this.q;
                d0 d0Var = this.b;
                if (aVar3 != null) {
                    n.w(d0Var, null, null, new MatchHourViewModel$handleMatchHour$1$4$1(this, aVar3, null), 3);
                    if (aVar3.h() != null) {
                        s(this, aVar3.h(), 6);
                    }
                    this.w = aVar3.f();
                    if (Intrinsics.e(aVar3.f(), IplFloatyWidget.FloatyType.FLOATY_TYPE_TIMED_FREE_CASH.INSTANCE) && z) {
                        r(aVar3.h(), true, aVar3.c());
                    }
                }
                in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.c cVar = this.r;
                if (cVar != null) {
                    n.w(d0Var, null, null, new MatchHourViewModel$handleMatchHour$1$5$1(this, cVar, null), 3);
                    if (cVar.f() != null) {
                        s(this, cVar.f(), 6);
                    }
                }
            }
            failure = Unit.f87273a;
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA != null) {
            w.l("MatchHourHandler", thA);
        }
    }

    public final void g(Function1 function1, Function1 function2, Function1 function3) {
        u1 u1Var = this.v;
        if ((u1Var == null || u1Var.a()) && this.u.getValue() == ObserveState.TRUE) {
            in.swiggy.matchhours.state.a aVar = this.s;
            d0 d0Var = this.b;
            if (aVar != null) {
                ((in.swiggy.matchhours.state.b) aVar).a(d0Var);
            }
            u1 u1Var2 = this.v;
            if (u1Var2 != null) {
                u1Var2.e(null);
            }
            e eVar = o0.f88175a;
            this.v = n.w(d0Var, m.f88127a, null, new MatchHourViewModel$observeMatchState$2(this, function1, function3, function2, null), 2);
        }
    }

    public final void i(Function0 function0) {
        n.w(this.b, null, null, new MatchHourViewModel$observeShouldStartState$1(this, function0, null), 3);
    }

    public final void j() {
        e eVar = o0.f88175a;
        n.w(this.b, kotlinx.coroutines.scheduling.d.f88225a, null, new MatchHourViewModel$onCountdownFinished$1(this, null), 2);
    }

    public final void k() {
        in.swiggy.matchhours.state.a aVar = this.s;
        if (aVar != null ? ((in.swiggy.matchhours.state.b) aVar).f85146g : false) {
            Function1 function1 = this.p;
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
            }
            p(false);
        }
    }

    public final void l() {
        e eVar = o0.f88175a;
        n.w(this.b, kotlinx.coroutines.scheduling.d.f88225a, null, new MatchHourViewModel$onTimesUpStateFinish$1(this, null), 2);
    }

    public final void m() {
        Object failure;
        try {
            kotlin.k kVar = Result.b;
            in.swiggy.matchhours.domain.b bVar = (in.swiggy.matchhours.domain.b) this.f85334d.get();
            u1 u1Var = bVar.f85129f;
            if (u1Var != null) {
                u1Var.e(null);
            }
            bVar.f85129f = null;
            failure = Unit.f87273a;
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA != null) {
            w.l("MatchHourHandler", thA);
        }
    }

    public final void n() {
        n.w(this.b, null, null, new MatchHourViewModel$reset$1(this, null), 3);
        Function1 function1 = this.p;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
        m();
        this.u.postValue(ObserveState.FALSE);
        in.swiggy.matchhours.utils.c cVar = this.f85343m;
        String str = this.f85333c;
        cVar.getClass();
        str.getClass();
        synchronized (cVar.f85307a) {
            cVar.f85307a.remove(str);
            cVar.b = CollectionsKt.I0(b0.r(cVar.f85307a.values()));
        }
        String str2 = this.t;
        if (str2 != null) {
            c cVar2 = this.f85335e;
            cVar2.getClass();
            ConcurrentHashMap concurrentHashMap = cVar2.b;
            Integer num = (Integer) concurrentHashMap.get(str2);
            int iIntValue = num != null ? num.intValue() : 0;
            if (iIntValue <= 1) {
                cVar2.f85147a.remove(str2);
                concurrentHashMap.remove(str2);
                w.n("MatchStateManagerFactory", "Removed state manager for event type: " + str2 + " (last reference)");
            } else {
                concurrentHashMap.put(str2, Integer.valueOf(iIntValue - 1));
                w.n("MatchStateManagerFactory", "Decremented reference for event type: " + str2 + " (refs: " + concurrentHashMap.get(str2) + ")");
            }
            w.n("MatchHourHandler", "Cleaned up state manager for event type: ".concat(str2));
        }
        this.s = null;
        this.t = null;
    }

    public final void o() {
        Object failure;
        try {
            kotlin.k kVar = Result.b;
            s(this, null, 7);
            failure = Unit.f87273a;
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA != null) {
            w.l("MatchHourHandler", thA);
        }
    }

    public final void p(boolean z) {
        this.f85332a.f85095a.f(z);
    }

    public final boolean q(List list) {
        f fVar;
        in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.a aVarD = d(list);
        this.q = aVarD;
        in.swiggy.matchhours.state.a aVar = this.s;
        in.swiggy.matchhours_kit.state.b bVar = in.swiggy.matchhours_kit.state.b.f85357c;
        if (aVar == null || (fVar = ((in.swiggy.matchhours.state.b) aVar).f85141a) == null) {
            fVar = bVar;
        }
        return (aVarD != null || this.p == null || fVar.equals(bVar)) ? false : true;
    }

    public final void r(d dVar, boolean z, BusinessLine businessLine) {
        IFeatureFlags iFeatureFlags = this.f85337g;
        iFeatureFlags.getClass();
        if (l.b == null) {
            String value = iFeatureFlags.getValue("android_ipl_2025_config");
            try {
                kotlinx.serialization.json.a aVar = kotlinx.serialization.json.b.f88604d;
                if (value == null) {
                    value = "";
                }
                aVar.getClass();
                l.b = (in.swiggy.matchhours.utils.f) aVar.b(value, in.swiggy.matchhours.utils.f.Companion.serializer());
            } catch (Exception unused) {
                l.b = null;
            }
        }
        in.swiggy.matchhours.utils.f fVar = l.b;
        boolean z2 = fVar != null ? fVar.f85309a : false;
        boolean z3 = dVar != null;
        if (z2) {
            if (z3 || z) {
                ((in.swiggy.matchhours.domain.b) this.f85334d.get()).c(new in.swiggy.android.tejas.feature.matchhours.d(dVar != null ? dVar.a() : null, dVar != null ? dVar.b() : null), z, businessLine);
            }
        }
    }

    public final void t() {
        u1 u1Var = this.v;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.v = null;
    }

    public /* synthetic */ b(d0 d0Var, String str, dagger.a aVar, c cVar, dagger.a aVar2, IFeatureFlags iFeatureFlags, in.swiggy.android.commons.utils.contextservice.c cVar2, k kVar, in.swiggy.android.listingkit.interfaces.k kVar2, Function1 function1, Function1 function2, in.swiggy.matchhours.utils.c cVar3, in.swiggy.android.cappingsdk.b bVar, Function1 function3, int i2) {
        this(d0Var, str, aVar, cVar, aVar2, iFeatureFlags, cVar2, kVar, kVar2, function1, function2, cVar3, bVar, (Function0) null, (i2 & 16384) != 0 ? null : function3);
    }
}
