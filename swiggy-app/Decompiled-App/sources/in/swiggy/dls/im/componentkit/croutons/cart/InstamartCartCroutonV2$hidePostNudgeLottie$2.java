package in.swiggy.dls.im.componentkit.croutons.cart;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.dls.im.componentkit.croutons.cart.InstamartCartCroutonV2$hidePostNudgeLottie$2", f = "InstamartCartCroutonV2.kt", l = {1418}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class InstamartCartCroutonV2$hidePostNudgeLottie$2 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f83461a;
    public final /* synthetic */ Ref$FloatRef b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InstamartCartCroutonV2 f83462c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f83463d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InstamartCartCroutonV2$hidePostNudgeLottie$2(Ref$FloatRef ref$FloatRef, InstamartCartCroutonV2 instamartCartCroutonV2, boolean z, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = ref$FloatRef;
        this.f83462c = instamartCartCroutonV2;
        this.f83463d = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new InstamartCartCroutonV2$hidePostNudgeLottie$2(this.b, this.f83462c, this.f83463d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((InstamartCartCroutonV2$hidePostNudgeLottie$2) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        i0 i0Var;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f83461a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f83461a = 1;
            if (kotlinx.coroutines.n.l(100L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        InstamartCartCroutonV2 instamartCartCroutonV2 = this.f83462c;
        f fVar = instamartCartCroutonV2.f83455k;
        float f2 = (fVar == null || (i0Var = fVar.f83518d) == null) ? 1.0f : i0Var.f83554a * 0.01f;
        Ref$FloatRef ref$FloatRef = this.b;
        ref$FloatRef.f87426a = f2;
        instamartCartCroutonV2.getBindingService().b.f83625i.b(ref$FloatRef.f87426a, (this.f83463d || instamartCartCroutonV2.f83446a) ? false : true);
        return Unit.f87273a;
    }
}
