package in.swiggy.dls.im.componentkit.croutons.cart;

import android.animation.AnimatorSet;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.dls.im.componentkit.croutons.cart.InstamartCartCroutonV2$slideHideRootLayout$1", f = "InstamartCartCroutonV2.kt", l = {214}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartCartCroutonV2$slideHideRootLayout$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f83465a;
    public final /* synthetic */ InstamartCartCroutonV2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartCartCroutonV2$slideHideRootLayout$1(InstamartCartCroutonV2 instamartCartCroutonV2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = instamartCartCroutonV2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InstamartCartCroutonV2$slideHideRootLayout$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartCartCroutonV2$slideHideRootLayout$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f83465a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f83465a = 1;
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
        InstamartCartCroutonV2 instamartCartCroutonV2 = this.b;
        AnimatorSet animatorSet = instamartCartCroutonV2.v;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        instamartCartCroutonV2.v = null;
        instamartCartCroutonV2.t(true);
        AnimatorSet animatorSetA = l.a(instamartCartCroutonV2.getAnimationHelper(), instamartCartCroutonV2.getOrg.npci.upi.security.pinactivitycomponent.CLConstants.CRED_TYPE_BINDING java.lang.String().f83629m, 500L, 4);
        instamartCartCroutonV2.v = animatorSetA;
        animatorSetA.addListener(new b0(instamartCartCroutonV2, 0));
        animatorSetA.start();
        return Unit.f87273a;
    }
}
