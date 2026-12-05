package androidx.compose.runtime.collection;

import androidx.collection.l0;
import androidx.collection.p0;
import androidx.collection.u0;
import androidx.compose.runtime.z0;
import kotlin.collections.u;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.IntRange;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p0 f6308a;

    public /* synthetic */ a(p0 p0Var) {
        this.f6308a = p0Var;
    }

    public static final void a(p0 p0Var, Object obj, Object obj2) {
        int iF = p0Var.f(obj);
        boolean z = iF < 0;
        Object obj3 = z ? null : p0Var.f2183c[iF];
        if (obj3 != null) {
            if (obj3 instanceof l0) {
                l0 l0Var = (l0) obj3;
                l0Var.a(obj2);
                obj2 = l0Var;
            } else {
                Object[] objArr = u0.f2201a;
                l0 l0Var2 = new l0(2);
                l0Var2.a(obj3);
                l0Var2.a(obj2);
                obj2 = l0Var2;
            }
        }
        if (!z) {
            p0Var.f2183c[iF] = obj2;
            return;
        }
        int i2 = ~iF;
        p0Var.b[i2] = obj;
        p0Var.f2183c[i2] = obj2;
    }

    public static final Object b(p0 p0Var, z0 z0Var) {
        Object objG = p0Var.g(z0Var);
        if (objG == null) {
            return null;
        }
        if (!(objG instanceof l0)) {
            p0Var.k(z0Var);
            return objG;
        }
        l0 l0Var = (l0) objG;
        Object objL = in.swiggy.android.discovery.b.L(l0Var);
        objL.getClass();
        if (l0Var.h()) {
            p0Var.k(z0Var);
        }
        if (l0Var.b == 1) {
            p0Var.m(z0Var, l0Var.e());
        }
        return objL;
    }

    public static final void c(p0 p0Var, z0 z0Var, Function1 function1) {
        Object objG = p0Var.g(z0Var);
        if (objG != null) {
            if (!(objG instanceof l0)) {
                if (((Boolean) function1.invoke(objG)).booleanValue()) {
                    p0Var.k(z0Var);
                    return;
                }
                return;
            }
            l0 l0Var = (l0) objG;
            int i2 = l0Var.b;
            Object[] objArr = l0Var.f2162a;
            int i3 = 0;
            IntRange intRangeK = r.k(0, i2);
            int i4 = intRangeK.f87487a;
            int i5 = intRangeK.b;
            if (i4 <= i5) {
                while (true) {
                    objArr[i4 - i3] = objArr[i4];
                    if (((Boolean) function1.invoke(objArr[i4])).booleanValue()) {
                        i3++;
                    }
                    if (i4 == i5) {
                        break;
                    } else {
                        i4++;
                    }
                }
            }
            u.l(i2 - i3, i2, null, objArr);
            l0Var.b -= i3;
            if (l0Var.h()) {
                p0Var.k(z0Var);
            }
            if (l0Var.b == 1) {
                p0Var.m(z0Var, l0Var.e());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x005e A[LOOP:0: B:9:0x001c->B:22:0x005e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x0061 A[EDGE_INSN: B:25:0x0061->B:23:0x0061 BREAK  A[LOOP:0: B:9:0x001c->B:22:0x005e], SYNTHETIC] */
    public static final l0 d(p0 p0Var) {
        if (p0Var.i()) {
            l0 l0Var = u0.b;
            l0Var.getClass();
            return l0Var;
        }
        l0 l0Var2 = new l0();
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
                                l0Var2.b((l0) obj);
                            } else {
                                obj.getClass();
                                l0Var2.a(obj);
                            }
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
        return l0Var2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return this.f6308a.equals(((a) obj).f6308a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f6308a.hashCode();
    }

    public final String toString() {
        return "MultiValueMap(map=" + this.f6308a + ')';
    }
}
