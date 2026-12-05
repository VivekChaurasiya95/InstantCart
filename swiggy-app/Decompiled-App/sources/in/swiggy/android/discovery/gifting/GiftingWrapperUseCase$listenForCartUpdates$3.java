package in.swiggy.android.discovery.gifting;

import androidx.work.impl.model.p;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.discovery.gifting.GiftingWrapperUseCase$listenForCartUpdates$3", f = "GiftingWrapperUseCase.kt", l = {172}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class GiftingWrapperUseCase$listenForCartUpdates$3 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f41962a;
    public final /* synthetic */ f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d0 f41963c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftingWrapperUseCase$listenForCartUpdates$3(f fVar, d0 d0Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = fVar;
        this.f41963c = d0Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new GiftingWrapperUseCase$listenForCartUpdates$3(this.b, this.f41963c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GiftingWrapperUseCase$listenForCartUpdates$3) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f41962a;
        if (i2 == 0) {
            l.b(obj);
            f fVar = this.b;
            q0 q0Var = fVar.c().f61480l.f61496d;
            com.bureau.base.extensions.a aVar = new com.bureau.base.extensions.a(10, fVar, this.f41963c);
            this.f41962a = 1;
            if (q0Var.collect(aVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        p.e();
        return null;
    }
}
