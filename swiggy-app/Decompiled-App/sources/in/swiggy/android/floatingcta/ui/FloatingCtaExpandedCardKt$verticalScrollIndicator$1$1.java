package in.swiggy.android.floatingcta.ui;

import androidx.compose.runtime.h1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.floatingcta.ui.FloatingCtaExpandedCardKt$verticalScrollIndicator$1$1", f = "FloatingCtaExpandedCard.kt", l = {188}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class FloatingCtaExpandedCardKt$verticalScrollIndicator$1$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f50747a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f50748c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FloatingCtaExpandedCardKt$verticalScrollIndicator$1$1(boolean z, h1 h1Var, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = z;
        this.f50748c = h1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new FloatingCtaExpandedCardKt$verticalScrollIndicator$1$1(this.b, this.f50748c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FloatingCtaExpandedCardKt$verticalScrollIndicator$1$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f50747a;
        h1 h1Var = this.f50748c;
        if (i2 == 0) {
            l.b(obj);
            if (this.b) {
                h1Var.setValue(Boolean.TRUE);
            } else {
                kotlin.time.e eVar = kotlin.time.f.b;
                long jK0 = com.google.android.play.core.appupdate.b.K0(1000L, DurationUnit.MILLISECONDS);
                this.f50747a = 1;
                if (n.m(jK0, this) == coroutineSingletons) {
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
        h1Var.setValue(Boolean.FALSE);
        return Unit.f87273a;
    }
}
