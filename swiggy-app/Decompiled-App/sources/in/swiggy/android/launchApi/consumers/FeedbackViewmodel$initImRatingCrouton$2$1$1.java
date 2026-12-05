package in.swiggy.android.launchApi.consumers;

import defpackage.e;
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
@c(c = "in.swiggy.android.launchApi.consumers.FeedbackViewmodel$initImRatingCrouton$2$1$1", f = "FeedbackViewmodel.kt", l = {354}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class FeedbackViewmodel$initImRatingCrouton$2$1$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f55388a;
    public final /* synthetic */ in.swiggy.android.tejas.feature.launch.model.consumable.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f55389c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedbackViewmodel$initImRatingCrouton$2$1$1(in.swiggy.android.tejas.feature.launch.model.consumable.a aVar, b bVar, d dVar) {
        super(2, dVar);
        this.b = aVar;
        this.f55389c = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new FeedbackViewmodel$initImRatingCrouton$2$1$1(this.b, this.f55389c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FeedbackViewmodel$initImRatingCrouton$2$1$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f55388a;
        if (i2 == 0) {
            l.b(obj);
            in.swiggy.android.tejas.feature.launch.model.consumable.a aVar = this.b;
            if (aVar != null) {
                j0 j0Var = this.f55389c.f55407m;
                this.f55388a = 1;
                if (j0Var.emit(aVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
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
