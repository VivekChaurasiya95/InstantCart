package in.swiggy.android.composer.common;

import androidx.compose.runtime.i0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class t implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37746a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ t(int i2, Function1 function1) {
        this.f37746a = i2;
        this.b = function1;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f37746a) {
            case 0:
                androidx.compose.ui.q qVar = (androidx.compose.ui.q) obj;
                ((Integer) obj3).getClass();
                qVar.getClass();
                i0 i0Var = (i0) ((androidx.compose.runtime.m) obj2);
                i0Var.j0(-110483488);
                ((a) i0Var.k(r.f37744a)).getClass();
                i0Var.s(false);
                return qVar;
            default:
                ((Boolean) obj).booleanValue();
                ((String) obj3).getClass();
                this.b.invoke(Boolean.TRUE);
                return Unit.f87273a;
        }
    }
}
