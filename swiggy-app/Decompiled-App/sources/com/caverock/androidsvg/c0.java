package com.caverock.androidsvg;

import android.graphics.Matrix;
import in.swiggy.android.tejas.commons.feature.tracking.cards.model.CardContainer;

/* JADX INFO: loaded from: classes3.dex */
public final class c0 extends b1 implements b0 {
    public String o;
    public d0 p;
    public d0 q;
    public d0 r;
    public d0 s;
    public Matrix t;

    @Override // com.caverock.androidsvg.b0
    public final void l(Matrix matrix) {
        this.t = matrix;
    }

    @Override // com.caverock.androidsvg.z0
    public final String o() {
        return CardContainer.SubTypes.SUBTYPE_MEDIA_IMAGE;
    }
}
