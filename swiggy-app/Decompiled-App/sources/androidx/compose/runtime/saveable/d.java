package androidx.compose.runtime.saveable;

import androidx.collection.p0;
import androidx.collection.w0;
import androidx.compose.foundation.k2;
import androidx.compose.foundation.lazy.grid.o;
import androidx.compose.foundation.o1;
import androidx.compose.runtime.i0;
import androidx.compose.runtime.m;
import androidx.compose.runtime.w1;
import androidx.compose.runtime.y1;
import androidx.compose.runtime.z2;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final androidx.work.impl.model.e f6676e = new androidx.work.impl.model.e(1, new k2(9), new o(27));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map f6677a;
    public final p0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f f6678c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o1 f6679d;

    public d(Map map) {
        this.f6677a = map;
        long[] jArr = w0.f2204a;
        this.b = new p0();
        this.f6679d = new o1(this, 21);
    }

    @Override // androidx.compose.runtime.saveable.c
    public final void b(Object obj) {
        if (this.b.k(obj) == null) {
            this.f6677a.remove(obj);
        }
    }

    @Override // androidx.compose.runtime.saveable.c
    public final void e(Object obj, androidx.compose.runtime.internal.f fVar, m mVar, int i2) {
        int i3;
        i0 i0Var = (i0) mVar;
        i0Var.l0(533563200);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.i(obj) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(fVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(this) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            i0Var.m0(obj);
            Object objU = i0Var.U();
            androidx.compose.runtime.w0 w0Var = androidx.compose.runtime.l.f6605a;
            if (objU == w0Var) {
                o1 o1Var = this.f6679d;
                if (!((Boolean) o1Var.invoke(obj)).booleanValue()) {
                    kotlinx.io.a.q(androidx.camera.camera2.internal.l.m(obj, "Type of the key ", " is not supported. On Android you can only use types which can be stored inside the Bundle."));
                    return;
                }
                Map map = (Map) this.f6677a.get(obj);
                z2 z2Var = h.f6682a;
                i iVar = new i(new g(map, o1Var));
                i0Var.t0(iVar);
                objU = iVar;
            }
            i iVar2 = (i) objU;
            int i4 = 8;
            androidx.compose.runtime.j.b(new w1[]{h.f6682a.a(iVar2), androidx.savedstate.compose.a.f11928a.a(iVar2)}, fVar, i0Var, (i3 & 112) | 8);
            Unit unit = Unit.f87273a;
            boolean zI = i0Var.i(this) | i0Var.i(obj) | i0Var.i(iVar2);
            Object objU2 = i0Var.U();
            if (zI || objU2 == w0Var) {
                objU2 = new androidx.compose.foundation.i(i4, this, obj, iVar2);
                i0Var.t0(objU2);
            }
            androidx.compose.runtime.j.e(unit, (Function1) objU2, i0Var);
            if (i0Var.y && i0Var.G.f6392i == i0Var.z) {
                i0Var.z = -1;
                i0Var.y = false;
            }
            i0Var.s(false);
        } else {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.graphics.vector.c(this, obj, fVar, i2, 11);
        }
    }
}
