package in.swiggy.matchhours.state;

import androidx.work.impl.model.p;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import in.swiggy.matchhours_kit.state.d;
import in.swiggy.matchhours_kit.state.e;
import in.swiggy.matchhours_kit.state.f;
import j$.util.DesugarTimeZone;
import java.util.Calendar;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.l;
import kotlinx.coroutines.flow.d0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.k;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements a {
    public boolean b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j0 f85144e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d0 f85145f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f85146g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f85141a = in.swiggy.matchhours_kit.state.b.f85357c;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.matchhours_kit.data.a f85142c = new in.swiggy.matchhours_kit.data.a(16374);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f85143d = true;

    public b() {
        j0 j0VarB = k.b(1, 0, null, 6);
        this.f85144e = j0VarB;
        this.f85145f = i.c(j0VarB);
    }

    public final void a(kotlinx.coroutines.d0 d0Var) {
        f cVar;
        d0Var.getClass();
        Long l2 = this.f85141a.a().f85347e;
        boolean zE = Intrinsics.e(l2 != null ? Boolean.valueOf(in.swiggy.android.dovoucher.di.a.t(l2.longValue())) : null, Boolean.TRUE);
        f fVar = this.f85141a;
        if ((fVar instanceof in.swiggy.matchhours_kit.state.a) && zE) {
            cVar = new d(((in.swiggy.matchhours_kit.state.a) fVar).f85356c);
        } else if (!in.swiggy.android.dodineoutwidgets.di.a.w(fVar) || zE) {
            cVar = this.f85141a;
        } else {
            this.b = false;
            in.swiggy.matchhours_kit.data.a aVarA = in.swiggy.matchhours_kit.data.a.a(this.f85141a.a(), null, null, null, null, null, null, null, null, null, null, null, false, null, 16367);
            this.f85142c = aVarA;
            cVar = new in.swiggy.matchhours_kit.state.c(aVarA);
        }
        if (Intrinsics.e(this.f85141a, cVar)) {
            return;
        }
        this.f85141a = cVar;
        n.w(d0Var, null, null, new MatchStateManager$processMatchStateTransition$1(this, null), 3);
    }

    public final Object b(ContinuationImpl continuationImpl) {
        this.b = false;
        this.f85143d = true;
        in.swiggy.matchhours_kit.state.b bVar = in.swiggy.matchhours_kit.state.b.f85357c;
        this.f85141a = bVar;
        this.f85142c = new in.swiggy.matchhours_kit.data.a(16383);
        Object objEmit = this.f85144e.emit(bVar, continuationImpl);
        return objEmit == CoroutineSingletons.COROUTINE_SUSPENDED ? objEmit : Unit.f87273a;
    }

    public final f c(Long l2) {
        Object failure;
        Boolean boolValueOf;
        try {
            kotlin.k kVar = Result.b;
            boolean z = false;
            if (l2 != null && in.swiggy.android.dovoucher.di.a.t(l2.longValue())) {
                z = true;
            }
            if (l2 != null) {
                long jLongValue = l2.longValue();
                Long l3 = this.f85141a.a().f85347e;
                Calendar calendar = Calendar.getInstance(DesugarTimeZone.getTimeZone(in.swiggy.android.tejas.utils.d.TIME_ZONE_ASIA_KOLKATA));
                if (l3 != null) {
                    calendar.setTimeInMillis(l3.longValue() < 1000000000000L ? l3.longValue() * 1000 : l3.longValue());
                }
                Calendar calendar2 = Calendar.getInstance(DesugarTimeZone.getTimeZone(in.swiggy.android.tejas.utils.d.TIME_ZONE_ASIA_KOLKATA));
                if (jLongValue < 1000000000000L) {
                    jLongValue *= 1000;
                }
                calendar2.setTimeInMillis(jLongValue);
                boolValueOf = Boolean.valueOf(calendar2.after(calendar));
            } else {
                boolValueOf = null;
            }
            boolean zE = Intrinsics.e(boolValueOf, Boolean.TRUE);
            f fVar = this.f85141a;
            if ((fVar instanceof in.swiggy.matchhours_kit.state.b) && z && !this.b) {
                this.b = true;
                in.swiggy.matchhours_kit.data.a aVarA = in.swiggy.matchhours_kit.data.a.a(this.f85142c, null, null, null, null, l2, null, null, null, null, null, null, false, null, 16367);
                this.f85142c = aVarA;
                failure = new d(aVarA);
            } else if ((fVar instanceof in.swiggy.matchhours_kit.state.b) && z) {
                in.swiggy.matchhours_kit.data.a aVarA2 = in.swiggy.matchhours_kit.data.a.a(this.f85142c, null, null, null, null, l2, null, null, null, null, null, null, false, null, 16367);
                this.f85142c = aVarA2;
                failure = new in.swiggy.matchhours_kit.state.a(aVarA2);
            } else if (fVar instanceof in.swiggy.matchhours_kit.state.b) {
                in.swiggy.matchhours_kit.data.a aVarA3 = in.swiggy.matchhours_kit.data.a.a(this.f85142c, null, null, null, null, l2, null, null, null, null, null, null, false, null, 16367);
                this.f85142c = aVarA3;
                failure = new in.swiggy.matchhours_kit.state.c(aVarA3);
            } else if (!z || !zE) {
                failure = d(fVar);
            } else if (((fVar instanceof in.swiggy.matchhours_kit.state.c) || (fVar instanceof e)) && !this.b) {
                this.b = true;
                in.swiggy.matchhours_kit.data.a aVarA4 = in.swiggy.matchhours_kit.data.a.a(this.f85142c, null, null, null, null, l2, null, null, null, null, null, null, false, null, 16367);
                this.f85142c = aVarA4;
                failure = new d(aVarA4);
            } else {
                in.swiggy.matchhours_kit.data.a aVarA5 = in.swiggy.matchhours_kit.data.a.a(this.f85142c, null, null, null, null, l2, null, null, null, null, null, null, false, null, 16367);
                this.f85142c = aVarA5;
                failure = new in.swiggy.matchhours_kit.state.a(aVarA5);
            }
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        Throwable thA = Result.a(failure);
        if (thA != null) {
            w.h("MatchStateManager", "Error transforming state: " + thA.getMessage());
            failure = this.f85141a;
        }
        return (f) failure;
    }

    public final f d(f fVar) {
        in.swiggy.matchhours_kit.state.b bVar = in.swiggy.matchhours_kit.state.b.f85357c;
        if (Intrinsics.e(fVar, bVar)) {
            return fVar;
        }
        in.swiggy.matchhours_kit.data.a aVarA = fVar.a();
        in.swiggy.matchhours_kit.data.a aVar = this.f85142c;
        if (!Intrinsics.e(aVarA, aVar)) {
            aVar.getClass();
            if (fVar instanceof d) {
                return new d(aVar);
            }
            if (fVar instanceof in.swiggy.matchhours_kit.state.a) {
                return new in.swiggy.matchhours_kit.state.a(aVar);
            }
            if (fVar instanceof in.swiggy.matchhours_kit.state.c) {
                return new in.swiggy.matchhours_kit.state.c(aVar);
            }
            if (fVar instanceof e) {
                return new e(aVar);
            }
            if (!fVar.equals(bVar)) {
                p.j();
                return null;
            }
        }
        return fVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object e(in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.a aVar, ContinuationImpl continuationImpl) {
        MatchStateManager$updateMatchHourState$2 matchStateManager$updateMatchHourState$2;
        if (continuationImpl instanceof MatchStateManager$updateMatchHourState$2) {
            matchStateManager$updateMatchHourState$2 = (MatchStateManager$updateMatchHourState$2) continuationImpl;
            int i2 = matchStateManager$updateMatchHourState$2.f85138c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                matchStateManager$updateMatchHourState$2.f85138c = i2 - Integer.MIN_VALUE;
            } else {
                matchStateManager$updateMatchHourState$2 = new MatchStateManager$updateMatchHourState$2(this, continuationImpl);
            }
        } else {
            matchStateManager$updateMatchHourState$2 = new MatchStateManager$updateMatchHourState$2(this, continuationImpl);
        }
        Object obj = matchStateManager$updateMatchHourState$2.f85137a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = matchStateManager$updateMatchHourState$2.f85138c;
        boolean z = true;
        if (i3 == 0) {
            l.b(obj);
            in.swiggy.matchhours_kit.data.a aVar2 = this.f85142c;
            in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.e eVarI = aVar.i();
            in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.d dVarH = aVar.h();
            String strJ = aVar.j();
            String widgetId = aVar.getWidgetId();
            CTA ctaD = aVar.d();
            this.f85142c = in.swiggy.matchhours_kit.data.a.a(aVar2, eVarI, null, dVarH, strJ, null, null, null, widgetId, ctaD != null ? ctaD.getLink() : null, aVar.b(), aVar.f(), aVar.g(), aVar.getFrequencyCapping(), 242);
            f fVarC = c(aVar.k());
            if (Intrinsics.e(fVarC, this.f85141a)) {
                z = false;
            } else {
                this.f85141a = fVarC;
                matchStateManager$updateMatchHourState$2.f85138c = 1;
                if (this.f85144e.emit(fVarC, matchStateManager$updateMatchHourState$2) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004a, code lost:
    
        if (b(r0) == r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0076, code lost:
    
        if (r5.f85144e.emit(r6, r0) == r1) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(in.swiggy.android.tejas.feature.matchhours.c cVar, ContinuationImpl continuationImpl) {
        MatchStateManager$updateMatchHourState$1 matchStateManager$updateMatchHourState$1;
        if (continuationImpl instanceof MatchStateManager$updateMatchHourState$1) {
            matchStateManager$updateMatchHourState$1 = (MatchStateManager$updateMatchHourState$1) continuationImpl;
            int i2 = matchStateManager$updateMatchHourState$1.f85136c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                matchStateManager$updateMatchHourState$1.f85136c = i2 - Integer.MIN_VALUE;
            } else {
                matchStateManager$updateMatchHourState$1 = new MatchStateManager$updateMatchHourState$1(this, continuationImpl);
            }
        } else {
            matchStateManager$updateMatchHourState$1 = new MatchStateManager$updateMatchHourState$1(this, continuationImpl);
        }
        Object obj = matchStateManager$updateMatchHourState$1.f85135a;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = matchStateManager$updateMatchHourState$1.f85136c;
        boolean z = true;
        if (i3 != 0) {
            if (i3 == 1) {
                l.b(obj);
                return Boolean.TRUE;
            }
            if (i3 == 2) {
                l.b(obj);
                return Boolean.valueOf(z);
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(obj);
        if (!Intrinsics.e(cVar.getIsMatchLive(), Boolean.FALSE)) {
            this.f85143d = Intrinsics.e(cVar.getIsMatchLive(), Boolean.TRUE);
            f fVarC = c(cVar.getSixHitEndTime());
            if (Intrinsics.e(fVarC, this.f85141a)) {
                z = false;
            } else {
                this.f85141a = fVarC;
                matchStateManager$updateMatchHourState$1.f85136c = 2;
            }
            return Boolean.valueOf(z);
        }
        matchStateManager$updateMatchHourState$1.f85136c = 1;
        return obj2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object g(in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.c cVar, ContinuationImpl continuationImpl) {
        MatchStateManager$updateMatchHourStateForMenu$1 matchStateManager$updateMatchHourStateForMenu$1;
        if (continuationImpl instanceof MatchStateManager$updateMatchHourStateForMenu$1) {
            matchStateManager$updateMatchHourStateForMenu$1 = (MatchStateManager$updateMatchHourStateForMenu$1) continuationImpl;
            int i2 = matchStateManager$updateMatchHourStateForMenu$1.f85140c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                matchStateManager$updateMatchHourStateForMenu$1.f85140c = i2 - Integer.MIN_VALUE;
            } else {
                matchStateManager$updateMatchHourStateForMenu$1 = new MatchStateManager$updateMatchHourStateForMenu$1(this, continuationImpl);
            }
        } else {
            matchStateManager$updateMatchHourStateForMenu$1 = new MatchStateManager$updateMatchHourStateForMenu$1(this, continuationImpl);
        }
        Object obj = matchStateManager$updateMatchHourStateForMenu$1.f85139a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = matchStateManager$updateMatchHourStateForMenu$1.f85140c;
        boolean z = true;
        if (i3 == 0) {
            l.b(obj);
            this.f85142c = in.swiggy.matchhours_kit.data.a.a(this.f85142c, null, cVar.g(), null, null, null, cVar.c(), cVar.b(), null, null, null, null, false, null, 16285);
            f fVarC = c(cVar.e());
            if (Intrinsics.e(fVarC, this.f85141a)) {
                z = false;
            } else {
                this.f85141a = fVarC;
                matchStateManager$updateMatchHourStateForMenu$1.f85140c = 1;
                if (this.f85144e.emit(fVarC, matchStateManager$updateMatchHourStateForMenu$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Boolean.valueOf(z);
    }
}
