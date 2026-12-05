package in.swiggy.android.widget.restaurant.card.compose;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.restaurant.card.compose.RestaurantCardRenderer$FavouriteIcon$2$1", f = "RestaurantCardRenderer.kt", l = {529}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class RestaurantCardRenderer$FavouriteIcon$2$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f76782a;
    public final /* synthetic */ androidx.compose.runtime.h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v0 f76783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.lottie.compose.f f76784d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.lottie.compose.l f76785e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.lottie.compose.l f76786f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RestaurantCardRenderer$FavouriteIcon$2$1(androidx.compose.runtime.h1 h1Var, v0 v0Var, com.airbnb.lottie.compose.f fVar, com.airbnb.lottie.compose.l lVar, com.airbnb.lottie.compose.l lVar2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = h1Var;
        this.f76783c = v0Var;
        this.f76784d = fVar;
        this.f76785e = lVar;
        this.f76786f = lVar2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new RestaurantCardRenderer$FavouriteIcon$2$1(this.b, this.f76783c, this.f76784d, this.f76785e, this.f76786f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RestaurantCardRenderer$FavouriteIcon$2$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        com.airbnb.lottie.j value;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f76782a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            if (((Boolean) this.b.getValue()).booleanValue()) {
                return Unit.f87273a;
            }
            if (this.f76783c.y) {
                float f2 = u0.f77103c;
                value = this.f76785e.getValue();
            } else {
                float f3 = u0.f77103c;
                value = this.f76786f.getValue();
            }
            com.airbnb.lottie.j jVar = value;
            if (jVar == null) {
                return Unit.f87273a;
            }
            this.f76782a = 1;
            if (com.airbnb.lottie.compose.c.d(this.f76784d, jVar, 0, false, 1.5f, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, this, 2030) == coroutineSingletons) {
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
