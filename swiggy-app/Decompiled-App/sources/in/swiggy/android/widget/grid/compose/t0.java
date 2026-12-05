package in.swiggy.android.widget.grid.compose;

import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class t0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f71757a;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int[] f71758c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.widget.compose.kit.h0 f71759d;

    public /* synthetic */ t0(float f2, int[] iArr, in.swiggy.android.widget.compose.kit.h0 h0Var, int i2) {
        this.f71757a = i2;
        this.b = f2;
        this.f71758c = iArr;
        this.f71759d = h0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f71757a;
        in.swiggy.android.widget.compose.kit.h0 h0Var = this.f71759d;
        int[] iArr = this.f71758c;
        float f2 = this.b;
        androidx.compose.ui.layout.c0 c0Var = (androidx.compose.ui.layout.c0) obj;
        switch (i2) {
            case 0:
                c0Var.getClass();
                androidx.compose.ui.geometry.c cVarQ = com.facebook.internal.x.q(c0Var, true);
                float f3 = cVarQ.b;
                float f4 = cVarQ.f6993a;
                if (c0Var.f() && ((int) (c0Var.g() >> 32)) > 0 && ((int) (c0Var.g() & 4294967295L)) > 0) {
                    float f5 = f3 + f2;
                    int[] iArr2 = {(int) f4, (int) f5, (int) (c0Var.g() >> 32), (int) (c0Var.g() & 4294967295L)};
                    if (!Arrays.equals(iArr2, iArr)) {
                        kotlin.collections.u.h(0, iArr2, 0, iArr, 14);
                        h0Var.f69898k.invoke(new in.swiggy.android.widget.compose.kit.s0((int) (c0Var.g() >> 32), f4, f5, (int) (4294967295L & c0Var.g())));
                    }
                }
                break;
            default:
                c0Var.getClass();
                androidx.compose.ui.geometry.c cVarQ2 = com.facebook.internal.x.q(c0Var, true);
                float f6 = cVarQ2.b;
                float f7 = cVarQ2.f6993a;
                if (c0Var.f() && ((int) (c0Var.g() >> 32)) > 0 && ((int) (c0Var.g() & 4294967295L)) > 0) {
                    float f8 = f6 + f2;
                    int[] iArr3 = {(int) f7, (int) f8, (int) (c0Var.g() >> 32), (int) (c0Var.g() & 4294967295L)};
                    if (!Arrays.equals(iArr3, iArr)) {
                        kotlin.collections.u.h(0, iArr3, 0, iArr, 14);
                        h0Var.f69898k.invoke(new in.swiggy.android.widget.compose.kit.s0((int) (c0Var.g() >> 32), f7, f8, (int) (4294967295L & c0Var.g())));
                    }
                }
                break;
        }
        return Unit.f87273a;
    }
}
