package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.i1;
import androidx.compose.ui.node.f0;
import androidx.compose.ui.node.i0;
import androidx.compose.ui.platform.f2;
import androidx.compose.ui.platform.j1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4802a;
    public final /* synthetic */ g b;

    public /* synthetic */ d(g gVar, int i2) {
        this.f4802a = i2;
        this.b = gVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        androidx.compose.ui.autofill.c cVar;
        f2 f2Var;
        int i2 = this.f4802a;
        g gVar = this.b;
        switch (i2) {
            case 0:
                gVar.w.h(true);
                break;
            case 1:
                gVar.w.d(true);
                break;
            case 2:
                gVar.w.f();
                break;
            case 3:
                f0 f0VarJ = androidx.compose.ui.node.k.j(gVar);
                if (!f0VarJ.u) {
                    androidx.compose.ui.platform.u uVar = (androidx.compose.ui.platform.u) i0.a(f0VarJ);
                    if (androidx.compose.ui.platform.u.f() && (cVar = uVar.N) != null) {
                        cVar.c(f0VarJ);
                    }
                }
                return Unit.f87273a;
            case 4:
                gVar.w.q();
                break;
            case 5:
                gVar.s.w.b.r.b(gVar.x.f8518e);
                break;
            default:
                i1 i1Var = gVar.s;
                androidx.compose.ui.focus.r rVar = gVar.y;
                boolean z = gVar.t;
                if (!i1Var.b()) {
                    androidx.compose.ui.focus.r.a(rVar);
                } else if (!z && (f2Var = i1Var.f4757c) != null) {
                    ((j1) f2Var).b();
                }
                return Boolean.TRUE;
        }
        return Boolean.TRUE;
    }
}
