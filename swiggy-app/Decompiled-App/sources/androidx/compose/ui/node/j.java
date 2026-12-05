package androidx.compose.ui.node;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class j extends androidx.compose.ui.p {
    public final int o = h1.e(this);
    public androidx.compose.ui.p p;

    @Override // androidx.compose.ui.p
    public final void Q0() {
        super.Q0();
        for (androidx.compose.ui.p pVar = this.p; pVar != null; pVar = pVar.f7915f) {
            pVar.Z0(this.f7917h);
            if (!pVar.n) {
                pVar.Q0();
            }
        }
    }

    @Override // androidx.compose.ui.p
    public final void R0() {
        for (androidx.compose.ui.p pVar = this.p; pVar != null; pVar = pVar.f7915f) {
            pVar.R0();
        }
        super.R0();
    }

    @Override // androidx.compose.ui.p
    public final void V0() {
        super.V0();
        for (androidx.compose.ui.p pVar = this.p; pVar != null; pVar = pVar.f7915f) {
            pVar.V0();
        }
    }

    @Override // androidx.compose.ui.p
    public final void W0() {
        for (androidx.compose.ui.p pVar = this.p; pVar != null; pVar = pVar.f7915f) {
            pVar.W0();
        }
        super.W0();
    }

    @Override // androidx.compose.ui.p
    public final void X0() {
        super.X0();
        for (androidx.compose.ui.p pVar = this.p; pVar != null; pVar = pVar.f7915f) {
            pVar.X0();
        }
    }

    @Override // androidx.compose.ui.p
    public final void Y0(androidx.compose.ui.p pVar) {
        this.f7911a = pVar;
        for (androidx.compose.ui.p pVar2 = this.p; pVar2 != null; pVar2 = pVar2.f7915f) {
            pVar2.Y0(pVar);
        }
    }

    @Override // androidx.compose.ui.p
    public final void Z0(g1 g1Var) {
        this.f7917h = g1Var;
        for (androidx.compose.ui.p pVar = this.p; pVar != null; pVar = pVar.f7915f) {
            pVar.Z0(g1Var);
        }
    }

    public final i a1(i iVar) {
        androidx.compose.ui.p pVar = ((androidx.compose.ui.p) iVar).f7911a;
        if (pVar != iVar) {
            androidx.compose.ui.p pVar2 = iVar instanceof androidx.compose.ui.p ? (androidx.compose.ui.p) iVar : null;
            androidx.compose.ui.p pVar3 = pVar2 != null ? pVar2.f7914e : null;
            if (pVar != this.f7911a || !Intrinsics.e(pVar3, this)) {
                defpackage.e.f("Cannot delegate to an already delegated node");
                return null;
            }
        } else {
            if (pVar.n) {
                androidx.compose.ui.internal.a.c("Cannot delegate to an already attached node");
            }
            pVar.Y0(this.f7911a);
            int i2 = this.f7912c;
            int iF = h1.f(pVar);
            pVar.f7912c = iF;
            int i3 = this.f7912c;
            int i4 = iF & 2;
            if (i4 != 0 && (i3 & 2) != 0 && !(this instanceof w)) {
                androidx.compose.ui.internal.a.c("Delegating to multiple LayoutModifierNodes without the delegating node implementing LayoutModifierNode itself is not allowed.\nDelegating Node: " + this + "\nDelegate Node: " + pVar);
            }
            pVar.f7915f = this.p;
            this.p = pVar;
            pVar.f7914e = this;
            c1(iF | this.f7912c, false);
            if (this.n) {
                if (i4 == 0 || (i2 & 2) != 0) {
                    Z0(this.f7917h);
                } else {
                    c1 c1Var = k.j(this).G;
                    this.f7911a.Z0(null);
                    c1Var.i0();
                }
                pVar.Q0();
                pVar.W0();
                if (!pVar.n) {
                    androidx.compose.ui.internal.a.c("autoInvalidateInsertedNode called on unattached node");
                }
                h1.a(pVar, -1, 1);
            }
        }
        return iVar;
    }

    public final void b1(i iVar) {
        androidx.compose.ui.p pVar = null;
        for (androidx.compose.ui.p pVar2 = this.p; pVar2 != null; pVar2 = pVar2.f7915f) {
            if (pVar2 == iVar) {
                boolean z = pVar2.n;
                if (z) {
                    androidx.collection.h0 h0Var = h1.f7815a;
                    if (!z) {
                        androidx.compose.ui.internal.a.c("autoInvalidateRemovedNode called on unattached node");
                    }
                    h1.a(pVar2, -1, 2);
                    pVar2.X0();
                    pVar2.R0();
                }
                pVar2.Y0(pVar2);
                pVar2.f7913d = 0;
                androidx.compose.ui.p pVar3 = pVar2.f7915f;
                if (pVar == null) {
                    this.p = pVar3;
                } else {
                    pVar.f7915f = pVar3;
                }
                pVar2.f7915f = null;
                pVar2.f7914e = null;
                int i2 = this.f7912c;
                int iF = h1.f(this);
                c1(iF, true);
                if (this.n && (i2 & 2) != 0 && (iF & 2) == 0) {
                    c1 c1Var = k.j(this).G;
                    this.f7911a.Z0(null);
                    c1Var.i0();
                    return;
                }
                return;
            }
            pVar = pVar2;
        }
        com.google.gson.internal.c.j(iVar, "Could not find delegate: ");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r2v2, types: [androidx.compose.ui.p] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    public final void c1(int i2, boolean z) {
        androidx.compose.ui.p pVar;
        int i3 = this.f7912c;
        this.f7912c = i2;
        if (i3 != i2) {
            androidx.compose.ui.p pVar2 = this.f7911a;
            if (pVar2 == this) {
                this.f7913d = i2;
            }
            boolean z2 = this.n;
            ?? r2 = this;
            if (z2) {
                while (r2 != 0) {
                    i2 |= r2.f7912c;
                    r2.f7912c = i2;
                    if (r2 == pVar2) {
                        break;
                    } else {
                        r2 = r2.f7914e;
                    }
                }
                if (z && r2 == pVar2) {
                    i2 = h1.f(pVar2);
                    pVar2.f7912c = i2;
                }
                int i4 = i2 | ((r2 == 0 || (pVar = r2.f7915f) == null) ? 0 : pVar.f7913d);
                for (?? r3 = r2; r3 != 0; r3 = r3.f7914e) {
                    i4 |= r3.f7912c;
                    r3.f7913d = i4;
                }
            }
        }
    }
}
