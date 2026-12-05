package in.swiggy.android.widget.im.cross.sell.compose;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.runtime.y1;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.e0;
import in.swiggy.android.widget.compose.kit.k0;
import in.swiggy.android.widget.compose.kit.y;
import in.swiggy.android.widget.grid.dish.first.compose.t0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function0 f73508a;

    public g(Function0 function0) {
        this.f73508a = function0;
    }

    @Override // in.swiggy.android.widget.compose.kit.e0
    public final void a(c2 c2Var, k0 k0Var, y yVar, m mVar, int i2) {
        int i3;
        com.swiggy.gandalf.widgets.v2.h.w(c2Var, k0Var, yVar);
        i0 i0Var = (i0) mVar;
        i0Var.l0(809516961);
        int i4 = 4;
        if ((i2 & 6) == 0) {
            i3 = (i0Var.g(c2Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.g(k0Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.g(yVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= i0Var.g(this) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            f.e((in.swiggy.android.widget.im.cross.sell.compose.kit.d) c2Var, yVar, androidx.compose.runtime.internal.g.d(748687981, new in.swiggy.android.composer.feature.bundlevalueoffercomms.ui.a(i4, this, k0Var), i0Var), i0Var, ((i3 >> 3) & 112) | (i3 & 14) | 384);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new t0(i2, 10, this, c2Var, k0Var, yVar);
        }
    }
}
