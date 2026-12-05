package in.swiggy.android.widget.menu.header.compose;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.menu.header.compose.MenuHeaderRendererKt$OfferCarousel$2$1", f = "MenuHeaderRenderer.kt", l = {3319}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class MenuHeaderRendererKt$OfferCarousel$2$1 extends SuspendLambda implements Function2<kotlinx.coroutines.d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f75362a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.foundation.lazy.d0 f75363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f75364d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f75365e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuHeaderRendererKt$OfferCarousel$2$1(boolean z, androidx.compose.foundation.lazy.d0 d0Var, int i2, int i3, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = z;
        this.f75363c = d0Var;
        this.f75364d = i2;
        this.f75365e = i3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MenuHeaderRendererKt$OfferCarousel$2$1(this.b, this.f75363c, this.f75364d, this.f75365e, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MenuHeaderRendererKt$OfferCarousel$2$1) create((kotlinx.coroutines.d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f75362a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            if (this.b) {
                androidx.compose.foundation.lazy.d0 d0Var = this.f75363c;
                if (d0Var.f3759e.a() < this.f75364d) {
                    this.f75362a = 1;
                    if (d0Var.k(this.f75365e, 0, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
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
