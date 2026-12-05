package in.swiggy.android.accounts.components.ui.header;

import androidx.compose.foundation.layout.a0;
import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.z;
import androidx.compose.runtime.i0;
import in.swiggy.android.accounts.components.ui.screen.v;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class i implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29446a = 0;
    public final /* synthetic */ Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f29447c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f29448d;

    public /* synthetic */ i(Function0 function0, Function0 function1, Function0 function2) {
        this.b = function0;
        this.f29447c = function1;
        this.f29448d = function2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f29446a;
        Function0 function0 = this.f29448d;
        Function0 function1 = this.f29447c;
        Function0 function2 = this.b;
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        Integer num = (Integer) obj2;
        switch (i2) {
            case 0:
                int iIntValue = num.intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    androidx.compose.ui.q qVarM = androidx.compose.foundation.layout.k.m(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 8.0f, 1, androidx.compose.foundation.p.d(androidx.compose.ui.draw.n.a(n2.s(androidx.compose.ui.n.b, 112.0f), androidx.compose.foundation.shape.g.b(16.0f)), androidx.compose.ui.graphics.i0.c(4278322700L), androidx.compose.ui.graphics.i0.b));
                    a0 a0VarA = z.a(androidx.compose.foundation.layout.k.f3587c, androidx.compose.ui.b.f6890m, i0Var, 0);
                    int iHashCode = Long.hashCode(i0Var.T);
                    androidx.compose.runtime.internal.k kVarM = i0Var.m();
                    androidx.compose.ui.q qVarD = androidx.compose.ui.j.d(i0Var, qVarM);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function3 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function3);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, a0VarA, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                    androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), androidx.compose.ui.node.f.f7800j);
                    androidx.compose.runtime.j.q(i0Var, androidx.compose.ui.node.f.f7801k);
                    androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                    t.e("Edit Profile", function2, i0Var, 6);
                    androidx.compose.material.l.d(null, androidx.compose.ui.graphics.i0.b(654311423), 1.0f, i0Var, 432, 9);
                    t.e("Settings", function1, i0Var, 6);
                    androidx.compose.material.l.d(null, androidx.compose.ui.graphics.i0.b(654311423), 1.0f, i0Var, 432, 9);
                    t.e("Log out", function0, i0Var, 6);
                    i0Var.s(true);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                num.getClass();
                v.b(function2, function1, function0, mVar, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ i(Function0 function0, Function0 function1, Function0 function2, int i2) {
        this.b = function0;
        this.f29447c = function1;
        this.f29448d = function2;
    }
}
