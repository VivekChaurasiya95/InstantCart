package in.swiggy.android.splashrevamped.viewmodel;

import defpackage.e;
import in.swiggy.android.apputils.c0;
import in.swiggy.android.splashcommon.models.f;
import in.swiggy.android.splashcommon.models.i;
import in.swiggy.android.splashrevamped.SplashInstrumentationEvent;
import in.swiggy.android.splashrevamped.b;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.o0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;
import kotlinx.coroutines.n;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes7.dex */
@c(c = "in.swiggy.android.splashrevamped.viewmodel.LocationSplashRevampedControllerViewModel$shimmerTransitionCompleted$1", f = "LocationSplashRevampedControllerViewModel.kt", l = {146, 148, 151}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class LocationSplashRevampedControllerViewModel$shimmerTransitionCompleted$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f64673a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: in.swiggy.android.splashrevamped.viewmodel.LocationSplashRevampedControllerViewModel$shimmerTransitionCompleted$1$1, reason: invalid class name */
    @c(c = "in.swiggy.android.splashrevamped.viewmodel.LocationSplashRevampedControllerViewModel$shimmerTransitionCompleted$1$1", f = "LocationSplashRevampedControllerViewModel.kt", l = {}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "it"}, k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    final class AnonymousClass1 extends SuspendLambda implements Function2<Boolean, d<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ boolean f64674a;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final d create(Object obj, d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(2, dVar);
            anonymousClass1.f64674a = ((Boolean) obj).booleanValue();
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass1) create(bool, (d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.f64674a;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            l.b(obj);
            return Boolean.valueOf(!z);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocationSplashRevampedControllerViewModel$shimmerTransitionCompleted$1(a aVar, d dVar) {
        super(2, dVar);
        this.b = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new LocationSplashRevampedControllerViewModel$shimmerTransitionCompleted$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LocationSplashRevampedControllerViewModel$shimmerTransitionCompleted$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0072  */
    /* JADX WARN: Code duplicated, block: B:28:0x007c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:? A[LOOP:0: B:20:0x0068->B:30:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0065, code lost:
    
        if (kotlinx.coroutines.n.l(50, r8) == r0) goto L24;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f64673a;
        a aVar = this.b;
        if (i2 != 0) {
            if (i2 == 1) {
                l.b(obj);
                this.f64673a = 2;
            } else if (i2 == 2) {
                l.b(obj);
            } else {
                if (i2 != 3) {
                    e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l.b(obj);
                while (((in.swiggy.android.discovery.datamanager.c) aVar.G).q()) {
                    this.f64673a = 3;
                    if (n.l(100L, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            }
            b bVar = aVar.J;
            bVar.b(SplashInstrumentationEvent.ShimmeringState, o0.b(new Pair("splash_time", new Long(bVar.d(SplashInstrumentationEvent.OverallTime)))));
            aVar.z.setValue(new in.swiggy.android.commons.utils.l(new f(!aVar.g4().b)));
            return Unit.f87273a;
        }
        l.b(obj);
        aVar.g4().d(false);
        aVar.z.setValue(new in.swiggy.android.commons.utils.l(i.f64535a));
        if (!((c0) aVar.K.get()).h()) {
            while (((in.swiggy.android.discovery.datamanager.c) aVar.G).q()) {
                this.f64673a = 3;
                if (n.l(100L, this) == coroutineSingletons) {
                }
            }
            b bVar2 = aVar.J;
            bVar2.b(SplashInstrumentationEvent.ShimmeringState, o0.b(new Pair("splash_time", new Long(bVar2.d(SplashInstrumentationEvent.OverallTime)))));
            aVar.z.setValue(new in.swiggy.android.commons.utils.l(new f(!aVar.g4().b)));
            return Unit.f87273a;
        }
        q0 q0Var = ((in.swiggy.android.discovery.datamanager.c) aVar.G).A;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(2, null);
        this.f64673a = 1;
        if (kotlinx.coroutines.flow.i.l(q0Var, anonymousClass1, this) != coroutineSingletons) {
            this.f64673a = 2;
        }
        return coroutineSingletons;
    }
}
