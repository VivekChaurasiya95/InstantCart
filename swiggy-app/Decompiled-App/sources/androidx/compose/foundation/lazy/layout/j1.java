package androidx.compose.foundation.lazy.layout;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j1 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4009a;
    public final /* synthetic */ k1 b;

    public /* synthetic */ j1(k1 k1Var, int i2) {
        this.f4009a = i2;
        this.b = k1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f4009a;
        k1 k1Var = this.b;
        switch (i2) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                o0 o0Var = (o0) k1Var.o.invoke();
                if (iIntValue < 0 || iIntValue >= o0Var.b()) {
                    StringBuilder sbR = defpackage.w.r(iIntValue, "Can't scroll to index ", ", it is out of bounds [0, ");
                    sbR.append(o0Var.b());
                    sbR.append(')');
                    androidx.compose.foundation.internal.a.a(sbR.toString());
                }
                kotlinx.coroutines.n.w(k1Var.O0(), null, null, new LazyLayoutSemanticsModifierNode$updateCachedSemanticsValues$3$2(k1Var, iIntValue, null), 3);
                return Boolean.TRUE;
            default:
                o0 o0Var2 = (o0) k1Var.o.invoke();
                int iB = o0Var2.b();
                int i3 = 0;
                while (i3 < iB) {
                    if (o0Var2.d(i3).equals(obj)) {
                        return Integer.valueOf(i3);
                    }
                    i3++;
                }
                i3 = -1;
                return Integer.valueOf(i3);
        }
    }
}
