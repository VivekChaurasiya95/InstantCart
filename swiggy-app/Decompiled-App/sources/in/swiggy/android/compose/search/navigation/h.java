package in.swiggy.android.compose.search.navigation;

import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import in.swiggy.android.compose.screen.host.r1;
import in.swiggy.android.compose.search.core.p0;

/* JADX INFO: loaded from: classes5.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z2 f36373a = new z2(new r1(26));

    public static final void a(androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, int i2) {
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-1427780728);
        if (i0Var.Z(i2 & 1, (i2 & 3) != 2)) {
            fVar.invoke((p0) androidx.compose.runtime.t.d(((i) i0Var.k(f36373a)).f36376a, i0Var, 0).getValue(), i0Var, 48);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new g(fVar, i2);
        }
    }
}
