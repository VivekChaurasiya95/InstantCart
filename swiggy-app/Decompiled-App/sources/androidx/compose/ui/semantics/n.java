package androidx.compose.ui.semantics;

import androidx.collection.p0;
import androidx.collection.w0;
import androidx.compose.ui.platform.h2;
import androidx.core.view.d2;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class n implements b0, Iterable, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p0 f8241a;
    public androidx.collection.y b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f8243d;

    public n() {
        long[] jArr = w0.f2204a;
        this.f8241a = new p0();
    }

    @Override // androidx.compose.ui.semantics.b0
    public final void a(a0 a0Var, Object obj) {
        boolean z = obj instanceof a;
        p0 p0Var = this.f8241a;
        if (z && p0Var.c(a0Var)) {
            Object objG = p0Var.g(a0Var);
            objG.getClass();
            a aVar = (a) objG;
            a aVar2 = (a) obj;
            String str = aVar2.f8214a;
            if (str == null) {
                str = aVar.f8214a;
            }
            kotlin.f fVar = aVar2.b;
            if (fVar == null) {
                fVar = aVar.b;
            }
            p0Var.m(a0Var, new a(str, fVar));
        } else {
            p0Var.m(a0Var, obj);
        }
        a0Var.getClass();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x005b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x005d A[LOOP:0: B:5:0x0026->B:15:0x005d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:18:0x0060 A[EDGE_INSN: B:18:0x0060->B:16:0x0060 BREAK  A[LOOP:0: B:5:0x0026->B:15:0x005d], SYNTHETIC] */
    public final n b() {
        n nVar = new n();
        nVar.f8242c = this.f8242c;
        nVar.f8243d = this.f8243d;
        p0 p0Var = nVar.f8241a;
        p0Var.getClass();
        p0 p0Var2 = this.f8241a;
        p0Var2.getClass();
        Object[] objArr = p0Var2.b;
        Object[] objArr2 = p0Var2.f2183c;
        long[] jArr = p0Var2.f2182a;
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
                            int i5 = (i2 << 3) + i4;
                            p0Var.m(objArr[i5], objArr2[i5]);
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
        return nVar;
    }

    public final Object c(a0 a0Var) {
        Object objG = this.f8241a.g(a0Var);
        if (objG != null) {
            return objG;
        }
        d2.o(a0Var, "Key not present: ", " - consider getOrElse or getOrNull");
        return null;
    }

    public final void d(n nVar) {
        p0 p0Var = nVar.f8241a;
        Object[] objArr = p0Var.b;
        Object[] objArr2 = p0Var.f2183c;
        long[] jArr = p0Var.f2182a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            long j2 = jArr[i2];
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8 - ((~(i2 - length)) >>> 31);
                for (int i4 = 0; i4 < i3; i4++) {
                    if ((255 & j2) < 128) {
                        int i5 = (i2 << 3) + i4;
                        Object obj = objArr[i5];
                        Object obj2 = objArr2[i5];
                        a0 a0Var = (a0) obj;
                        p0 p0Var2 = this.f8241a;
                        Object objG = p0Var2.g(a0Var);
                        a0Var.getClass();
                        Object objInvoke = a0Var.b.invoke(objG, obj2);
                        if (objInvoke != null) {
                            p0Var2.m(a0Var, objInvoke);
                        }
                    }
                    j2 >>= 8;
                }
                if (i3 != 8) {
                    return;
                }
            }
            if (i2 == length) {
                return;
            } else {
                i2++;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.e(this.f8241a, nVar.f8241a) && this.f8242c == nVar.f8242c && this.f8243d == nVar.f8243d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f8243d) + defpackage.w.c(this.f8241a.hashCode() * 31, 31, this.f8242c);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        androidx.collection.y yVar = this.b;
        if (yVar == null) {
            p0 p0Var = this.f8241a;
            p0Var.getClass();
            androidx.collection.y yVar2 = new androidx.collection.y(p0Var);
            this.b = yVar2;
            yVar = yVar2;
        }
        return ((androidx.collection.j) yVar.entrySet()).iterator();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0079 A[DONT_INVERT, PHI: r2
  0x0079: PHI (r2v6 java.lang.String) = (r2v5 java.lang.String), (r2v7 java.lang.String) binds: [B:13:0x0040, B:20:0x0077] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x007b A[LOOP:0: B:12:0x0032->B:22:0x007b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x007e A[EDGE_INSN: B:26:0x007e->B:23:0x007e BREAK  A[LOOP:0: B:12:0x0032->B:22:0x007b], SYNTHETIC] */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        if (this.f8242c) {
            sb.append("mergeDescendants=true");
            str = ", ";
        } else {
            str = "";
        }
        if (this.f8243d) {
            sb.append(str);
            sb.append("isClearingSemantics=true");
            str = ", ";
        }
        p0 p0Var = this.f8241a;
        Object[] objArr = p0Var.b;
        Object[] objArr2 = p0Var.f2183c;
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
                            int i5 = (i2 << 3) + i4;
                            Object obj = objArr[i5];
                            Object obj2 = objArr2[i5];
                            sb.append(str);
                            sb.append(((a0) obj).f8215a);
                            sb.append(" : ");
                            sb.append(obj2);
                            str = ", ";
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
        return h2.f(this) + "{ " + ((Object) sb) + " }";
    }
}
