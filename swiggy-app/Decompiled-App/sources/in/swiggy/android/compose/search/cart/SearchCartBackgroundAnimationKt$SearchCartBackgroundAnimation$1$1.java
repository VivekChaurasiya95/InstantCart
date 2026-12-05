package in.swiggy.android.compose.search.cart;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.w2;
import com.airbnb.lottie.compose.l;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.search.cart.SearchCartBackgroundAnimationKt$SearchCartBackgroundAnimation$1$1", f = "SearchCartBackgroundAnimation.kt", l = {}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class SearchCartBackgroundAnimationKt$SearchCartBackgroundAnimation$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f36018a;
    public final /* synthetic */ com.airbnb.lottie.compose.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f36019c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchCartBackgroundAnimationKt$SearchCartBackgroundAnimation$1$1(l lVar, com.airbnb.lottie.compose.f fVar, h1 h1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.f36018a = lVar;
        this.b = fVar;
        this.f36019c = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new SearchCartBackgroundAnimationKt$SearchCartBackgroundAnimation$1$1(this.f36018a, this.b, this.f36019c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SearchCartBackgroundAnimationKt$SearchCartBackgroundAnimation$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002b  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        kotlin.l.b(obj);
        l lVar = this.f36018a;
        if (lVar.d()) {
            ((Function0) this.f36019c.getValue()).invoke();
        } else if (lVar.getValue() != null) {
            com.airbnb.lottie.compose.f fVar = this.b;
            if (fVar.k() && !((Boolean) ((w2) fVar.f14238a).getValue()).booleanValue()) {
                ((Function0) this.f36019c.getValue()).invoke();
            }
        }
        return Unit.f87273a;
    }
}
