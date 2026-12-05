package in.swiggy.android.composer.feature.referral.ui;

import androidx.compose.material.s2;
import androidx.compose.ui.layout.b1;
import androidx.compose.ui.layout.t1;
import androidx.compose.ui.layout.y0;
import kotlin.Unit;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class v implements kotlin.jvm.functions.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38764a;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f38765c;

    public /* synthetic */ v(float f2, float f3, int i2) {
        this.f38764a = i2;
        this.b = f2;
        this.f38765c = f3;
    }

    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i2 = this.f38764a;
        float f2 = this.f38765c;
        float f3 = this.b;
        switch (i2) {
            case 0:
                ((Integer) obj3).intValue();
                ((androidx.compose.animation.p) obj).getClass();
                c.n(f3, f2, (androidx.compose.runtime.m) obj2, 0);
                return Unit.f87273a;
            default:
                b1 b1Var = (b1) obj;
                y0 y0Var = (y0) obj2;
                androidx.compose.ui.unit.b bVar = (androidx.compose.ui.unit.b) obj3;
                b1Var.getClass();
                y0Var.getClass();
                int iS = b1Var.S(f3);
                if (iS < 0) {
                    iS = 0;
                }
                int iS2 = b1Var.S(f2);
                if (iS2 < 0) {
                    iS2 = 0;
                }
                int i3 = iS2 + iS;
                long j2 = bVar.f8722a;
                Integer numValueOf = androidx.compose.ui.unit.b.e(j2) ? Integer.valueOf(androidx.compose.ui.unit.b.i(j2)) : null;
                int iIntValue = (numValueOf != null ? numValueOf.intValue() : androidx.compose.ui.unit.b.i(j2)) + i3;
                long j3 = bVar.f8722a;
                int i4 = iIntValue < 0 ? 0 : iIntValue;
                if (!androidx.compose.ui.unit.b.e(j3)) {
                    iIntValue = androidx.compose.ui.unit.b.i(j2);
                }
                t1 t1VarR = y0Var.R(androidx.compose.ui.unit.b.b(j3, i4, iIntValue, 0, 0, 12));
                return b1Var.c0(numValueOf != null ? numValueOf.intValue() : t1VarR.f7711a, t1VarR.b, kotlin.collections.p0.c(), new s2(iS, 4, t1VarR));
        }
    }
}
