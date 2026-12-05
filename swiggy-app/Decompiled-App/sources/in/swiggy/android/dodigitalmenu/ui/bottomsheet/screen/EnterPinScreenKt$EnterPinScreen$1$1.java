package in.swiggy.android.dodigitalmenu.ui.bottomsheet.screen;

import androidx.compose.ui.focus.r;
import androidx.compose.ui.platform.f2;
import androidx.compose.ui.platform.j1;
import defpackage.e;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.l;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.ui.bottomsheet.screen.EnterPinScreenKt$EnterPinScreen$1$1", f = "EnterPinScreen.kt", l = {77}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class EnterPinScreenKt$EnterPinScreen$1$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46090a;
    public final /* synthetic */ List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f2 f46091c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterPinScreenKt$EnterPinScreen$1$1(List list, f2 f2Var, d dVar) {
        super(2, dVar);
        this.b = list;
        this.f46091c = f2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new EnterPinScreenKt$EnterPinScreen$1$1(this.b, this.f46091c, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EnterPinScreenKt$EnterPinScreen$1$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f46090a;
        if (i2 == 0) {
            l.b(obj);
            this.f46090a = 1;
            if (n.l(100L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l.b(obj);
        }
        r.a((r) this.b.get(0));
        f2 f2Var = this.f46091c;
        if (f2Var != null) {
            ((j1) f2Var).b();
        }
        return Unit.f87273a;
    }
}
