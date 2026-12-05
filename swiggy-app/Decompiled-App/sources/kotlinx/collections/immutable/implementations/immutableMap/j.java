package kotlinx.collections.immutable.implementations.immutableMap;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.k0;
import kotlin.collections.u;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.r;

/* JADX INFO: loaded from: classes8.dex */
public final class j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final j f87648e = new j(0, 0, new Object[0], null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f87649a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlinx.collections.immutable.internal.b f87650c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object[] f87651d;

    public j(int i2, int i3, Object[] objArr, kotlinx.collections.immutable.internal.b bVar) {
        this.f87649a = i2;
        this.b = i3;
        this.f87650c = bVar;
        this.f87651d = objArr;
    }

    public static j k(int i2, Object obj, Object obj2, int i3, Object obj3, Object obj4, int i4, kotlinx.collections.immutable.internal.b bVar) {
        if (i4 > 30) {
            return new j(0, 0, new Object[]{obj, obj2, obj3, obj4}, bVar);
        }
        int iC = org.jetbrains.compose.resources.vector.a.c(i2, i4);
        int iC2 = org.jetbrains.compose.resources.vector.a.c(i3, i4);
        if (iC != iC2) {
            return new j((1 << iC) | (1 << iC2), 0, iC < iC2 ? new Object[]{obj, obj2, obj3, obj4} : new Object[]{obj3, obj4, obj, obj2}, bVar);
        }
        return new j(0, 1 << iC, new Object[]{k(i2, obj, obj2, i3, obj3, obj4, i4 + 5, bVar)}, bVar);
    }

    public final Object[] a(int i2, int i3, int i4, Object obj, Object obj2, int i5, kotlinx.collections.immutable.internal.b bVar) {
        Object obj3 = this.f87651d[i2];
        j jVarK = k(obj3 != null ? obj3.hashCode() : 0, obj3, v(i2), i4, obj, obj2, i5 + 5, bVar);
        int iU = u(i3);
        int i6 = iU + 1;
        Object[] objArr = this.f87651d;
        Object[] objArr2 = new Object[objArr.length - 1];
        u.i(objArr, 0, objArr2, i2, 6);
        u.g(objArr, i2, objArr2, i2 + 2, i6);
        objArr2[iU - 1] = jVarK;
        u.g(objArr, iU, objArr2, i6, objArr.length);
        return objArr2;
    }

    public final int b() {
        if (this.b == 0) {
            return this.f87651d.length / 2;
        }
        int iBitCount = Integer.bitCount(this.f87649a);
        int length = this.f87651d.length;
        for (int i2 = iBitCount * 2; i2 < length; i2++) {
            iBitCount += t(i2).b();
        }
        return iBitCount;
    }

    public final int c(Object obj) {
        kotlin.ranges.i iVarJ = r.j(2, r.k(0, this.f87651d.length));
        int i2 = iVarJ.f87487a;
        int i3 = iVarJ.b;
        int i4 = iVarJ.f87488c;
        if ((i4 <= 0 || i2 > i3) && (i4 >= 0 || i3 > i2)) {
            return -1;
        }
        while (!Intrinsics.e(obj, this.f87651d[i2])) {
            if (i2 == i3) {
                return -1;
            }
            i2 += i4;
        }
        return i2;
    }

    public final boolean d(int i2, int i3, Object obj) {
        int iC = 1 << org.jetbrains.compose.resources.vector.a.c(i2, i3);
        if (i(iC)) {
            return Intrinsics.e(obj, this.f87651d[f(iC)]);
        }
        if (!j(iC)) {
            return false;
        }
        j jVarT = t(u(iC));
        if (i3 == 30) {
            return jVarT.c(obj) != -1;
        }
        return jVarT.d(i2, i3 + 5, obj);
    }

    public final boolean e(j jVar) {
        if (this == jVar) {
            return true;
        }
        if (this.b == jVar.b && this.f87649a == jVar.f87649a) {
            int length = this.f87651d.length;
            for (int i2 = 0; i2 < length; i2++) {
                if (this.f87651d[i2] == jVar.f87651d[i2]) {
                }
            }
            return true;
        }
        return false;
    }

    public final int f(int i2) {
        return Integer.bitCount(this.f87649a & (i2 - 1)) * 2;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ca A[LOOP:2: B:44:0x00b9->B:48:0x00ca, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:62:0x00cf A[EDGE_INSN: B:62:0x00cf->B:51:0x00cf BREAK  A[LOOP:1: B:35:0x008e->B:42:0x00b4], SYNTHETIC] */
    public final boolean g(j jVar, Function2 function2) {
        int i2;
        int length;
        jVar.getClass();
        function2.getClass();
        if (this == jVar) {
            return true;
        }
        int i3 = this.f87649a;
        if (i3 == jVar.f87649a && (i2 = this.b) == jVar.b) {
            if (i3 == 0 && i2 == 0) {
                Object[] objArr = this.f87651d;
                if (objArr.length == jVar.f87651d.length) {
                    Iterable iterableJ = r.j(2, r.k(0, objArr.length));
                    if ((iterableJ instanceof Collection) && ((Collection) iterableJ).isEmpty()) {
                        return true;
                    }
                    Iterator it = iterableJ.iterator();
                    while (it.hasNext()) {
                        int iNextInt = ((k0) it).nextInt();
                        Object obj = jVar.f87651d[iNextInt];
                        Object objV = jVar.v(iNextInt);
                        int iC = c(obj);
                        if (!(iC != -1 ? ((Boolean) function2.invoke(v(iC), objV)).booleanValue() : false)) {
                        }
                    }
                    return true;
                }
            } else {
                int iBitCount = Integer.bitCount(i3) * 2;
                kotlin.ranges.i iVarJ = r.j(2, r.k(0, iBitCount));
                int i4 = iVarJ.f87487a;
                int i5 = iVarJ.b;
                int i6 = iVarJ.f87488c;
                if ((i6 <= 0 || i4 > i5) && (i6 >= 0 || i5 > i4)) {
                    length = this.f87651d.length;
                    while (iBitCount < length) {
                        if (!t(iBitCount).g(jVar.t(iBitCount), function2)) {
                            break;
                        }
                        iBitCount++;
                    }
                    return true;
                }
                while (Intrinsics.e(this.f87651d[i4], jVar.f87651d[i4]) && ((Boolean) function2.invoke(v(i4), jVar.v(i4))).booleanValue()) {
                    if (i4 == i5) {
                        length = this.f87651d.length;
                        while (iBitCount < length) {
                            if (!t(iBitCount).g(jVar.t(iBitCount), function2)) {
                                break;
                                break;
                            }
                            iBitCount++;
                        }
                        return true;
                    }
                    i4 += i6;
                }
            }
        }
        return false;
    }

    public final Object h(int i2, int i3, Object obj) {
        int iC = 1 << org.jetbrains.compose.resources.vector.a.c(i2, i3);
        if (i(iC)) {
            int iF = f(iC);
            if (Intrinsics.e(obj, this.f87651d[iF])) {
                return v(iF);
            }
            return null;
        }
        if (!j(iC)) {
            return null;
        }
        j jVarT = t(u(iC));
        if (i3 != 30) {
            return jVarT.h(i2, i3 + 5, obj);
        }
        int iC2 = jVarT.c(obj);
        if (iC2 != -1) {
            return jVarT.v(iC2);
        }
        return null;
    }

    public final boolean i(int i2) {
        return (this.f87649a & i2) != 0;
    }

    public final boolean j(int i2) {
        return (this.b & i2) != 0;
    }

    public final j l(int i2, d dVar) {
        dVar.f(dVar.f87641f - 1);
        dVar.f87639d = v(i2);
        Object[] objArr = this.f87651d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.f87650c != dVar.b) {
            return new j(0, 0, org.jetbrains.compose.resources.vector.a.b(i2, objArr), dVar.b);
        }
        this.f87651d = org.jetbrains.compose.resources.vector.a.b(i2, objArr);
        return this;
    }

    public final j m(int i2, Object obj, Object obj2, int i3, d dVar) {
        d dVar2;
        j jVarM;
        int iC = 1 << org.jetbrains.compose.resources.vector.a.c(i2, i3);
        boolean zI = i(iC);
        kotlinx.collections.immutable.internal.b bVar = this.f87650c;
        if (zI) {
            int iF = f(iC);
            if (!Intrinsics.e(obj, this.f87651d[iF])) {
                dVar.f(dVar.f87641f + 1);
                kotlinx.collections.immutable.internal.b bVar2 = dVar.b;
                if (bVar != bVar2) {
                    return new j(this.f87649a ^ iC, this.b | iC, a(iF, iC, i2, obj, obj2, i3, bVar2), bVar2);
                }
                this.f87651d = a(iF, iC, i2, obj, obj2, i3, bVar2);
                this.f87649a ^= iC;
                this.b |= iC;
                return this;
            }
            dVar.f87639d = v(iF);
            if (v(iF) == obj2) {
                return this;
            }
            if (bVar == dVar.b) {
                this.f87651d[iF + 1] = obj2;
                return this;
            }
            dVar.f87640e++;
            Object[] objArr = this.f87651d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            objArrCopyOf[iF + 1] = obj2;
            return new j(this.f87649a, this.b, objArrCopyOf, dVar.b);
        }
        if (!j(iC)) {
            dVar.f(dVar.f87641f + 1);
            kotlinx.collections.immutable.internal.b bVar3 = dVar.b;
            int iF2 = f(iC);
            Object[] objArr2 = this.f87651d;
            if (bVar != bVar3) {
                return new j(this.f87649a | iC, this.b, org.jetbrains.compose.resources.vector.a.a(obj, obj2, objArr2, iF2), bVar3);
            }
            this.f87651d = org.jetbrains.compose.resources.vector.a.a(obj, obj2, objArr2, iF2);
            this.f87649a |= iC;
            return this;
        }
        int iU = u(iC);
        j jVarT = t(iU);
        if (i3 == 30) {
            int iC2 = jVarT.c(obj);
            if (iC2 != -1) {
                dVar.f87639d = jVarT.v(iC2);
                if (jVarT.f87650c == dVar.b) {
                    jVarT.f87651d[iC2 + 1] = obj2;
                    jVarM = jVarT;
                } else {
                    dVar.f87640e++;
                    Object[] objArr3 = jVarT.f87651d;
                    Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length);
                    objArrCopyOf2[iC2 + 1] = obj2;
                    jVarM = new j(0, 0, objArrCopyOf2, dVar.b);
                }
            } else {
                dVar.f(dVar.f87641f + 1);
                jVarM = new j(0, 0, org.jetbrains.compose.resources.vector.a.a(obj, obj2, jVarT.f87651d, 0), dVar.b);
            }
            dVar2 = dVar;
        } else {
            dVar2 = dVar;
            jVarM = jVarT.m(i2, obj, obj2, i3 + 5, dVar2);
        }
        return jVarT == jVarM ? this : s(iU, jVarM, dVar2.b);
    }

    public final j n(j jVar, int i2, kotlinx.collections.immutable.internal.a aVar, d dVar) {
        j jVar2;
        Object[] objArr;
        j jVarK;
        jVar.getClass();
        if (this == jVar) {
            aVar.f87684a += b();
            return this;
        }
        int i3 = 0;
        if (i2 > 30) {
            kotlinx.collections.immutable.internal.b bVar = dVar.b;
            Object[] objArr2 = this.f87651d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length + jVar.f87651d.length);
            int length = this.f87651d.length;
            kotlin.ranges.i iVarJ = r.j(2, r.k(0, jVar.f87651d.length));
            int i4 = iVarJ.f87487a;
            int i5 = iVarJ.b;
            int i6 = iVarJ.f87488c;
            if ((i6 > 0 && i4 <= i5) || (i6 < 0 && i5 <= i4)) {
                while (true) {
                    if (c(jVar.f87651d[i4]) != -1) {
                        aVar.f87684a++;
                    } else {
                        Object[] objArr3 = jVar.f87651d;
                        objArrCopyOf[length] = objArr3[i4];
                        objArrCopyOf[length + 1] = objArr3[i4 + 1];
                        length += 2;
                    }
                    if (i4 == i5) {
                        break;
                    }
                    i4 += i6;
                }
            }
            if (length != this.f87651d.length) {
                if (length != jVar.f87651d.length) {
                    return length == objArrCopyOf.length ? new j(0, 0, objArrCopyOf, bVar) : new j(0, 0, Arrays.copyOf(objArrCopyOf, length), bVar);
                }
            }
            return this;
        }
        int i7 = this.b | jVar.b;
        int i8 = this.f87649a;
        int i9 = jVar.f87649a;
        int i10 = (i8 ^ i9) & (~i7);
        int i11 = i8 & i9;
        int i12 = i10;
        while (i11 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i11);
            if (Intrinsics.e(this.f87651d[f(iLowestOneBit)], jVar.f87651d[jVar.f(iLowestOneBit)])) {
                i12 |= iLowestOneBit;
            } else {
                i7 |= iLowestOneBit;
            }
            i11 ^= iLowestOneBit;
        }
        if ((i7 & i12) != 0) {
            defpackage.e.f("Check failed.");
            return null;
        }
        if (Intrinsics.e(this.f87650c, dVar.b) && this.f87649a == i12 && this.b == i7) {
            jVar2 = this;
        } else {
            jVar2 = new j(i12, i7, new Object[Integer.bitCount(i7) + (Integer.bitCount(i12) * 2)], null);
        }
        int i13 = i7;
        int i14 = 0;
        while (i13 != 0) {
            int iLowestOneBit2 = Integer.lowestOneBit(i13);
            Object[] objArr4 = jVar2.f87651d;
            int length2 = (objArr4.length - 1) - i14;
            if (j(iLowestOneBit2)) {
                jVarK = t(u(iLowestOneBit2));
                if (jVar.j(iLowestOneBit2)) {
                    jVarK = jVarK.n(jVar.t(jVar.u(iLowestOneBit2)), i2 + 5, aVar, dVar);
                    objArr = objArr4;
                } else if (jVar.i(iLowestOneBit2)) {
                    int iF = jVar.f(iLowestOneBit2);
                    Object obj = jVar.f87651d[iF];
                    Object objV = jVar.v(iF);
                    int i15 = dVar.f87641f;
                    objArr = objArr4;
                    jVarK = jVarK.m(obj != null ? obj.hashCode() : i3, obj, objV, i2 + 5, dVar);
                    if (dVar.f87641f == i15) {
                        aVar.f87684a++;
                    }
                } else {
                    objArr = objArr4;
                }
            } else {
                objArr = objArr4;
                if (jVar.j(iLowestOneBit2)) {
                    j jVarT = jVar.t(jVar.u(iLowestOneBit2));
                    if (i(iLowestOneBit2)) {
                        int iF2 = f(iLowestOneBit2);
                        Object obj2 = this.f87651d[iF2];
                        int i16 = i2 + 5;
                        if (jVarT.d(obj2 != null ? obj2.hashCode() : 0, i16, obj2)) {
                            aVar.f87684a++;
                            jVarK = jVarT;
                        } else {
                            jVarK = jVarT.m(obj2 != null ? obj2.hashCode() : 0, obj2, v(iF2), i16, dVar);
                        }
                    } else {
                        jVarK = jVarT;
                    }
                } else {
                    int iF3 = f(iLowestOneBit2);
                    Object obj3 = this.f87651d[iF3];
                    Object objV2 = v(iF3);
                    int iF4 = jVar.f(iLowestOneBit2);
                    Object obj4 = jVar.f87651d[iF4];
                    jVarK = k(obj3 != null ? obj3.hashCode() : 0, obj3, objV2, obj4 != null ? obj4.hashCode() : 0, obj4, jVar.v(iF4), i2 + 5, dVar.b);
                }
            }
            objArr[length2] = jVarK;
            i14++;
            i13 ^= iLowestOneBit2;
            i3 = 0;
        }
        int i17 = 0;
        while (i12 != 0) {
            int iLowestOneBit3 = Integer.lowestOneBit(i12);
            int i18 = i17 * 2;
            if (jVar.i(iLowestOneBit3)) {
                int iF5 = jVar.f(iLowestOneBit3);
                Object[] objArr5 = jVar2.f87651d;
                objArr5[i18] = jVar.f87651d[iF5];
                objArr5[i18 + 1] = jVar.v(iF5);
                if (i(iLowestOneBit3)) {
                    aVar.f87684a++;
                }
            } else {
                int iF6 = f(iLowestOneBit3);
                Object[] objArr6 = jVar2.f87651d;
                objArr6[i18] = this.f87651d[iF6];
                objArr6[i18 + 1] = v(iF6);
            }
            i17++;
            i12 ^= iLowestOneBit3;
        }
        if (!e(jVar2)) {
            return jVar.e(jVar2) ? jVar : jVar2;
        }
        return this;
    }

    public final j o(int i2, Object obj, int i3, d dVar) {
        j jVarO;
        int iC = 1 << org.jetbrains.compose.resources.vector.a.c(i2, i3);
        if (i(iC)) {
            int iF = f(iC);
            if (Intrinsics.e(obj, this.f87651d[iF])) {
                return q(iF, iC, dVar);
            }
        } else if (j(iC)) {
            int iU = u(iC);
            j jVarT = t(iU);
            if (i3 == 30) {
                int iC2 = jVarT.c(obj);
                jVarO = iC2 != -1 ? jVarT.l(iC2, dVar) : jVarT;
            } else {
                jVarO = jVarT.o(i2, obj, i3 + 5, dVar);
            }
            return r(jVarT, jVarO, iU, iC, dVar.b);
        }
        return this;
    }

    public final j p(int i2, Object obj, Object obj2, int i3, d dVar) {
        d dVar2;
        j jVarP;
        int iC = 1 << org.jetbrains.compose.resources.vector.a.c(i2, i3);
        if (i(iC)) {
            int iF = f(iC);
            return (Intrinsics.e(obj, this.f87651d[iF]) && Intrinsics.e(obj2, v(iF))) ? q(iF, iC, dVar) : this;
        }
        if (!j(iC)) {
            return this;
        }
        int iU = u(iC);
        j jVarT = t(iU);
        if (i3 == 30) {
            int iC2 = jVarT.c(obj);
            jVarP = (iC2 == -1 || !Intrinsics.e(obj2, jVarT.v(iC2))) ? jVarT : jVarT.l(iC2, dVar);
            dVar2 = dVar;
        } else {
            dVar2 = dVar;
            jVarP = jVarT.p(i2, obj, obj2, i3 + 5, dVar2);
        }
        return r(jVarT, jVarP, iU, iC, dVar2.b);
    }

    public final j q(int i2, int i3, d dVar) {
        dVar.f(dVar.f87641f - 1);
        dVar.f87639d = v(i2);
        Object[] objArr = this.f87651d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.f87650c != dVar.b) {
            return new j(i3 ^ this.f87649a, this.b, org.jetbrains.compose.resources.vector.a.b(i2, objArr), dVar.b);
        }
        this.f87651d = org.jetbrains.compose.resources.vector.a.b(i2, objArr);
        this.f87649a ^= i3;
        return this;
    }

    public final j r(j jVar, j jVar2, int i2, int i3, kotlinx.collections.immutable.internal.b bVar) {
        if (jVar2 != null) {
            return jVar != jVar2 ? s(i2, jVar2, bVar) : this;
        }
        Object[] objArr = this.f87651d;
        if (objArr.length == 1) {
            return null;
        }
        if (this.f87650c != bVar) {
            Object[] objArr2 = new Object[objArr.length - 1];
            u.i(objArr, 0, objArr2, i2, 6);
            u.g(objArr, i2, objArr2, i2 + 1, objArr.length);
            return new j(this.f87649a, this.b ^ i3, objArr2, bVar);
        }
        Object[] objArr3 = new Object[objArr.length - 1];
        u.i(objArr, 0, objArr3, i2, 6);
        u.g(objArr, i2, objArr3, i2 + 1, objArr.length);
        this.f87651d = objArr3;
        this.b ^= i3;
        return this;
    }

    public final j s(int i2, j jVar, kotlinx.collections.immutable.internal.b bVar) {
        kotlinx.collections.immutable.internal.b bVar2 = jVar.f87650c;
        Object[] objArr = this.f87651d;
        if (objArr.length == 1 && jVar.f87651d.length == 2 && jVar.b == 0) {
            jVar.f87649a = this.b;
            return jVar;
        }
        if (this.f87650c == bVar) {
            objArr[i2] = jVar;
            return this;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        objArrCopyOf[i2] = jVar;
        return new j(this.f87649a, this.b, objArrCopyOf, bVar);
    }

    public final j t(int i2) {
        Object obj = this.f87651d[i2];
        obj.getClass();
        return (j) obj;
    }

    public final int u(int i2) {
        return (this.f87651d.length - 1) - Integer.bitCount(this.b & (i2 - 1));
    }

    public final Object v(int i2) {
        return this.f87651d[i2 + 1];
    }
}
