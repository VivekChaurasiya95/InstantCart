package com.caverock.androidsvg;

/* JADX INFO: loaded from: classes3.dex */
public abstract class k1 extends u0 {
    @Override // com.caverock.androidsvg.u0, com.caverock.androidsvg.v0
    public final void h(z0 z0Var) throws SVGParseException {
        if (z0Var instanceof j1) {
            this.f15834i.add(z0Var);
            return;
        }
        throw new SVGParseException("Text content elements cannot contain " + z0Var + " elements.");
    }
}
