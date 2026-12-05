package in.swiggy.android.widget.grid.restaurant.collection.item.compose;

import androidx.compose.runtime.h1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.grid.restaurant.collection.item.compose.GridRestaurantCollectionItemRendererKt$FavoriteIcon$1$1", f = "GridRestaurantCollectionItemRenderer.kt", l = {342}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class GridRestaurantCollectionItemRendererKt$FavoriteIcon$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f72836a;
    public final /* synthetic */ com.airbnb.lottie.j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.airbnb.lottie.compose.f f72837c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f72838d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f72839e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h1 f72840f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GridRestaurantCollectionItemRendererKt$FavoriteIcon$1$1(com.airbnb.lottie.j jVar, com.airbnb.lottie.compose.f fVar, boolean z, h1 h1Var, h1 h1Var2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = jVar;
        this.f72837c = fVar;
        this.f72838d = z;
        this.f72839e = h1Var;
        this.f72840f = h1Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new GridRestaurantCollectionItemRendererKt$FavoriteIcon$1$1(this.b, this.f72837c, this.f72838d, this.f72839e, this.f72840f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GridRestaurantCollectionItemRendererKt$FavoriteIcon$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f72836a;
        h1 h1Var = this.f72839e;
        if (i2 == 0) {
            kotlin.l.b(obj);
            com.airbnb.lottie.j jVar = this.b;
            if (jVar == null || ((Boolean) h1Var.getValue()).booleanValue()) {
                return Unit.f87273a;
            }
            this.f72836a = 1;
            if (com.airbnb.lottie.compose.c.h(this.f72837c, jVar, 1.0f, this, 12) == coroutineSingletons) {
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
        this.f72840f.setValue(Boolean.valueOf(this.f72838d));
        return Unit.f87273a;
    }
}
