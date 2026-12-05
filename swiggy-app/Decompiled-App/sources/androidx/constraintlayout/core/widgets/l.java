package androidx.constraintlayout.core.widgets;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean[] f9198a = new boolean[3];

    public static void a(f fVar, androidx.constraintlayout.core.c cVar, e eVar) {
        eVar.p = -1;
        c cVar2 = eVar.N;
        c cVar3 = eVar.M;
        c cVar4 = eVar.K;
        c cVar5 = eVar.L;
        c cVar6 = eVar.J;
        eVar.q = -1;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = fVar.U[0];
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
        if (constraintWidget$DimensionBehaviour != constraintWidget$DimensionBehaviour2 && eVar.U[0] == ConstraintWidget$DimensionBehaviour.MATCH_PARENT) {
            int i2 = cVar6.f9169g;
            int iS = fVar.s() - cVar5.f9169g;
            cVar6.f9171i = cVar.k(cVar6);
            cVar5.f9171i = cVar.k(cVar5);
            cVar.d(cVar6.f9171i, i2);
            cVar.d(cVar5.f9171i, iS);
            eVar.p = 2;
            eVar.a0 = i2;
            int i3 = iS - i2;
            eVar.W = i3;
            int i4 = eVar.d0;
            if (i3 < i4) {
                eVar.W = i4;
            }
        }
        if (fVar.U[1] == constraintWidget$DimensionBehaviour2 || eVar.U[1] != ConstraintWidget$DimensionBehaviour.MATCH_PARENT) {
            return;
        }
        int i5 = cVar4.f9169g;
        int iM = fVar.m() - cVar3.f9169g;
        cVar4.f9171i = cVar.k(cVar4);
        cVar3.f9171i = cVar.k(cVar3);
        cVar.d(cVar4.f9171i, i5);
        cVar.d(cVar3.f9171i, iM);
        if (eVar.c0 > 0 || eVar.i0 == 8) {
            androidx.constraintlayout.core.g gVarK = cVar.k(cVar2);
            cVar2.f9171i = gVarK;
            cVar.d(gVarK, eVar.c0 + i5);
        }
        eVar.q = 2;
        eVar.b0 = i5;
        int i6 = iM - i5;
        eVar.X = i6;
        int i7 = eVar.e0;
        if (i6 < i7) {
            eVar.X = i7;
        }
    }

    public static final boolean b(int i2, int i3) {
        return (i2 & i3) == i3;
    }
}
