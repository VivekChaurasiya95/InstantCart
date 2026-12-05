package in.swiggy.android.compose.screen.host;

import com.newrelic.agent.android.analytics.AnalyticsEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuCartFooterKt$MenuOfferProgressRow$4$1$1", f = "MenuCartFooter.kt", l = {940, 941, 958, 961, 962, 970, 977, 979}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuCartFooterKt$MenuOfferProgressRow$4$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public q9 f34159a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f34160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q9 f34161d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f34162e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f34163f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuCartFooterKt$MenuOfferProgressRow$4$1$1(q9 q9Var, androidx.compose.animation.core.b bVar, androidx.compose.runtime.h1 h1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f34161d = q9Var;
        this.f34162e = bVar;
        this.f34163f = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuCartFooterKt$MenuOfferProgressRow$4$1$1(this.f34161d, this.f34162e, this.f34163f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuCartFooterKt$MenuOfferProgressRow$4$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0129  */
    /* JADX WARN: Code duplicated, block: B:68:0x0169  */
    /* JADX WARN: Code duplicated, block: B:72:0x0184 A[PHI: r0 r2 r15
  0x0184: PHI (r0v25 int) = (r0v23 int), (r0v26 int) binds: [B:70:0x0181, B:8:0x002d] A[DONT_GENERATE, DONT_INLINE]
  0x0184: PHI (r2v7 in.swiggy.android.compose.screen.host.q9) = (r2v5 in.swiggy.android.compose.screen.host.q9), (r2v9 in.swiggy.android.compose.screen.host.q9) binds: [B:70:0x0181, B:8:0x002d] A[DONT_GENERATE, DONT_INLINE]
  0x0184: PHI (r15v4 in.swiggy.android.compose.screen.host.q9) = (r15v2 in.swiggy.android.compose.screen.host.q9), (r15v5 in.swiggy.android.compose.screen.host.q9) binds: [B:70:0x0181, B:8:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:74:0x018a  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a0 A[PHI: r0 r15
  0x01a0: PHI (r0v27 int) = (r0v25 int), (r0v25 int), (r0v25 int), (r0v25 int), (r0v31 int) binds: [B:73:0x0188, B:75:0x018c, B:76:0x018e, B:78:0x019d, B:7:0x0025] A[DONT_GENERATE, DONT_INLINE]
  0x01a0: PHI (r15v6 in.swiggy.android.compose.screen.host.q9) = 
  (r15v4 in.swiggy.android.compose.screen.host.q9)
  (r15v4 in.swiggy.android.compose.screen.host.q9)
  (r15v4 in.swiggy.android.compose.screen.host.q9)
  (r15v4 in.swiggy.android.compose.screen.host.q9)
  (r15v7 in.swiggy.android.compose.screen.host.q9)
 binds: [B:73:0x0188, B:75:0x018c, B:76:0x018e, B:78:0x019d, B:7:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0099, code lost:
    
        if (androidx.compose.animation.core.b.c(r19.f34162e, r0, r2, null, null, r19, 12) == r10) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00d2, code lost:
    
        if (r12.f(r0, r19) == r10) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01c3, code lost:
    
        if (androidx.compose.animation.core.b.c(r19.f34162e, r1, r2, null, null, r19, 12) == r10) goto L82;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        androidx.compose.animation.core.b bVar;
        long jCeil;
        long j2;
        double dCeil;
        q9 q9Var;
        int i2;
        Float f2;
        androidx.compose.animation.core.w1 w1VarI;
        androidx.compose.runtime.h1 h1Var;
        androidx.compose.animation.core.b bVar2;
        q9 q9Var2;
        int i3;
        q9 q9Var3;
        Float f3;
        q9 q9Var4 = this.f34161d;
        boolean z = q9Var4.f35474l;
        MenuOfferProgressMilestone menuOfferProgressMilestone = q9Var4.f35467e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i4 = this.f34160c;
        androidx.compose.animation.core.b bVar3 = this.f34162e;
        androidx.compose.runtime.h1 h1Var2 = this.f34163f;
        switch (i4) {
            case 0:
                kotlin.l.b(obj);
                androidx.compose.animation.core.x xVar = e9.f34866a;
                if (Intrinsics.e((q9) h1Var2.getValue(), q9Var4)) {
                    if (q9Var4.f35475m) {
                        this.f34160c = 1;
                        if (kotlinx.coroutines.n.l(250L, this) != coroutineSingletons) {
                            Float f4 = new Float(1.0f);
                            androidx.compose.animation.core.w1 w1VarI2 = androidx.compose.animation.core.c.i(AnalyticsEvent.EVENT_TYPE_LIMIT, 0, e9.f34866a, 2);
                            this.f34160c = 2;
                        }
                        break;
                    }
                    return Unit.f87273a;
                }
                q9 q9Var5 = (q9) h1Var2.getValue();
                int i5 = (q9Var5.f35467e != menuOfferProgressMilestone || (menuOfferProgressMilestone == MenuOfferProgressMilestone.Unlocked && !q9Var5.f35464a.equals(q9Var4.f35464a))) ? 0 : 1;
                if (i5 == 0) {
                    bVar = bVar3;
                    int iT = e9.t(q9Var5.f35465c, q9Var4.f35465c);
                    MenuOfferProgressMilestone menuOfferProgressMilestone2 = q9Var5.f35467e;
                    MenuOfferProgressMilestone menuOfferProgressMilestone3 = MenuOfferProgressMilestone.OneCircle;
                    if (menuOfferProgressMilestone2 == menuOfferProgressMilestone3 && menuOfferProgressMilestone == MenuOfferProgressMilestone.Unlocked) {
                        jCeil = (long) Math.ceil(iT * 0.8f);
                    } else {
                        MenuOfferProgressMilestone menuOfferProgressMilestone4 = MenuOfferProgressMilestone.TwoCircle;
                        if (menuOfferProgressMilestone2 == menuOfferProgressMilestone4 && menuOfferProgressMilestone == MenuOfferProgressMilestone.Unlocked) {
                            if (z) {
                                jCeil = 250;
                            } else {
                                j2 = iT;
                                dCeil = Math.ceil(iT * 0.4f);
                                jCeil = j2 + ((long) dCeil);
                            }
                        } else if (menuOfferProgressMilestone2 == menuOfferProgressMilestone4 && menuOfferProgressMilestone == menuOfferProgressMilestone3) {
                            j2 = iT;
                            dCeil = Math.ceil(iT * 0.4f);
                            jCeil = j2 + ((long) dCeil);
                        } else if (menuOfferProgressMilestone2 == MenuOfferProgressMilestone.Unlocked && menuOfferProgressMilestone == menuOfferProgressMilestone3) {
                            jCeil = 250;
                        } else {
                            jCeil = 0;
                        }
                    }
                    this.f34159a = q9Var5;
                    this.b = i5;
                    this.f34160c = 4;
                    if (kotlinx.coroutines.n.l(jCeil, this) != coroutineSingletons) {
                        q9Var = q9Var5;
                        i2 = i5;
                        f2 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                        w1VarI = androidx.compose.animation.core.c.i(AnalyticsEvent.EVENT_TYPE_LIMIT, 0, e9.f34866a, 2);
                        this.f34159a = q9Var;
                        this.b = i2;
                        this.f34160c = 5;
                        h1Var = h1Var2;
                        bVar2 = bVar;
                        q9Var2 = null;
                        if (androidx.compose.animation.core.b.c(this.f34162e, f2, w1VarI, null, null, this, 12) != coroutineSingletons) {
                            i3 = i2;
                            q9Var3 = q9Var;
                            androidx.compose.animation.core.x xVar2 = e9.f34866a;
                            h1Var.setValue(q9Var4);
                            f3 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                            this.f34159a = q9Var3;
                            this.b = i3;
                            this.f34160c = 6;
                            if (bVar2.f(f3, this) != coroutineSingletons) {
                                if (q9Var3.f35467e != MenuOfferProgressMilestone.TwoCircle && menuOfferProgressMilestone == MenuOfferProgressMilestone.Unlocked && z) {
                                    this.f34159a = q9Var2;
                                    this.b = i3;
                                    this.f34160c = 7;
                                    if (kotlinx.coroutines.n.l(150L, this) != coroutineSingletons) {
                                        Float f5 = new Float(1.0f);
                                        androidx.compose.animation.core.w1 w1VarI3 = androidx.compose.animation.core.c.i(AnalyticsEvent.EVENT_TYPE_LIMIT, 0, e9.f34866a, 2);
                                        this.f34159a = q9Var2;
                                        this.b = i3;
                                        this.f34160c = 8;
                                    }
                                } else {
                                    Float f6 = new Float(1.0f);
                                    androidx.compose.animation.core.w1 w1VarI4 = androidx.compose.animation.core.c.i(AnalyticsEvent.EVENT_TYPE_LIMIT, 0, e9.f34866a, 2);
                                    this.f34159a = q9Var2;
                                    this.b = i3;
                                    this.f34160c = 8;
                                }
                            }
                        }
                    }
                } else {
                    h1Var2.setValue(q9Var4);
                    Float f7 = new Float(1.0f);
                    this.f34159a = null;
                    this.b = i5;
                    this.f34160c = 3;
                }
                break;
                return coroutineSingletons;
            case 1:
                kotlin.l.b(obj);
                Float f8 = new Float(1.0f);
                androidx.compose.animation.core.w1 w1VarI5 = androidx.compose.animation.core.c.i(AnalyticsEvent.EVENT_TYPE_LIMIT, 0, e9.f34866a, 2);
                this.f34160c = 2;
                break;
            case 2:
                kotlin.l.b(obj);
                return Unit.f87273a;
            case 3:
                kotlin.l.b(obj);
                return Unit.f87273a;
            case 4:
                int i6 = this.b;
                q9 q9Var6 = this.f34159a;
                kotlin.l.b(obj);
                i2 = i6;
                bVar = bVar3;
                q9Var = q9Var6;
                f2 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                w1VarI = androidx.compose.animation.core.c.i(AnalyticsEvent.EVENT_TYPE_LIMIT, 0, e9.f34866a, 2);
                this.f34159a = q9Var;
                this.b = i2;
                this.f34160c = 5;
                h1Var = h1Var2;
                bVar2 = bVar;
                q9Var2 = null;
                if (androidx.compose.animation.core.b.c(this.f34162e, f2, w1VarI, null, null, this, 12) != coroutineSingletons) {
                    i3 = i2;
                    q9Var3 = q9Var;
                    androidx.compose.animation.core.x xVar3 = e9.f34866a;
                    h1Var.setValue(q9Var4);
                    f3 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    this.f34159a = q9Var3;
                    this.b = i3;
                    this.f34160c = 6;
                    if (bVar2.f(f3, this) != coroutineSingletons) {
                        if (q9Var3.f35467e != MenuOfferProgressMilestone.TwoCircle) {
                            Float f9 = new Float(1.0f);
                            androidx.compose.animation.core.w1 w1VarI6 = androidx.compose.animation.core.c.i(AnalyticsEvent.EVENT_TYPE_LIMIT, 0, e9.f34866a, 2);
                            this.f34159a = q9Var2;
                            this.b = i3;
                            this.f34160c = 8;
                        } else {
                            Float f10 = new Float(1.0f);
                            androidx.compose.animation.core.w1 w1VarI7 = androidx.compose.animation.core.c.i(AnalyticsEvent.EVENT_TYPE_LIMIT, 0, e9.f34866a, 2);
                            this.f34159a = q9Var2;
                            this.b = i3;
                            this.f34160c = 8;
                        }
                    }
                    break;
                }
                return coroutineSingletons;
            case 5:
                i3 = this.b;
                q9 q9Var7 = this.f34159a;
                kotlin.l.b(obj);
                h1Var = h1Var2;
                q9Var2 = null;
                q9Var3 = q9Var7;
                bVar2 = bVar3;
                androidx.compose.animation.core.x xVar4 = e9.f34866a;
                h1Var.setValue(q9Var4);
                f3 = new Float(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                this.f34159a = q9Var3;
                this.b = i3;
                this.f34160c = 6;
                if (bVar2.f(f3, this) != coroutineSingletons) {
                    if (q9Var3.f35467e != MenuOfferProgressMilestone.TwoCircle) {
                        Float f11 = new Float(1.0f);
                        androidx.compose.animation.core.w1 w1VarI8 = androidx.compose.animation.core.c.i(AnalyticsEvent.EVENT_TYPE_LIMIT, 0, e9.f34866a, 2);
                        this.f34159a = q9Var2;
                        this.b = i3;
                        this.f34160c = 8;
                    } else {
                        Float f12 = new Float(1.0f);
                        androidx.compose.animation.core.w1 w1VarI9 = androidx.compose.animation.core.c.i(AnalyticsEvent.EVENT_TYPE_LIMIT, 0, e9.f34866a, 2);
                        this.f34159a = q9Var2;
                        this.b = i3;
                        this.f34160c = 8;
                    }
                    break;
                }
                return coroutineSingletons;
            case 6:
                i3 = this.b;
                q9Var3 = this.f34159a;
                kotlin.l.b(obj);
                q9Var2 = null;
                if (q9Var3.f35467e != MenuOfferProgressMilestone.TwoCircle) {
                    Float f13 = new Float(1.0f);
                    androidx.compose.animation.core.w1 w1VarI10 = androidx.compose.animation.core.c.i(AnalyticsEvent.EVENT_TYPE_LIMIT, 0, e9.f34866a, 2);
                    this.f34159a = q9Var2;
                    this.b = i3;
                    this.f34160c = 8;
                    break;
                } else {
                    Float f14 = new Float(1.0f);
                    androidx.compose.animation.core.w1 w1VarI11 = androidx.compose.animation.core.c.i(AnalyticsEvent.EVENT_TYPE_LIMIT, 0, e9.f34866a, 2);
                    this.f34159a = q9Var2;
                    this.b = i3;
                    this.f34160c = 8;
                    break;
                }
                return coroutineSingletons;
            case 7:
                i3 = this.b;
                kotlin.l.b(obj);
                q9Var2 = null;
                Float f15 = new Float(1.0f);
                androidx.compose.animation.core.w1 w1VarI12 = androidx.compose.animation.core.c.i(AnalyticsEvent.EVENT_TYPE_LIMIT, 0, e9.f34866a, 2);
                this.f34159a = q9Var2;
                this.b = i3;
                this.f34160c = 8;
                break;
            case 8:
                kotlin.l.b(obj);
                return Unit.f87273a;
            default:
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
