package com.google.android.exoplayer2.extractor.mp4;

import android.util.Pair;
import android.util.SparseArray;
import androidx.appcompat.widget.a1;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.v;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.n0;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.util.w;
import com.google.android.exoplayer2.util.x;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.util.Constants;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements com.google.android.exoplayer2.extractor.j {
    public static final byte[] I = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    public static final o0 J;
    public int A;
    public int B;
    public int C;
    public boolean D;
    public boolean H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f17404a;
    public final p b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f17405c;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final byte[] f17410h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.bumptech.glide.util.a f17411i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final w f17412j;
    public final v o;
    public int p;
    public int q;
    public long r;
    public int s;
    public com.bumptech.glide.util.a t;
    public long u;
    public int v;
    public h z;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.widget.compact.item.v2.compose.factory.j f17413k = new in.swiggy.android.widget.compact.item.v2.compose.factory.j(7);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.bumptech.glide.util.a f17414l = new com.bumptech.glide.util.a(16);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.bumptech.glide.util.a f17407e = new com.bumptech.glide.util.a(com.google.android.exoplayer2.util.b.f19695a);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.bumptech.glide.util.a f17408f = new com.bumptech.glide.util.a(5);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.bumptech.glide.util.a f17409g = new com.bumptech.glide.util.a();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final ArrayDeque f17415m = new ArrayDeque();
    public final ArrayDeque n = new ArrayDeque();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SparseArray f17406d = new SparseArray();
    public long x = -9223372036854775807L;
    public long w = -9223372036854775807L;
    public long y = -9223372036854775807L;
    public com.google.android.exoplayer2.extractor.l E = com.google.android.exoplayer2.extractor.l.Z0;
    public v[] F = new v[0];
    public v[] G = new v[0];

    static {
        n0 n0Var = new n0();
        n0Var.f18067k = "application/x-emsg";
        J = new o0(n0Var);
    }

    public i(int i2, w wVar, p pVar, List list, com.google.android.exoplayer2.source.dash.n nVar) {
        this.f17404a = i2;
        this.f17412j = wVar;
        this.b = pVar;
        this.f17405c = Collections.unmodifiableList(list);
        this.o = nVar;
        byte[] bArr = new byte[16];
        this.f17410h = bArr;
        this.f17411i = new com.bumptech.glide.util.a(bArr);
    }

    public static DrmInitData b(List list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i2 = 0; i2 < size; i2++) {
            b bVar = (b) list.get(i2);
            if (bVar.b == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArr = bVar.f17379c.f15602a;
                f.b bVarE = androidx.transition.o.E(bArr);
                UUID uuid = bVarE == null ? null : (UUID) bVarE.f27420a;
                if (uuid == null) {
                    LogInstrumentation.w("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new DrmInitData.SchemeData(uuid, null, "video/mp4", bArr));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new DrmInitData(null, false, (DrmInitData.SchemeData[]) arrayList.toArray(new DrmInitData.SchemeData[0]));
    }

    public static void e(com.bumptech.glide.util.a aVar, int i2, r rVar) throws ParserException {
        aVar.A(i2 + 8);
        int iD = aVar.d();
        if ((iD & 1) != 0) {
            throw ParserException.c("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z = (iD & 2) != 0;
        int iT = aVar.t();
        if (iT == 0) {
            Arrays.fill(rVar.f17463l, 0, rVar.f17456e, false);
            return;
        }
        int i3 = rVar.f17456e;
        com.bumptech.glide.util.a aVar2 = rVar.n;
        if (iT != i3) {
            StringBuilder sb = new StringBuilder(80);
            sb.append("Senc sample count ");
            sb.append(iT);
            sb.append(" is different from fragment sample count");
            sb.append(i3);
            throw ParserException.a(sb.toString(), null);
        }
        Arrays.fill(rVar.f17463l, 0, iT, z);
        aVar2.x(aVar.a());
        rVar.f17462k = true;
        rVar.o = true;
        aVar.c(0, aVar2.f15602a, aVar2.f15603c);
        aVar2.A(0);
        rVar.o = false;
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final void a(long j2, long j3) {
        SparseArray sparseArray = this.f17406d;
        int size = sparseArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((h) sparseArray.valueAt(i2)).d();
        }
        this.n.clear();
        this.v = 0;
        this.w = j3;
        this.f17415m.clear();
        this.p = 0;
        this.s = 0;
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final boolean c(com.google.android.exoplayer2.extractor.k kVar) {
        return o.a(kVar, true, false);
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final void d(com.google.android.exoplayer2.extractor.l lVar) {
        int i2;
        this.E = lVar;
        this.p = 0;
        this.s = 0;
        v[] vVarArr = new v[2];
        this.F = vVarArr;
        v vVar = this.o;
        if (vVar != null) {
            vVarArr[0] = vVar;
            i2 = 1;
        } else {
            i2 = 0;
        }
        int i3 = 100;
        if ((this.f17404a & 4) != 0) {
            vVarArr[i2] = lVar.y(100, 5);
            i3 = 101;
            i2++;
        }
        v[] vVarArr2 = (v[]) x.F(i2, this.F);
        this.F = vVarArr2;
        for (v vVar2 : vVarArr2) {
            vVar2.b(J);
        }
        List list = this.f17405c;
        this.G = new v[list.size()];
        int i4 = 0;
        while (i4 < this.G.length) {
            v vVarY = this.E.y(i3, 3);
            vVarY.b((o0) list.get(i4));
            this.G[i4] = vVarY;
            i4++;
            i3++;
        }
        p pVar = this.b;
        if (pVar != null) {
            this.f17406d.put(0, new h(lVar.y(0, pVar.b), new s(this.b, new long[0], new int[0], 0, new long[0], new int[0], 0L), new f(0, 0, 0, 0)));
            this.E.x();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.exoplayer2.extractor.j
    public final int f(com.google.android.exoplayer2.extractor.k kVar, com.google.android.exoplayer2.extractor.m mVar) throws ParserException, EOFException, InterruptedIOException {
        ArrayDeque arrayDeque;
        w wVar;
        String strL;
        String strL2;
        long j2;
        long jA;
        long J2;
        long jR;
        long jU;
        long jU2;
        h hVar;
        char c2;
        int i2;
        ArrayDeque arrayDeque2;
        int iA;
        int i3;
        boolean z;
        loop0: while (true) {
            while (true) {
                int i4 = this.p;
                ArrayDeque arrayDeque3 = this.f17415m;
                SparseArray sparseArray = this.f17406d;
                char c3 = 2;
                if (i4 == 0) {
                    int i5 = this.s;
                    com.bumptech.glide.util.a aVar = this.f17414l;
                    if (i5 == 0) {
                        if (!((com.google.android.exoplayer2.extractor.g) kVar).m(aVar.f15602a, 0, 8, true)) {
                            return -1;
                        }
                        this.s = 8;
                        aVar.A(0);
                        this.r = aVar.r();
                        this.q = aVar.d();
                    }
                    long j3 = this.r;
                    if (j3 == 1) {
                        ((com.google.android.exoplayer2.extractor.g) kVar).m(aVar.f15602a, 8, 8, false);
                        this.s += 8;
                        this.r = aVar.u();
                    } else if (j3 == 0) {
                        long j4 = ((com.google.android.exoplayer2.extractor.g) kVar).f17290c;
                        if (j4 == -1 && !arrayDeque3.isEmpty()) {
                            j4 = ((a) arrayDeque3.peek()).f17376c;
                        }
                        if (j4 != -1) {
                            this.r = (j4 - ((com.google.android.exoplayer2.extractor.g) kVar).f17291d) + ((long) this.s);
                        }
                    }
                    long j5 = this.r;
                    int i6 = this.s;
                    if (j5 < i6) {
                        throw ParserException.c("Atom size less than header length (unsupported).");
                    }
                    long j6 = ((com.google.android.exoplayer2.extractor.g) kVar).f17291d - ((long) i6);
                    int i7 = this.q;
                    if ((i7 == 1836019558 || i7 == 1835295092) && !this.H) {
                        this.E.v(new com.google.android.exoplayer2.extractor.n(this.x, j6));
                        this.H = true;
                    }
                    if (this.q == 1836019558) {
                        int size = sparseArray.size();
                        for (int i8 = 0; i8 < size; i8++) {
                            r rVar = ((h) sparseArray.valueAt(i8)).b;
                            rVar.getClass();
                            rVar.f17454c = j6;
                            rVar.b = j6;
                        }
                    }
                    int i9 = this.q;
                    if (i9 == 1835295092) {
                        this.z = null;
                        this.u = j6 + this.r;
                        this.p = 2;
                        break;
                    }
                    if (i9 == 1836019574 || i9 == 1953653099 || i9 == 1835297121 || i9 == 1835626086 || i9 == 1937007212 || i9 == 1836019558 || i9 == 1953653094 || i9 == 1836475768 || i9 == 1701082227) {
                        long j7 = (((com.google.android.exoplayer2.extractor.g) kVar).f17291d + this.r) - 8;
                        arrayDeque3.push(new a(i9, j7));
                        if (this.r != this.s) {
                            this.p = 0;
                            this.s = 0;
                            break;
                        }
                        g(j7);
                        break;
                    }
                    if (i9 != 1751411826 && i9 != 1835296868 && i9 != 1836476516 && i9 != 1936286840 && i9 != 1937011556 && i9 != 1937011827 && i9 != 1668576371 && i9 != 1937011555 && i9 != 1937011578 && i9 != 1937013298 && i9 != 1937007471 && i9 != 1668232756 && i9 != 1937011571 && i9 != 1952867444 && i9 != 1952868452 && i9 != 1953196132 && i9 != 1953654136 && i9 != 1953658222 && i9 != 1886614376 && i9 != 1935763834 && i9 != 1935763823 && i9 != 1936027235 && i9 != 1970628964 && i9 != 1935828848 && i9 != 1936158820 && i9 != 1701606260 && i9 != 1835362404 && i9 != 1701671783) {
                        if (this.r > 2147483647L) {
                            throw ParserException.c("Skipping atom with length > 2147483647 (unsupported).");
                        }
                        this.t = null;
                        this.p = 1;
                        break;
                    }
                    if (this.s != 8) {
                        throw ParserException.c("Leaf atom defines extended atom size (unsupported).");
                    }
                    long j8 = this.r;
                    if (j8 > 2147483647L) {
                        throw ParserException.c("Leaf atom with length > 2147483647 (unsupported).");
                    }
                    com.bumptech.glide.util.a aVar2 = new com.bumptech.glide.util.a((int) j8);
                    System.arraycopy(aVar.f15602a, 0, aVar2.f15602a, 0, 8);
                    this.t = aVar2;
                    this.p = 1;
                    break;
                }
                arrayDeque = this.n;
                wVar = this.f17412j;
                if (i4 == 1) {
                    int i10 = ((int) this.r) - this.s;
                    com.bumptech.glide.util.a aVar3 = this.t;
                    if (aVar3 != null) {
                        ((com.google.android.exoplayer2.extractor.g) kVar).m(aVar3.f15602a, 8, i10, false);
                        int i11 = this.q;
                        b bVar = new b(i11, aVar3);
                        long j9 = ((com.google.android.exoplayer2.extractor.g) kVar).f17291d;
                        if (!arrayDeque3.isEmpty()) {
                            ((a) arrayDeque3.peek()).f17377d.add(bVar);
                        } else if (i11 == 1936286840) {
                            aVar3.A(8);
                            int iD = com.google.android.exoplayer2.decoder.a.d(aVar3.d());
                            aVar3.B(4);
                            long jR2 = aVar3.r();
                            if (iD == 0) {
                                jU = aVar3.r();
                                jU2 = aVar3.r();
                            } else {
                                jU = aVar3.u();
                                jU2 = aVar3.u();
                            }
                            long j10 = jU2 + j9;
                            long j11 = jU;
                            long J3 = x.J(j11, Constants.Network.MAX_PAYLOAD_SIZE, jR2);
                            aVar3.B(2);
                            int iV = aVar3.v();
                            int[] iArr = new int[iV];
                            long[] jArr = new long[iV];
                            long[] jArr2 = new long[iV];
                            long[] jArr3 = new long[iV];
                            long J4 = J3;
                            long j12 = j11;
                            int i12 = 0;
                            while (i12 < iV) {
                                int iD2 = aVar3.d();
                                if ((iD2 & Integer.MIN_VALUE) != 0) {
                                    throw ParserException.a("Unhandled indirect reference", null);
                                }
                                long jR3 = aVar3.r();
                                iArr[i12] = iD2 & Integer.MAX_VALUE;
                                jArr[i12] = j10;
                                jArr3[i12] = J4;
                                long j13 = j12 + jR3;
                                long[] jArr4 = jArr2;
                                long[] jArr5 = jArr3;
                                int i13 = i12;
                                J4 = x.J(j13, Constants.Network.MAX_PAYLOAD_SIZE, jR2);
                                jArr4[i13] = J4 - jArr5[i13];
                                aVar3.B(4);
                                j10 += (long) iArr[i13];
                                jArr2 = jArr4;
                                jArr3 = jArr5;
                                i12 = i13 + 1;
                                J3 = J3;
                                j12 = j13;
                            }
                            Pair pairCreate = Pair.create(Long.valueOf(J3), new com.google.android.exoplayer2.extractor.f(iArr, jArr, jArr2, jArr3));
                            this.y = ((Long) pairCreate.first).longValue();
                            this.E.v((com.google.android.exoplayer2.extractor.s) pairCreate.second);
                            this.H = true;
                        } else if (i11 == 1701671783 && this.F.length != 0) {
                            aVar3.A(8);
                            int iD3 = com.google.android.exoplayer2.decoder.a.d(aVar3.d());
                            if (iD3 == 0) {
                                strL = aVar3.l();
                                strL.getClass();
                                strL2 = aVar3.l();
                                strL2.getClass();
                                long jR4 = aVar3.r();
                                long J5 = x.J(aVar3.r(), Constants.Network.MAX_PAYLOAD_SIZE, jR4);
                                long j14 = this.y;
                                long j15 = j14 != -9223372036854775807L ? j14 + J5 : -9223372036854775807L;
                                j2 = J5;
                                jA = j15;
                                J2 = x.J(aVar3.r(), 1000L, jR4);
                                jR = aVar3.r();
                            } else if (iD3 != 1) {
                                a1.s(46, iD3, "Skipping unsupported emsg version: ", "FragmentedMp4Extractor");
                            } else {
                                long jR5 = aVar3.r();
                                jA = x.J(aVar3.u(), Constants.Network.MAX_PAYLOAD_SIZE, jR5);
                                long J6 = x.J(aVar3.r(), 1000L, jR5);
                                long jR6 = aVar3.r();
                                strL = aVar3.l();
                                strL.getClass();
                                strL2 = aVar3.l();
                                strL2.getClass();
                                J2 = J6;
                                jR = jR6;
                                j2 = -9223372036854775807L;
                            }
                            String str = strL;
                            String str2 = strL2;
                            byte[] bArr = new byte[aVar3.a()];
                            aVar3.c(0, bArr, aVar3.a());
                            com.bumptech.glide.util.a aVar4 = new com.bumptech.glide.util.a(this.f17413k.s(new EventMessage(str, str2, J2, jR, bArr)));
                            int iA2 = aVar4.a();
                            for (v vVar : this.F) {
                                aVar4.A(0);
                                vVar.c(iA2, aVar4);
                            }
                            if (jA == -9223372036854775807L) {
                                arrayDeque.addLast(new g(j2, iA2));
                                this.v += iA2;
                            } else {
                                if (wVar != null) {
                                    jA = wVar.a(jA);
                                }
                                long j16 = jA;
                                for (v vVar2 : this.F) {
                                    vVar2.e(j16, 1, iA2, 0, null);
                                }
                            }
                        }
                    } else {
                        ((com.google.android.exoplayer2.extractor.g) kVar).w(i10);
                    }
                    g(((com.google.android.exoplayer2.extractor.g) kVar).f17291d);
                    break;
                }
                long j17 = Long.MAX_VALUE;
                if (i4 != 2) {
                    hVar = this.z;
                    if (hVar != null) {
                        c2 = 2;
                        i2 = 8;
                        break loop0;
                    }
                    int size2 = sparseArray.size();
                    long j18 = Long.MAX_VALUE;
                    h hVar2 = null;
                    int i14 = 0;
                    while (i14 < size2) {
                        char c4 = c3;
                        h hVar3 = (h) sparseArray.valueAt(i14);
                        boolean z2 = hVar3.f17403l;
                        r rVar2 = hVar3.b;
                        if ((z2 || hVar3.f17397f != hVar3.f17395d.b) && (!z2 || hVar3.f17399h != rVar2.f17455d)) {
                            long j19 = !z2 ? hVar3.f17395d.f17466c[hVar3.f17397f] : rVar2.f17457f[hVar3.f17399h];
                            if (j19 < j18) {
                                hVar2 = hVar3;
                                j18 = j19;
                            }
                        }
                        i14++;
                        c3 = c4;
                    }
                    c2 = c3;
                    i2 = 8;
                    if (hVar2 != null) {
                        int i15 = (int) ((!hVar2.f17403l ? hVar2.f17395d.f17466c[hVar2.f17397f] : hVar2.b.f17457f[hVar2.f17399h]) - ((com.google.android.exoplayer2.extractor.g) kVar).f17291d);
                        if (i15 < 0) {
                            LogInstrumentation.w("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                            i15 = 0;
                        }
                        ((com.google.android.exoplayer2.extractor.g) kVar).w(i15);
                        this.z = hVar2;
                        hVar = hVar2;
                        break loop0;
                    }
                    int i16 = (int) (this.u - ((com.google.android.exoplayer2.extractor.g) kVar).f17291d);
                    if (i16 < 0) {
                        throw ParserException.a("Offset to end of mdat was negative.", null);
                    }
                    ((com.google.android.exoplayer2.extractor.g) kVar).w(i16);
                    this.p = 0;
                    this.s = 0;
                } else {
                    int size3 = sparseArray.size();
                    h hVar4 = null;
                    for (int i17 = 0; i17 < size3; i17++) {
                        r rVar3 = ((h) sparseArray.valueAt(i17)).b;
                        if (rVar3.o) {
                            long j20 = rVar3.f17454c;
                            if (j20 < j17) {
                                hVar4 = (h) sparseArray.valueAt(i17);
                                j17 = j20;
                            }
                        }
                    }
                    if (hVar4 == null) {
                        this.p = 3;
                    } else {
                        int i18 = (int) (j17 - ((com.google.android.exoplayer2.extractor.g) kVar).f17291d);
                        if (i18 < 0) {
                            throw ParserException.a("Offset to encryption data was negative.", null);
                        }
                        com.google.android.exoplayer2.extractor.g gVar = (com.google.android.exoplayer2.extractor.g) kVar;
                        gVar.w(i18);
                        r rVar4 = hVar4.b;
                        com.bumptech.glide.util.a aVar5 = rVar4.n;
                        gVar.m(aVar5.f15602a, 0, aVar5.f15603c, false);
                        aVar5.A(0);
                        rVar4.o = false;
                    }
                }
            }
        }
        r rVar5 = hVar.b;
        if (this.p == 3) {
            int i19 = !hVar.f17403l ? hVar.f17395d.f17467d[hVar.f17397f] : rVar5.f17459h[hVar.f17397f];
            this.A = i19;
            if (hVar.f17397f < hVar.f17400i) {
                ((com.google.android.exoplayer2.extractor.g) kVar).w(i19);
                q qVarA = hVar.a();
                if (qVarA != null) {
                    com.bumptech.glide.util.a aVar6 = rVar5.n;
                    int i20 = qVarA.f17451d;
                    if (i20 != 0) {
                        aVar6.B(i20);
                    }
                    int i21 = hVar.f17397f;
                    if (rVar5.f17462k && rVar5.f17463l[i21]) {
                        aVar6.B(aVar6.v() * 6);
                    }
                }
                if (!hVar.b()) {
                    this.z = null;
                }
                this.p = 3;
                return 0;
            }
            if (hVar.f17395d.f17465a.f17444g == 1) {
                this.A = i19 - 8;
                ((com.google.android.exoplayer2.extractor.g) kVar).w(i2);
            }
            boolean zEquals = "audio/ac4".equals(hVar.f17395d.f17465a.f17443f.f18089l);
            int i22 = this.A;
            if (zEquals) {
                this.B = hVar.c(i22, 7);
                int i23 = this.A;
                com.bumptech.glide.util.a aVar7 = this.f17411i;
                com.google.android.exoplayer2.audio.a.d(i23, aVar7);
                hVar.f17393a.c(7, aVar7);
                this.B += 7;
            } else {
                this.B = hVar.c(i22, 0);
            }
            this.A += this.B;
            this.p = 4;
            this.C = 0;
        }
        s sVar = hVar.f17395d;
        p pVar = sVar.f17465a;
        v vVar3 = hVar.f17393a;
        long jA2 = hVar.f17403l ? rVar5.f17460i[hVar.f17397f] : sVar.f17469f[hVar.f17397f];
        if (wVar != null) {
            jA2 = wVar.a(jA2);
        }
        int i24 = pVar.f17447j;
        o0 o0Var = pVar.f17443f;
        if (i24 == 0) {
            arrayDeque2 = arrayDeque;
            while (true) {
                int i25 = this.B;
                int i26 = this.A;
                if (i25 >= i26) {
                    break;
                }
                this.B += vVar3.a(kVar, i26 - i25, false);
            }
        } else {
            com.bumptech.glide.util.a aVar8 = this.f17408f;
            byte[] bArr2 = aVar8.f15602a;
            bArr2[0] = 0;
            bArr2[1] = 0;
            bArr2[c2] = 0;
            int i27 = i24 + 1;
            int i28 = 4 - i24;
            while (this.B < this.A) {
                int i29 = this.C;
                if (i29 == 0) {
                    ((com.google.android.exoplayer2.extractor.g) kVar).m(bArr2, i28, i27, false);
                    aVar8.A(0);
                    int iD4 = aVar8.d();
                    if (iD4 < 1) {
                        throw ParserException.a("Invalid NAL length", null);
                    }
                    this.C = iD4 - 1;
                    com.bumptech.glide.util.a aVar9 = this.f17407e;
                    aVar9.A(0);
                    vVar3.c(4, aVar9);
                    vVar3.c(1, aVar8);
                    if (this.G.length > 0) {
                        String str3 = o0Var.f18089l;
                        byte b = bArr2[4];
                        if ("video/avc".equals(str3)) {
                            i3 = i28;
                            if ((b & 31) != 6) {
                            }
                            z = true;
                            this.D = z;
                            this.B += 5;
                            this.A += i3;
                            i28 = i3;
                        } else {
                            i3 = i28;
                        }
                        if ("video/hevc".equals(str3) && ((b & 126) >> 1) == 39) {
                            z = true;
                        }
                        this.D = z;
                        this.B += 5;
                        this.A += i3;
                        i28 = i3;
                    } else {
                        i3 = i28;
                    }
                    z = false;
                    this.D = z;
                    this.B += 5;
                    this.A += i3;
                    i28 = i3;
                } else {
                    int i30 = i28;
                    if (this.D) {
                        com.bumptech.glide.util.a aVar10 = this.f17409g;
                        aVar10.x(i29);
                        ((com.google.android.exoplayer2.extractor.g) kVar).m(aVar10.f15602a, 0, this.C, false);
                        vVar3.c(this.C, aVar10);
                        iA = this.C;
                        int iQ = com.google.android.exoplayer2.util.b.q(aVar10.f15603c, aVar10.f15602a);
                        aVar10.A("video/hevc".equals(o0Var.f18089l) ? 1 : 0);
                        aVar10.z(iQ);
                        in.swiggy.android.foodcartcommons.services.c.k(jA2, aVar10, this.G);
                    } else {
                        iA = vVar3.a(kVar, i29, false);
                    }
                    this.B += iA;
                    this.C -= iA;
                    i28 = i30;
                    i27 = i27;
                    aVar8 = aVar8;
                }
                arrayDeque = arrayDeque;
            }
            arrayDeque2 = arrayDeque;
        }
        int i31 = hVar.f17403l ? rVar5.f17461j[hVar.f17397f] ? 1 : 0 : hVar.f17395d.f17470g[hVar.f17397f];
        if (hVar.a() != null) {
            i31 |= 1073741824;
        }
        int i32 = i31;
        q qVarA2 = hVar.a();
        long j21 = jA2;
        vVar3.e(j21, i32, this.A, 0, qVarA2 != null ? qVarA2.f17450c : null);
        while (!arrayDeque2.isEmpty()) {
            g gVar2 = (g) arrayDeque2.removeFirst();
            this.v -= gVar2.b;
            long jA3 = j21 + gVar2.f17392a;
            if (wVar != null) {
                jA3 = wVar.a(jA3);
            }
            long j22 = jA3;
            for (v vVar4 : this.F) {
                vVar4.e(j22, 1, gVar2.b, this.v, null);
            }
        }
        if (!hVar.b()) {
            this.z = null;
        }
        this.p = 3;
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:268:0x05d2  */
    public final void g(long j2) throws ParserException {
        f fVar;
        f fVar2;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i2;
        int i3;
        byte[] bArr;
        int i4;
        boolean z;
        while (true) {
            ArrayDeque arrayDeque = this.f17415m;
            if (arrayDeque.isEmpty() || ((a) arrayDeque.peek()).f17376c != j2) {
                break;
            }
            a aVar = (a) arrayDeque.pop();
            int i5 = aVar.b;
            ArrayList arrayList4 = aVar.f17378e;
            ArrayList arrayList5 = aVar.f17377d;
            int i6 = this.f17404a;
            int i7 = 12;
            p pVar = this.b;
            SparseArray sparseArray = this.f17406d;
            if (i5 == 1836019574) {
                if (!(pVar == null)) {
                    defpackage.e.f("Unexpected moov box.");
                    return;
                }
                DrmInitData drmInitDataB = b(arrayList5);
                a aVarE = aVar.e(1836475768);
                aVarE.getClass();
                ArrayList arrayList6 = aVarE.f17377d;
                SparseArray sparseArray2 = new SparseArray();
                int size = arrayList6.size();
                int i8 = 0;
                long jR = -9223372036854775807L;
                while (i8 < size) {
                    b bVar = (b) arrayList6.get(i8);
                    int i9 = bVar.b;
                    com.bumptech.glide.util.a aVar2 = bVar.f17379c;
                    if (i9 == 1953654136) {
                        aVar2.A(i7);
                        arrayList = arrayList6;
                        Pair pairCreate = Pair.create(Integer.valueOf(aVar2.d()), new f(aVar2.d() - 1, aVar2.d(), aVar2.d(), aVar2.d()));
                        sparseArray2.put(((Integer) pairCreate.first).intValue(), (f) pairCreate.second);
                    } else {
                        arrayList = arrayList6;
                        if (i9 == 1835362404) {
                            aVar2.A(8);
                            jR = com.google.android.exoplayer2.decoder.a.d(aVar2.d()) == 0 ? aVar2.r() : aVar2.u();
                        }
                    }
                    i8++;
                    arrayList6 = arrayList;
                    i7 = 12;
                }
                int i10 = 1;
                ArrayList arrayListE = e.e(aVar, new com.google.android.exoplayer2.extractor.p(), jR, drmInitDataB, (i6 & 16) != 0, false, new com.google.android.exoplayer2.p(this));
                int size2 = arrayListE.size();
                if (sparseArray.size() == 0) {
                    int i11 = 0;
                    while (i11 < size2) {
                        s sVar = (s) arrayListE.get(i11);
                        p pVar2 = sVar.f17465a;
                        com.google.android.exoplayer2.extractor.l lVar = this.E;
                        int i12 = pVar2.b;
                        int i13 = pVar2.f17439a;
                        v vVarY = lVar.y(i11, i12);
                        if (sparseArray2.size() == i10) {
                            fVar = (f) sparseArray2.valueAt(0);
                        } else {
                            fVar = (f) sparseArray2.get(i13);
                            fVar.getClass();
                        }
                        sparseArray.put(i13, new h(vVarY, sVar, fVar));
                        this.x = Math.max(this.x, pVar2.f17442e);
                        i11++;
                        i10 = 1;
                    }
                    this.E.x();
                } else {
                    com.google.android.exoplayer2.util.c.i(sparseArray.size() == size2);
                    for (int i14 = 0; i14 < size2; i14++) {
                        s sVar2 = (s) arrayListE.get(i14);
                        p pVar3 = sVar2.f17465a;
                        h hVar = (h) sparseArray.get(pVar3.f17439a);
                        int i15 = pVar3.f17439a;
                        if (sparseArray2.size() == 1) {
                            fVar2 = (f) sparseArray2.valueAt(0);
                        } else {
                            fVar2 = (f) sparseArray2.get(i15);
                            fVar2.getClass();
                        }
                        hVar.f17395d = sVar2;
                        hVar.f17396e = fVar2;
                        hVar.f17393a.b(sVar2.f17465a.f17443f);
                        hVar.d();
                    }
                }
            } else {
                int i16 = i6;
                if (i5 == 1836019558) {
                    boolean z2 = pVar != null;
                    int size3 = arrayList4.size();
                    int i17 = 0;
                    while (i17 < size3) {
                        a aVar3 = (a) arrayList4.get(i17);
                        if (aVar3.b == 1953653094) {
                            b bVarF = aVar3.f(1952868452);
                            ArrayList arrayList7 = aVar3.f17377d;
                            bVarF.getClass();
                            com.bumptech.glide.util.a aVar4 = bVarF.f17379c;
                            aVar4.A(8);
                            int iD = aVar4.d();
                            h hVar2 = (h) (z2 ? sparseArray.valueAt(0) : sparseArray.get(aVar4.d()));
                            if (hVar2 == null) {
                                size3 = size3;
                                hVar2 = null;
                            } else {
                                r rVar = hVar2.b;
                                if ((iD & 1) != 0) {
                                    long jU = aVar4.u();
                                    rVar.b = jU;
                                    rVar.f17454c = jU;
                                }
                                f fVar3 = hVar2.f17396e;
                                rVar.f17453a = new f((iD & 2) != 0 ? aVar4.d() - 1 : fVar3.f17389a, (iD & 8) != 0 ? aVar4.d() : fVar3.b, (iD & 16) != 0 ? aVar4.d() : fVar3.f17390c, (iD & 32) != 0 ? aVar4.d() : fVar3.f17391d);
                            }
                            if (hVar2 != null) {
                                r rVar2 = hVar2.b;
                                long j3 = rVar2.p;
                                boolean z3 = rVar2.q;
                                hVar2.d();
                                hVar2.f17403l = true;
                                a aVar5 = aVar3;
                                b bVarF2 = aVar5.f(1952867444);
                                if (bVarF2 == null || (i16 & 2) != 0) {
                                    rVar2.p = j3;
                                    rVar2.q = z3;
                                } else {
                                    com.bumptech.glide.util.a aVar6 = bVarF2.f17379c;
                                    aVar6.A(8);
                                    rVar2.p = com.google.android.exoplayer2.decoder.a.d(aVar6.d()) == 1 ? aVar6.u() : aVar6.r();
                                    rVar2.q = true;
                                }
                                int size4 = arrayList7.size();
                                int i18 = 0;
                                int i19 = 0;
                                int i20 = 0;
                                while (true) {
                                    i3 = 1953658222;
                                    if (i18 >= size4) {
                                        break;
                                    }
                                    int i21 = i18;
                                    b bVar2 = (b) arrayList7.get(i18);
                                    ArrayList arrayList8 = arrayList4;
                                    if (bVar2.b == 1953658222) {
                                        com.bumptech.glide.util.a aVar7 = bVar2.f17379c;
                                        aVar7.A(12);
                                        int iT = aVar7.t();
                                        if (iT > 0) {
                                            i20 += iT;
                                            i19++;
                                        }
                                    }
                                    i18 = i21 + 1;
                                    arrayList4 = arrayList8;
                                }
                                arrayList2 = arrayList4;
                                hVar2.f17399h = 0;
                                hVar2.f17398g = 0;
                                hVar2.f17397f = 0;
                                rVar2.f17455d = i19;
                                rVar2.f17456e = i20;
                                if (rVar2.f17458g.length < i19) {
                                    rVar2.f17457f = new long[i19];
                                    rVar2.f17458g = new int[i19];
                                }
                                if (rVar2.f17459h.length < i20) {
                                    int i22 = (i20 * 125) / 100;
                                    rVar2.f17459h = new int[i22];
                                    rVar2.f17460i = new long[i22];
                                    rVar2.f17461j = new boolean[i22];
                                    rVar2.f17463l = new boolean[i22];
                                }
                                int i23 = 0;
                                int i24 = 0;
                                int i25 = 0;
                                while (true) {
                                    long j4 = 0;
                                    if (i23 >= size4) {
                                        arrayList3 = arrayList5;
                                        i2 = i16;
                                        a aVar8 = aVar5;
                                        p pVar4 = hVar2.f17395d.f17465a;
                                        f fVar4 = rVar2.f17453a;
                                        fVar4.getClass();
                                        int i26 = fVar4.f17389a;
                                        q[] qVarArr = pVar4.f17448k;
                                        q qVar = qVarArr == null ? null : qVarArr[i26];
                                        b bVarF3 = aVar8.f(1935763834);
                                        if (bVarF3 != null) {
                                            qVar.getClass();
                                            com.bumptech.glide.util.a aVar9 = bVarF3.f17379c;
                                            int i27 = qVar.f17451d;
                                            aVar9.A(8);
                                            if ((aVar9.d() & 1) == 1) {
                                                aVar9.B(8);
                                            }
                                            int iQ = aVar9.q();
                                            int iT2 = aVar9.t();
                                            int i28 = rVar2.f17456e;
                                            if (iT2 > i28) {
                                                StringBuilder sb = new StringBuilder(78);
                                                sb.append("Saiz sample count ");
                                                sb.append(iT2);
                                                sb.append(" is greater than fragment sample count");
                                                sb.append(i28);
                                                throw ParserException.a(sb.toString(), null);
                                            }
                                            if (iQ == 0) {
                                                boolean[] zArr = rVar2.f17463l;
                                                i4 = 0;
                                                for (int i29 = 0; i29 < iT2; i29++) {
                                                    int iQ2 = aVar9.q();
                                                    i4 += iQ2;
                                                    zArr[i29] = iQ2 > i27;
                                                }
                                                z = false;
                                            } else {
                                                i4 = iQ * iT2;
                                                z = false;
                                                Arrays.fill(rVar2.f17463l, 0, iT2, iQ > i27);
                                            }
                                            Arrays.fill(rVar2.f17463l, iT2, rVar2.f17456e, z);
                                            if (i4 > 0) {
                                                rVar2.n.x(i4);
                                                rVar2.f17462k = true;
                                                rVar2.o = true;
                                            }
                                        }
                                        b bVarF4 = aVar8.f(1935763823);
                                        if (bVarF4 != null) {
                                            com.bumptech.glide.util.a aVar10 = bVarF4.f17379c;
                                            aVar10.A(8);
                                            int iD2 = aVar10.d();
                                            if ((iD2 & 1) == 1) {
                                                aVar10.B(8);
                                            }
                                            int iT3 = aVar10.t();
                                            if (iT3 != 1) {
                                                StringBuilder sb2 = new StringBuilder(40);
                                                sb2.append("Unexpected saio entry count: ");
                                                sb2.append(iT3);
                                                throw ParserException.a(sb2.toString(), null);
                                            }
                                            rVar2.f17454c += com.google.android.exoplayer2.decoder.a.d(iD2) == 0 ? aVar10.r() : aVar10.u();
                                        }
                                        b bVarF5 = aVar8.f(1936027235);
                                        if (bVarF5 != null) {
                                            e(bVarF5.f17379c, 0, rVar2);
                                        }
                                        String str = qVar != null ? qVar.b : null;
                                        com.bumptech.glide.util.a aVar11 = null;
                                        com.bumptech.glide.util.a aVar12 = null;
                                        for (int i30 = 0; i30 < arrayList7.size(); i30++) {
                                            b bVar3 = (b) arrayList7.get(i30);
                                            com.bumptech.glide.util.a aVar13 = bVar3.f17379c;
                                            int i31 = bVar3.b;
                                            if (i31 == 1935828848) {
                                                aVar13.A(12);
                                                if (aVar13.d() == 1936025959) {
                                                    aVar11 = aVar13;
                                                }
                                            } else if (i31 == 1936158820) {
                                                aVar13.A(12);
                                                if (aVar13.d() == 1936025959) {
                                                    aVar12 = aVar13;
                                                }
                                            }
                                        }
                                        if (aVar11 != null && aVar12 != null) {
                                            aVar11.A(8);
                                            int iD3 = com.google.android.exoplayer2.decoder.a.d(aVar11.d());
                                            aVar11.B(4);
                                            if (iD3 == 1) {
                                                aVar11.B(4);
                                            }
                                            if (aVar11.d() != 1) {
                                                throw ParserException.c("Entry count in sbgp != 1 (unsupported).");
                                            }
                                            aVar12.A(8);
                                            int iD4 = com.google.android.exoplayer2.decoder.a.d(aVar12.d());
                                            aVar12.B(4);
                                            if (iD4 == 1) {
                                                if (aVar12.r() == 0) {
                                                    throw ParserException.c("Variable length description in sgpd found (unsupported)");
                                                }
                                            } else if (iD4 >= 2) {
                                                aVar12.B(4);
                                            }
                                            if (aVar12.r() != 1) {
                                                throw ParserException.c("Entry count in sgpd != 1 (unsupported).");
                                            }
                                            aVar12.B(1);
                                            int iQ3 = aVar12.q();
                                            int i32 = (iQ3 & 240) >> 4;
                                            int i33 = iQ3 & 15;
                                            boolean z4 = aVar12.q() == 1;
                                            if (z4) {
                                                int iQ4 = aVar12.q();
                                                byte[] bArr2 = new byte[16];
                                                aVar12.c(0, bArr2, 16);
                                                if (iQ4 == 0) {
                                                    int iQ5 = aVar12.q();
                                                    byte[] bArr3 = new byte[iQ5];
                                                    aVar12.c(0, bArr3, iQ5);
                                                    bArr = bArr3;
                                                } else {
                                                    bArr = null;
                                                }
                                                rVar2.f17462k = true;
                                                rVar2.f17464m = new q(z4, str, iQ4, bArr2, i32, i33, bArr);
                                            }
                                        }
                                        int size5 = arrayList7.size();
                                        for (int i34 = 0; i34 < size5; i34++) {
                                            b bVar4 = (b) arrayList7.get(i34);
                                            if (bVar4.b == 1970628964) {
                                                com.bumptech.glide.util.a aVar14 = bVar4.f17379c;
                                                aVar14.A(8);
                                                byte[] bArr4 = this.f17410h;
                                                aVar14.c(0, bArr4, 16);
                                                if (Arrays.equals(bArr4, I)) {
                                                    e(aVar14, 16, rVar2);
                                                }
                                            }
                                        }
                                        break;
                                    }
                                    b bVar5 = (b) arrayList7.get(i23);
                                    int i35 = size4;
                                    if (bVar5.b == i3) {
                                        int i36 = i24 + 1;
                                        com.bumptech.glide.util.a aVar15 = bVar5.f17379c;
                                        aVar15.A(8);
                                        int iD5 = aVar15.d();
                                        p pVar5 = hVar2.f17395d.f17465a;
                                        f fVar5 = rVar2.f17453a;
                                        int i37 = x.f19759a;
                                        int i38 = i24;
                                        rVar2.f17458g[i38] = aVar15.t();
                                        long[] jArr = rVar2.f17457f;
                                        int i39 = i25;
                                        long j5 = rVar2.b;
                                        jArr[i38] = j5;
                                        if ((iD5 & 1) != 0) {
                                            jArr[i38] = j5 + ((long) aVar15.d());
                                        }
                                        boolean z5 = (iD5 & 4) != 0;
                                        int iD6 = fVar5.f17391d;
                                        if (z5) {
                                            iD6 = aVar15.d();
                                        }
                                        boolean z6 = z5;
                                        boolean z7 = (iD5 & 256) != 0;
                                        boolean z8 = (iD5 & 512) != 0;
                                        boolean z9 = (iD5 & 1024) != 0;
                                        boolean z10 = (iD5 & Barcode.FORMAT_PDF417) != 0;
                                        boolean z11 = z9;
                                        long[] jArr2 = pVar5.f17445h;
                                        int i40 = iD6;
                                        if (jArr2 != null && jArr2.length == 1 && jArr2[0] == 0) {
                                            j4 = pVar5.f17446i[0];
                                        }
                                        int[] iArr = rVar2.f17459h;
                                        long[] jArr3 = rVar2.f17460i;
                                        boolean[] zArr2 = rVar2.f17461j;
                                        boolean z12 = pVar5.b == 2 && (i16 & 1) != 0;
                                        i25 = i39 + rVar2.f17458g[i38];
                                        long j6 = pVar5.f17440c;
                                        long j7 = rVar2.p;
                                        int i41 = i39;
                                        while (i41 < i25) {
                                            int iD7 = z7 ? aVar15.d() : fVar5.b;
                                            boolean z13 = z12;
                                            int i42 = i25;
                                            if (iD7 < 0) {
                                                StringBuilder sb3 = new StringBuilder(38);
                                                sb3.append("Unexpected negative value: ");
                                                sb3.append(iD7);
                                                throw ParserException.a(sb3.toString(), null);
                                            }
                                            int iD8 = z8 ? aVar15.d() : fVar5.f17390c;
                                            if (iD8 < 0) {
                                                StringBuilder sb4 = new StringBuilder(38);
                                                sb4.append("Unexpected negative value: ");
                                                sb4.append(iD8);
                                                throw ParserException.a(sb4.toString(), null);
                                            }
                                            int iD9 = z11 ? aVar15.d() : (i41 == 0 && z6) ? i40 : fVar5.f17391d;
                                            long J2 = x.J((((long) (z10 ? aVar15.d() : 0)) + j7) - j4, Constants.Network.MAX_PAYLOAD_SIZE, j6);
                                            jArr3[i41] = J2;
                                            if (!rVar2.q) {
                                                jArr3[i41] = J2 + hVar2.f17395d.f17471h;
                                            }
                                            iArr[i41] = iD8;
                                            zArr2[i41] = ((iD9 >> 16) & 1) == 0 && (!z13 || i41 == 0);
                                            j7 += (long) iD7;
                                            i41++;
                                            i25 = i42;
                                            z12 = z13;
                                            fVar5 = fVar5;
                                        }
                                        rVar2.p = j7;
                                        i24 = i36;
                                    }
                                    aVar5 = aVar5;
                                    arrayList5 = arrayList5;
                                    i16 = i16;
                                    i3 = 1953658222;
                                    i23++;
                                    size4 = i35;
                                }
                            } else {
                                arrayList2 = arrayList4;
                                arrayList3 = arrayList5;
                                i2 = i16;
                            }
                        } else {
                            size3 = size3;
                            arrayList2 = arrayList4;
                            arrayList3 = arrayList5;
                            i2 = i16;
                        }
                        i17++;
                        arrayList4 = arrayList2;
                        size3 = size3;
                        arrayList5 = arrayList3;
                        i16 = i2;
                    }
                    DrmInitData drmInitDataB2 = b(arrayList5);
                    if (drmInitDataB2 != null) {
                        int size6 = sparseArray.size();
                        for (int i43 = 0; i43 < size6; i43++) {
                            h hVar3 = (h) sparseArray.valueAt(i43);
                            p pVar6 = hVar3.f17395d.f17465a;
                            f fVar6 = hVar3.b.f17453a;
                            int i44 = x.f19759a;
                            int i45 = fVar6.f17389a;
                            q[] qVarArr2 = pVar6.f17448k;
                            q qVar2 = qVarArr2 == null ? null : qVarArr2[i45];
                            DrmInitData drmInitDataA = drmInitDataB2.a(qVar2 != null ? qVar2.b : null);
                            n0 n0VarA = hVar3.f17395d.f17465a.f17443f.a();
                            n0VarA.n = drmInitDataA;
                            hVar3.f17393a.b(new o0(n0VarA));
                        }
                    }
                    if (this.w != -9223372036854775807L) {
                        int size7 = sparseArray.size();
                        for (int i46 = 0; i46 < size7; i46++) {
                            h hVar4 = (h) sparseArray.valueAt(i46);
                            long j8 = this.w;
                            int i47 = hVar4.f17397f;
                            while (true) {
                                r rVar3 = hVar4.b;
                                if (i47 >= rVar3.f17456e || rVar3.f17460i[i47] >= j8) {
                                    break;
                                }
                                if (rVar3.f17461j[i47]) {
                                    hVar4.f17400i = i47;
                                }
                                i47++;
                            }
                        }
                        this.w = -9223372036854775807L;
                    }
                } else if (!arrayDeque.isEmpty()) {
                    ((a) arrayDeque.peek()).f17378e.add(aVar);
                }
            }
        }
        this.p = 0;
        this.s = 0;
    }

    @Override // com.google.android.exoplayer2.extractor.j
    public final void release() {
    }
}
