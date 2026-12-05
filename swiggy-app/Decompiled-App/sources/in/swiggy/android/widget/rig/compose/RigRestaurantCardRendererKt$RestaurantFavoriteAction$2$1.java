package in.swiggy.android.widget.rig.compose;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.rig.compose.RigRestaurantCardRendererKt$RestaurantFavoriteAction$2$1", f = "RigRestaurantCardRenderer.kt", l = {738}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class RigRestaurantCardRendererKt$RestaurantFavoriteAction$2$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f77381a;
    public final /* synthetic */ com.airbnb.lottie.j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.lottie.compose.f f77382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.rig.compose.kit.m0 f77383d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f77384e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.h1 f77385f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RigRestaurantCardRendererKt$RestaurantFavoriteAction$2$1(com.airbnb.lottie.j jVar, com.airbnb.lottie.compose.f fVar, in.swiggy.android.widget.rig.compose.kit.m0 m0Var, androidx.compose.runtime.h1 h1Var, androidx.compose.runtime.h1 h1Var2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = jVar;
        this.f77382c = fVar;
        this.f77383d = m0Var;
        this.f77384e = h1Var;
        this.f77385f = h1Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new RigRestaurantCardRendererKt$RestaurantFavoriteAction$2$1(this.b, this.f77382c, this.f77383d, this.f77384e, this.f77385f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RigRestaurantCardRendererKt$RestaurantFavoriteAction$2$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f77381a;
        androidx.compose.runtime.h1 h1Var = this.f77384e;
        if (i2 == 0) {
            kotlin.l.b(obj);
            com.airbnb.lottie.j jVar = this.b;
            if (jVar == null || ((Boolean) h1Var.getValue()).booleanValue()) {
                return Unit.f87273a;
            }
            this.f77381a = 1;
            if (com.airbnb.lottie.compose.c.h(this.f77382c, jVar, 1.0f, this, 12) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        h1Var.setValue(Boolean.TRUE);
        this.f77385f.setValue(Boolean.valueOf(this.f77383d.b));
        return Unit.f87273a;
    }
}
