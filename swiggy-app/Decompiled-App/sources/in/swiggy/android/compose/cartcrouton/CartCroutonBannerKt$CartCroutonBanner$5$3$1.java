package in.swiggy.android.compose.cartcrouton;

import androidx.compose.runtime.h1;
import com.airbnb.lottie.compose.l;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.cartcrouton.CartCroutonBannerKt$CartCroutonBanner$5$3$1", f = "CartCroutonBanner.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class CartCroutonBannerKt$CartCroutonBanner$5$3$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f33117a;
    public final /* synthetic */ h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f33118c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CartCroutonBannerKt$CartCroutonBanner$5$3$1(l lVar, h1 h1Var, h1 h1Var2, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f33117a = lVar;
        this.b = h1Var;
        this.f33118c = h1Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new CartCroutonBannerKt$CartCroutonBanner$5$3$1(this.f33117a, this.b, this.f33118c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CartCroutonBannerKt$CartCroutonBanner$5$3$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        l lVar = this.f33117a;
        if (lVar.d()) {
            this.b.setValue(Boolean.TRUE);
        } else if (lVar.getValue() != null) {
            this.f33118c.setValue(Boolean.TRUE);
        }
        return Unit.f87273a;
    }
}
