package in.swiggy.android.compose.instamart.giftcard.orders.ui;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.t;
import in.swiggy.android.accounts.components.ui.screen.r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.instamart.giftcard.orders.ui.GiftCardOrdersScreenKt$OrdersList$1$1", f = "GiftCardOrdersScreen.kt", l = {220}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class GiftCardOrdersScreenKt$OrdersList$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33403a;
    public final /* synthetic */ androidx.compose.foundation.lazy.d0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f33404c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f33405d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftCardOrdersScreenKt$OrdersList$1$1(androidx.compose.foundation.lazy.d0 d0Var, Function0 function0, h1 h1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = d0Var;
        this.f33404c = function0;
        this.f33405d = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new GiftCardOrdersScreenKt$OrdersList$1$1(this.b, this.f33404c, this.f33405d, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((GiftCardOrdersScreenKt$OrdersList$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f33403a;
        if (i2 == 0) {
            l.b(obj);
            f0 f0VarY = t.y(new androidx.compose.foundation.lazy.e(this.b, 9));
            r rVar = new r(this.f33404c, this.f33405d, 1);
            this.f33403a = 1;
            if (f0VarY.collect(rVar, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        return Unit.f87273a;
    }
}
