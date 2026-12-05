package com.caverock.androidsvg;

import android.graphics.Matrix;

/* JADX INFO: loaded from: classes3.dex */
public class a0 extends u0 implements b0 {
    public Matrix n;

    @Override // com.caverock.androidsvg.b0
    public final void l(Matrix matrix) {
        this.n = matrix;
    }

    @Override // com.caverock.androidsvg.z0
    public String o() {
        return "group";
    }
}
