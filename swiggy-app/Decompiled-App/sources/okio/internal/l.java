package okio.internal;

import com.google.firebase.sessions.settings.RemoteSettings;
import in.swiggy.android.composer.feature.referral.ui.r;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlin.text.x;
import okio.ByteString;
import okio.e0;
import okio.k0;
import okio.m;
import okio.o;
import okio.t0;

/* JADX INFO: loaded from: classes8.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f88874a = new byte[0];

    public static final LinkedHashMap a(ArrayList arrayList) {
        String str = e0.b;
        e0 e0VarF = in.swiggy.dls.componentkit.view.recycler.c.f(RemoteSettings.FORWARD_SLASH_STRING, false);
        LinkedHashMap linkedHashMapI = p0.i(new Pair(e0VarF, new i(e0VarF, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, 65532)));
        for (i iVar : CollectionsKt.s0(new in.swiggy.koordinates.addressDefaulting.impl.c(3), arrayList)) {
            if (((i) linkedHashMapI.put(iVar.f88857a, iVar)) == null) {
                while (true) {
                    e0 e0Var = iVar.f88857a;
                    e0 e0VarC = e0Var.c();
                    if (e0VarC == null) {
                        break;
                    }
                    i iVar2 = (i) linkedHashMapI.get(e0VarC);
                    if (iVar2 != null) {
                        iVar2.q.add(e0Var);
                        break;
                    }
                    i iVar3 = new i(e0VarC, true, null, 0L, 0L, 0L, 0, 0L, 0, 0, null, null, null, 65532);
                    linkedHashMapI.put(e0VarC, iVar3);
                    iVar3.q.add(e0Var);
                    iVar = iVar3;
                }
            }
        }
        return linkedHashMapI;
    }

    public static final long b(k0 k0Var, ByteString byteString, int i2, long j2, long j3) {
        long j4;
        ByteString byteString2;
        byteString.getClass();
        int i3 = i2;
        long j5 = i3;
        com.facebook.appevents.j.n(byteString.e(), 0L, j5);
        boolean z = k0Var.f88882c;
        okio.f fVar = k0Var.b;
        if (z) {
            defpackage.e.f("closed");
            return 0L;
        }
        ByteString byteString3 = byteString;
        long j6 = j2;
        while (true) {
            long jA = a.a(fVar, byteString3, j6, j3, i3);
            long j7 = j6;
            long j8 = -1;
            if (jA != -1) {
                return jA;
            }
            long j9 = fVar.b;
            long j10 = (j9 - j5) + 1;
            if (j10 < j3) {
                if (j9 < j3) {
                    j4 = -1;
                    byteString2 = byteString;
                } else {
                    int iMax = (int) Math.max(1L, (j9 - j3) + 1);
                    int iMin = ((int) Math.min(j5, (fVar.b - j7) + 1)) - 1;
                    if (iMax <= iMin) {
                        while (true) {
                            j4 = j8;
                            byteString2 = byteString;
                            if (fVar.u(iMin, byteString2, fVar.b - ((long) iMin))) {
                                break;
                            }
                            if (iMin == iMax) {
                                return j4;
                            }
                            iMin--;
                            j8 = j4;
                        }
                    }
                }
                if (k0Var.f88881a.read(fVar, 8192L) == j4) {
                    return j4;
                }
                long jMax = Math.max(j7, j10);
                byteString3 = byteString2;
                j6 = jMax;
                i3 = i2;
            }
            return -1L;
        }
    }

    public static long c(k0 k0Var, ByteString byteString, long j2) {
        return b(k0Var, byteString, byteString.e(), 0L, j2);
    }

    public static final String d(int i2) {
        StringBuilder sb = new StringBuilder("0x");
        String string = Integer.toString(i2, CharsKt.checkRadix(16));
        string.getClass();
        sb.append(string);
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01b6 A[Catch: all -> 0x014a, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x014a, blocks: (B:3:0x000d, B:5:0x001b, B:6:0x0023, B:16:0x007a, B:18:0x0084, B:66:0x0149, B:62:0x0142, B:69:0x014e, B:97:0x01a9, B:100:0x01b6, B:95:0x01a4, B:107:0x01c2, B:110:0x01ce, B:111:0x01d5, B:112:0x01d6, B:113:0x01d9, B:114:0x01da, B:115:0x01ef, B:59:0x013d, B:92:0x019f, B:19:0x008d, B:21:0x0096, B:24:0x00a7, B:50:0x012c, B:46:0x0125, B:53:0x0130, B:54:0x0135, B:7:0x002c, B:9:0x0035, B:15:0x005b, B:104:0x01ba, B:105:0x01bf), top: B:131:0x000d, inners: #0, #1, #6, #10 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x01a9 A[Catch: all -> 0x014a, TRY_LEAVE, TryCatch #4 {all -> 0x014a, blocks: (B:3:0x000d, B:5:0x001b, B:6:0x0023, B:16:0x007a, B:18:0x0084, B:66:0x0149, B:62:0x0142, B:69:0x014e, B:97:0x01a9, B:100:0x01b6, B:95:0x01a4, B:107:0x01c2, B:110:0x01ce, B:111:0x01d5, B:112:0x01d6, B:113:0x01d9, B:114:0x01da, B:115:0x01ef, B:59:0x013d, B:92:0x019f, B:19:0x008d, B:21:0x0096, B:24:0x00a7, B:50:0x012c, B:46:0x0125, B:53:0x0130, B:54:0x0135, B:7:0x002c, B:9:0x0035, B:15:0x005b, B:104:0x01ba, B:105:0x01bf), top: B:131:0x000d, inners: #0, #1, #6, #10 }] */
    public static final t0 e(e0 e0Var, o oVar, Function1 function1) {
        k0 k0Var;
        Throwable th;
        Throwable th2;
        Throwable th3;
        oVar.getClass();
        okio.k kVarOpenReadOnly = oVar.openReadOnly(e0Var);
        try {
            long size = kVarOpenReadOnly.size();
            long j2 = size - 22;
            long j3 = 0;
            if (j2 < 0) {
                throw new IOException("not a zip: size=" + kVarOpenReadOnly.size());
            }
            long jMax = Math.max(size - 65558, 0L);
            do {
                k0 k0Var2 = new k0(kVarOpenReadOnly.d(j2));
                try {
                    if (k0Var2.Z0() == 101010256) {
                        int iD = k0Var2.d() & 65535;
                        int iD2 = k0Var2.d() & 65535;
                        long jD = k0Var2.d() & 65535;
                        if (jD != (k0Var2.d() & 65535) || iD != 0 || iD2 != 0) {
                            throw new IOException("unsupported zip: spanned");
                        }
                        k0Var2.skip(4L);
                        long jZ0 = ((long) k0Var2.Z0()) & 4294967295L;
                        int iD3 = k0Var2.d() & 65535;
                        androidx.camera.core.impl.utils.o oVar2 = new androidx.camera.core.impl.utils.o(iD3, jD, jZ0);
                        k0Var2.i0(iD3);
                        k0Var2.close();
                        long j4 = j2 - 20;
                        if (j4 > 0) {
                            k0 k0Var3 = new k0(kVarOpenReadOnly.d(j4));
                            try {
                                if (k0Var3.Z0() == 117853008) {
                                    int iZ0 = k0Var3.Z0();
                                    long jC0 = k0Var3.c0();
                                    if (k0Var3.Z0() != 1 || iZ0 != 0) {
                                        throw new IOException("unsupported zip: spanned");
                                    }
                                    k0 k0Var4 = new k0(kVarOpenReadOnly.d(jC0));
                                    try {
                                        int iZ1 = k0Var4.Z0();
                                        if (iZ1 != 101075792) {
                                            throw new IOException("bad zip: expected " + d(101075792) + " but was " + d(iZ1));
                                        }
                                        k0Var4.skip(12L);
                                        int iZ2 = k0Var4.Z0();
                                        int iZ3 = k0Var4.Z0();
                                        long jC1 = k0Var4.c0();
                                        if (jC1 != k0Var4.c0() || iZ2 != 0 || iZ3 != 0) {
                                            throw new IOException("unsupported zip: spanned");
                                        }
                                        k0Var4.skip(8L);
                                        androidx.camera.core.impl.utils.o oVar3 = new androidx.camera.core.impl.utils.o(iD3, jC1, k0Var4.c0());
                                        try {
                                            k0Var4.close();
                                            th3 = null;
                                        } catch (Throwable th4) {
                                            th3 = th4;
                                        }
                                        oVar2 = oVar3;
                                        if (th3 != null) {
                                            throw th3;
                                        }
                                    } catch (Throwable th5) {
                                        try {
                                            k0Var4.close();
                                        } catch (Throwable th6) {
                                            kotlin.e.a(th5, th6);
                                        }
                                        th3 = th5;
                                    }
                                }
                                try {
                                    k0Var3.close();
                                    th2 = null;
                                } catch (Throwable th7) {
                                    th2 = th7;
                                }
                            } catch (Throwable th8) {
                                try {
                                    k0Var3.close();
                                } catch (Throwable th9) {
                                    kotlin.e.a(th8, th9);
                                }
                                th2 = th8;
                            }
                            if (th2 != null) {
                                throw th2;
                            }
                        }
                        ArrayList arrayList = new ArrayList();
                        k0 k0Var5 = new k0(kVarOpenReadOnly.d(oVar2.f1627c));
                        try {
                            long j5 = oVar2.b;
                            while (j3 < j5) {
                                i iVarF = f(k0Var5);
                                k0Var = k0Var5;
                                try {
                                    if (iVarF.f88863h >= oVar2.f1627c) {
                                        throw new IOException("bad zip: local file header offset >= central directory offset");
                                    }
                                    if (((Boolean) function1.invoke(iVarF)).booleanValue()) {
                                        arrayList.add(iVarF);
                                    }
                                    j3++;
                                    k0Var5 = k0Var;
                                } catch (Throwable th10) {
                                    th = th10;
                                    th = th;
                                    try {
                                        k0Var.close();
                                    } catch (Throwable th11) {
                                        kotlin.e.a(th, th11);
                                    }
                                    if (th == null) {
                                        throw th;
                                    }
                                    t0 t0Var = new t0(e0Var, oVar, a(arrayList));
                                    try {
                                        kVarOpenReadOnly.close();
                                    } catch (Throwable unused) {
                                    }
                                    return t0Var;
                                }
                            }
                            try {
                                k0Var5.close();
                                th = null;
                            } catch (Throwable th12) {
                                th = th12;
                            }
                        } catch (Throwable th13) {
                            th = th13;
                            k0Var = k0Var5;
                        }
                        if (th == null) {
                            throw th;
                        }
                        t0 t0Var2 = new t0(e0Var, oVar, a(arrayList));
                        kVarOpenReadOnly.close();
                        return t0Var2;
                    }
                    k0Var2.close();
                    j2--;
                } catch (Throwable th14) {
                    k0Var2.close();
                    throw th14;
                }
            } while (j2 >= jMax);
            throw new IOException("not a zip: end of central directory signature not found");
        } catch (Throwable th15) {
            if (kVarOpenReadOnly == null) {
                throw th15;
            }
            try {
                kVarOpenReadOnly.close();
                throw th15;
            } catch (Throwable th16) {
                kotlin.e.a(th15, th16);
                throw th15;
            }
        }
    }

    public static final i f(k0 k0Var) throws IOException {
        int iZ0 = k0Var.Z0();
        if (iZ0 != 33639248) {
            m.C("bad zip: expected ", d(33639248), " but was ", d(iZ0));
            return null;
        }
        k0Var.skip(4L);
        short sD = k0Var.d();
        int i2 = sD & 65535;
        if ((sD & 1) != 0) {
            kotlinx.io.a.B("unsupported zip: general purpose bit flag=".concat(d(i2)));
            return null;
        }
        int iD = k0Var.d() & 65535;
        int iD2 = k0Var.d() & 65535;
        int iD3 = k0Var.d() & 65535;
        long jZ0 = ((long) k0Var.Z0()) & 4294967295L;
        Ref$LongRef ref$LongRef = new Ref$LongRef();
        ref$LongRef.f87428a = ((long) k0Var.Z0()) & 4294967295L;
        Ref$LongRef ref$LongRef2 = new Ref$LongRef();
        ref$LongRef2.f87428a = ((long) k0Var.Z0()) & 4294967295L;
        int iD4 = k0Var.d() & 65535;
        int iD5 = k0Var.d() & 65535;
        int iD6 = k0Var.d() & 65535;
        k0Var.skip(8L);
        Ref$LongRef ref$LongRef3 = new Ref$LongRef();
        ref$LongRef3.f87428a = ((long) k0Var.Z0()) & 4294967295L;
        String strI0 = k0Var.i0(iD4);
        if (StringsKt.L(strI0, (char) 0)) {
            kotlinx.io.a.B("bad zip: filename contains 0x00");
            return null;
        }
        long j2 = ref$LongRef2.f87428a == 4294967295L ? 8L : 0L;
        if (ref$LongRef.f87428a == 4294967295L) {
            j2 += 8;
        }
        if (ref$LongRef3.f87428a == 4294967295L) {
            j2 += 8;
        }
        long j3 = j2;
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        g(k0Var, iD5, new r(ref$BooleanRef, j3, ref$LongRef2, k0Var, ref$LongRef, ref$LongRef3, ref$ObjectRef, ref$ObjectRef2, ref$ObjectRef3));
        if (j3 > 0 && !ref$BooleanRef.f87424a) {
            kotlinx.io.a.B("bad zip: zip64 extra required but absent");
            return null;
        }
        String strI1 = k0Var.i0(iD6);
        String str = e0.b;
        return new i(in.swiggy.dls.componentkit.view.recycler.c.f(RemoteSettings.FORWARD_SLASH_STRING, false).e(strI0), x.p(strI0, RemoteSettings.FORWARD_SLASH_STRING, false), strI1, jZ0, ref$LongRef.f87428a, ref$LongRef2.f87428a, iD, ref$LongRef3.f87428a, iD3, iD2, (Long) ref$ObjectRef.f87429a, (Long) ref$ObjectRef2.f87429a, (Long) ref$ObjectRef3.f87429a, 57344);
    }

    public static final void g(k0 k0Var, int i2, Function2 function2) throws IOException {
        okio.f fVar = k0Var.b;
        long j2 = i2;
        while (j2 != 0) {
            if (j2 < 4) {
                kotlinx.io.a.B("bad zip: truncated header in extra field");
                return;
            }
            int iD = k0Var.d() & 65535;
            long jD = ((long) k0Var.d()) & 65535;
            long j3 = j2 - 4;
            if (j3 < jD) {
                kotlinx.io.a.B("bad zip: truncated value in extra field");
                return;
            }
            k0Var.f(jD);
            long j4 = fVar.b;
            function2.invoke(Integer.valueOf(iD), Long.valueOf(jD));
            long j5 = (fVar.b + jD) - j4;
            if (j5 < 0) {
                kotlinx.io.a.B(androidx.camera.camera2.internal.l.i(iD, "unsupported zip: too many bytes processed for "));
                return;
            } else {
                if (j5 > 0) {
                    fVar.skip(j5);
                }
                j2 = j3 - jD;
            }
        }
    }

    public static final i h(k0 k0Var, i iVar) throws IOException {
        int iZ0 = k0Var.Z0();
        if (iZ0 != 67324752) {
            m.C("bad zip: expected ", d(67324752), " but was ", d(iZ0));
            return null;
        }
        k0Var.skip(2L);
        short sD = k0Var.d();
        int i2 = sD & 65535;
        if ((sD & 1) != 0) {
            kotlinx.io.a.B("unsupported zip: general purpose bit flag=".concat(d(i2)));
            return null;
        }
        k0Var.skip(18L);
        long jD = ((long) k0Var.d()) & 65535;
        int iD = k0Var.d() & 65535;
        k0Var.skip(jD);
        if (iVar == null) {
            k0Var.skip(iD);
            return null;
        }
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        Ref$ObjectRef ref$ObjectRef3 = new Ref$ObjectRef();
        g(k0Var, iD, new j(k0Var, ref$ObjectRef, ref$ObjectRef2, ref$ObjectRef3));
        return new i(iVar.f88857a, iVar.b, iVar.f88858c, iVar.f88859d, iVar.f88860e, iVar.f88861f, iVar.f88862g, iVar.f88863h, iVar.f88864i, iVar.f88865j, iVar.f88866k, iVar.f88867l, iVar.f88868m, (Integer) ref$ObjectRef.f87429a, (Integer) ref$ObjectRef2.f87429a, (Integer) ref$ObjectRef3.f87429a);
    }
}
