package in.swiggy.dls.im.componentkit.croutons.cart;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.dls.im.componentkit.croutons.cart.InstamartCartCroutonV2$lifecycleObs$1$onPause$1", f = "InstamartCartCroutonV2.kt", l = {194}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartCartCroutonV2$lifecycleObs$1$onPause$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f83464a;
    public final /* synthetic */ InstamartCartCroutonV2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartCartCroutonV2$lifecycleObs$1$onPause$1(InstamartCartCroutonV2 instamartCartCroutonV2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = instamartCartCroutonV2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InstamartCartCroutonV2$lifecycleObs$1$onPause$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartCartCroutonV2$lifecycleObs$1$onPause$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f83464a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f83464a = 1;
            if (kotlinx.coroutines.n.l(800L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        int i3 = InstamartCartCroutonV2.M;
        InstamartCartCroutonV2 instamartCartCroutonV2 = this.b;
        instamartCartCroutonV2.C(true);
        instamartCartCroutonV2.A = kotlinx.coroutines.n.w(instamartCartCroutonV2.z, null, null, new InstamartCartCroutonV2$slideHideRootLayout$1(instamartCartCroutonV2, null), 3);
        return Unit.f87273a;
    }
}
