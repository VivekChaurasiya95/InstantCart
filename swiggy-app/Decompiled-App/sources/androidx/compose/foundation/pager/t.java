package androidx.compose.foundation.pager;

import androidx.compose.foundation.lazy.layout.o1;
import androidx.compose.foundation.lazy.layout.w0;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class t implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4411a;
    public final /* synthetic */ f0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4412c;

    public /* synthetic */ t(androidx.compose.runtime.a0 a0Var, f0 f0Var) {
        this.f4411a = 4;
        this.f4412c = a0Var;
        this.b = f0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f4411a;
        boolean z = false;
        f0 f0Var = this.b;
        Object obj = this.f4412c;
        switch (i2) {
            case 0:
                kotlinx.coroutines.d0 d0Var = (kotlinx.coroutines.d0) obj;
                if (f0Var.b()) {
                    kotlinx.coroutines.n.w(d0Var, null, null, new PagerKt$pagerSemantics$performBackwardPaging$1(f0Var, null), 3);
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                kotlinx.coroutines.d0 d0Var2 = (kotlinx.coroutines.d0) obj;
                if (f0Var.d()) {
                    kotlinx.coroutines.n.w(d0Var2, null, null, new PagerKt$pagerSemantics$performForwardPaging$1(f0Var, null), 3);
                    z = true;
                }
                return Boolean.valueOf(z);
            case 2:
                kotlinx.coroutines.d0 d0Var3 = (kotlinx.coroutines.d0) obj;
                if (f0Var.b()) {
                    kotlinx.coroutines.n.w(d0Var3, null, null, new PagerKt$pagerSemantics$performBackwardPaging$1(f0Var, null), 3);
                    z = true;
                }
                return Boolean.valueOf(z);
            case 3:
                kotlinx.coroutines.d0 d0Var4 = (kotlinx.coroutines.d0) obj;
                if (f0Var.d()) {
                    kotlinx.coroutines.n.w(d0Var4, null, null, new PagerKt$pagerSemantics$performForwardPaging$1(f0Var, null), 3);
                    z = true;
                }
                return Boolean.valueOf(z);
            default:
                v vVar = (v) ((androidx.compose.runtime.a0) obj).getValue();
                return new w(f0Var, vVar, new o1((IntRange) ((w0) f0Var.f4370d.f1980f).getValue(), vVar));
        }
    }

    public /* synthetic */ t(f0 f0Var, kotlinx.coroutines.d0 d0Var, int i2) {
        this.f4411a = i2;
        this.b = f0Var;
        this.f4412c = d0Var;
    }
}
