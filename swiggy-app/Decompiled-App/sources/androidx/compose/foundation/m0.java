package androidx.compose.foundation;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;

/* JADX INFO: loaded from: classes3.dex */
public final class m0 extends androidx.compose.ui.p implements androidx.compose.ui.node.o {
    public final androidx.compose.foundation.interaction.l o;
    public boolean p;
    public boolean q;
    public boolean r;

    public m0(androidx.compose.foundation.interaction.l lVar) {
        this.o = lVar;
    }

    @Override // androidx.compose.ui.p
    public final void S0() {
        kotlinx.coroutines.n.w(O0(), null, null, new DefaultDebugIndication$DefaultDebugIndicationInstance$onAttach$1(this, null), 3);
    }

    @Override // androidx.compose.ui.node.o
    public final void c(androidx.compose.ui.node.h0 h0Var) {
        h0Var.a();
        androidx.compose.ui.graphics.drawscope.b bVar = h0Var.f7814a;
        if (this.p) {
            androidx.compose.ui.graphics.drawscope.d.j(h0Var, androidx.compose.ui.graphics.a0.c(0.3f, androidx.compose.ui.graphics.a0.b, 14), 0L, bVar.h(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, ModuleDescriptor.MODULE_VERSION);
        } else if (this.q || this.r) {
            androidx.compose.ui.graphics.drawscope.d.j(h0Var, androidx.compose.ui.graphics.a0.c(0.1f, androidx.compose.ui.graphics.a0.b, 14), 0L, bVar.h(), in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, null, null, ModuleDescriptor.MODULE_VERSION);
        }
    }
}
