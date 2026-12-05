package androidx.compose.ui.viewinterop;

import android.view.View;
import androidx.compose.ui.node.f0;
import androidx.compose.ui.node.t;

/* JADX INFO: loaded from: classes3.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f8788a = new d();

    public static final void a(View view, f0 f0Var) {
        long jE0 = ((t) f0Var.G.f7780d).e0(0L);
        int iRound = Math.round(Float.intBitsToFloat((int) (jE0 >> 32)));
        int iRound2 = Math.round(Float.intBitsToFloat((int) (jE0 & 4294967295L)));
        view.layout(iRound, iRound2, view.getMeasuredWidth() + iRound, view.getMeasuredHeight() + iRound2);
    }

    public static final float b(int i2) {
        return i2 * (-1.0f);
    }

    public static final float c(float f2) {
        return f2 * (-1.0f);
    }

    public static final int d(int i2) {
        return i2 == 0 ? 1 : 2;
    }
}
