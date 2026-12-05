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
import in.swiggy.android.compose.search.result.filters.j0;
import in.swiggy.android.composer.common.w;
import in.swiggy.android.feature.fingerprint.e;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38955a = 1;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f38956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f38957d;

    public /* synthetic */ a(int i2, int i3, int i4, Function1 function1) {
        this.b = i2;
        this.f38956c = i3;
        this.f38957d = function1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i2 = this.f38955a;
        Function1 function1 = this.f38957d;
        int i3 = this.f38956c;
        int i4 = this.b;
        switch (i2) {
            case 0:
                m mVar = (m) obj;
                int iIntValue = ((Integer) obj2).intValue();
                i0 i0Var = (i0) mVar;
                if (i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
                    Object[] objArr = new Object[0];
                    Object objU = i0Var.U();
                    w0 w0Var = l.f6605a;
                    if (objU == w0Var) {
                        objU = new in.swiggy.android.composer.feature.referral.ui.pop.a(5);
                        i0Var.t0(objU);
                    }
                    h1 h1Var = (h1) k.d(objArr, (Function0) objU, i0Var, 48);
                    if (((Boolean) h1Var.getValue()).booleanValue()) {
                        i0Var.j0(1579268588);
                        long j2 = (((long) i4) << 32) | (((long) i3) & 4294967295L);
                        v vVar = new v(25, false, true, true);
                        boolean zG = i0Var.g(h1Var) | i0Var.g(function1);
                        Object objU2 = i0Var.U();
                        if (zG || objU2 == w0Var) {
                            objU2 = new in.swiggy.android.composer.feature.referral.ui.i0(h1Var, function1, 1);
                            i0Var.t0(objU2);
                        }
                        w.a(null, j2, (Function0) objU2, vVar, g.d(2017368284, new j0(24, h1Var, function1), i0Var), i0Var, 27648, 1);
                    } else {
                        i0Var.j0(1577315185);
                    }
                    i0Var.s(false);
                } else {
                    i0Var.c0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                e.b(i4, i3, function1, (m) obj, j.t(1));
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ a(int i2, int i3, Function1 function1) {
        this.b = i2;
        this.f38956c = i3;
        this.f38957d = function1;
    }
}
