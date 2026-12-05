package androidx.compose.runtime.snapshots;

import androidx.collection.p0;
import androidx.collection.q0;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f6766a;
    public Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.collection.h0 f6767c;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f6774j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f6775k;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6768d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p0 f6769e = com.bumptech.glide.d.B();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p0 f6770f = new p0();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final q0 f6771g = new q0();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.compose.runtime.collection.c f6772h = new androidx.compose.runtime.collection.c(new androidx.compose.runtime.a0[16]);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.compose.runtime.h0 f6773i = new androidx.compose.runtime.h0(this, 1);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final p0 f6776l = com.bumptech.glide.d.B();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final HashMap f6777m = new HashMap();

    public u(Function1 function1) {
        this.f6766a = function1;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 16781. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final boolean a(java.util.Set r46) {
        /*
            Method dump skipped, instruction units count: 1678
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.snapshots.u.a(java.util.Set):boolean");
    }

    /* JADX WARN: Code duplicated, block: B:27:0x008b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x008d A[LOOP:0: B:15:0x0048->B:28:0x008d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:37:0x0090 A[EDGE_INSN: B:37:0x0090->B:29:0x0090 BREAK  A[LOOP:0: B:15:0x0048->B:28:0x008d], SYNTHETIC] */
    public final void b(Object obj, int i2, Object obj2, androidx.collection.h0 h0Var) {
        int i3;
        if (this.f6775k > 0) {
            return;
        }
        int iC = h0Var.c(obj);
        if (iC < 0) {
            iC = ~iC;
            i3 = -1;
        } else {
            i3 = h0Var.f2141c[iC];
        }
        h0Var.b[iC] = obj;
        h0Var.f2141c[iC] = i2;
        if ((obj instanceof androidx.compose.runtime.a0) && i3 != i2) {
            androidx.compose.runtime.z zVarJ = ((androidx.compose.runtime.a0) obj).j();
            this.f6777m.put(obj, zVarJ.f6847f);
            androidx.collection.h0 h0Var2 = zVarJ.f6846e;
            p0 p0Var = this.f6776l;
            com.bumptech.glide.d.r0(p0Var, obj);
            Object[] objArr = h0Var2.b;
            long[] jArr = h0Var2.f2140a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i4 = 0;
                while (true) {
                    long j2 = jArr[i4];
                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i4 != length) {
                            break;
                            break;
                        }
                        i4++;
                    } else {
                        int i5 = 8 - ((~(i4 - length)) >>> 31);
                        for (int i6 = 0; i6 < i5; i6++) {
                            if ((j2 & 255) < 128) {
                                c0 c0Var = (c0) objArr[(i4 << 3) + i6];
                                if (c0Var instanceof d0) {
                                    ((d0) c0Var).h(2);
                                }
                                com.bumptech.glide.d.s(p0Var, c0Var, obj);
                            }
                            j2 >>= 8;
                        }
                        if (i5 != 8) {
                            break;
                        } else if (i4 != length) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                }
            }
        }
        if (i3 == -1) {
            if (obj instanceof d0) {
                ((d0) obj).h(2);
            }
            com.bumptech.glide.d.s(this.f6769e, obj, obj2);
        }
    }

    public final void c(Object obj, Object obj2) {
        p0 p0Var = this.f6769e;
        com.bumptech.glide.d.q0(p0Var, obj2, obj);
        if (!(obj2 instanceof androidx.compose.runtime.a0) || p0Var.c(obj2)) {
            return;
        }
        com.bumptech.glide.d.r0(this.f6776l, obj2);
        this.f6777m.remove(obj2);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x009d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x009f A[LOOP:2: B:16:0x0066->B:28:0x009f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ac A[EDGE_INSN: B:49:0x00ac->B:30:0x00ac BREAK  A[LOOP:2: B:16:0x0066->B:28:0x009f], SYNTHETIC] */
    public final void d(Function1 function1) {
        long[] jArr;
        long[] jArr2;
        long j2;
        char c2;
        long j3;
        int i2;
        p0 p0Var = this.f6770f;
        long[] jArr3 = p0Var.f2182a;
        int length = jArr3.length - 2;
        if (length < 0) {
            return;
        }
        int i3 = 0;
        while (true) {
            long j4 = jArr3[i3];
            char c3 = 7;
            long j5 = -9187201950435737472L;
            if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i4 = 8;
                int i5 = 8 - ((~(i3 - length)) >>> 31);
                int i6 = 0;
                while (i6 < i5) {
                    if ((j4 & 255) < 128) {
                        int i7 = (i3 << 3) + i6;
                        c2 = c3;
                        Object obj = p0Var.b[i7];
                        j3 = j5;
                        androidx.collection.h0 h0Var = (androidx.collection.h0) p0Var.f2183c[i7];
                        Boolean bool = (Boolean) function1.invoke(obj);
                        if (bool.booleanValue()) {
                            Object[] objArr = h0Var.b;
                            int[] iArr = h0Var.f2141c;
                            long[] jArr4 = h0Var.f2140a;
                            int i8 = i4;
                            int length2 = jArr4.length - 2;
                            if (length2 >= 0) {
                                jArr2 = jArr3;
                                j2 = j4;
                                int i9 = 0;
                                while (true) {
                                    long j6 = jArr4[i9];
                                    long[] jArr5 = jArr4;
                                    if ((((~j6) << c2) & j6 & j3) != j3) {
                                        int i10 = 8 - ((~(i9 - length2)) >>> 31);
                                        for (int i11 = 0; i11 < i10; i11++) {
                                            if ((j6 & 255) < 128) {
                                                int i12 = (i9 << 3) + i11;
                                                Object obj2 = objArr[i12];
                                                int i13 = iArr[i12];
                                                c(obj, obj2);
                                            }
                                            j6 >>= i8;
                                        }
                                        if (i10 != i8) {
                                            break;
                                        }
                                        if (i9 != length2) {
                                            break;
                                        }
                                        i9++;
                                        jArr4 = jArr5;
                                        i8 = 8;
                                    } else if (i9 != length2) {
                                        break;
                                        break;
                                    } else {
                                        i9++;
                                        jArr4 = jArr5;
                                        i8 = 8;
                                    }
                                }
                            } else {
                                jArr2 = jArr3;
                                j2 = j4;
                            }
                        } else {
                            jArr2 = jArr3;
                            j2 = j4;
                        }
                        if (bool.booleanValue()) {
                            p0Var.l(i7);
                        }
                        i2 = 8;
                    } else {
                        jArr2 = jArr3;
                        j2 = j4;
                        c2 = c3;
                        j3 = j5;
                        i2 = i4;
                    }
                    i6++;
                    i4 = i2;
                    j4 = j2 >> i2;
                    c3 = c2;
                    j5 = j3;
                    jArr3 = jArr2;
                }
                jArr = jArr3;
                if (i5 != i4) {
                    return;
                }
            } else {
                jArr = jArr3;
            }
            if (i3 == length) {
                return;
            }
            i3++;
            jArr3 = jArr;
        }
    }
}
