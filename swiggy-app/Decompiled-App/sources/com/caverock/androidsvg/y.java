package com.caverock.androidsvg;

import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class y extends x0 implements v0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List f15856h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Boolean f15857i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Matrix f15858j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public SVG$GradientSpread f15859k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f15860l;

    @Override // com.caverock.androidsvg.v0
    public final List d() {
        return this.f15856h;
    }

    @Override // com.caverock.androidsvg.v0
    public final void h(z0 z0Var) throws SVGParseException {
        if (z0Var instanceof q0) {
            this.f15856h.add(z0Var);
            return;
        }
        throw new SVGParseException("Gradient elements cannot contain " + z0Var + " elements.");
    }
}
