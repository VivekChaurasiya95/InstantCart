package androidx.constraintlayout.core.widgets;

/* JADX INFO: loaded from: classes.dex */
public abstract class n extends k {
    public int w0 = 0;
    public int x0 = 0;
    public int y0 = 0;
    public int z0 = 0;
    public int A0 = 0;
    public int B0 = 0;
    public boolean C0 = false;
    public int D0 = 0;
    public int E0 = 0;
    public final androidx.constraintlayout.core.widgets.analyzer.b F0 = new androidx.constraintlayout.core.widgets.analyzer.b();
    public androidx.constraintlayout.core.widgets.analyzer.c G0 = null;

    @Override // androidx.constraintlayout.core.widgets.k
    public final void X() {
        for (int i2 = 0; i2 < this.v0; i2++) {
            e eVar = this.u0[i2];
            if (eVar != null) {
                eVar.G = true;
            }
        }
    }

    public abstract void Y(int i2, int i3, int i4, int i5);

    public final void Z(e eVar, ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour, int i2, ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2, int i3) {
        androidx.constraintlayout.core.widgets.analyzer.c cVar;
        e eVar2;
        while (true) {
            cVar = this.G0;
            if (cVar != null || (eVar2 = this.V) == null) {
                break;
            } else {
                this.G0 = ((f) eVar2).y0;
            }
        }
        androidx.constraintlayout.core.widgets.analyzer.b bVar = this.F0;
        bVar.f9100a = constraintWidget$DimensionBehaviour;
        bVar.b = constraintWidget$DimensionBehaviour2;
        bVar.f9101c = i2;
        bVar.f9102d = i3;
        cVar.b(eVar, bVar);
        eVar.S(bVar.f9103e);
        eVar.N(bVar.f9104f);
        eVar.F = bVar.f9106h;
        eVar.K(bVar.f9105g);
    }
}
