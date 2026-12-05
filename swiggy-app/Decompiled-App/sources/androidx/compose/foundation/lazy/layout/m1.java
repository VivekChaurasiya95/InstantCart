package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.z2;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class m1 implements androidx.compose.runtime.saveable.f, androidx.compose.runtime.saveable.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.runtime.saveable.g f4030a;
    public final androidx.compose.runtime.saveable.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.collection.q0 f4031c;

    public m1(androidx.compose.runtime.saveable.f fVar, Map map, androidx.compose.runtime.saveable.c cVar) {
        s sVar = new s(fVar, 3);
        z2 z2Var = androidx.compose.runtime.saveable.h.f6682a;
        this.f4030a = new androidx.compose.runtime.saveable.g(map, sVar);
        this.b = cVar;
        androidx.collection.q0 q0Var = androidx.collection.x0.f2207a;
        this.f4031c = new androidx.collection.q0();
    }

    @Override // androidx.compose.runtime.saveable.f
    public final androidx.compose.runtime.saveable.e a(String str, Function0 function0) {
        return this.f4030a.a(str, function0);
    }

    @Override // androidx.compose.runtime.saveable.c
    public final void b(Object obj) {
        this.b.b(obj);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0042 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x0044 A[LOOP:0: B:5:0x000d->B:15:0x0044, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0047 A[EDGE_INSN: B:19:0x0047->B:16:0x0047 BREAK  A[LOOP:0: B:5:0x000d->B:15:0x0044], SYNTHETIC] */
    @Override // androidx.compose.runtime.saveable.f
    public final Map c() {
        androidx.collection.q0 q0Var = this.f4031c;
        Object[] objArr = q0Var.b;
        long[] jArr = q0Var.f2188a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j2 = jArr[i2];
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i2 != length) {
                        break;
                        break;
                    }
                    i2++;
                } else {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j2) < 128) {
                            this.b.b(objArr[(i2 << 3) + i4]);
                        }
                        j2 >>= 8;
                    }
                    if (i3 != 8) {
                        break;
                    }
                    if (i2 != length) {
                        break;
                    }
                    i2++;
                }
            }
        }
        return this.f4030a.c();
    }

    @Override // androidx.compose.runtime.saveable.f
    public final boolean canBeSaved(Object obj) {
        return this.f4030a.canBeSaved(obj);
    }

    @Override // androidx.compose.runtime.saveable.f
    public final Object d(String str) {
        return this.f4030a.d(str);
    }

    @Override // androidx.compose.runtime.saveable.c
    public final void e(Object obj, androidx.compose.runtime.internal.f fVar, androidx.compose.runtime.m mVar, int i2) {
        int i3;
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        i0Var.l0(-858296452);
        if ((i2 & 6) == 0) {
            i3 = (i0Var.i(obj) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i4 = 16;
        if ((i2 & 48) == 0) {
            i3 |= i0Var.i(fVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= i0Var.i(this) ? 256 : 128;
        }
        if (i0Var.Z(i3 & 1, (i3 & 147) != 146)) {
            this.b.e(obj, fVar, i0Var, i3 & 126);
            boolean zI = i0Var.i(this) | i0Var.i(obj);
            Object objU = i0Var.U();
            if (zI || objU == androidx.compose.runtime.l.f6605a) {
                objU = new androidx.activity.compose.i(i4, this, obj);
                i0Var.t0(objU);
            }
            androidx.compose.runtime.j.e(obj, (Function1) objU, i0Var);
        } else {
            i0Var.c0();
        }
        androidx.compose.runtime.y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new androidx.compose.animation.graphics.vector.c(this, obj, fVar, i2, 4);
        }
    }
}
