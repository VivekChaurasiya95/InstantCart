package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;

import androidx.compose.runtime.s1;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final q f6495e = new q(0, 0, new Object[0], null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6496a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.runtime.external.kotlinx.collections.immutable.internal.b f6497c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object[] f6498d;

    public q(int i2, int i3, Object[] objArr, androidx.compose.runtime.external.kotlinx.collections.immutable.internal.b bVar) {
        this.f6496a = i2;
        this.b = i3;
        this.f6497c = bVar;
        this.f6498d = objArr;
    }

    public static q j(int i2, Object obj, Object obj2, int i3, Object obj3, Object obj4, int i4, androidx.compose.runtime.external.kotlinx.collections.immutable.internal.b bVar) {
        if (i4 > 30) {
            return new q(0, 0, new Object[]{obj, obj2, obj3, obj4}, bVar);
        }
        int iB = com.facebook.appevents.j.B(i2, i4);
        int iB2 = com.facebook.appevents.j.B(i3, i4);
        if (iB != iB2) {
            return new q((1 << iB) | (1 << iB2), 0, iB < iB2 ? new Object[]{obj, obj2, obj3, obj4} : new Object[]{obj3, obj4, obj, obj2}, bVar);
        }
        return new q(0, 1 << iB, new Object[]{j(i2, obj, obj2, i3, obj3, obj4, i4 + 5, bVar)}, bVar);
    }

    public final Object[] a(int i2, int i3, int i4, Object obj, Object obj2, int i5, androidx.compose.runtime.external.kotlinx.collections.immutable.internal.b bVar) {
        Object obj3 = this.f6498d[i2];
        q qVarJ = j(obj3 != null ? obj3.hashCode() : 0, obj3, x(i2), i4, obj, obj2, i5 + 5, bVar);
        int iT = t(i3);
        int i6 = iT + 1;
        Object[] objArr = this.f6498d;
        Object[] objArr2 = new Object[objArr.length - 1];
        kotlin.collections.u.i(objArr, 0, objArr2, i2, 6);
        kotlin.collections.u.g(objArr, i2, objArr2, i2 + 2, i6);
        objArr2[iT - 1] = qVarJ;
        kotlin.collections.u.g(objArr, iT, objArr2, i6, objArr.length);
        return objArr2;
    }

    public final int b() {
        if (this.b == 0) {
            return this.f6498d.length / 2;
        }
        int iBitCount = Integer.bitCount(this.f6496a);
        int length = this.f6498d.length;
        for (int i2 = iBitCount * 2; i2 < length; i2++) {
            iBitCount += s(i2).b();
        }
        return iBitCount;
    }

    public final boolean c(Object obj) {
        kotlin.ranges.i iVarJ = kotlin.ranges.r.j(2, kotlin.ranges.r.k(0, this.f6498d.length));
        int i2 = iVarJ.f87487a;
        int i3 = iVarJ.b;
        int i4 = iVarJ.f87488c;
        if ((i4 > 0 && i2 <= i3) || (i4 < 0 && i3 <= i2)) {
            while (!Intrinsics.e(obj, this.f6498d[i2])) {
                if (i2 != i3) {
                    i2 += i4;
                }
            }
            return true;
        }
        return false;
    }

    public final boolean d(int i2, int i3, Object obj) {
        int iB = 1 << com.facebook.appevents.j.B(i2, i3);
        if (h(iB)) {
            return Intrinsics.e(obj, this.f6498d[f(iB)]);
        }
        if (!i(iB)) {
            return false;
        }
        q qVarS = s(t(iB));
        return i3 == 30 ? qVarS.c(obj) : qVarS.d(i2, i3 + 5, obj);
    }

    public final boolean e(q qVar) {
        if (this == qVar) {
            return true;
        }
        if (this.b == qVar.b && this.f6496a == qVar.f6496a) {
            int length = this.f6498d.length;
            for (int i2 = 0; i2 < length; i2++) {
                if (this.f6498d[i2] == qVar.f6498d[i2]) {
                }
            }
            return true;
        }
        return false;
    }

    public final int f(int i2) {
        return Integer.bitCount(this.f6496a & (i2 - 1)) * 2;
    }

    public final Object g(int i2, int i3, Object obj) {
        int iB = 1 << com.facebook.appevents.j.B(i2, i3);
        if (h(iB)) {
            int iF = f(iB);
            if (Intrinsics.e(obj, this.f6498d[iF])) {
                return x(iF);
            }
            return null;
        }
        if (!i(iB)) {
            return null;
        }
        q qVarS = s(t(iB));
        if (i3 != 30) {
            return qVarS.g(i2, i3 + 5, obj);
        }
        kotlin.ranges.i iVarJ = kotlin.ranges.r.j(2, kotlin.ranges.r.k(0, qVarS.f6498d.length));
        int i4 = iVarJ.f87487a;
        int i5 = iVarJ.b;
        int i6 = iVarJ.f87488c;
        if ((i6 <= 0 || i4 > i5) && (i6 >= 0 || i5 > i4)) {
            return null;
        }
        while (!Intrinsics.e(obj, qVarS.f6498d[i4])) {
            if (i4 == i5) {
                return null;
            }
            i4 += i6;
        }
        return qVarS.x(i4);
    }

    public final boolean h(int i2) {
        return (this.f6496a & i2) != 0;
    }

    public final boolean i(int i2) {
        return (this.b & i2) != 0;
    }

    public final q k(int i2, e eVar) {
        eVar.h(eVar.f6485f - 1);
        eVar.f6483d = x(i2);
        Object[] objArr = this.f6498d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.f6497c != eVar.b) {
            return new q(0, 0, com.facebook.appevents.j.g(i2, objArr), eVar.b);
        }
        this.f6498d = com.facebook.appevents.j.g(i2, objArr);
        return this;
    }

    public final q l(int i2, Object obj, Object obj2, int i3, e eVar) {
        e eVar2;
        q qVarL;
        int iB = 1 << com.facebook.appevents.j.B(i2, i3);
        boolean zH = h(iB);
        androidx.compose.runtime.external.kotlinx.collections.immutable.internal.b bVar = this.f6497c;
        if (zH) {
            int iF = f(iB);
            if (!Intrinsics.e(obj, this.f6498d[iF])) {
                eVar.h(eVar.f6485f + 1);
                androidx.compose.runtime.external.kotlinx.collections.immutable.internal.b bVar2 = eVar.b;
                if (bVar != bVar2) {
                    return new q(this.f6496a ^ iB, this.b | iB, a(iF, iB, i2, obj, obj2, i3, bVar2), bVar2);
                }
                this.f6498d = a(iF, iB, i2, obj, obj2, i3, bVar2);
                this.f6496a ^= iB;
                this.b |= iB;
                return this;
            }
            eVar.f6483d = x(iF);
            if (x(iF) == obj2) {
                return this;
            }
            if (bVar == eVar.b) {
                this.f6498d[iF + 1] = obj2;
                return this;
            }
            eVar.f6484e++;
            Object[] objArr = this.f6498d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            objArrCopyOf[iF + 1] = obj2;
            return new q(this.f6496a, this.b, objArrCopyOf, eVar.b);
        }
        if (!i(iB)) {
            eVar.h(eVar.f6485f + 1);
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.b bVar3 = eVar.b;
            int iF2 = f(iB);
            Object[] objArr2 = this.f6498d;
            if (bVar != bVar3) {
                return new q(this.f6496a | iB, this.b, com.facebook.appevents.j.f(obj, obj2, objArr2, iF2), bVar3);
            }
            this.f6498d = com.facebook.appevents.j.f(obj, obj2, objArr2, iF2);
            this.f6496a |= iB;
            return this;
        }
        int iT = t(iB);
        q qVarS = s(iT);
        if (i3 == 30) {
            kotlin.ranges.i iVarJ = kotlin.ranges.r.j(2, kotlin.ranges.r.k(0, qVarS.f6498d.length));
            int i4 = iVarJ.f87487a;
            int i5 = iVarJ.b;
            int i6 = iVarJ.f87488c;
            if ((i6 > 0 && i4 <= i5) || (i6 < 0 && i5 <= i4)) {
                while (true) {
                    if (!Intrinsics.e(obj, qVarS.f6498d[i4])) {
                        if (i4 == i5) {
                            eVar.h(eVar.f6485f + 1);
                            qVarL = new q(0, 0, com.facebook.appevents.j.f(obj, obj2, qVarS.f6498d, 0), eVar.b);
                            break;
                        }
                        i4 += i6;
                    } else {
                        eVar.f6483d = qVarS.x(i4);
                        if (qVarS.f6497c != eVar.b) {
                            eVar.f6484e++;
                            Object[] objArr3 = qVarS.f6498d;
                            Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length);
                            objArrCopyOf2[i4 + 1] = obj2;
                            qVarL = new q(0, 0, objArrCopyOf2, eVar.b);
                            break;
                        }
                        qVarS.f6498d[i4 + 1] = obj2;
                        qVarL = qVarS;
                        break;
                    }
                }
            } else {
                eVar.h(eVar.f6485f + 1);
                qVarL = new q(0, 0, com.facebook.appevents.j.f(obj, obj2, qVarS.f6498d, 0), eVar.b);
                break;
            }
            eVar2 = eVar;
        } else {
            eVar2 = eVar;
            qVarL = qVarS.l(i2, obj, obj2, i3 + 5, eVar2);
        }
        return qVarS == qVarL ? this : r(iT, qVarL, eVar2.b);
    }

    public final q m(q qVar, int i2, androidx.compose.runtime.external.kotlinx.collections.immutable.internal.a aVar, e eVar) {
        q qVar2;
        Object[] objArr;
        q qVarJ;
        if (this == qVar) {
            aVar.f6517a += b();
            return this;
        }
        int i3 = 0;
        if (i2 > 30) {
            androidx.compose.runtime.external.kotlinx.collections.immutable.internal.b bVar = eVar.b;
            int i4 = qVar.b;
            Object[] objArr2 = this.f6498d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length + qVar.f6498d.length);
            int length = this.f6498d.length;
            kotlin.ranges.i iVarJ = kotlin.ranges.r.j(2, kotlin.ranges.r.k(0, qVar.f6498d.length));
            int i5 = iVarJ.f87487a;
            int i6 = iVarJ.b;
            int i7 = iVarJ.f87488c;
            if ((i7 > 0 && i5 <= i6) || (i7 < 0 && i6 <= i5)) {
                while (true) {
                    if (c(qVar.f6498d[i5])) {
                        aVar.f6517a++;
                    } else {
                        Object[] objArr3 = qVar.f6498d;
                        objArrCopyOf[length] = objArr3[i5];
                        objArrCopyOf[length + 1] = objArr3[i5 + 1];
                        length += 2;
                    }
                    if (i5 == i6) {
                        break;
                    }
                    i5 += i7;
                }
            }
            if (length != this.f6498d.length) {
                if (length == qVar.f6498d.length) {
                    return qVar;
                }
                return length == objArrCopyOf.length ? new q(0, 0, objArrCopyOf, bVar) : new q(0, 0, Arrays.copyOf(objArrCopyOf, length), bVar);
            }
        } else {
            int i8 = this.b | qVar.b;
            int i9 = this.f6496a;
            int i10 = qVar.f6496a;
            int i11 = (i9 ^ i10) & (~i8);
            int i12 = i9 & i10;
            int i13 = i11;
            while (i12 != 0) {
                int iLowestOneBit = Integer.lowestOneBit(i12);
                if (Intrinsics.e(this.f6498d[f(iLowestOneBit)], qVar.f6498d[qVar.f(iLowestOneBit)])) {
                    i13 |= iLowestOneBit;
                } else {
                    i8 |= iLowestOneBit;
                }
                i12 ^= iLowestOneBit;
            }
            if ((i8 & i13) != 0) {
                s1.b("Check failed.");
            }
            if (Intrinsics.e(this.f6497c, eVar.b) && this.f6496a == i13 && this.b == i8) {
                qVar2 = this;
            } else {
                qVar2 = new q(i13, i8, new Object[Integer.bitCount(i8) + (Integer.bitCount(i13) * 2)], null);
            }
            int i14 = i8;
            int i15 = 0;
            while (i14 != 0) {
                int iLowestOneBit2 = Integer.lowestOneBit(i14);
                Object[] objArr4 = qVar2.f6498d;
                int length2 = (objArr4.length - 1) - i15;
                if (i(iLowestOneBit2)) {
                    qVarJ = s(t(iLowestOneBit2));
                    if (qVar.i(iLowestOneBit2)) {
                        qVarJ = qVarJ.m(qVar.s(qVar.t(iLowestOneBit2)), i2 + 5, aVar, eVar);
                        objArr = objArr4;
                    } else if (qVar.h(iLowestOneBit2)) {
                        int iF = qVar.f(iLowestOneBit2);
                        Object obj = qVar.f6498d[iF];
                        Object objX = qVar.x(iF);
                        int i16 = eVar.f6485f;
                        objArr = objArr4;
                        qVarJ = qVarJ.l(obj != null ? obj.hashCode() : i3, obj, objX, i2 + 5, eVar);
                        if (eVar.f6485f == i16) {
                            aVar.f6517a++;
                        }
                    } else {
                        objArr = objArr4;
                    }
                } else {
                    objArr = objArr4;
                    if (qVar.i(iLowestOneBit2)) {
                        q qVarS = qVar.s(qVar.t(iLowestOneBit2));
                        if (h(iLowestOneBit2)) {
                            int iF2 = f(iLowestOneBit2);
                            Object obj2 = this.f6498d[iF2];
                            int i17 = i2 + 5;
                            if (qVarS.d(obj2 != null ? obj2.hashCode() : 0, i17, obj2)) {
                                aVar.f6517a++;
                                qVarJ = qVarS;
                            } else {
                                qVarJ = qVarS.l(obj2 != null ? obj2.hashCode() : 0, obj2, x(iF2), i17, eVar);
                            }
                        } else {
                            qVarJ = qVarS;
                        }
                    } else {
                        int iF3 = f(iLowestOneBit2);
                        Object obj3 = this.f6498d[iF3];
                        Object objX2 = x(iF3);
                        int iF4 = qVar.f(iLowestOneBit2);
                        Object obj4 = qVar.f6498d[iF4];
                        qVarJ = j(obj3 != null ? obj3.hashCode() : 0, obj3, objX2, obj4 != null ? obj4.hashCode() : 0, obj4, qVar.x(iF4), i2 + 5, eVar.b);
                    }
                }
                objArr[length2] = qVarJ;
                i15++;
                i14 ^= iLowestOneBit2;
                i3 = 0;
            }
            int i18 = 0;
            while (i13 != 0) {
                int iLowestOneBit3 = Integer.lowestOneBit(i13);
                int i19 = i18 * 2;
                if (qVar.h(iLowestOneBit3)) {
                    int iF5 = qVar.f(iLowestOneBit3);
                    Object[] objArr5 = qVar2.f6498d;
                    objArr5[i19] = qVar.f6498d[iF5];
                    objArr5[i19 + 1] = qVar.x(iF5);
                    if (h(iLowestOneBit3)) {
                        aVar.f6517a++;
                    }
                } else {
                    int iF6 = f(iLowestOneBit3);
                    Object[] objArr6 = qVar2.f6498d;
                    objArr6[i19] = this.f6498d[iF6];
                    objArr6[i19 + 1] = x(iF6);
                }
                i18++;
                i13 ^= iLowestOneBit3;
            }
            if (!e(qVar2)) {
                return qVar.e(qVar2) ? qVar : qVar2;
            }
        }
        return this;
    }

    public final q n(int i2, Object obj, int i3, e eVar) {
        q qVarN;
        int iB = 1 << com.facebook.appevents.j.B(i2, i3);
        if (h(iB)) {
            int iF = f(iB);
            if (Intrinsics.e(obj, this.f6498d[iF])) {
                return p(iF, iB, eVar);
            }
        } else if (i(iB)) {
            int iT = t(iB);
            q qVarS = s(iT);
            if (i3 == 30) {
                kotlin.ranges.i iVarJ = kotlin.ranges.r.j(2, kotlin.ranges.r.k(0, qVarS.f6498d.length));
                int i4 = iVarJ.f87487a;
                int i5 = iVarJ.b;
                int i6 = iVarJ.f87488c;
                if ((i6 > 0 && i4 <= i5) || (i6 < 0 && i5 <= i4)) {
                    while (true) {
                        if (!Intrinsics.e(obj, qVarS.f6498d[i4])) {
                            if (i4 == i5) {
                                qVarN = qVarS;
                                break;
                            }
                            i4 += i6;
                        } else {
                            qVarN = qVarS.k(i4, eVar);
                            break;
                        }
                    }
                } else {
                    qVarN = qVarS;
                    break;
                }
            } else {
                qVarN = qVarS.n(i2, obj, i3 + 5, eVar);
            }
            return q(qVarS, qVarN, iT, iB, eVar.b);
        }
        return this;
    }

    public final q o(int i2, Object obj, Object obj2, int i3, e eVar) {
        e eVar2;
        q qVarO;
        int iB = 1 << com.facebook.appevents.j.B(i2, i3);
        if (h(iB)) {
            int iF = f(iB);
            return (Intrinsics.e(obj, this.f6498d[iF]) && Intrinsics.e(obj2, x(iF))) ? p(iF, iB, eVar) : this;
        }
        if (!i(iB)) {
            return this;
        }
        int iT = t(iB);
        q qVarS = s(iT);
        if (i3 == 30) {
            kotlin.ranges.i iVarJ = kotlin.ranges.r.j(2, kotlin.ranges.r.k(0, qVarS.f6498d.length));
            int i4 = iVarJ.f87487a;
            int i5 = iVarJ.b;
            int i6 = iVarJ.f87488c;
            if ((i6 > 0 && i4 <= i5) || (i6 < 0 && i5 <= i4)) {
                while (true) {
                    if (!Intrinsics.e(obj, qVarS.f6498d[i4]) || !Intrinsics.e(obj2, qVarS.x(i4))) {
                        if (i4 == i5) {
                            qVarO = qVarS;
                            break;
                        }
                        i4 += i6;
                    } else {
                        qVarO = qVarS.k(i4, eVar);
                        break;
                    }
                }
            } else {
                qVarO = qVarS;
                break;
            }
            eVar2 = eVar;
        } else {
            eVar2 = eVar;
            qVarO = qVarS.o(i2, obj, obj2, i3 + 5, eVar2);
        }
        return q(qVarS, qVarO, iT, iB, eVar2.b);
    }

    public final q p(int i2, int i3, e eVar) {
        eVar.h(eVar.f6485f - 1);
        eVar.f6483d = x(i2);
        Object[] objArr = this.f6498d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.f6497c != eVar.b) {
            return new q(i3 ^ this.f6496a, this.b, com.facebook.appevents.j.g(i2, objArr), eVar.b);
        }
        this.f6498d = com.facebook.appevents.j.g(i2, objArr);
        this.f6496a ^= i3;
        return this;
    }

    public final q q(q qVar, q qVar2, int i2, int i3, androidx.compose.runtime.external.kotlinx.collections.immutable.internal.b bVar) {
        androidx.compose.runtime.external.kotlinx.collections.immutable.internal.b bVar2 = this.f6497c;
        if (qVar2 != null) {
            return (bVar2 == bVar || qVar != qVar2) ? r(i2, qVar2, bVar) : this;
        }
        Object[] objArr = this.f6498d;
        if (objArr.length == 1) {
            return null;
        }
        if (bVar2 != bVar) {
            return new q(this.f6496a, this.b ^ i3, com.facebook.appevents.j.h(i2, objArr), bVar);
        }
        this.f6498d = com.facebook.appevents.j.h(i2, objArr);
        this.b ^= i3;
        return this;
    }

    public final q r(int i2, q qVar, androidx.compose.runtime.external.kotlinx.collections.immutable.internal.b bVar) {
        Object[] objArr = this.f6498d;
        if (objArr.length == 1 && qVar.f6498d.length == 2 && qVar.b == 0) {
            qVar.f6496a = this.b;
            return qVar;
        }
        if (this.f6497c == bVar) {
            objArr[i2] = qVar;
            return this;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        objArrCopyOf[i2] = qVar;
        return new q(this.f6496a, this.b, objArrCopyOf, bVar);
    }

    public final q s(int i2) {
        Object obj = this.f6498d[i2];
        obj.getClass();
        return (q) obj;
    }

    public final int t(int i2) {
        return (this.f6498d.length - 1) - Integer.bitCount(this.b & (i2 - 1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c6, code lost:
    
        if (r13 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00cf, code lost:
    
        if (r13 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00d2, code lost:
    
        r13.b = w(r11, r4, (androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.q) r13.b);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00dc, code lost:
    
        return r13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final p u(Object obj, int i2, int i3, Object obj2) {
        p pVarU;
        int i4 = 1;
        int iB = 1 << com.facebook.appevents.j.B(i2, i3);
        int i5 = 0;
        if (h(iB)) {
            int iF = f(iB);
            if (!Intrinsics.e(obj, this.f6498d[iF])) {
                return new p(new q(this.f6496a ^ iB, this.b | iB, a(iF, iB, i2, obj, obj2, i3, null), null), i4);
            }
            if (x(iF) != obj2) {
                Object[] objArr = this.f6498d;
                Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                objArrCopyOf[iF + 1] = obj2;
                return new p(new q(this.f6496a, this.b, objArrCopyOf, null), i5);
            }
        } else {
            if (!i(iB)) {
                return new p(new q(this.f6496a | iB, this.b, com.facebook.appevents.j.f(obj, obj2, this.f6498d, f(iB)), null), i4);
            }
            int iT = t(iB);
            q qVarS = s(iT);
            if (i3 == 30) {
                kotlin.ranges.i iVarJ = kotlin.ranges.r.j(2, kotlin.ranges.r.k(0, qVarS.f6498d.length));
                int i6 = iVarJ.f87487a;
                int i7 = iVarJ.b;
                int i8 = iVarJ.f87488c;
                if ((i8 > 0 && i6 <= i7) || (i8 < 0 && i7 <= i6)) {
                    while (true) {
                        if (!Intrinsics.e(obj, qVarS.f6498d[i6])) {
                            if (i6 == i7) {
                                pVarU = new p(new q(0, 0, com.facebook.appevents.j.f(obj, obj2, qVarS.f6498d, 0), null), i4);
                                break;
                            }
                            i6 += i8;
                        } else {
                            if (obj2 != qVarS.x(i6)) {
                                Object[] objArr2 = qVarS.f6498d;
                                Object[] objArrCopyOf2 = Arrays.copyOf(objArr2, objArr2.length);
                                objArrCopyOf2[i6 + 1] = obj2;
                                pVarU = new p(new q(0, 0, objArrCopyOf2, null), i5);
                                break;
                            }
                            pVarU = null;
                            break;
                        }
                    }
                } else {
                    pVarU = new p(new q(0, 0, com.facebook.appevents.j.f(obj, obj2, qVarS.f6498d, 0), null), i4);
                    break;
                }
            } else {
                pVarU = qVarS.u(obj, i2, i3 + 5, obj2);
            }
        }
        return null;
    }

    public final q v(int i2, int i3, Object obj) {
        q qVarV;
        int iB = 1 << com.facebook.appevents.j.B(i2, i3);
        if (h(iB)) {
            int iF = f(iB);
            if (!Intrinsics.e(obj, this.f6498d[iF])) {
                return this;
            }
            Object[] objArr = this.f6498d;
            if (objArr.length != 2) {
                return new q(this.f6496a ^ iB, this.b, com.facebook.appevents.j.g(iF, objArr), null);
            }
        } else {
            if (!i(iB)) {
                return this;
            }
            int iT = t(iB);
            q qVarS = s(iT);
            if (i3 == 30) {
                kotlin.ranges.i iVarJ = kotlin.ranges.r.j(2, kotlin.ranges.r.k(0, qVarS.f6498d.length));
                int i4 = iVarJ.f87487a;
                int i5 = iVarJ.b;
                int i6 = iVarJ.f87488c;
                if ((i6 > 0 && i4 <= i5) || (i6 < 0 && i5 <= i4)) {
                    while (true) {
                        if (!Intrinsics.e(obj, qVarS.f6498d[i4])) {
                            if (i4 == i5) {
                                qVarV = qVarS;
                                break;
                            }
                            i4 += i6;
                        } else {
                            Object[] objArr2 = qVarS.f6498d;
                            if (objArr2.length != 2) {
                                qVarV = new q(0, 0, com.facebook.appevents.j.g(i4, objArr2), null);
                                break;
                            }
                            qVarV = null;
                            break;
                        }
                    }
                } else {
                    qVarV = qVarS;
                    break;
                }
            } else {
                qVarV = qVarS.v(i2, i3 + 5, obj);
            }
            if (qVarV != null) {
                return qVarS != qVarV ? w(iT, iB, qVarV) : this;
            }
            Object[] objArr3 = this.f6498d;
            if (objArr3.length != 1) {
                return new q(this.f6496a, this.b ^ iB, com.facebook.appevents.j.h(iT, objArr3), null);
            }
        }
        return null;
    }

    public final q w(int i2, int i3, q qVar) {
        Object[] objArr = qVar.f6498d;
        if (objArr.length != 2 || qVar.b != 0) {
            Object[] objArr2 = this.f6498d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
            objArrCopyOf[i2] = qVar;
            return new q(this.f6496a, this.b, objArrCopyOf, null);
        }
        if (this.f6498d.length == 1) {
            qVar.f6496a = this.b;
            return qVar;
        }
        int iF = f(i3);
        Object[] objArr3 = this.f6498d;
        Object obj = objArr[0];
        Object obj2 = objArr[1];
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length + 1);
        kotlin.collections.u.g(objArrCopyOf2, i2 + 2, objArrCopyOf2, i2 + 1, objArr3.length);
        kotlin.collections.u.g(objArrCopyOf2, iF + 2, objArrCopyOf2, iF, i2);
        objArrCopyOf2[iF] = obj;
        objArrCopyOf2[iF + 1] = obj2;
        return new q(this.f6496a ^ i3, this.b ^ i3, objArrCopyOf2, null);
    }

    public final Object x(int i2) {
        return this.f6498d[i2 + 1];
    }
}
