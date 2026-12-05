package in.swiggy.android.compose.screen.host;

import in.swiggy.android.tejas.commons.oldapi.models.restaurant.Restaurant;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuBottomNudgeController$scheduleStandaloneCartRejectFetch$1", f = "MenuBottomNudgeController.kt", l = {467}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuBottomNudgeController$scheduleStandaloneCartRejectFetch$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f34100a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z7 f34101c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Restaurant f34102d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuBottomNudgeController$scheduleStandaloneCartRejectFetch$1(z7 z7Var, Restaurant restaurant, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f34101c = z7Var;
        this.f34102d = restaurant;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        MenuBottomNudgeController$scheduleStandaloneCartRejectFetch$1 menuBottomNudgeController$scheduleStandaloneCartRejectFetch$1 = new MenuBottomNudgeController$scheduleStandaloneCartRejectFetch$1(this.f34101c, this.f34102d, dVar);
        menuBottomNudgeController$scheduleStandaloneCartRejectFetch$1.b = obj;
        return menuBottomNudgeController$scheduleStandaloneCartRejectFetch$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuBottomNudgeController$scheduleStandaloneCartRejectFetch$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object failure;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f34100a;
        Restaurant restaurant = this.f34102d;
        z7 z7Var = this.f34101c;
        try {
            if (i2 == 0) {
                kotlin.l.b(obj);
                kotlin.k kVar = Result.b;
                in.swiggy.android.dagger.c9 c9Var = z7Var.f35973f;
                this.b = null;
                this.f34100a = 1;
                obj = c9Var.a(restaurant, null, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.l.b(obj);
            }
            failure = (cf) obj;
            kotlin.k kVar2 = Result.b;
        } catch (Throwable th) {
            kotlin.k kVar3 = Result.b;
            failure = new Result.Failure(th);
        }
        cf cfVar = (cf) (failure instanceof Result.Failure ? null : failure);
        if (cfVar instanceof ye) {
            z7Var.b(restaurant, (ye) cfVar);
        }
        return Unit.f87273a;
    }
}
