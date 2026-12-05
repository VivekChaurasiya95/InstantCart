package in.swiggy.android.widget.restaurant.card.compose;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.restaurant.card.compose.RestaurantListCardRenderer$Render$1$1", f = "RestaurantListCardRenderer.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class RestaurantListCardRenderer$Render$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x1 f76812a;
    public final /* synthetic */ in.swiggy.android.widget.compose.kit.y b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f76813c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f76814d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RestaurantListCardRenderer$Render$1$1(x1 x1Var, in.swiggy.android.widget.compose.kit.y yVar, boolean z, boolean z2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f76812a = x1Var;
        this.b = yVar;
        this.f76813c = z;
        this.f76814d = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new RestaurantListCardRenderer$Render$1$1(this.f76812a, this.b, this.f76813c, this.f76814d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RestaurantListCardRenderer$Render$1$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        x1 x1Var = this.f76812a;
        if (x1Var.P) {
            this.b.f69998a.invoke(new g1(x1Var.f77143c, this.f76813c, this.f76814d));
        }
        return Unit.f87273a;
    }
}
