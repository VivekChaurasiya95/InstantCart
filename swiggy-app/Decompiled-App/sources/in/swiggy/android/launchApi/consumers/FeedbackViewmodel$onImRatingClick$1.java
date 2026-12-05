package in.swiggy.android.launchApi.consumers;

import defpackage.e;
import in.swiggy.android.apputils.IMRatingManager$IMRatingAction;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.j0;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.launchApi.consumers.FeedbackViewmodel$onImRatingClick$1", f = "FeedbackViewmodel.kt", l = {402}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class FeedbackViewmodel$onImRatingClick$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f55391a;
    public final /* synthetic */ b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ IMRatingManager$IMRatingAction f55392c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedbackViewmodel$onImRatingClick$1(b bVar, IMRatingManager$IMRatingAction iMRatingManager$IMRatingAction, d dVar) {
        super(2, dVar);
        this.b = bVar;
        this.f55392c = iMRatingManager$IMRatingAction;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new FeedbackViewmodel$onImRatingClick$1(this.b, this.f55392c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FeedbackViewmodel$onImRatingClick$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f55391a;
        if (i2 == 0) {
            l.b(obj);
            j0 j0Var = this.b.q;
            this.f55391a = 1;
            if (j0Var.emit(this.f55392c, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
