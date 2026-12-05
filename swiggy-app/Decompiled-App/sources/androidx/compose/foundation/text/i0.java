package androidx.compose.foundation.text;

import androidx.compose.runtime.w2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4755a;
    public final /* synthetic */ i1 b;

    public /* synthetic */ i0(i1 i1Var, int i2) {
        this.f4755a = i2;
        this.b = i1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f4755a;
        i1 i1Var = this.b;
        switch (i2) {
            case 0:
                androidx.compose.ui.layout.c0 c0Var = (androidx.compose.ui.layout.c0) obj;
                m2 m2VarD = i1Var.d();
                if (m2VarD != null) {
                    m2VarD.f4921c = c0Var;
                }
                return Unit.f87273a;
            case 1:
                androidx.compose.runtime.h1 h1Var = i1Var.t;
                androidx.compose.ui.text.input.y yVar = (androidx.compose.ui.text.input.y) obj;
                String str = yVar.f8540a.b;
                androidx.compose.ui.text.h hVar = i1Var.f4764j;
                if (!Intrinsics.e(str, hVar != null ? hVar.b : null)) {
                    ((w2) i1Var.f4765k).setValue(HandleState.None);
                    if (((Boolean) ((w2) h1Var).getValue()).booleanValue()) {
                        ((w2) h1Var).setValue(Boolean.FALSE);
                    } else {
                        ((w2) i1Var.s).setValue(Boolean.FALSE);
                    }
                }
                long j2 = androidx.compose.ui.text.a1.b;
                i1Var.f(j2);
                i1Var.e(j2);
                i1Var.u.invoke(yVar);
                androidx.compose.runtime.y1 y1Var = i1Var.b;
                androidx.compose.runtime.z1 z1Var = y1Var.f6837a;
                if (z1Var != null) {
                    z1Var.c(y1Var, null);
                }
                return Unit.f87273a;
            case 2:
                i1Var.r.b(((androidx.compose.ui.text.input.i) obj).f8513a);
                return Unit.f87273a;
            case 3:
                return Boolean.valueOf(i1Var.r.b(((androidx.compose.ui.text.input.i) obj).f8513a));
            default:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                ((w2) i1Var.q).setValue(bool);
                return Unit.f87273a;
        }
    }
}
