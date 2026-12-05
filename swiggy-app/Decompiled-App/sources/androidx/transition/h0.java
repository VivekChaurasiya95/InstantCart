package androidx.transition;

import android.graphics.Matrix;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes3.dex */
public final class h0 extends g0 {
    @Override // com.google.common.util.concurrent.c
    public final void C(View view, float f2) {
        view.setTransitionAlpha(f2);
    }

    @Override // androidx.transition.g0
    public final void H(View view, int i2, int i3, int i4, int i5) {
        view.setLeftTopRightBottom(i2, i3, i4, i5);
    }

    @Override // androidx.transition.g0
    public final void I(View view, int i2) {
        view.setTransitionVisibility(i2);
    }

    @Override // androidx.transition.g0
    public final void J(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // androidx.transition.g0
    public final void K(ViewGroup viewGroup, Matrix matrix) {
        viewGroup.transformMatrixToLocal(matrix);
    }

    @Override // com.google.common.util.concurrent.c
    public final float x(View view) {
        return view.getTransitionAlpha();
    }
}
