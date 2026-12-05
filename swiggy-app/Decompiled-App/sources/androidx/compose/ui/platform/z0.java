package androidx.compose.ui.platform;

import android.graphics.Matrix;
import android.view.View;
import android.view.ViewParent;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class z0 implements y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matrix f8178a = new Matrix();
    public final int[] b = new int[2];

    @Override // androidx.compose.ui.platform.y0
    public void a(@NotNull View view, @NotNull float[] fArr) {
        Matrix matrix = this.f8178a;
        matrix.reset();
        view.transformMatrixToGlobal(matrix);
        ViewParent parent = view.getParent();
        while (parent instanceof View) {
            view = parent;
            parent = view.getParent();
        }
        int[] iArr = this.b;
        view.getLocationOnScreen(iArr);
        int i2 = iArr[0];
        int i3 = iArr[1];
        view.getLocationInWindow(iArr);
        matrix.postTranslate(iArr[0] - i2, iArr[1] - i3);
        androidx.compose.ui.graphics.i0.n(matrix, fArr);
    }
}
