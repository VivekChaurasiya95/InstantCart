package androidx.compose.foundation.text;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4560a;
    public final /* synthetic */ androidx.compose.foundation.text.selection.p0 b;

    public /* synthetic */ a0(androidx.compose.foundation.text.selection.p0 p0Var, int i2) {
        this.f4560a = i2;
        this.b = p0Var;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x012a  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        androidx.compose.ui.geometry.c cVar;
        androidx.compose.ui.layout.c0 c0VarC;
        float f2;
        char c2;
        float fIntBitsToFloat;
        long j2;
        float fIntBitsToFloat2;
        androidx.compose.ui.layout.c0 c0VarC2;
        androidx.compose.ui.layout.c0 c0VarC3;
        androidx.compose.ui.layout.c0 c0VarC4;
        androidx.compose.ui.layout.c0 c0VarC5;
        int i2 = this.f4560a;
        int i3 = 0;
        androidx.compose.foundation.text.selection.p0 p0Var = this.b;
        switch (i2) {
            case 0:
                return new o0(p0Var, i3);
            default:
                androidx.compose.ui.layout.c0 c0Var = (androidx.compose.ui.layout.c0) obj;
                i1 i1Var = p0Var.f5195d;
                androidx.compose.ui.geometry.c cVar2 = androidx.compose.ui.geometry.c.f6992e;
                if (i1Var == null) {
                    cVar = cVar2;
                } else {
                    if (i1Var.p) {
                        i1Var = null;
                    }
                    if (i1Var != null) {
                        androidx.compose.ui.text.input.r rVar = p0Var.b;
                        long j3 = p0Var.o().b;
                        int i4 = androidx.compose.ui.text.a1.f8308c;
                        int iB = rVar.b((int) (j3 >> 32));
                        int iB2 = p0Var.b.b((int) (p0Var.o().b & 4294967295L));
                        i1 i1Var2 = p0Var.f5195d;
                        long jE0 = 0;
                        long jE1 = (i1Var2 == null || (c0VarC5 = i1Var2.c()) == null) ? 0L : c0VarC5.e0(p0Var.m(true));
                        i1 i1Var3 = p0Var.f5195d;
                        if (i1Var3 != null && (c0VarC4 = i1Var3.c()) != null) {
                            jE0 = c0VarC4.e0(p0Var.m(false));
                        }
                        i1 i1Var4 = p0Var.f5195d;
                        if (i1Var4 == null || (c0VarC3 = i1Var4.c()) == null) {
                            f2 = 0.0f;
                            c2 = ' ';
                            fIntBitsToFloat = 0.0f;
                        } else {
                            m2 m2VarD = i1Var.d();
                            f2 = 0.0f;
                            c2 = ' ';
                            fIntBitsToFloat = Float.intBitsToFloat((int) (c0VarC3.e0((((long) Float.floatToRawIntBits(m2VarD != null ? m2VarD.f4920a.c(iB).b : 0.0f)) & 4294967295L) | (((long) Float.floatToRawIntBits(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO)) << 32)) & 4294967295L));
                        }
                        i1 i1Var5 = p0Var.f5195d;
                        if (i1Var5 == null || (c0VarC2 = i1Var5.c()) == null) {
                            j2 = 4294967295L;
                            fIntBitsToFloat2 = f2;
                        } else {
                            m2 m2VarD2 = i1Var.d();
                            j2 = 4294967295L;
                            fIntBitsToFloat2 = Float.intBitsToFloat((int) (c0VarC2.e0((((long) Float.floatToRawIntBits(f2)) << c2) | (((long) Float.floatToRawIntBits(m2VarD2 != null ? m2VarD2.f4920a.c(iB2).b : f2)) & 4294967295L)) & 4294967295L));
                        }
                        int i5 = (int) (jE1 >> c2);
                        int i6 = (int) (jE0 >> c2);
                        cVar = new androidx.compose.ui.geometry.c(Math.min(Float.intBitsToFloat(i5), Float.intBitsToFloat(i6)), Math.min(fIntBitsToFloat, fIntBitsToFloat2), Math.max(Float.intBitsToFloat(i5), Float.intBitsToFloat(i6)), (i1Var.f4756a.f5011g.l0() * 25.0f) + Math.max(Float.intBitsToFloat((int) (jE1 & j2)), Float.intBitsToFloat((int) (jE0 & j2))));
                    } else {
                        cVar = cVar2;
                    }
                }
                i1 i1Var6 = p0Var.f5195d;
                if (i1Var6 == null || (c0VarC = i1Var6.c()) == null) {
                    return null;
                }
                return (c0VarC.f() && c0Var.f()) ? kotlin.jvm.internal.u.a(c0Var.d(com.facebook.internal.x.O(c0VarC), cVar.d()), cVar.c()) : cVar2;
        }
    }
}
