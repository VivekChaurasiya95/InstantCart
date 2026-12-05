package androidx.compose.material;

import androidx.compose.runtime.snapshots.SnapshotStateList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f5718a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f5719c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f5720d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f5721e;

    public l0(float f2, float f3, float f4, float f5, float f6) {
        this.f5718a = f2;
        this.b = f3;
        this.f5719c = f4;
        this.f5720d = f5;
        this.f5721e = f6;
    }

    public final androidx.compose.animation.core.j a(boolean z, androidx.compose.foundation.interaction.l lVar, androidx.compose.runtime.m mVar, int i2) {
        float f2;
        androidx.compose.animation.core.b bVar;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.j0(-1588756907);
        Object objU = i0Var.U();
        androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
        if (objU == w0Var) {
            objU = new SnapshotStateList();
            i0Var.t0(objU);
        }
        SnapshotStateList snapshotStateList = (SnapshotStateList) objU;
        boolean z2 = true;
        boolean z3 = (((i2 & 112) ^ 48) > 32 && i0Var.g(lVar)) || (i2 & 48) == 32;
        Object objU2 = i0Var.U();
        if (z3 || objU2 == w0Var) {
            objU2 = new DefaultButtonElevation$elevation$1$1(lVar, snapshotStateList, null);
            i0Var.t0(objU2);
        }
        androidx.compose.runtime.j.g(i0Var, lVar, (Function2) objU2);
        androidx.compose.foundation.interaction.k kVar = (androidx.compose.foundation.interaction.k) CollectionsKt.d0(snapshotStateList);
        if (!z) {
            f2 = this.f5719c;
        } else if (kVar instanceof androidx.compose.foundation.interaction.n) {
            f2 = this.b;
        } else if (kVar instanceof androidx.compose.foundation.interaction.i) {
            f2 = this.f5720d;
        } else {
            f2 = kVar instanceof androidx.compose.foundation.interaction.f ? this.f5721e : this.f5718a;
        }
        Object objU3 = i0Var.U();
        if (objU3 == w0Var) {
            objU3 = new androidx.compose.animation.core.b(new androidx.compose.ui.unit.g(f2), androidx.compose.animation.core.c.f2490k, null, 12);
            i0Var.t0(objU3);
        }
        androidx.compose.animation.core.b bVar2 = (androidx.compose.animation.core.b) objU3;
        androidx.compose.ui.unit.g gVar = new androidx.compose.ui.unit.g(f2);
        boolean zI = i0Var.i(bVar2) | i0Var.d(f2) | ((((i2 & 14) ^ 6) > 4 && i0Var.h(z)) || (i2 & 6) == 4);
        if ((((i2 & 896) ^ 384) <= 256 || !i0Var.g(this)) && (i2 & 384) != 256) {
            z2 = false;
        }
        boolean zI2 = zI | z2 | i0Var.i(kVar);
        Object objU4 = i0Var.U();
        if (zI2 || objU4 == w0Var) {
            bVar = bVar2;
            DefaultButtonElevation$elevation$2$1 defaultButtonElevation$elevation$2$1 = new DefaultButtonElevation$elevation$2$1(bVar, f2, z, this, kVar, null);
            i0Var.t0(defaultButtonElevation$elevation$2$1);
            objU4 = defaultButtonElevation$elevation$2$1;
        } else {
            bVar = bVar2;
        }
        androidx.compose.runtime.j.g(i0Var, gVar, (Function2) objU4);
        androidx.compose.animation.core.j jVar = bVar.f2472c;
        i0Var.s(false);
        return jVar;
    }
}
