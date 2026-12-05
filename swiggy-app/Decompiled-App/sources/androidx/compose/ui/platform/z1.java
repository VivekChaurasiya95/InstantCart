package androidx.compose.ui.platform;

import androidx.lifecycle.ViewModel;

/* JADX INFO: loaded from: classes.dex */
public final class z1 extends ViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.collection.b0 f8179a;

    public z1() {
        androidx.collection.b0 b0Var = androidx.collection.q.f2187a;
        this.f8179a = new androidx.collection.b0();
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        androidx.collection.b0 b0Var = this.f8179a;
        int[] iArr = b0Var.b;
        Object[] objArr = b0Var.f2179c;
        long[] jArr = b0Var.f2178a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            long j2 = jArr[i2];
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8 - ((~(i2 - length)) >>> 31);
                for (int i4 = 0; i4 < i3; i4++) {
                    if ((255 & j2) < 128) {
                        int i5 = (i2 << 3) + i4;
                        int i6 = iArr[i5];
                        androidx.collection.l0 l0Var = (androidx.collection.l0) objArr[i5];
                        Object[] objArr2 = l0Var.f2162a;
                        int i7 = l0Var.b;
                        for (int i8 = 0; i8 < i7; i8++) {
                            y1 y1Var = (y1) objArr2[i8];
                            androidx.compose.runtime.h hVar = y1Var.f8175d;
                            if (hVar != null) {
                                hVar.cancel();
                            }
                            y1Var.f8175d = null;
                            androidx.compose.runtime.retain.c cVar = y1Var.f8173a.f8157a;
                            cVar.b = true;
                            cVar.f6647a = false;
                            cVar.a();
                        }
                    }
                    j2 >>= 8;
                }
                if (i3 != 8) {
                    return;
                }
            }
            if (i2 == length) {
                return;
            } else {
                i2++;
            }
        }
    }
}
