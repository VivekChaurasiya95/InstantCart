package in.swiggy.android.splashrevamped.viewmodel;

import defpackage.e;
import in.swiggy.android.commons.utils.f;
import in.swiggy.android.splashcommon.models.h;
import in.swiggy.android.splashrevamped.SplashInstrumentationEvent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;
import kotlinx.coroutines.t;
import kotlinx.coroutines.z;

/* JADX INFO: loaded from: classes7.dex */
@c(c = "in.swiggy.android.splashrevamped.viewmodel.LocationSplashRevampedControllerViewModel$initialTransitionCompleted$1", f = "LocationSplashRevampedControllerViewModel.kt", l = {219, 223, 230, 231, 232}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class LocationSplashRevampedControllerViewModel$initialTransitionCompleted$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f64662a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f64663c;

    /* JADX INFO: renamed from: in.swiggy.android.splashrevamped.viewmodel.LocationSplashRevampedControllerViewModel$initialTransitionCompleted$1$1, reason: invalid class name */
    @c(c = "in.swiggy.android.splashrevamped.viewmodel.LocationSplashRevampedControllerViewModel$initialTransitionCompleted$1$1", f = "LocationSplashRevampedControllerViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ a f64664a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(a aVar, d dVar) {
            super(2, dVar);
            this.f64664a = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            return new AnonymousClass1(this.f64664a, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            a aVar = this.f64664a;
            a.Z3(aVar, true);
            aVar.J.e(SplashInstrumentationEvent.InflatingPreviousFragment);
            aVar.z.setValue(new in.swiggy.android.commons.utils.l(h.f64534a));
            return Unit.f87273a;
        }
    }

    /* JADX INFO: renamed from: in.swiggy.android.splashrevamped.viewmodel.LocationSplashRevampedControllerViewModel$initialTransitionCompleted$1$2, reason: invalid class name */
    @c(c = "in.swiggy.android.splashrevamped.viewmodel.LocationSplashRevampedControllerViewModel$initialTransitionCompleted$1$2", f = "LocationSplashRevampedControllerViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass2 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ a f64665a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(a aVar, d dVar) {
            super(2, dVar);
            this.f64665a = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            return new AnonymousClass2(this.f64665a, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            a aVar = this.f64665a;
            a.Z3(aVar, false);
            aVar.J.e(SplashInstrumentationEvent.MiddleToShimmerState);
            aVar.C0.setValue(new Integer(in.swiggy.android.splash_revamped.c.shimmer));
            return Unit.f87273a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocationSplashRevampedControllerViewModel$initialTransitionCompleted$1(a aVar, d dVar) {
        super(2, dVar);
        this.f64663c = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new LocationSplashRevampedControllerViewModel$initialTransitionCompleted$1(this.f64663c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LocationSplashRevampedControllerViewModel$initialTransitionCompleted$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0063  */
    /* JADX WARN: Code duplicated, block: B:29:0x007e  */
    /* JADX WARN: Code duplicated, block: B:32:0x008b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0097  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004f, code lost:
    
        if (r14.w(r13) == r0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0078, code lost:
    
        if (kotlinx.coroutines.n.D(r14, r1, r13) == r0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00ad, code lost:
    
        if (kotlinx.coroutines.n.D(r14, r1, r13) == r0) goto L39;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        long jCurrentTimeMillis;
        long j2;
        long j3;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.b;
        a aVar = this.f64663c;
        if (i2 == 0) {
            l.b(obj);
            jCurrentTimeMillis = System.currentTimeMillis();
            if (aVar.P) {
                t tVar = aVar.R;
                this.f64662a = jCurrentTimeMillis;
                this.b = 1;
            } else if (((in.swiggy.android.discovery.datamanager.c) aVar.G).q()) {
                this.f64662a = jCurrentTimeMillis;
                this.b = 3;
                if (n.l(300L, this) != coroutineSingletons) {
                    j2 = jCurrentTimeMillis;
                    this.f64662a = j2;
                    this.b = 4;
                    if (a.Y3(aVar, this) != coroutineSingletons) {
                        j3 = j2;
                        z zVarW2 = f.b().w2();
                        AnonymousClass2 anonymousClass2 = new AnonymousClass2(aVar, null);
                        this.f64662a = j3;
                        this.b = 5;
                    }
                }
            } else {
                z zVarW3 = f.b().w2();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(aVar, null);
                this.f64662a = jCurrentTimeMillis;
                this.b = 2;
            }
            return coroutineSingletons;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                l.b(obj);
                return Unit.f87273a;
            }
            if (i2 == 3) {
                j2 = this.f64662a;
                l.b(obj);
                this.f64662a = j2;
                this.b = 4;
                if (a.Y3(aVar, this) != coroutineSingletons) {
                    j3 = j2;
                    z zVarW4 = f.b().w2();
                    AnonymousClass2 anonymousClass3 = new AnonymousClass2(aVar, null);
                    this.f64662a = j3;
                    this.b = 5;
                }
                return coroutineSingletons;
            }
            if (i2 == 4) {
                j3 = this.f64662a;
                l.b(obj);
                z zVarW5 = f.b().w2();
                AnonymousClass2 anonymousClass4 = new AnonymousClass2(aVar, null);
                this.f64662a = j3;
                this.b = 5;
            } else {
                if (i2 != 5) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
            }
            return Unit.f87273a;
        }
        jCurrentTimeMillis = this.f64662a;
        l.b(obj);
        aVar.U = System.currentTimeMillis() - jCurrentTimeMillis;
        if (((in.swiggy.android.discovery.datamanager.c) aVar.G).q()) {
            z zVarW6 = f.b().w2();
            AnonymousClass1 anonymousClass5 = new AnonymousClass1(aVar, null);
            this.f64662a = jCurrentTimeMillis;
            this.b = 2;
        } else {
            this.f64662a = jCurrentTimeMillis;
            this.b = 3;
            if (n.l(300L, this) != coroutineSingletons) {
                j2 = jCurrentTimeMillis;
                this.f64662a = j2;
                this.b = 4;
                if (a.Y3(aVar, this) != coroutineSingletons) {
                    j3 = j2;
                    z zVarW7 = f.b().w2();
                    AnonymousClass2 anonymousClass6 = new AnonymousClass2(aVar, null);
                    this.f64662a = j3;
                    this.b = 5;
                }
            }
        }
        return coroutineSingletons;
    }
}
