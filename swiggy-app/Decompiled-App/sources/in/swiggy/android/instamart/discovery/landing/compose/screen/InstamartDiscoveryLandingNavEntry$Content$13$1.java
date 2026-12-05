package in.swiggy.android.instamart.discovery.landing.compose.screen;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart.discovery.landing.compose.screen.InstamartDiscoveryLandingNavEntry$Content$13$1", f = "InstamartDiscoveryLandingNavEntry.kt", l = {228}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartDiscoveryLandingNavEntry$Content$13$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53544a;
    public final /* synthetic */ LifecycleOwner b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e1 f53545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g2 f53546d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f53547e;

    /* JADX INFO: renamed from: in.swiggy.android.instamart.discovery.landing.compose.screen.InstamartDiscoveryLandingNavEntry$Content$13$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.instamart.discovery.landing.compose.screen.InstamartDiscoveryLandingNavEntry$Content$13$1$1", f = "InstamartDiscoveryLandingNavEntry.kt", l = {230}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f53548a;
        public final /* synthetic */ e1 b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ g2 f53549c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ AtomicBoolean f53550d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(e1 e1Var, g2 g2Var, AtomicBoolean atomicBoolean, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = e1Var;
            this.f53549c = g2Var;
            this.f53550d = atomicBoolean;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.b, this.f53549c, this.f53550d, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f53548a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                AtomicBoolean atomicBoolean = in.swiggy.android.apputils.network.f.f30374a;
                e1 e1Var = this.b;
                if (!in.swiggy.android.apputils.network.f.d(e1Var.f53673h)) {
                    return Unit.f87273a;
                }
                kotlinx.coroutines.flow.q0 q0Var = in.swiggy.android.apputils.network.f.f30376d;
                c1 c1Var = new c1(0, this.f53549c, e1Var, this.f53550d);
                this.f53548a = 1;
                if (q0Var.collect(c1Var, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            androidx.work.impl.model.p.e();
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartDiscoveryLandingNavEntry$Content$13$1(LifecycleOwner lifecycleOwner, e1 e1Var, g2 g2Var, AtomicBoolean atomicBoolean, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = lifecycleOwner;
        this.f53545c = e1Var;
        this.f53546d = g2Var;
        this.f53547e = atomicBoolean;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InstamartDiscoveryLandingNavEntry$Content$13$1(this.b, this.f53545c, this.f53546d, this.f53547e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartDiscoveryLandingNavEntry$Content$13$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f53544a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            Lifecycle lifecycle = this.b.getLifecycle();
            Lifecycle.State state = Lifecycle.State.RESUMED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f53545c, this.f53546d, this.f53547e, null);
            this.f53544a = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state, anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        return Unit.f87273a;
    }
}
