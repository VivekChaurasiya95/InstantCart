package in.swiggy.android.dosplitbill.presentation.ui.components;

import androidx.compose.foundation.layout.n2;
import androidx.compose.foundation.layout.r;
import androidx.compose.foundation.layout.z2;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.k;
import androidx.compose.runtime.m;
import androidx.compose.runtime.t;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.q;
import defpackage.w;
import in.swiggy.android.dls.compose.superbutton.ButtonElevationConfig;
import in.swiggy.android.dls.compose.superbutton.i;
import in.swiggy.android.dls.compose.superbutton.o;
import in.swiggy.android.dls.compose.superbutton.y;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class g implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47327a = 0;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f47328c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function0 f47329d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f47330e;

    public /* synthetic */ g(q qVar, boolean z, String str, Function0 function0) {
        this.f47330e = qVar;
        this.f47328c = z;
        this.b = str;
        this.f47329d = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f47327a) {
            case 0:
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    q qVarK = z2.k(n.b);
                    z0 z0VarD = r.d(androidx.compose.ui.b.f6879a, false);
                    int iJ = t.j(i0Var);
                    k kVarM = i0Var.m();
                    q qVarD = j.d(i0Var, qVarK);
                    androidx.compose.ui.node.g.N0.getClass();
                    Function0 function0 = androidx.compose.ui.node.f.b;
                    i0Var.n0();
                    if (i0Var.S) {
                        i0Var.l(function0);
                    } else {
                        i0Var.w0();
                    }
                    androidx.compose.runtime.j.r(i0Var, z0VarD, androidx.compose.ui.node.f.f7797g);
                    androidx.compose.runtime.j.r(i0Var, kVarM, androidx.compose.ui.node.f.f7796f);
                    Function2 function2 = androidx.compose.ui.node.f.f7800j;
                    if (i0Var.S || !Intrinsics.e(i0Var.U(), Integer.valueOf(iJ))) {
                        w.A(iJ, i0Var, iJ, function2);
                    }
                    androidx.compose.runtime.j.r(i0Var, qVarD, androidx.compose.ui.node.f.f7794d);
                    in.swiggy.android.instamart_widgets.di.b.i(new y(new o(null), in.swiggy.android.dls.compose.superbutton.k.b, in.swiggy.android.dls.compose.superbutton.a.f44472c, this.f47328c ? in.swiggy.android.dls.compose.superbutton.e.f44492a : in.swiggy.android.dls.compose.superbutton.d.f44487a, in.swiggy.android.dls.compose.superbutton.w.f44519a, in.swiggy.android.dls.compose.superbutton.r.b, ButtonElevationConfig.OFF, this.b, (String) null, (i) null, this.f47329d, 1792), androidx.compose.foundation.layout.k.n(n2.e(this.f47330e, 1.0f), 16.0f, 18.0f, 16.0f, 12.0f), null, null, null, null, i0Var, 0, 60);
                    i0Var.s(true);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                com.payu.crashlogger.e.i(this.b, this.f47328c, this.f47329d, this.f47330e, (m) obj, androidx.compose.runtime.j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ g(String str, boolean z, Function0 function0, q qVar, int i2) {
        this.b = str;
        this.f47328c = z;
        this.f47329d = function0;
        this.f47330e = qVar;
    }
}
