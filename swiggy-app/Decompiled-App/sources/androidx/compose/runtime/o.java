package androidx.compose.runtime;

import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l1 f6620a = new l1("provider");
    public static final l1 b = new l1("provider");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l1 f6621c = new l1("compositionLocalMap");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l1 f6622d = new l1("providers");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l1 f6623e = new l1("reference");

    public static final void a(@NotNull String str) {
        throw new ComposeRuntimeError(defpackage.w.D("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }

    @NotNull
    public static final Void b(@NotNull String str) {
        throw new ComposeRuntimeError(defpackage.w.D("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }

    /* JADX WARN: Code duplicated, block: B:82:0x01cc  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v13, types: [java.util.ArrayList] */
    public static final a1 c(s sVar, b1 b1Var, androidx.compose.runtime.composer.gapbuffer.k kVar, b bVar) {
        b1 b1Var2;
        w0 w0Var;
        androidx.compose.runtime.composer.gapbuffer.h hVar;
        boolean z;
        ?? arrayList;
        androidx.compose.runtime.composer.gapbuffer.b bVar2;
        long[] jArr;
        androidx.compose.runtime.composer.gapbuffer.b bVar3;
        int i2;
        int i3;
        int i4;
        boolean z2;
        boolean zG;
        long[] jArr2;
        int i5;
        long j2;
        long[] jArr3;
        int i6;
        int i7;
        w0 w0Var2 = l.f6605a;
        androidx.compose.runtime.composer.gapbuffer.h hVar2 = new androidx.compose.runtime.composer.gapbuffer.h();
        if (kVar.f6412e != null) {
            hVar2.b();
        }
        if (kVar.f6413f != null) {
            hVar2.f6406k = new androidx.collection.b0();
        }
        int i8 = kVar.t;
        if (bVar != null && kVar.F(i8) > 0) {
            int iG = kVar.v;
            while (iG > 0 && !kVar.y(iG)) {
                iG = kVar.G(iG, kVar.b);
            }
            if (iG >= 0 && kVar.y(iG)) {
                Object objE = kVar.E(iG);
                int i9 = iG + 1;
                int iU = kVar.u(iG) + iG;
                int iF = 0;
                while (i9 < iU) {
                    int iU2 = kVar.u(i9) + i9;
                    if (iU2 > i8) {
                        break;
                    }
                    iF += kVar.y(i9) ? 1 : kVar.F(i9);
                    i9 = iU2;
                }
                int iF2 = kVar.y(i8) ? 1 : kVar.F(i8);
                bVar.i(objE);
                bVar.b(iF, iF2);
                bVar.l();
            }
        }
        androidx.compose.runtime.composer.gapbuffer.b bVarA = b1Var.a();
        if (bVarA.a()) {
            sVar.getClass();
            if (sVar.n.f2185e > 0) {
                arrayList = new ArrayList();
                androidx.collection.p0 p0Var = sVar.n;
                long[] jArr4 = p0Var.f2182a;
                int length = jArr4.length - 2;
                if (length >= 0) {
                    int i10 = 0;
                    while (true) {
                        long j3 = jArr4[i10];
                        if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i11 = 8;
                            int i12 = 8 - ((~(i10 - length)) >>> 31);
                            int i13 = 0;
                            while (i13 < i12) {
                                if ((j3 & 255) < 128) {
                                    int i14 = i11;
                                    int i15 = (i10 << 3) + i13;
                                    bVar3 = bVarA;
                                    Object obj = p0Var.b[i15];
                                    Object obj2 = p0Var.f2183c[i15];
                                    obj.getClass();
                                    if (obj2 instanceof androidx.collection.q0) {
                                        androidx.collection.q0 q0Var = (androidx.collection.q0) obj2;
                                        Object[] objArr = q0Var.b;
                                        long[] jArr5 = q0Var.f2188a;
                                        int length2 = jArr5.length - 2;
                                        if (length2 >= 0) {
                                            int i16 = 0;
                                            while (true) {
                                                long j4 = jArr5[i16];
                                                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                    int i17 = 8 - ((~(i16 - length2)) >>> 31);
                                                    int i18 = 0;
                                                    while (i18 < i17) {
                                                        if ((j4 & 255) < 128) {
                                                            i5 = i18;
                                                            int i19 = (i16 << 3) + i5;
                                                            j2 = j4;
                                                            Object obj3 = objArr[i19];
                                                            y1 y1Var = (y1) obj;
                                                            jArr3 = jArr5;
                                                            androidx.compose.runtime.composer.gapbuffer.b bVar4 = y1Var.f6838c;
                                                            if (bVar4 != null) {
                                                                androidx.compose.runtime.composer.gapbuffer.b bVarE = com.facebook.appevents.c.e(bVar3);
                                                                i7 = i13;
                                                                androidx.compose.runtime.composer.gapbuffer.b bVarE2 = com.facebook.appevents.c.e(bVar4);
                                                                int iC = kVar.c(bVarE);
                                                                i6 = length;
                                                                int i20 = kVar.b[(iC * 5) + 3] + iC;
                                                                int i21 = bVarE2.f6316a;
                                                                if (iC <= i21 && i21 < i20) {
                                                                    arrayList.add(new Pair(y1Var, obj3));
                                                                    q0Var.m(i19);
                                                                }
                                                            }
                                                            j4 = j2 >> i14;
                                                            i18 = i5 + 1;
                                                            jArr5 = jArr3;
                                                            length = i6;
                                                            i13 = i7;
                                                        } else {
                                                            i5 = i18;
                                                            j2 = j4;
                                                            jArr3 = jArr5;
                                                        }
                                                        i6 = length;
                                                        i7 = i13;
                                                        j4 = j2 >> i14;
                                                        i18 = i5 + 1;
                                                        jArr5 = jArr3;
                                                        length = i6;
                                                        i13 = i7;
                                                    }
                                                    jArr2 = jArr5;
                                                    i2 = length;
                                                    i3 = i13;
                                                    if (i17 != i14) {
                                                        break;
                                                    }
                                                } else {
                                                    jArr2 = jArr5;
                                                    i2 = length;
                                                    i3 = i13;
                                                }
                                                if (i16 == length2) {
                                                    break;
                                                }
                                                i16++;
                                                i14 = 8;
                                                jArr5 = jArr2;
                                                length = i2;
                                                i13 = i3;
                                            }
                                        } else {
                                            i2 = length;
                                            i3 = i13;
                                        }
                                        zG = q0Var.g();
                                    } else {
                                        i2 = length;
                                        i3 = i13;
                                        obj2.getClass();
                                        y1 y1Var2 = (y1) obj;
                                        androidx.compose.runtime.composer.gapbuffer.b bVar5 = y1Var2.f6838c;
                                        if (bVar5 != null) {
                                            androidx.compose.runtime.composer.gapbuffer.b bVarE3 = com.facebook.appevents.c.e(bVar3);
                                            androidx.compose.runtime.composer.gapbuffer.b bVarE4 = com.facebook.appevents.c.e(bVar5);
                                            int iC2 = kVar.c(bVarE3);
                                            int i22 = kVar.b[(iC2 * 5) + 3] + iC2;
                                            int i23 = bVarE4.f6316a;
                                            if (iC2 > i23 || i23 >= i22) {
                                                z2 = false;
                                            } else {
                                                arrayList.add(new Pair(y1Var2, obj2));
                                                z2 = true;
                                            }
                                        } else {
                                            z2 = false;
                                        }
                                        zG = z2;
                                    }
                                    if (zG) {
                                        p0Var.l(i15);
                                    }
                                    i4 = 8;
                                } else {
                                    bVar3 = bVarA;
                                    w0Var2 = w0Var2;
                                    hVar2 = hVar2;
                                    i2 = length;
                                    j3 = j3;
                                    i3 = i13;
                                    i4 = i11;
                                }
                                j3 >>= i4;
                                i13 = i3 + 1;
                                i11 = i4;
                                bVarA = bVar3;
                                jArr4 = jArr4;
                                w0Var2 = w0Var2;
                                hVar2 = hVar2;
                                length = i2;
                            }
                            bVar2 = bVarA;
                            w0Var = w0Var2;
                            hVar = hVar2;
                            jArr = jArr4;
                            int i24 = length;
                            if (i12 != i11) {
                                break;
                            }
                            length = i24;
                        } else {
                            bVar2 = bVarA;
                            w0Var = w0Var2;
                            hVar = hVar2;
                            jArr = jArr4;
                        }
                        if (i10 == length) {
                            break;
                        }
                        i10++;
                        bVarA = bVar2;
                        jArr4 = jArr;
                        w0Var2 = w0Var;
                        hVar2 = hVar;
                    }
                } else {
                    w0Var = w0Var2;
                    hVar = hVar2;
                }
            } else {
                w0Var = w0Var2;
                hVar = hVar2;
                arrayList = EmptyList.f87280a;
            }
            b1Var2 = b1Var;
            b1Var2.h(CollectionsKt.j0((Iterable) arrayList, b1Var.d()));
        } else {
            b1Var2 = b1Var;
            w0Var = w0Var2;
            hVar = hVar2;
        }
        androidx.compose.runtime.composer.gapbuffer.k kVarH = hVar.h();
        try {
            kVarH.d();
            w0 w0Var3 = w0Var;
            kVarH.S(b1Var2.c(), w0Var3, false, 126665345);
            androidx.compose.runtime.composer.gapbuffer.k.z(kVarH);
            kVarH.U(b1Var2.f());
            List listD = kVar.D(com.facebook.appevents.c.e(b1Var2.a()), kVarH);
            kVarH.N();
            kVarH.j();
            kVarH.k();
            kVarH.e(true);
            androidx.compose.runtime.composer.gapbuffer.h hVar3 = hVar;
            a1 a1Var = new a1(hVar3);
            List list = listD;
            if (!list.isEmpty()) {
                int size = list.size();
                int i25 = 0;
                while (true) {
                    if (i25 >= size) {
                        z = false;
                        break;
                    }
                    androidx.compose.runtime.composer.gapbuffer.b bVar6 = (androidx.compose.runtime.composer.gapbuffer.b) listD.get(i25);
                    if (hVar3.i(bVar6)) {
                        int iA = hVar3.a(bVar6);
                        int iB = androidx.compose.runtime.composer.gapbuffer.j.b(iA, hVar3.f6397a);
                        int i26 = iA + 1;
                        if (((i26 < hVar3.b ? hVar3.f6397a[(i26 * 5) + 4] : hVar3.f6398c.length) - iB > 0 ? hVar3.f6398c[iB] : w0Var3) instanceof y1) {
                            z = true;
                            break;
                        }
                    }
                    i25++;
                }
            } else {
                z = false;
                break;
            }
            if (!z) {
                return a1Var;
            }
            n nVar = new n(sVar, b1Var2);
            androidx.compose.runtime.composer.gapbuffer.k kVarH2 = hVar3.h();
            try {
                t.b(kVarH2, listD, nVar);
                boolean z3 = true;
                return a1Var;
            } finally {
                kVarH2.e(false);
            }
        } catch (Throwable th) {
            kVarH.e(false);
            throw th;
        }
    }
}
