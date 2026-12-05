package in.swiggy.android.widget.masthead.compose;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.g;
import androidx.compose.runtime.m;
import androidx.compose.runtime.y1;
import com.facebook.appevents.internal.e;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.e0;
import in.swiggy.android.widget.compose.kit.k0;
import in.swiggy.android.widget.compose.kit.y;
import in.swiggy.android.widget.grid.dish.first.compose.t0;
import in.swiggy.android.widget.page.section.navigator.compose.c;
import in.swiggy.android.widget.stacked.widget.compose.kit.q;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f74843a;
    public final in.swiggy.android.widget.compose.factory.a b;

    public a(in.swiggy.android.widget.compose.factory.a aVar, int i2) {
        this.f74843a = i2;
        aVar.getClass();
        switch (i2) {
            case 1:
                this.b = aVar;
                break;
            default:
                this.b = aVar;
                break;
        }
    }

    @Override // in.swiggy.android.widget.compose.kit.e0
    public final void a(c2 c2Var, k0 k0Var, y yVar, m mVar, int i2) {
        switch (this.f74843a) {
            case 0:
                h.w(c2Var, k0Var, yVar);
                i0 i0Var = (i0) mVar;
                i0Var.l0(-994937220);
                int i3 = (i2 & 6) == 0 ? i2 | (i0Var.g(c2Var) ? 4 : 2) : i2;
                if ((i2 & 384) == 0) {
                    i3 |= i0Var.g(yVar) ? 256 : 128;
                }
                if ((i2 & 3072) == 0) {
                    i3 |= i0Var.i(this) ? 2048 : 1024;
                }
                if (i0Var.Z(i3 & 1, (i3 & 1155) != 1154)) {
                    b bVar = (b) c2Var;
                    this.b.b(bVar.f74845d).a(bVar.f74845d, new k0(null, null, 31), yVar, i0Var, i3 & 896);
                } else {
                    i0Var.c0();
                }
                y1 y1VarW = i0Var.w();
                if (y1VarW != null) {
                    y1VarW.f6839d = new t0(i2, 14, this, c2Var, k0Var, yVar);
                }
                break;
            default:
                h.w(c2Var, k0Var, yVar);
                i0 i0Var2 = (i0) mVar;
                i0Var2.l0(135799148);
                int i4 = (i2 & 6) == 0 ? (i0Var2.g(c2Var) ? 4 : 2) | i2 : i2;
                if ((i2 & 384) == 0) {
                    i4 |= i0Var2.g(yVar) ? 256 : 128;
                }
                if ((i2 & 3072) == 0) {
                    i4 |= i0Var2.i(this) ? 2048 : 1024;
                }
                if (i0Var2.Z(i4 & 1, (i4 & 1155) != 1154)) {
                    q qVar = (q) c2Var;
                    e.e(qVar.y, g.d(334708769, new c(27, qVar, yVar, this), i0Var2), i0Var2, 48);
                } else {
                    i0Var2.c0();
                }
                y1 y1VarW2 = i0Var2.w();
                if (y1VarW2 != null) {
                    y1VarW2.f6839d = new in.swiggy.android.widget.pagination.compose.a(i2, 28, this, c2Var, k0Var, yVar);
                }
                break;
        }
    }
}
