package androidx.compose.runtime.composer.gapbuffer;

import androidx.compose.runtime.o;
import androidx.work.impl.model.p;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {
    public static final int a(ArrayList arrayList, int i2, int i3) {
        int iE = e(arrayList, i2, i3);
        return iE >= 0 ? iE : -(iE + 1);
    }

    public static final int b(int i2, int[] iArr) {
        int i3 = i2 * 5;
        return Integer.bitCount(iArr[i3 + 1] >> 28) + iArr[i3 + 4];
    }

    public static final void c(int i2, int i3, int[] iArr) {
        if (i3 >= 0) {
        }
        int i4 = (i2 * 5) + 1;
        iArr[i4] = i3 | (iArr[i4] & (-67108864));
    }

    public static final h d(h hVar) {
        if (!(hVar instanceof h)) {
            hVar = null;
        }
        if (hVar != null) {
            return hVar;
        }
        o.b("Inconsistent composition");
        p.e();
        return null;
    }

    public static final int e(ArrayList arrayList, int i2, int i3) {
        int size = arrayList.size() - 1;
        int i4 = 0;
        while (i4 <= size) {
            int i5 = (i4 + size) >>> 1;
            int i6 = ((b) arrayList.get(i5)).f6316a;
            if (i6 < 0) {
                i6 += i3;
            }
            int iF = Intrinsics.f(i6, i2);
            if (iF < 0) {
                i4 = i5 + 1;
            } else {
                if (iF <= 0) {
                    return i5;
                }
                size = i5 - 1;
            }
        }
        return -(i4 + 1);
    }

    public static final void f() {
        throw new ConcurrentModificationException();
    }
}
