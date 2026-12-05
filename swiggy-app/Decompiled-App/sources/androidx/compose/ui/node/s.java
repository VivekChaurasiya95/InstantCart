package androidx.compose.ui.node;

/* JADX INFO: loaded from: classes3.dex */
public final class s extends o0 {
    public s(t tVar) {
        super(tVar);
    }

    @Override // androidx.compose.ui.layout.y0
    public final int H(int i2) {
        androidx.compose.foundation.text.input.internal.n nVarU = this.p.p.u();
        androidx.compose.ui.layout.z0 z0VarC = nVarU.c();
        f0 f0Var = (f0) nVarU.b;
        return z0VarC.minIntrinsicWidth((g1) f0Var.G.f7781e, f0Var.l(), i2);
    }

    @Override // androidx.compose.ui.node.n0
    public final int I0(androidx.compose.ui.layout.a aVar) {
        q0 q0Var = this.p.p.H.q;
        q0Var.getClass();
        k0 k0Var = q0Var.s;
        if (!q0Var.f7861k) {
            j0 j0Var = q0Var.f7856f;
            if (j0Var.f7821d == LayoutNode$LayoutState.LookaheadMeasuring) {
                k0Var.f7768f = true;
                if (k0Var.b) {
                    j0Var.f7823f = true;
                    j0Var.f7824g = true;
                }
            } else {
                k0Var.f7769g = true;
            }
        }
        s sVar = q0Var.D().Y;
        if (sVar != null) {
            sVar.f7850k = true;
        }
        q0Var.t();
        s sVar2 = q0Var.D().Y;
        if (sVar2 != null) {
            sVar2.f7850k = false;
        }
        Integer num = (Integer) k0Var.f7771i.get(aVar);
        int iIntValue = num != null ? num.intValue() : Integer.MIN_VALUE;
        this.u.h(iIntValue, aVar);
        return iIntValue;
    }

    @Override // androidx.compose.ui.layout.y0
    public final int O(int i2) {
        androidx.compose.foundation.text.input.internal.n nVarU = this.p.p.u();
        androidx.compose.ui.layout.z0 z0VarC = nVarU.c();
        f0 f0Var = (f0) nVarU.b;
        return z0VarC.maxIntrinsicWidth((g1) f0Var.G.f7781e, f0Var.l(), i2);
    }

    @Override // androidx.compose.ui.layout.y0
    public final androidx.compose.ui.layout.t1 R(long j2) {
        F0(j2);
        g1 g1Var = this.p;
        androidx.compose.runtime.collection.c cVarZ = g1Var.p.z();
        Object[] objArr = cVarZ.f6310a;
        int i2 = cVarZ.f6311c;
        for (int i3 = 0; i3 < i2; i3++) {
            q0 q0Var = ((f0) objArr[i3]).H.q;
            q0Var.getClass();
            q0Var.f7860j = LayoutNode$UsageByParent.NotUsed;
        }
        f0 f0Var = g1Var.p;
        o0.W0(this, f0Var.x.mo3measure3p2s80s(this, f0Var.l(), j2));
        return this;
    }

    @Override // androidx.compose.ui.layout.y0
    public final int b(int i2) {
        androidx.compose.foundation.text.input.internal.n nVarU = this.p.p.u();
        androidx.compose.ui.layout.z0 z0VarC = nVarU.c();
        f0 f0Var = (f0) nVarU.b;
        return z0VarC.maxIntrinsicHeight((g1) f0Var.G.f7781e, f0Var.l(), i2);
    }

    @Override // androidx.compose.ui.node.o0
    public final void c1() {
        q0 q0Var = this.p.p.H.q;
        q0Var.getClass();
        q0Var.X0();
    }

    @Override // androidx.compose.ui.layout.y0
    public final int y(int i2) {
        androidx.compose.foundation.text.input.internal.n nVarU = this.p.p.u();
        androidx.compose.ui.layout.z0 z0VarC = nVarU.c();
        f0 f0Var = (f0) nVarU.b;
        return z0VarC.minIntrinsicHeight((g1) f0Var.G.f7781e, f0Var.l(), i2);
    }
}
