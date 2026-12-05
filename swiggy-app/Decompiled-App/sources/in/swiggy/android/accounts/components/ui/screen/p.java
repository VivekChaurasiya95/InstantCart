package in.swiggy.android.accounts.components.ui.screen;

import androidx.compose.foundation.lazy.d0;
import androidx.compose.runtime.h1;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.c0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes3.dex */
public final class p implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f29563a;
    public final /* synthetic */ h1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c0 f29564c;

    public p(d0 d0Var, h1 h1Var, c0 c0Var) {
        this.f29563a = d0Var;
        this.b = h1Var;
        this.f29564c = c0Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(boolean z, kotlin.coroutines.d dVar) {
        AccountScreenKt$AccountScreen$4$1$1$emit$1 accountScreenKt$AccountScreen$4$1$1$emit$1;
        if (dVar instanceof AccountScreenKt$AccountScreen$4$1$1$emit$1) {
            accountScreenKt$AccountScreen$4$1$1$emit$1 = (AccountScreenKt$AccountScreen$4$1$1$emit$1) dVar;
            int i2 = accountScreenKt$AccountScreen$4$1$1$emit$1.f29487c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                accountScreenKt$AccountScreen$4$1$1$emit$1.f29487c = i2 - Integer.MIN_VALUE;
            } else {
                accountScreenKt$AccountScreen$4$1$1$emit$1 = new AccountScreenKt$AccountScreen$4$1$1$emit$1(this, dVar);
            }
        } else {
            accountScreenKt$AccountScreen$4$1$1$emit$1 = new AccountScreenKt$AccountScreen$4$1$1$emit$1(this, dVar);
        }
        Object obj = accountScreenKt$AccountScreen$4$1$1$emit$1.f29486a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = accountScreenKt$AccountScreen$4$1$1$emit$1.f29487c;
        if (i3 == 0) {
            kotlin.l.b(obj);
            if (z) {
                int iIntValue = ((Number) this.b.getValue()).intValue();
                accountScreenKt$AccountScreen$4$1$1$emit$1.f29487c = 1;
                if (this.f29563a.f(iIntValue, -28, accountScreenKt$AccountScreen$4$1$1$emit$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return Unit.f87273a;
        }
        if (i3 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        Boolean bool = Boolean.FALSE;
        q0 q0Var = (q0) this.f29564c;
        q0Var.getClass();
        q0Var.l(null, bool);
        return Unit.f87273a;
    }

    @Override // kotlinx.coroutines.flow.h
    public final /* bridge */ /* synthetic */ Object emit(Object obj, kotlin.coroutines.d dVar) {
        return b(((Boolean) obj).booleanValue(), dVar);
    }
}
