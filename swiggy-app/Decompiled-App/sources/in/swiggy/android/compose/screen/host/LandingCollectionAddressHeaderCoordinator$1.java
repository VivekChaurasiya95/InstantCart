package in.swiggy.android.compose.screen.host;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.LandingCollectionAddressHeaderCoordinator$1", f = "LandingCollectionAddressHeaderCoordinator.kt", l = {57}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class LandingCollectionAddressHeaderCoordinator$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33966a;
    public final /* synthetic */ e5 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.d0 f33967c;

    /* JADX INFO: renamed from: in.swiggy.android.compose.screen.host.LandingCollectionAddressHeaderCoordinator$1$1, reason: invalid class name */
    @kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.LandingCollectionAddressHeaderCoordinator$1$1", f = "LandingCollectionAddressHeaderCoordinator.kt", l = {65}, m = "invokeSuspend", v = 1)
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lin/swiggy/koordinates/compass/core/dataModels/j;", "it", "", "<anonymous>", "(Lin/swiggy/koordinates/compass/core/dataModels/j;)V"}, k = 3, mv = {2, 2, 0})
    final class AnonymousClass1 extends SuspendLambda implements Function2<in.swiggy.koordinates.compass.core.dataModels.j, kotlin.coroutines.d<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f33968a;
        public final /* synthetic */ e5 b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ kotlinx.coroutines.d0 f33969c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(e5 e5Var, kotlinx.coroutines.d0 d0Var, kotlin.coroutines.d dVar) {
            super(2, dVar);
            this.b = e5Var;
            this.f33969c = d0Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
            return new AnonymousClass1(this.b, this.f33969c, dVar);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((in.swiggy.koordinates.compass.core.dataModels.j) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i2 = this.f33968a;
            if (i2 == 0) {
                kotlin.l.b(obj);
                e5 e5Var = this.b;
                boolean z = e5Var.f34849h;
                e5Var.f34849h = true;
                if (z) {
                    e5Var.f34850i = true;
                    e5Var.f34851j = false;
                    kotlinx.coroutines.flow.q0 q0Var = e5Var.f34847f;
                    do {
                        value = q0Var.getValue();
                    } while (!q0Var.j(value, f5.a((f5) value, false, null, null, null, null, 30)));
                }
                this.f33968a = 1;
                if (e5.a(e5Var, this.f33969c, this) == coroutineSingletons) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandingCollectionAddressHeaderCoordinator$1(e5 e5Var, kotlinx.coroutines.d0 d0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = e5Var;
        this.f33967c = d0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new LandingCollectionAddressHeaderCoordinator$1(this.b, this.f33967c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LandingCollectionAddressHeaderCoordinator$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f33966a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            e5 e5Var = this.b;
            kotlinx.coroutines.flow.q0 q0Var = ((in.swiggy.koordinates.compass.impl.c) e5Var.f34843a).f85010f;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(e5Var, this.f33967c, null);
            this.f33966a = 1;
            if (kotlinx.coroutines.flow.i.h(q0Var, anonymousClass1, this) == coroutineSingletons) {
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
