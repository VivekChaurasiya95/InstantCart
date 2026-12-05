package kotlin.comparisons;

import androidx.compose.ui.unit.g;

/* JADX INFO: loaded from: classes3.dex */
public class b extends a {
    public static float c(float[] fArr, float f2) {
        for (float f3 : fArr) {
            f2 = Math.max(f2, f3);
        }
        return f2;
    }

    public static int d(int i2, int... iArr) {
        for (int i3 : iArr) {
            i2 = Math.max(i2, i3);
        }
        return i2;
    }

    public static Comparable e(g gVar, g gVar2) {
        return gVar.compareTo(gVar2) >= 0 ? gVar : gVar2;
    }
}
