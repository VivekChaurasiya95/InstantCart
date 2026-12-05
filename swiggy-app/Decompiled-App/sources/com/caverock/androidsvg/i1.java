package com.caverock.androidsvg;

import android.graphics.Matrix;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;

/* JADX INFO: loaded from: classes3.dex */
public final class i1 extends m1 implements b0 {
    public Matrix r;

    @Override // com.caverock.androidsvg.b0
    public final void l(Matrix matrix) {
        this.r = matrix;
    }

    @Override // com.caverock.androidsvg.z0
    public final String o() {
        return ComposeSessionReplayConstants.HtmlElements.INPUT_TYPE_TEXT;
    }
}
