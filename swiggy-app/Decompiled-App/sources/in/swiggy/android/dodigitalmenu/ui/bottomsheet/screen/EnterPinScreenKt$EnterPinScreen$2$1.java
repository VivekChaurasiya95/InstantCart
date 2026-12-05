package in.swiggy.android.dodigitalmenu.ui.bottomsheet.screen;

import androidx.compose.runtime.h1;
import androidx.compose.ui.focus.r;
import defpackage.e;
import java.util.ArrayList;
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
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.dodigitalmenu.ui.bottomsheet.screen.EnterPinScreenKt$EnterPinScreen$2$1", f = "EnterPinScreen.kt", l = {86}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/d0;", "", "<anonymous>", "(Lkotlinx/coroutines/d0;)V"}, k = 3, mv = {2, 2, 0})
final class EnterPinScreenKt$EnterPinScreen$2$1 extends SuspendLambda implements Function2<d0, d<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f46092a;
    public final /* synthetic */ in.swiggy.android.dodigitalmenu.ui.bottomsheet.state.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f46093c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f46094d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f46095e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h1 f46096f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterPinScreenKt$EnterPinScreen$2$1(in.swiggy.android.dodigitalmenu.ui.bottomsheet.state.a aVar, int i2, List list, h1 h1Var, h1 h1Var2, d dVar) {
        super(2, dVar);
        this.b = aVar;
        this.f46093c = i2;
        this.f46094d = list;
        this.f46095e = h1Var;
        this.f46096f = h1Var2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final d create(Object obj, d dVar) {
        return new EnterPinScreenKt$EnterPinScreen$2$1(this.b, this.f46093c, this.f46094d, this.f46095e, this.f46096f, dVar);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EnterPinScreenKt$EnterPinScreen$2$1) create((d0) obj, (d) obj2)).invokeSuspend(Unit.f87273a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.f46092a;
        if (i2 == 0) {
            l.b(obj);
            if (this.b.f46106c != null) {
                int i3 = this.f46093c;
                ArrayList arrayList = new ArrayList(i3);
                for (int i4 = 0; i4 < i3; i4++) {
                    arrayList.add("");
                }
                this.f46095e.setValue(arrayList);
                this.f46096f.setValue(Boolean.TRUE);
                this.f46092a = 1;
                if (n.l(100L, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return Unit.f87273a;
        }
        if (i2 != 1) {
            e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        l.b(obj);
        r.a((r) this.f46094d.get(0));
        return Unit.f87273a;
    }
}
