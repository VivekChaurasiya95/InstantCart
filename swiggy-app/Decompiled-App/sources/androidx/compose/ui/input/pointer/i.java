package androidx.compose.ui.input.pointer;

import androidx.camera.camera2.internal.u1;
import androidx.collection.l0;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.runtime.collection.c f7544a = new androidx.compose.runtime.collection.c(new h[16]);
    public final l0 b = new l0(10);

    public boolean a(androidx.collection.u uVar, androidx.compose.ui.layout.c0 c0Var, u1 u1Var, boolean z) {
        androidx.compose.runtime.collection.c cVar = this.f7544a;
        Object[] objArr = cVar.f6310a;
        int i2 = cVar.f6311c;
        boolean z2 = false;
        for (int i3 = 0; i3 < i2; i3++) {
            z2 = ((h) objArr[i3]).a(uVar, c0Var, u1Var, z) || z2;
        }
        return z2;
    }

    public void b(u1 u1Var) {
        androidx.compose.runtime.collection.c cVar = this.f7544a;
        int i2 = cVar.f6311c;
        while (true) {
            i2--;
            if (-1 >= i2) {
                return;
            }
            if (((h) cVar.f6310a[i2]).f7536d.g()) {
                cVar.k(i2);
            }
        }
    }
}
