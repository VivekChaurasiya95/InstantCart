package in.swiggy.android.widget.compose.factory;

import androidx.compose.foundation.layout.r;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.internal.k;
import androidx.compose.runtime.m;
import androidx.compose.runtime.y1;
import androidx.compose.ui.b;
import androidx.compose.ui.j;
import androidx.compose.ui.layout.z0;
import androidx.compose.ui.n;
import androidx.compose.ui.node.f;
import androidx.compose.ui.node.g;
import androidx.compose.ui.q;
import com.google.common.collect.ImmutableSet;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.swiggy.gandalf.widgets.v2.h;
import in.swiggy.android.view.filtergroup.s;
import in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.d;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.e;
import in.swiggy.android.widget.compose.kit.e0;
import in.swiggy.android.widget.compose.kit.k0;
import in.swiggy.android.widget.compose.kit.y;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Set f69833a;
    public final Lazy b;

    public a(ImmutableSet immutableSet) {
        immutableSet.getClass();
        this.f69833a = immutableSet;
        this.b = LazyKt.lazy(new s(this, 12));
    }

    public final void a(c2 c2Var, k0 k0Var, y yVar, m mVar, int i2) {
        int i3;
        h.w(c2Var, k0Var, yVar);
        i0 i0Var = (i0) mVar;
        i0Var.l0(867442474);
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
            i3 |= i0Var.i(this) ? Barcode.FORMAT_PDF417 : 1024;
        }
        if (i0Var.Z(i3 & 1, (i3 & 1171) != 1170)) {
            q qVarL = e.l(n.b);
            z0 z0VarD = r.d(b.f6879a, false);
            int iHashCode = Long.hashCode(i0Var.T);
            k kVarM = i0Var.m();
            q qVarD = j.d(i0Var, qVarL);
            g.N0.getClass();
            Function0 function0 = f.b;
            i0Var.n0();
            if (i0Var.S) {
                i0Var.l(function0);
            } else {
                i0Var.w0();
            }
            androidx.compose.runtime.j.r(i0Var, z0VarD, f.f7797g);
            androidx.compose.runtime.j.r(i0Var, kVarM, f.f7796f);
            androidx.compose.runtime.j.r(i0Var, Integer.valueOf(iHashCode), f.f7800j);
            androidx.compose.runtime.j.q(i0Var, f.f7801k);
            androidx.compose.runtime.j.r(i0Var, qVarD, f.f7794d);
            b(c2Var).a(c2Var, k0Var, yVar, i0Var, i3 & 1022);
            i0Var.s(true);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new d(i2, 7, this, c2Var, k0Var, yVar);
        }
    }

    public final e0 b(c2 c2Var) {
        c2Var.getClass();
        e0 e0Var = (e0) ((Map) this.b.getF87262a()).get(c2Var.getClass());
        if (e0Var != null) {
            return e0Var;
        }
        throw new IllegalStateException(("RendererRegistry: no renderer for " + kotlin.jvm.internal.q.a(c2Var.getClass()).f() + ". Register a RendererFactory.").toString());
    }
}
