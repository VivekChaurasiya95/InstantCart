package dev.chrisbanes.snapper;

import androidx.compose.animation.core.i;
import androidx.compose.animation.core.u;
import androidx.compose.foundation.lazy.d0;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.w2;
import androidx.compose.ui.platform.i1;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a {
    public static final e a(d0 d0Var, float f2, u uVar, i iVar, kotlin.jvm.functions.c cVar, m mVar) {
        d0Var.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.k0(-632875458);
        i0Var.k0(-1050829263);
        i0Var.k0(-3686552);
        boolean zG = i0Var.g(d0Var);
        SnapOffsets$Start$1 snapOffsets$Start$1 = SnapOffsets$Start$1.b;
        boolean zG2 = zG | i0Var.g(snapOffsets$Start$1);
        Object objU = i0Var.U();
        w0 w0Var = l.f6605a;
        if (zG2 || objU == w0Var) {
            objU = new b(d0Var, snapOffsets$Start$1);
            i0Var.t0(objU);
        }
        i0Var.s(false);
        b bVar = (b) objU;
        ((w2) bVar.f27391c).setValue(Integer.valueOf(((androidx.compose.ui.unit.d) i0Var.k(i1.f8066h)).S(f2)));
        i0Var.s(false);
        i0Var.k0(-632874525);
        Object[] objArr = {bVar, uVar, iVar, cVar};
        i0Var.k0(-3685570);
        int i2 = 0;
        boolean zG3 = false;
        while (i2 < 4) {
            Object obj = objArr[i2];
            i2++;
            zG3 |= i0Var.g(obj);
        }
        Object objU2 = i0Var.U();
        if (zG3 || objU2 == w0Var) {
            objU2 = new e(bVar, uVar, iVar, cVar);
            i0Var.t0(objU2);
        }
        i0Var.s(false);
        e eVar = (e) objU2;
        i0Var.s(false);
        i0Var.s(false);
        return eVar;
    }
}
