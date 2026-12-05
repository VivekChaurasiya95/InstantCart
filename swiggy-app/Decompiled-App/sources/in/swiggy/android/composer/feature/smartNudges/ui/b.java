package in.swiggy.android.composer.feature.smartNudges.ui;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.g;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.saveable.k;
import androidx.compose.runtime.w0;
import androidx.compose.ui.window.v;
import in.swiggy.android.compose.search.result.overlays.s;
import in.swiggy.android.composer.common.w;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38958a = 0;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f38959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f38960d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f38961e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function0 f38962f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Function0 f38963g;

    public /* synthetic */ b(int i2, int i3, String str, String str2, Function0 function0, Function0 function1) {
        this.f38960d = i2;
        this.f38961e = i3;
        this.f38962f = function0;
        this.b = str;
        this.f38963g = function1;
        this.f38959c = str2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f38958a) {
            case 0:
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    Object[] objArr = new Object[0];
                    Object objU = i0Var.U();
                    w0 w0Var = l.f6605a;
                    if (objU == w0Var) {
                        objU = new in.swiggy.android.composer.feature.referral.ui.pop.a(6);
                        i0Var.t0(objU);
                    }
                    h1 h1Var = (h1) k.d(objArr, (Function0) objU, i0Var, 48);
                    if (((Boolean) h1Var.getValue()).booleanValue()) {
                        i0Var.j0(-2111323110);
                        long j2 = (((long) this.f38960d) << 32) | (((long) this.f38961e) & 4294967295L);
                        v vVar = new v(25, false, true, true);
                        boolean zG = i0Var.g(h1Var);
                        Function0 function0 = this.f38962f;
                        boolean zG2 = zG | i0Var.g(function0);
                        Object objU2 = i0Var.U();
                        if (zG2 || objU2 == w0Var) {
                            objU2 = new s(h1Var, function0, 2);
                            i0Var.t0(objU2);
                        }
                        w.a(null, j2, (Function0) objU2, vVar, g.d(383862657, new com.swiggy.android.dw.renderer.compose.view.k(this.b, h1Var, function0, this.f38963g, this.f38959c, 16), i0Var), i0Var, 27648, 1);
                    } else {
                        i0Var.j0(-2113796724);
                    }
                    i0Var.s(false);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                in.swiggy.android.widget.grid.meals.view.di.a.c(this.b, this.f38959c, this.f38960d, this.f38961e, this.f38962f, this.f38963g, (m) obj, j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ b(String str, String str2, int i2, int i3, Function0 function0, Function0 function1, int i4) {
        this.b = str;
        this.f38959c = str2;
        this.f38960d = i2;
        this.f38961e = i3;
        this.f38962f = function0;
        this.f38963g = function1;
    }
}
