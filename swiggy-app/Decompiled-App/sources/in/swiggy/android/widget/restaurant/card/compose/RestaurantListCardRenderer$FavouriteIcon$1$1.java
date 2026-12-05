package in.swiggy.android.widget.restaurant.card.compose;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.restaurant.card.compose.RestaurantListCardRenderer$FavouriteIcon$1$1", f = "RestaurantListCardRenderer.kt", l = {1197}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class RestaurantListCardRenderer$FavouriteIcon$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f76804a;
    public final /* synthetic */ com.airbnb.lottie.j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f76805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.lottie.compose.f f76806d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RestaurantListCardRenderer$FavouriteIcon$1$1(com.airbnb.lottie.j jVar, androidx.compose.runtime.h1 h1Var, com.airbnb.lottie.compose.f fVar, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = jVar;
        this.f76805c = h1Var;
        this.f76806d = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new RestaurantListCardRenderer$FavouriteIcon$1$1(this.b, this.f76805c, this.f76806d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RestaurantListCardRenderer$FavouriteIcon$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f76804a;
        androidx.compose.runtime.h1 h1Var = this.f76805c;
        if (i2 == 0) {
            kotlin.l.b(obj);
            com.airbnb.lottie.j jVar = this.b;
            if (jVar == null || !((Boolean) h1Var.getValue()).booleanValue()) {
                return Unit.f87273a;
            }
            this.f76804a = 1;
            if (com.airbnb.lottie.compose.c.h(this.f76806d, jVar, 1.0f, this, 12) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        h1Var.setValue(Boolean.FALSE);
        return Unit.f87273a;
    }
}
