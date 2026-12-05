package in.swiggy.android.widget.grid.compose;

import androidx.compose.runtime.y1;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.google.mlkit.vision.barcode.common.Barcode;
import in.swiggy.android.dls.theme.ThemeColorMode;
import in.swiggy.android.widget.compose.kit.c2;
import java.util.ArrayList;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final class a1 implements in.swiggy.android.widget.compose.kit.e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function0 f71487a;

    public a1(Function0 function0) {
        this.f71487a = function0;
    }

    @Override // in.swiggy.android.widget.compose.kit.e0
    public final void a(c2 c2Var, in.swiggy.android.widget.compose.kit.k0 k0Var, in.swiggy.android.widget.compose.kit.y yVar, androidx.compose.runtime.m mVar, int i2) {
        com.swiggy.gandalf.widgets.v2.h.w(c2Var, k0Var, yVar);
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(2032659751);
        int i3 = (i2 & 6) == 0 ? (i0Var.g(c2Var) ? 4 : 2) | i2 : i2;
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
            i1 i1Var = (i1) c2Var;
            i0Var.j0(-824094014);
            kotlinx.collections.immutable.b<in.swiggy.android.widget.compose.kit.h0> bVar = i1Var.f71620d;
            ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(bVar, 10));
            for (in.swiggy.android.widget.compose.kit.h0 h0Var : bVar) {
                arrayList.add(new l(h0Var, (c2) FlowExtKt.collectAsStateWithLifecycle(h0Var.f69889a, (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, i0Var, 0, 7).getValue()));
            }
            i0Var.s(false);
            androidx.compose.runtime.internal.f fVarD = androidx.compose.runtime.internal.g.d(-1502369571, new com.swiggy.android.dw.renderer.compose.view.k(i1Var, arrayList, k0Var, yVar, this, 18), i0Var);
            ThemeColorMode themeColorMode = i1Var.f71622f;
            if (themeColorMode != null) {
                i0Var.j0(223413244);
                com.facebook.appevents.internal.e.e(themeColorMode, androidx.compose.runtime.internal.g.d(2071608759, new androidx.compose.foundation.layout.s0(fVarD, 15), i0Var), i0Var, 48);
                i0Var.s(false);
            } else {
                i0Var.j0(223511607);
                fVarD.invoke(i0Var, 6);
                i0Var.s(false);
            }
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new in.swiggy.android.widget.adaptive.restaurant.chiclet.compose.d(i2, 20, this, c2Var, k0Var, yVar);
        }
    }
}
