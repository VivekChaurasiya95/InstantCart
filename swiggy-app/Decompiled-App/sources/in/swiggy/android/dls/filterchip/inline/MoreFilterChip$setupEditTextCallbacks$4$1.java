package in.swiggy.android.dls.filterchip.inline;

import android.widget.EditText;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dls.filterchip.inline.MoreFilterChip$setupEditTextCallbacks$4$1", f = "MoreFilterChip.kt", l = {252}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {1, 6, 0})
final class MoreFilterChip$setupEditTextCallbacks$4$1 extends SuspendLambda implements Function2<d0, kotlin.coroutines.d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f45094a;
    public final /* synthetic */ MoreFilterChip b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MoreFilterChip$setupEditTextCallbacks$4$1(MoreFilterChip moreFilterChip, kotlin.coroutines.d dVar) {
        super(2, dVar);
        this.b = moreFilterChip;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final kotlin.coroutines.d create(Object obj, kotlin.coroutines.d dVar) {
        return new MoreFilterChip$setupEditTextCallbacks$4$1(this.b, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MoreFilterChip$setupEditTextCallbacks$4$1) create((d0) obj, (kotlin.coroutines.d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        EditText editText;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f45094a;
        if (i2 == 0) {
            kotlin.l.b(obj);
            this.f45094a = 1;
            if (kotlinx.coroutines.n.l(200L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        MoreFilterChip moreFilterChip = this.b;
        if (!moreFilterChip.o || moreFilterChip.p || !moreFilterChip.isAttachedToWindow() || (((editText = moreFilterChip.f45093m) != null && editText.hasFocus()) || !moreFilterChip.shouldCollapse)) {
            moreFilterChip.setShouldCollapse(true);
        } else {
            moreFilterChip.v();
        }
        return Unit.f87273a;
    }
}
