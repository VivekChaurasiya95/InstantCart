package in.swiggy.android.dls.compose.tooltip;

import androidx.compose.runtime.h1;
import androidx.compose.ui.layout.c0;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.unit.l;
import androidx.compose.ui.window.u;
import androidx.work.impl.model.p;
import com.facebook.internal.x;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f44910a;
    public final /* synthetic */ c0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h1 f44911c;

    public c(i iVar, c0 c0Var, h1 h1Var) {
        this.f44910a = iVar;
        this.b = c0Var;
        this.f44911c = h1Var;
    }

    @Override // androidx.compose.ui.window.u
    public final long a(l lVar, long j2, LayoutDirection layoutDirection, long j3) {
        int iB;
        float f2;
        int i2;
        int i3;
        long j4;
        long j5;
        int iC;
        lVar.getClass();
        layoutDirection.getClass();
        i iVar = this.f44910a;
        c0 c0Var = this.b;
        if (c0Var != null && c0Var.f()) {
            androidx.compose.ui.geometry.c cVarQ = x.q(c0Var, true);
            long j6 = iVar.f44927g;
            ArrowPosition arrowPosition = iVar.f44922a;
            int i4 = d.f44912a[iVar.b.ordinal()];
            if (i4 != 1) {
                if (i4 != 2) {
                    if (i4 == 3) {
                        i3 = ((int) (cVarQ.f6993a - ((int) (j3 >> 32)))) + ((int) (j6 >> 32));
                        iC = e.c(cVarQ, (int) (j3 & 4294967295L), arrowPosition);
                    } else {
                        if (i4 != 4) {
                            p.j();
                            return 0L;
                        }
                        i3 = ((int) cVarQ.f6994c) + ((int) (j6 >> 32));
                        iC = e.c(cVarQ, (int) (j3 & 4294967295L), arrowPosition);
                    }
                    i2 = iC + ((int) (j6 & 4294967295L));
                } else {
                    iB = e.b(cVarQ, (int) (j3 >> 32), arrowPosition);
                    f2 = cVarQ.b - ((int) (j3 & 4294967295L));
                }
                j4 = ((long) i3) << 32;
                j5 = i2;
            } else {
                iB = e.b(cVarQ, (int) (j3 >> 32), arrowPosition);
                f2 = cVarQ.f6995d;
            }
            i2 = ((int) f2) + ((int) (j6 & 4294967295L));
            i3 = iB + ((int) (j6 >> 32));
            j4 = ((long) i3) << 32;
            j5 = i2;
        } else {
            long j7 = iVar.f44927g;
            j4 = ((long) ((int) (j7 >> 32))) << 32;
            j5 = (int) (j7 & 4294967295L);
        }
        androidx.compose.ui.unit.k kVar = new androidx.compose.ui.unit.k((j5 & 4294967295L) | j4);
        h1 h1Var = this.f44911c;
        h1Var.setValue(kVar);
        return ((androidx.compose.ui.unit.k) h1Var.getValue()).f8732a;
    }
}
