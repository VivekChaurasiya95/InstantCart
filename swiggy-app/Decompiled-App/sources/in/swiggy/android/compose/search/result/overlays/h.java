package in.swiggy.android.compose.search.result.overlays;

import androidx.compose.foundation.layout.n1;
import androidx.compose.foundation.layout.n2;
import androidx.compose.runtime.w0;
import in.swiggy.android.compose.screen.host.le;
import in.swiggy.android.compose.screen.host.r1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class h implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f37044a;
    public final /* synthetic */ m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f37045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f37046d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.animation.core.b f37047e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f37048f;

    public /* synthetic */ h(m mVar, long j2, float f2, androidx.compose.animation.core.b bVar, boolean z, int i2) {
        this.f37044a = i2;
        this.b = mVar;
        this.f37045c = j2;
        this.f37046d = f2;
        this.f37047e = bVar;
        this.f37048f = z;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f37044a) {
            case 0:
                androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    in.swiggy.android.dls.compose.theme.j.a(null, androidx.compose.runtime.internal.g.d(1660158234, new h(this.b, this.f37045c, this.f37046d, this.f37047e, this.f37048f, 1), i0Var), i0Var, 48, 1);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                androidx.compose.runtime.m mVar2 = (androidx.compose.runtime.m) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                androidx.compose.runtime.i0 i0Var2 = (androidx.compose.runtime.i0) mVar2;
                if (i0Var2.Z(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    long j2 = this.f37045c;
                    boolean zF = i0Var2.f(j2);
                    Object objU = i0Var2.U();
                    w0 w0Var = androidx.compose.runtime.l.f6605a;
                    if (zF || objU == w0Var) {
                        objU = new androidx.compose.foundation.text.c(j2, 10);
                        i0Var2.t0(objU);
                    }
                    androidx.compose.ui.q qVarA = androidx.compose.ui.n.b;
                    androidx.compose.ui.q qVarS = n2.s(n1.f(qVarA, (Function1) objU), this.f37046d);
                    androidx.compose.animation.core.b bVar = this.f37047e;
                    boolean zI = i0Var2.i(bVar);
                    Object objU2 = i0Var2.U();
                    if (zI || objU2 == w0Var) {
                        objU2 = new g(bVar, 1);
                        i0Var2.t0(objU2);
                    }
                    androidx.compose.ui.q qVarH = androidx.compose.ui.graphics.i0.h(qVarS, (Function1) objU2);
                    m mVar3 = this.b;
                    boolean zG = i0Var2.g(mVar3);
                    Object objU3 = i0Var2.U();
                    if (zG || objU3 == w0Var) {
                        objU3 = androidx.camera.camera2.internal.l.e(i0Var2);
                    }
                    androidx.compose.foundation.interaction.l lVar = (androidx.compose.foundation.interaction.l) objU3;
                    Object objU4 = i0Var2.U();
                    if (objU4 == w0Var) {
                        objU4 = new r1(29);
                        i0Var2.t0(objU4);
                    }
                    androidx.compose.ui.q qVarI = androidx.compose.foundation.p.i(qVarH, lVar, null, false, null, null, (Function0) objU4, 28);
                    if (this.f37048f) {
                        i0Var2.j0(1979226402);
                    } else {
                        i0Var2.j0(1979227153);
                        Object objU5 = i0Var2.U();
                        if (objU5 == w0Var) {
                            objU5 = new le(17);
                            i0Var2.t0(objU5);
                        }
                        qVarA = androidx.compose.ui.semantics.r.a(qVarA, (Function1) objU5);
                    }
                    i0Var2.s(false);
                    l.a(mVar3, qVarI.then(qVarA), i0Var2, 0);
                } else {
                    i0Var2.c0();
                }
                break;
        }
        return Unit.f87273a;
    }
}
