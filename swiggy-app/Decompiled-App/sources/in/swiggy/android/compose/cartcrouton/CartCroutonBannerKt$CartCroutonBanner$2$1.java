package in.swiggy.android.compose.cartcrouton;

import androidx.compose.runtime.h1;
import in.swiggy.dls.componentkit.basecrouton.models.h;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.cartcrouton.CartCroutonBannerKt$CartCroutonBanner$2$1", f = "CartCroutonBanner.kt", l = {42}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class CartCroutonBannerKt$CartCroutonBanner$2$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33113a;
    public final /* synthetic */ h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f33114c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CartCroutonBannerKt$CartCroutonBanner$2$1(h hVar, h1 h1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = hVar;
        this.f33114c = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new CartCroutonBannerKt$CartCroutonBanner$2$1(this.b, this.f33114c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CartCroutonBannerKt$CartCroutonBanner$2$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f33113a;
        if (i2 == 0) {
            l.b(obj);
            long j2 = this.b.f80029e;
            if (j2 > 0) {
                this.f33113a = 1;
                if (n.l(j2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return Unit.f87273a;
        }
        if (i2 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(obj);
        this.f33114c.setValue(Boolean.TRUE);
        return Unit.f87273a;
    }
}
