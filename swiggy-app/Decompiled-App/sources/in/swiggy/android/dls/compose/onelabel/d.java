package in.swiggy.android.dls.compose.onelabel;

import androidx.compose.ui.layout.a1;
import androidx.compose.ui.layout.b1;
import androidx.compose.ui.layout.s;
import androidx.compose.ui.layout.s1;
import androidx.compose.ui.layout.t1;
import androidx.compose.ui.layout.y0;
import androidx.compose.ui.layout.z0;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f44464a;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f44465c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f44466d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f44467e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Function2 f44468f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f44469g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ float f44470h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ float f44471i;

    public d(float f2, float f3, float f4, float f5, float f6, Function2 function2, float f7, float f8, float f9) {
        this.f44464a = f2;
        this.b = f3;
        this.f44465c = f4;
        this.f44466d = f5;
        this.f44467e = f6;
        this.f44468f = function2;
        this.f44469g = f7;
        this.f44470h = f8;
        this.f44471i = f9;
    }

    @Override // androidx.compose.ui.layout.z0
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final a1 mo3measure3p2s80s(b1 b1Var, List list, long j2) {
        b1Var.getClass();
        list.getClass();
        final int iD = r.d(b1Var.S(this.f44464a), androidx.compose.ui.unit.b.j(j2), androidx.compose.ui.unit.b.h(j2));
        int iMin = Math.min(b1Var.S(this.b), androidx.compose.ui.unit.b.i(j2));
        final int iS = b1Var.S(this.f44465c);
        int iS2 = b1Var.S(this.f44466d);
        int iS3 = b1Var.S(this.f44467e);
        final t1 t1VarR = ((y0) list.get(0)).R(androidx.compose.ui.unit.b.a(0, iMin, 0, iD));
        int i2 = (((iMin - iS) - t1VarR.f7711a) - iS2) - iS3;
        if (i2 < 0) {
            i2 = 0;
        }
        long jA = androidx.compose.ui.unit.b.a(0, i2, 0, iD);
        final t1 t1VarR2 = ((y0) list.get(1)).R(jA);
        final t1 t1VarR3 = this.f44468f != null ? ((y0) list.get(2)).R(jA) : null;
        int iMax = t1VarR.f7711a + iS + iS2 + Math.max(t1VarR2.f7711a, t1VarR3 != null ? t1VarR3.f7711a : 0) + iS3;
        int iK = androidx.compose.ui.unit.b.k(j2);
        if (iMax < iK) {
            iMax = iK;
        }
        if (iMax <= iMin) {
            iMin = iMax;
        }
        final int i3 = t1VarR.f7711a + iS + iS2;
        final float f2 = this.f44469g;
        final float f3 = this.f44470h;
        final float f4 = this.f44471i;
        return b1Var.c0(iMin, iD, p0.c(), new Function1() { // from class: in.swiggy.android.dls.compose.onelabel.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                s1 s1Var = (s1) obj;
                s1Var.getClass();
                t1 t1Var = t1VarR;
                int i4 = t1Var.b;
                int i5 = iD;
                s1.k(s1Var, t1Var, iS, (i5 - i4) / 2);
                t1 t1Var2 = t1VarR3;
                t1 t1Var3 = t1VarR2;
                int i6 = i3;
                if (t1Var2 == null) {
                    s1.k(s1Var, t1Var3, i6, (i5 - t1Var3.b) / 2);
                } else {
                    float f5 = f2;
                    int iS4 = s1Var.S(f3) + s1Var.S(f5);
                    int iS5 = s1Var.S(f5);
                    s sVar = androidx.compose.ui.layout.b.f7615a;
                    int iG0 = t1Var3.g0(sVar);
                    if (iG0 == Integer.MIN_VALUE) {
                        iG0 = t1Var3.b;
                    }
                    int i7 = iG0 + iS5;
                    int iG1 = t1Var2.g0(sVar);
                    if (iG1 == Integer.MIN_VALUE) {
                        iG1 = t1Var2.b;
                    }
                    int iS6 = s1Var.S(f4);
                    s1.k(s1Var, t1Var3, i6, iS4);
                    s1.k(s1Var, t1Var2, i6, iS6 + (i7 - iG1));
                }
                return Unit.f87273a;
            }
        });
    }
}
