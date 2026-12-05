package androidx.compose.runtime.retain;

import androidx.collection.l0;
import androidx.collection.p0;

/* JADX INFO: loaded from: classes.dex */
public final class c implements d {
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f6648c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f6647a = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p0 f6649d = new p0();

    /* JADX WARN: Code duplicated, block: B:18:0x004f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0051 A[LOOP:0: B:5:0x000d->B:19:0x0051, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:23:0x0054 A[EDGE_INSN: B:23:0x0054->B:20:0x0054 BREAK  A[LOOP:0: B:5:0x000d->B:19:0x0051], SYNTHETIC] */
    public final void a() {
        p0 p0Var = this.f6649d;
        Object[] objArr = p0Var.f2183c;
        long[] jArr = p0Var.f2182a;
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
                            Object obj = objArr[(i2 << 3) + i4];
                            if (obj instanceof l0) {
                                l0 l0Var = (l0) obj;
                                Object[] objArr2 = l0Var.f2162a;
                                int i5 = l0Var.b;
                                for (int i6 = 0; i6 < i5; i6++) {
                                    Object obj2 = objArr2[i6];
                                }
                            }
                        }
                        j2 >>= 8;
                    }
                    if (i3 != 8) {
                        break;
                    } else if (i2 != length) {
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        }
        p0Var.a();
    }
}
