package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.os.Handler;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseIntArray;
import androidx.camera.camera2.internal.u1;
import androidx.compose.foundation.gestures.k0;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.n0;
import com.google.android.exoplayer2.o0;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.source.c1;
import com.google.android.exoplayer2.source.g1;
import com.google.android.exoplayer2.source.l1;
import com.google.android.exoplayer2.source.m1;
import com.google.android.exoplayer2.source.u;
import com.google.android.exoplayer2.upstream.HttpDataSource$InvalidResponseCodeException;
import com.google.android.exoplayer2.upstream.c0;
import com.google.android.exoplayer2.upstream.d0;
import com.google.android.exoplayer2.upstream.f0;
import com.google.android.exoplayer2.upstream.g0;
import com.google.android.exoplayer2.upstream.h0;
import com.google.android.exoplayer2.upstream.w;
import com.google.android.exoplayer2.util.x;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.s1;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.swiggy.android.network.interceptors.v;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public final class r implements d0, g0, g1, com.google.android.exoplayer2.extractor.l, c1 {
    public static final Set Y = Collections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public int A;
    public int B;
    public boolean C;
    public boolean D;
    public int E;
    public o0 F;
    public o0 G;
    public boolean H;
    public m1 I;
    public Set J;
    public int[] K;
    public int L;
    public boolean M;
    public boolean[] N;
    public boolean[] O;
    public long P;
    public long Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public long V;
    public DrmInitData W;
    public k X;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18579a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f18580c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f18581d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.google.android.exoplayer2.upstream.n f18582e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final o0 f18583f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.google.android.exoplayer2.drm.g f18584g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.compose.foundation.lazy.staggeredgrid.j f18585h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final w f18586i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final h0 f18587j = new h0("Loader:HlsSampleStreamWrapper");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.android.volley.toolbox.d f18588k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f18589l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final u1 f18590m;
    public final ArrayList n;
    public final List o;
    public final o p;
    public final o q;
    public final Handler r;
    public final ArrayList s;
    public final Map t;
    public com.google.android.exoplayer2.source.chunk.e u;
    public q[] v;
    public int[] w;
    public final HashSet x;
    public final SparseIntArray y;
    public p z;

    /* JADX WARN: Type inference failed for: r1v12, types: [com.google.android.exoplayer2.source.hls.o] */
    /* JADX WARN: Type inference failed for: r1v13, types: [com.google.android.exoplayer2.source.hls.o] */
    public r(String str, int i2, l lVar, i iVar, Map map, com.google.android.exoplayer2.upstream.n nVar, long j2, o0 o0Var, com.google.android.exoplayer2.drm.g gVar, androidx.compose.foundation.lazy.staggeredgrid.j jVar, w wVar, com.android.volley.toolbox.d dVar, int i3) {
        this.f18579a = str;
        this.b = i2;
        this.f18580c = lVar;
        this.f18581d = iVar;
        this.t = map;
        this.f18582e = nVar;
        this.f18583f = o0Var;
        this.f18584g = gVar;
        this.f18585h = jVar;
        this.f18586i = wVar;
        this.f18588k = dVar;
        this.f18589l = i3;
        u1 u1Var = new u1(5);
        u1Var.f1238c = null;
        final int i4 = 0;
        u1Var.b = false;
        u1Var.f1239d = null;
        this.f18590m = u1Var;
        this.w = new int[0];
        Set set = Y;
        this.x = new HashSet(set.size());
        this.y = new SparseIntArray(set.size());
        this.v = new q[0];
        this.O = new boolean[0];
        this.N = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.n = arrayList;
        this.o = Collections.unmodifiableList(arrayList);
        this.s = new ArrayList();
        this.p = new Runnable(this) { // from class: com.google.android.exoplayer2.source.hls.o
            public final /* synthetic */ r b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i5 = i4;
                r rVar = this.b;
                switch (i5) {
                    case 0:
                        rVar.D();
                        break;
                    default:
                        rVar.C = true;
                        rVar.D();
                        break;
                }
            }
        };
        final int i5 = 1;
        this.q = new Runnable(this) { // from class: com.google.android.exoplayer2.source.hls.o
            public final /* synthetic */ r b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i6 = i5;
                r rVar = this.b;
                switch (i6) {
                    case 0:
                        rVar.D();
                        break;
                    default:
                        rVar.C = true;
                        rVar.D();
                        break;
                }
            }
        };
        this.r = x.l(null);
        this.P = j2;
        this.Q = j2;
    }

    public static int B(int i2) {
        if (i2 == 1) {
            return 2;
        }
        if (i2 != 2) {
            return i2 != 3 ? 0 : 1;
        }
        return 3;
    }

    public static com.google.android.exoplayer2.extractor.i n(int i2, int i3) {
        StringBuilder sb = new StringBuilder(54);
        sb.append("Unmapped track with id ");
        sb.append(i2);
        sb.append(" of type ");
        sb.append(i3);
        LogInstrumentation.w("HlsSampleStreamWrapper", sb.toString());
        return new com.google.android.exoplayer2.extractor.i();
    }

    public static o0 u(o0 o0Var, o0 o0Var2, boolean z) {
        String strB;
        if (o0Var == null) {
            return o0Var2;
        }
        String str = o0Var.f18086i;
        String strD = o0Var2.f18089l;
        int iH = com.google.android.exoplayer2.util.m.h(strD);
        if (x.o(iH, str) == 1) {
            strB = x.p(iH, str);
            strD = com.google.android.exoplayer2.util.m.d(strB);
        } else {
            strB = com.google.android.exoplayer2.util.m.b(str, strD);
        }
        n0 n0VarA = o0Var2.a();
        n0VarA.f18058a = o0Var.f18079a;
        n0VarA.b = o0Var.b;
        n0VarA.f18059c = o0Var.f18080c;
        n0VarA.f18060d = o0Var.f18081d;
        n0VarA.f18061e = o0Var.f18082e;
        n0VarA.f18062f = z ? o0Var.f18083f : -1;
        n0VarA.f18063g = z ? o0Var.f18084g : -1;
        n0VarA.f18064h = strB;
        if (iH == 2) {
            n0VarA.p = o0Var.q;
            n0VarA.q = o0Var.r;
            n0VarA.r = o0Var.s;
        }
        if (strD != null) {
            n0VarA.f18067k = strD;
        }
        int i2 = o0Var.y;
        if (i2 != -1 && iH == 1) {
            n0VarA.x = i2;
        }
        Metadata metadata = o0Var.f18087j;
        if (metadata != null) {
            Metadata metadata2 = o0Var2.f18087j;
            if (metadata2 != null) {
                Metadata.Entry[] entryArr = metadata.f17953a;
                if (entryArr.length == 0) {
                    metadata = metadata2;
                } else {
                    Metadata.Entry[] entryArr2 = metadata2.f17953a;
                    Object[] objArrCopyOf = Arrays.copyOf(entryArr2, entryArr2.length + entryArr.length);
                    System.arraycopy(entryArr, 0, objArrCopyOf, entryArr2.length, entryArr.length);
                    metadata = new Metadata((Metadata.Entry[]) objArrCopyOf);
                }
            }
            n0VarA.f18065i = metadata;
        }
        return new o0(n0VarA);
    }

    public final k A() {
        return (k) androidx.camera.camera2.internal.l.g(1, this.n);
    }

    public final boolean C() {
        return this.Q != -9223372036854775807L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void D() {
        int i2;
        if (!this.H && this.K == null && this.C) {
            int i3 = 0;
            for (q qVar : this.v) {
                if (qVar.r() == null) {
                    return;
                }
            }
            m1 m1Var = this.I;
            if (m1Var != null) {
                int i4 = m1Var.f18639a;
                int[] iArr = new int[i4];
                this.K = iArr;
                Arrays.fill(iArr, -1);
                for (int i5 = 0; i5 < i4; i5++) {
                    int i6 = 0;
                    while (true) {
                        q[] qVarArr = this.v;
                        if (i6 >= qVarArr.length) {
                            break;
                        }
                        o0 o0VarR = qVarArr[i6].r();
                        com.google.android.exoplayer2.util.c.j(o0VarR);
                        o0 o0Var = this.I.a(i5).f18630c[0];
                        String str = o0VarR.f18089l;
                        String str2 = o0Var.f18089l;
                        int iH = com.google.android.exoplayer2.util.m.h(str);
                        if (iH != 3) {
                            if (iH == com.google.android.exoplayer2.util.m.h(str2)) {
                                this.K[i5] = i6;
                                break;
                            }
                            i6++;
                        } else {
                            if (x.a(str, str2) && (!("application/cea-608".equals(str) || "application/cea-708".equals(str)) || o0VarR.D == o0Var.D)) {
                                this.K[i5] = i6;
                                break;
                                break;
                            }
                            i6++;
                        }
                    }
                }
                Iterator it = this.s.iterator();
                while (it.hasNext()) {
                    ((n) it.next()).b();
                }
                return;
            }
            int length = this.v.length;
            int i7 = 0;
            int i8 = -1;
            int i9 = -2;
            while (true) {
                int i10 = 1;
                if (i7 >= length) {
                    break;
                }
                o0 o0VarR2 = this.v[i7].r();
                com.google.android.exoplayer2.util.c.j(o0VarR2);
                String str3 = o0VarR2.f18089l;
                if (com.google.android.exoplayer2.util.m.l(str3)) {
                    i10 = 2;
                } else if (!com.google.android.exoplayer2.util.m.j(str3)) {
                    i10 = com.google.android.exoplayer2.util.m.k(str3) ? 3 : -2;
                }
                if (B(i10) > B(i9)) {
                    i8 = i7;
                    i9 = i10;
                } else if (i10 == i9 && i8 != -1) {
                    i8 = -1;
                }
                i7++;
            }
            l1 l1Var = this.f18581d.f18458h;
            int i11 = l1Var.f18629a;
            this.L = -1;
            this.K = new int[length];
            for (int i12 = 0; i12 < length; i12++) {
                this.K[i12] = i12;
            }
            l1[] l1VarArr = new l1[length];
            int i13 = 0;
            while (i13 < length) {
                o0 o0VarR3 = this.v[i13].r();
                com.google.android.exoplayer2.util.c.j(o0VarR3);
                String str4 = this.f18579a;
                o0 o0Var2 = this.f18583f;
                if (i13 == i8) {
                    o0[] o0VarArr = new o0[i11];
                    for (int i14 = i3; i14 < i11; i14++) {
                        o0 o0VarC = l1Var.f18630c[i14];
                        if (i9 == 1 && o0Var2 != null) {
                            o0VarC = o0VarC.c(o0Var2);
                        }
                        o0VarArr[i14] = i11 == 1 ? o0VarR3.c(o0VarC) : u(o0VarC, o0VarR3, true);
                    }
                    l1VarArr[i13] = new l1(str4, o0VarArr);
                    this.L = i13;
                    i2 = 0;
                } else {
                    if (i9 != 2 || !com.google.android.exoplayer2.util.m.j(o0VarR3.f18089l)) {
                        o0Var2 = null;
                    }
                    int i15 = i13 < i8 ? i13 : i13 - 1;
                    StringBuilder sb = new StringBuilder(str4.length() + 18);
                    sb.append(str4);
                    sb.append(":muxed:");
                    sb.append(i15);
                    i2 = 0;
                    l1VarArr[i13] = new l1(sb.toString(), u(o0Var2, o0VarR3, false));
                }
                i13++;
                i3 = i2;
            }
            int i16 = i3;
            this.I = q(l1VarArr);
            com.google.android.exoplayer2.util.c.i(this.J == null ? 1 : i16);
            this.J = Collections.EMPTY_SET;
            this.D = true;
            this.f18580c.q();
        }
    }

    public final void E() {
        this.f18587j.a();
        i iVar = this.f18581d;
        BehindLiveWindowException behindLiveWindowException = iVar.n;
        if (behindLiveWindowException != null) {
            throw behindLiveWindowException;
        }
        Uri uri = iVar.o;
        if (uri == null || !iVar.s) {
            return;
        }
        com.google.android.exoplayer2.source.hls.playlist.b bVar = (com.google.android.exoplayer2.source.hls.playlist.b) iVar.f18457g.f18508d.get(uri);
        bVar.b.a();
        IOException iOException = bVar.f18504j;
        if (iOException != null) {
            throw iOException;
        }
    }

    public final void F(l1[] l1VarArr, int... iArr) {
        this.I = q(l1VarArr);
        this.J = new HashSet();
        for (int i2 : iArr) {
            this.J.add(this.I.a(i2));
        }
        this.L = 0;
        this.r.post(new com.appsflyer.internal.i(this.f18580c, 6));
        this.D = true;
    }

    public final void G() {
        for (q qVar : this.v) {
            qVar.z(this.R);
        }
        this.R = false;
    }

    public final boolean H(long j2, boolean z) {
        this.P = j2;
        if (C()) {
            this.Q = j2;
            return true;
        }
        if (this.C && !z) {
            int length = this.v.length;
            for (int i2 = 0; i2 < length; i2++) {
                if (this.v[i2].A(j2, false) || (!this.O[i2] && this.M)) {
                }
            }
            return false;
        }
        this.Q = j2;
        this.T = false;
        this.n.clear();
        h0 h0Var = this.f18587j;
        if (!h0Var.d()) {
            h0Var.f19587c = null;
            G();
            return true;
        }
        if (this.C) {
            for (q qVar : this.v) {
                qVar.h();
            }
        }
        h0Var.b();
        return true;
    }

    public final void a() {
        com.google.android.exoplayer2.util.c.i(this.D);
        this.I.getClass();
        this.J.getClass();
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final long c() {
        if (C()) {
            return this.Q;
        }
        if (this.T) {
            return Long.MIN_VALUE;
        }
        return A().f18215h;
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final boolean e() {
        return this.f18587j.d();
    }

    @Override // com.google.android.exoplayer2.upstream.g0
    public final void f() {
        for (q qVar : this.v) {
            qVar.y();
        }
    }

    @Override // com.google.android.exoplayer2.upstream.d0
    public final void j(f0 f0Var, long j2, long j3, boolean z) {
        com.google.android.exoplayer2.source.chunk.e eVar = (com.google.android.exoplayer2.source.chunk.e) f0Var;
        this.u = null;
        long j4 = eVar.f18209a;
        com.google.android.exoplayer2.upstream.o0 o0Var = eVar.f18216i;
        u uVar = new u(o0Var.f19637c, o0Var.f19638d, j3);
        this.f18586i.getClass();
        this.f18588k.h(uVar, eVar.f18210c, this.b, eVar.f18211d, eVar.f18212e, eVar.f18213f, eVar.f18214g, eVar.f18215h);
        if (z) {
            return;
        }
        if (C() || this.E == 0) {
            G();
        }
        if (this.E > 0) {
            this.f18580c.j(this);
        }
    }

    @Override // com.google.android.exoplayer2.source.c1
    public final void l() {
        this.r.post(this.p);
    }

    @Override // com.google.android.exoplayer2.upstream.d0
    public final void m(f0 f0Var, long j2, long j3) {
        com.google.android.exoplayer2.source.chunk.e eVar = (com.google.android.exoplayer2.source.chunk.e) f0Var;
        this.u = null;
        if (eVar instanceof e) {
            e eVar2 = (e) eVar;
            byte[] bArr = eVar2.f18443j;
            i iVar = this.f18581d;
            iVar.f18463m = bArr;
            d dVar = iVar.f18460j;
            Uri uri = eVar2.b.f19612a;
            byte[] bArr2 = eVar2.f18445l;
            bArr2.getClass();
            LinkedHashMap linkedHashMap = (LinkedHashMap) dVar.f18442a;
            uri.getClass();
        }
        long j4 = eVar.f18209a;
        com.google.android.exoplayer2.upstream.o0 o0Var = eVar.f18216i;
        u uVar = new u(o0Var.f19637c, o0Var.f19638d, j3);
        this.f18586i.getClass();
        this.f18588k.k(uVar, eVar.f18210c, this.b, eVar.f18211d, eVar.f18212e, eVar.f18213f, eVar.f18214g, eVar.f18215h);
        if (this.D) {
            this.f18580c.j(this);
        } else {
            p(this.P);
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x028a  */
    /* JADX WARN: Code duplicated, block: B:114:0x0294  */
    /* JADX WARN: Code duplicated, block: B:116:0x0298  */
    /* JADX WARN: Code duplicated, block: B:118:0x029c  */
    /* JADX WARN: Code duplicated, block: B:122:0x02aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:123:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:126:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:133:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:140:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:142:0x02db  */
    /* JADX WARN: Code duplicated, block: B:145:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:148:0x02ea A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:152:0x030c  */
    /* JADX WARN: Code duplicated, block: B:153:0x0317  */
    /* JADX WARN: Code duplicated, block: B:155:0x0329  */
    /* JADX WARN: Code duplicated, block: B:156:0x032b  */
    /* JADX WARN: Code duplicated, block: B:159:0x034a  */
    /* JADX WARN: Code duplicated, block: B:161:0x0351  */
    /* JADX WARN: Code duplicated, block: B:164:0x036c  */
    /* JADX WARN: Code duplicated, block: B:165:0x036f  */
    /* JADX WARN: Code duplicated, block: B:167:0x0373  */
    /* JADX WARN: Code duplicated, block: B:168:0x037d  */
    /* JADX WARN: Code duplicated, block: B:170:0x0380  */
    /* JADX WARN: Code duplicated, block: B:171:0x038b  */
    /* JADX WARN: Code duplicated, block: B:174:0x0391 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:175:0x0393  */
    /* JADX WARN: Code duplicated, block: B:176:0x0395  */
    /* JADX WARN: Code duplicated, block: B:178:0x0398  */
    /* JADX WARN: Code duplicated, block: B:179:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:182:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:184:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:187:0x03df  */
    /* JADX WARN: Code duplicated, block: B:189:0x03e3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:197:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:200:0x0405  */
    /* JADX WARN: Code duplicated, block: B:203:0x040b  */
    /* JADX WARN: Code duplicated, block: B:206:0x0412 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:212:0x0421  */
    /* JADX WARN: Code duplicated, block: B:215:0x042a  */
    /* JADX WARN: Code duplicated, block: B:218:0x0452  */
    /* JADX WARN: Code duplicated, block: B:222:0x0488  */
    /* JADX WARN: Code duplicated, block: B:224:0x0495  */
    /* JADX WARN: Code duplicated, block: B:226:0x0499 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:227:0x049b  */
    /* JADX WARN: Code duplicated, block: B:229:0x04af A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:230:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:232:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:234:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:236:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:240:0x0505  */
    /* JADX WARN: Code duplicated, block: B:242:0x0512  */
    /* JADX WARN: Code duplicated, block: B:250:0x04f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:253:0x0515 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x01de  */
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
    @Override // com.google.android.exoplayer2.source.g1
    public final boolean p(long j2) {
        long jMax;
        List list;
        long j3;
        u1 u1Var;
        int i2;
        u1 u1Var2;
        i iVar;
        int i3;
        int iIntValue;
        Uri uri;
        h hVar;
        boolean z;
        com.google.android.exoplayer2.source.hls.playlist.h hVar2;
        com.google.android.exoplayer2.source.hls.playlist.g gVar;
        long j4;
        Uri uriP;
        e eVarD;
        String str;
        Uri uriP2;
        e eVarD2;
        long j5;
        long j6;
        boolean z2;
        com.google.android.exoplayer2.upstream.j aVar;
        d dVar;
        byte[] bArr;
        byte[] bArr2;
        int i4;
        boolean z3;
        byte[] bArrD;
        com.google.android.exoplayer2.upstream.j aVar2;
        com.google.android.exoplayer2.source.hls.playlist.g gVar2;
        com.google.android.exoplayer2.upstream.m mVar;
        com.google.android.exoplayer2.upstream.j jVar;
        boolean z4;
        int i5;
        com.google.android.exoplayer2.metadata.id3.b bVar;
        com.bumptech.glide.util.a aVar3;
        b bVar2;
        SparseArray sparseArray;
        com.google.android.exoplayer2.util.w wVar;
        com.google.android.exoplayer2.upstream.m mVar2;
        boolean z5;
        boolean z6;
        b bVar3;
        boolean z7;
        byte[] bArrD2;
        String str2;
        boolean z8;
        com.google.android.exoplayer2.source.chunk.e eVar;
        Uri uri2;
        k kVar;
        Object[] objArrCopyOf;
        q[] qVarArr;
        int length;
        int i6;
        int i7;
        int i8;
        int i9;
        if (!this.T) {
            h0 h0Var = this.f18587j;
            if (!h0Var.d() && !h0Var.c()) {
                if (C()) {
                    list = Collections.EMPTY_LIST;
                    jMax = this.Q;
                    for (q qVar : this.v) {
                        qVar.t = this.Q;
                    }
                } else {
                    k kVarA = A();
                    jMax = kVarA.H ? kVarA.f18215h : Math.max(this.P, kVarA.f18214g);
                    list = this.o;
                }
                List list2 = list;
                u1 u1Var3 = this.f18590m;
                u1Var3.f1238c = null;
                u1Var3.b = false;
                u1Var3.f1239d = null;
                boolean z9 = this.D || !list2.isEmpty();
                i iVar2 = this.f18581d;
                d dVar2 = iVar2.f18460j;
                Uri[] uriArr = iVar2.f18455e;
                com.google.android.exoplayer2.source.hls.playlist.c cVar = iVar2.f18457g;
                k kVar2 = list2.isEmpty() ? null : (k) s1.d(list2);
                int iA = kVar2 == null ? -1 : iVar2.f18458h.a(kVar2.f18211d);
                long jMax2 = jMax - j2;
                long j7 = iVar2.r;
                long jMax3 = j7 != -9223372036854775807L ? j7 - j2 : -9223372036854775807L;
                if (kVar2 == null) {
                    j3 = jMax;
                    u1Var = u1Var3;
                    i2 = iA;
                } else if (iVar2.p) {
                    j3 = jMax;
                    i2 = iA;
                    u1Var = u1Var3;
                } else {
                    i2 = iA;
                    u1Var = u1Var3;
                    long j8 = kVar2.f18215h - kVar2.f18214g;
                    j3 = jMax;
                    jMax2 = Math.max(0L, jMax2 - j8);
                    if (jMax3 != -9223372036854775807L) {
                        jMax3 = Math.max(0L, jMax3 - j8);
                    }
                }
                long j9 = j3;
                k kVar3 = kVar2;
                int i10 = i2;
                iVar2.q.p(j2, jMax2, jMax3, list2, iVar2.a(kVar2, j9));
                int iQ = iVar2.q.q();
                boolean z10 = i10 != iQ;
                Uri uri3 = uriArr[iQ];
                if (cVar.c(uri3)) {
                    u1Var2 = u1Var;
                    com.google.android.exoplayer2.source.hls.playlist.j jVarA = cVar.a(true, uri3);
                    jVarA.getClass();
                    long j10 = jVarA.f18542h;
                    iVar2.p = jVarA.f18566c;
                    iVar2.r = jVarA.o ? -9223372036854775807L : (jVarA.u + j10) - cVar.n;
                    boolean z11 = z10;
                    long j11 = j10 - cVar.n;
                    Pair pairC = iVar2.c(kVar3, z11, jVarA, j11, j9);
                    long jLongValue = ((Long) pairC.first).longValue();
                    int iIntValue2 = ((Integer) pairC.second).intValue();
                    if (jLongValue >= jVarA.f18545k || kVar3 == null || !z11) {
                        iVar = iVar2;
                        i3 = iQ;
                        iIntValue = iIntValue2;
                        uri = uri3;
                    } else {
                        uri = uriArr[i10];
                        jVarA = cVar.a(true, uri);
                        jVarA.getClass();
                        j11 = jVarA.f18542h - cVar.n;
                        iVar = iVar2;
                        Pair pairC2 = iVar.c(kVar3, false, jVarA, j11, j9);
                        jLongValue = ((Long) pairC2.first).longValue();
                        iIntValue = ((Integer) pairC2.second).intValue();
                        i3 = i10;
                    }
                    long j12 = j11;
                    long j13 = jLongValue;
                    String str3 = jVarA.f18565a;
                    boolean z12 = jVarA.f18566c;
                    long j14 = jVarA.f18545k;
                    ImmutableList immutableList = jVarA.r;
                    if (j13 >= j14) {
                        ImmutableList immutableList2 = jVarA.s;
                        boolean z13 = z12;
                        int i11 = (int) (j13 - j14);
                        if (i11 == immutableList.size()) {
                            if (iIntValue == -1) {
                                iIntValue = 0;
                            }
                            if (iIntValue < immutableList2.size()) {
                                hVar = new h((com.google.android.exoplayer2.source.hls.playlist.h) immutableList2.get(iIntValue), j13, iIntValue);
                            } else {
                                hVar = null;
                            }
                        } else {
                            com.google.android.exoplayer2.source.hls.playlist.g gVar3 = (com.google.android.exoplayer2.source.hls.playlist.g) immutableList.get(i11);
                            if (iIntValue == -1) {
                                hVar = new h(gVar3, j13, -1);
                            } else if (iIntValue < gVar3.f18523m.size()) {
                                hVar = new h((com.google.android.exoplayer2.source.hls.playlist.h) gVar3.f18523m.get(iIntValue), j13, iIntValue);
                            } else {
                                int i12 = i11 + 1;
                                if (i12 < immutableList.size()) {
                                    hVar = new h((com.google.android.exoplayer2.source.hls.playlist.h) immutableList.get(i12), j13 + 1, -1);
                                } else if (immutableList2.isEmpty()) {
                                    hVar = null;
                                } else {
                                    hVar = new h((com.google.android.exoplayer2.source.hls.playlist.h) immutableList2.get(0), j13 + 1, 0);
                                }
                            }
                        }
                        if (hVar != null) {
                            z = hVar.f18451d;
                            hVar2 = hVar.f18449a;
                            iVar.s = false;
                            iVar.o = null;
                            gVar = hVar2.b;
                            j4 = hVar2.f18527e;
                            if (gVar != null || (str2 = gVar.f18529g) == null) {
                                uriP = null;
                            } else {
                                uriP = com.google.android.exoplayer2.util.b.p(str3, str2);
                            }
                            eVarD = iVar.d(uriP, i3);
                            u1Var2.f1238c = eVarD;
                            if (eVarD == null) {
                                str = hVar2.f18529g;
                                if (str == null) {
                                    uriP2 = null;
                                } else {
                                    uriP2 = com.google.android.exoplayer2.util.b.p(str3, str);
                                }
                                eVarD2 = iVar.d(uriP2, i3);
                                u1Var2.f1238c = eVarD2;
                                if (eVarD2 == null) {
                                    if (kVar3 == null) {
                                        AtomicInteger atomicInteger = k.L;
                                    } else {
                                        if (uri.equals(kVar3.f18467m) || !kVar3.H) {
                                            j5 = j12 + j4;
                                            if (hVar2 instanceof com.google.android.exoplayer2.source.hls.playlist.e) {
                                                if (!((com.google.android.exoplayer2.source.hls.playlist.e) hVar2).f18518l || (hVar.f18450c == 0 && z13)) {
                                                    z13 = true;
                                                } else {
                                                    z13 = false;
                                                }
                                            }
                                            if (z13) {
                                                j6 = j4;
                                                if (j5 >= kVar3.f18215h) {
                                                }
                                                if (z2 || !z) {
                                                    j jVar2 = iVar.f18452a;
                                                    aVar = iVar.b;
                                                    o0 o0Var = iVar.f18456f[i3];
                                                    List list3 = iVar.f18459i;
                                                    int iS = iVar.q.s();
                                                    Object objH = iVar.q.h();
                                                    boolean z14 = iVar.f18462l;
                                                    d dVar3 = iVar.f18454d;
                                                    if (uriP2 == null) {
                                                        dVar2.getClass();
                                                        dVar = dVar2;
                                                        bArr = null;
                                                    } else {
                                                        dVar = dVar2;
                                                        bArr = (byte[]) ((LinkedHashMap) dVar.f18442a).get(uriP2);
                                                    }
                                                    if (uriP == null) {
                                                        bArr2 = null;
                                                    } else {
                                                        bArr2 = (byte[]) ((LinkedHashMap) dVar.f18442a).get(uriP);
                                                    }
                                                    com.google.android.exoplayer2.analytics.x xVar = iVar.f18461k;
                                                    AtomicInteger atomicInteger2 = k.L;
                                                    Map map = Collections.EMPTY_MAP;
                                                    Uri uriP3 = com.google.android.exoplayer2.util.b.p(str3, hVar2.f18524a);
                                                    long j15 = hVar2.f18531i;
                                                    long j16 = hVar2.f18532j;
                                                    if (z) {
                                                        i4 = 8;
                                                    } else {
                                                        i4 = 0;
                                                    }
                                                    com.google.android.exoplayer2.util.c.k(uriP3, "The uri must be set.");
                                                    com.google.android.exoplayer2.upstream.m mVar3 = new com.google.android.exoplayer2.upstream.m(uriP3, 0L, 1, null, map, j15, j16, null, i4);
                                                    if (bArr != null) {
                                                        z3 = true;
                                                    } else {
                                                        z3 = false;
                                                    }
                                                    if (z3) {
                                                        String str4 = hVar2.f18530h;
                                                        str4.getClass();
                                                        bArrD = k.d(str4);
                                                    } else {
                                                        bArrD = null;
                                                    }
                                                    if (bArr != null) {
                                                        bArrD.getClass();
                                                        aVar2 = new a(aVar, bArr, bArrD);
                                                    } else {
                                                        aVar2 = aVar;
                                                    }
                                                    gVar2 = hVar2.b;
                                                    if (gVar2 != null) {
                                                        if (bArr2 != null) {
                                                            z7 = true;
                                                        } else {
                                                            z7 = false;
                                                        }
                                                        if (z7) {
                                                            String str5 = gVar2.f18530h;
                                                            str5.getClass();
                                                            bArrD2 = k.d(str5);
                                                        } else {
                                                            bArrD2 = null;
                                                        }
                                                        boolean z15 = z7;
                                                        com.google.android.exoplayer2.upstream.m mVar4 = new com.google.android.exoplayer2.upstream.m(com.google.android.exoplayer2.util.b.p(str3, gVar2.f18524a), gVar2.f18531i, gVar2.f18532j);
                                                        if (bArr2 != null) {
                                                            bArrD2.getClass();
                                                            aVar = new a(aVar, bArr2, bArrD2);
                                                        }
                                                        z4 = z15;
                                                        jVar = aVar;
                                                        mVar = mVar4;
                                                    } else {
                                                        mVar = null;
                                                        jVar = null;
                                                        z4 = false;
                                                    }
                                                    long j17 = j12 + j6;
                                                    long j18 = j17 + hVar2.f18525c;
                                                    i5 = jVarA.f18544j + hVar2.f18526d;
                                                    if (kVar3 != null) {
                                                        mVar2 = kVar3.q;
                                                        if (mVar != mVar2 || (mVar != null && mVar2 != null && mVar.f19612a.equals(mVar2.f19612a) && mVar.f19616f == mVar2.f19616f)) {
                                                            z5 = true;
                                                        } else {
                                                            z5 = false;
                                                        }
                                                        if (uri.equals(kVar3.f18467m) || !kVar3.H) {
                                                            z6 = false;
                                                        } else {
                                                            z6 = true;
                                                        }
                                                        bVar = kVar3.y;
                                                        aVar3 = kVar3.z;
                                                        if (z5 || !z6 || kVar3.J || kVar3.f18466l != i5) {
                                                            bVar3 = null;
                                                        } else {
                                                            bVar3 = kVar3.C;
                                                        }
                                                        bVar2 = bVar3;
                                                    } else {
                                                        bVar = new com.google.android.exoplayer2.metadata.id3.b(null);
                                                        aVar3 = new com.bumptech.glide.util.a(10);
                                                        bVar2 = null;
                                                    }
                                                    com.google.android.exoplayer2.metadata.id3.b bVar4 = bVar;
                                                    com.bumptech.glide.util.a aVar4 = aVar3;
                                                    long j19 = hVar.b;
                                                    int i13 = hVar.f18450c;
                                                    boolean z16 = !z;
                                                    boolean z17 = hVar2.f18533k;
                                                    sparseArray = (SparseArray) dVar3.f18442a;
                                                    wVar = (com.google.android.exoplayer2.util.w) sparseArray.get(i5);
                                                    if (wVar == null) {
                                                        wVar = new com.google.android.exoplayer2.util.w(9223372036854775806L);
                                                        sparseArray.put(i5, wVar);
                                                    }
                                                    u1Var2 = u1Var2;
                                                    u1Var2.f1238c = new k(jVar2, aVar2, mVar3, o0Var, z3, jVar, mVar, z4, uri, list3, iS, objH, j17, j18, j19, i13, z16, i5, z17, z14, wVar, hVar2.f18528f, bVar2, bVar4, aVar4, z2, xVar);
                                                }
                                            } else {
                                                j6 = j4;
                                            }
                                            z2 = true;
                                            if (z2) {
                                            }
                                            j jVar3 = iVar.f18452a;
                                            aVar = iVar.b;
                                            o0 o0Var2 = iVar.f18456f[i3];
                                            List list4 = iVar.f18459i;
                                            int iS2 = iVar.q.s();
                                            Object objH2 = iVar.q.h();
                                            boolean z18 = iVar.f18462l;
                                            d dVar4 = iVar.f18454d;
                                            if (uriP2 == null) {
                                                dVar2.getClass();
                                                dVar = dVar2;
                                                bArr = null;
                                            } else {
                                                dVar = dVar2;
                                                bArr = (byte[]) ((LinkedHashMap) dVar.f18442a).get(uriP2);
                                            }
                                            if (uriP == null) {
                                                bArr2 = null;
                                            } else {
                                                bArr2 = (byte[]) ((LinkedHashMap) dVar.f18442a).get(uriP);
                                            }
                                            com.google.android.exoplayer2.analytics.x xVar2 = iVar.f18461k;
                                            AtomicInteger atomicInteger3 = k.L;
                                            Map map2 = Collections.EMPTY_MAP;
                                            Uri uriP4 = com.google.android.exoplayer2.util.b.p(str3, hVar2.f18524a);
                                            long j110 = hVar2.f18531i;
                                            long j111 = hVar2.f18532j;
                                            if (z) {
                                                i4 = 8;
                                            } else {
                                                i4 = 0;
                                            }
                                            com.google.android.exoplayer2.util.c.k(uriP4, "The uri must be set.");
                                            com.google.android.exoplayer2.upstream.m mVar5 = new com.google.android.exoplayer2.upstream.m(uriP4, 0L, 1, null, map2, j110, j111, null, i4);
                                            if (bArr != null) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            if (z3) {
                                                String str6 = hVar2.f18530h;
                                                str6.getClass();
                                                bArrD = k.d(str6);
                                            } else {
                                                bArrD = null;
                                            }
                                            if (bArr != null) {
                                                bArrD.getClass();
                                                aVar2 = new a(aVar, bArr, bArrD);
                                            } else {
                                                aVar2 = aVar;
                                            }
                                            gVar2 = hVar2.b;
                                            if (gVar2 != null) {
                                                if (bArr2 != null) {
                                                    z7 = true;
                                                } else {
                                                    z7 = false;
                                                }
                                                if (z7) {
                                                    String str7 = gVar2.f18530h;
                                                    str7.getClass();
                                                    bArrD2 = k.d(str7);
                                                } else {
                                                    bArrD2 = null;
                                                }
                                                boolean z19 = z7;
                                                com.google.android.exoplayer2.upstream.m mVar6 = new com.google.android.exoplayer2.upstream.m(com.google.android.exoplayer2.util.b.p(str3, gVar2.f18524a), gVar2.f18531i, gVar2.f18532j);
                                                if (bArr2 != null) {
                                                    bArrD2.getClass();
                                                    aVar = new a(aVar, bArr2, bArrD2);
                                                }
                                                z4 = z19;
                                                jVar = aVar;
                                                mVar = mVar6;
                                            } else {
                                                mVar = null;
                                                jVar = null;
                                                z4 = false;
                                            }
                                            long j112 = j12 + j6;
                                            long j113 = j112 + hVar2.f18525c;
                                            i5 = jVarA.f18544j + hVar2.f18526d;
                                            if (kVar3 != null) {
                                                mVar2 = kVar3.q;
                                                if (mVar != mVar2) {
                                                    z5 = true;
                                                } else {
                                                    z5 = true;
                                                }
                                                if (uri.equals(kVar3.f18467m)) {
                                                    z6 = false;
                                                } else {
                                                    z6 = false;
                                                }
                                                bVar = kVar3.y;
                                                aVar3 = kVar3.z;
                                                if (z5) {
                                                    bVar3 = null;
                                                } else {
                                                    bVar3 = null;
                                                }
                                                bVar2 = bVar3;
                                            } else {
                                                bVar = new com.google.android.exoplayer2.metadata.id3.b(null);
                                                aVar3 = new com.bumptech.glide.util.a(10);
                                                bVar2 = null;
                                            }
                                            com.google.android.exoplayer2.metadata.id3.b bVar5 = bVar;
                                            com.bumptech.glide.util.a aVar5 = aVar3;
                                            long j114 = hVar.b;
                                            int i14 = hVar.f18450c;
                                            boolean z110 = !z;
                                            boolean z111 = hVar2.f18533k;
                                            sparseArray = (SparseArray) dVar4.f18442a;
                                            wVar = (com.google.android.exoplayer2.util.w) sparseArray.get(i5);
                                            if (wVar == null) {
                                                wVar = new com.google.android.exoplayer2.util.w(9223372036854775806L);
                                                sparseArray.put(i5, wVar);
                                            }
                                            u1Var2 = u1Var2;
                                            u1Var2.f1238c = new k(jVar3, aVar2, mVar5, o0Var2, z3, jVar, mVar, z4, uri, list4, iS2, objH2, j112, j113, j114, i14, z110, i5, z111, z18, wVar, hVar2.f18528f, bVar2, bVar5, aVar5, z2, xVar2);
                                        }
                                        z2 = false;
                                        if (z2) {
                                        }
                                        j jVar4 = iVar.f18452a;
                                        aVar = iVar.b;
                                        o0 o0Var3 = iVar.f18456f[i3];
                                        List list5 = iVar.f18459i;
                                        int iS3 = iVar.q.s();
                                        Object objH3 = iVar.q.h();
                                        boolean z112 = iVar.f18462l;
                                        d dVar5 = iVar.f18454d;
                                        if (uriP2 == null) {
                                            dVar2.getClass();
                                            dVar = dVar2;
                                            bArr = null;
                                        } else {
                                            dVar = dVar2;
                                            bArr = (byte[]) ((LinkedHashMap) dVar.f18442a).get(uriP2);
                                        }
                                        if (uriP == null) {
                                            bArr2 = null;
                                        } else {
                                            bArr2 = (byte[]) ((LinkedHashMap) dVar.f18442a).get(uriP);
                                        }
                                        com.google.android.exoplayer2.analytics.x xVar3 = iVar.f18461k;
                                        AtomicInteger atomicInteger4 = k.L;
                                        Map map3 = Collections.EMPTY_MAP;
                                        Uri uriP5 = com.google.android.exoplayer2.util.b.p(str3, hVar2.f18524a);
                                        long j115 = hVar2.f18531i;
                                        long j116 = hVar2.f18532j;
                                        if (z) {
                                            i4 = 8;
                                        } else {
                                            i4 = 0;
                                        }
                                        com.google.android.exoplayer2.util.c.k(uriP5, "The uri must be set.");
                                        com.google.android.exoplayer2.upstream.m mVar7 = new com.google.android.exoplayer2.upstream.m(uriP5, 0L, 1, null, map3, j115, j116, null, i4);
                                        if (bArr != null) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (z3) {
                                            String str8 = hVar2.f18530h;
                                            str8.getClass();
                                            bArrD = k.d(str8);
                                        } else {
                                            bArrD = null;
                                        }
                                        if (bArr != null) {
                                            bArrD.getClass();
                                            aVar2 = new a(aVar, bArr, bArrD);
                                        } else {
                                            aVar2 = aVar;
                                        }
                                        gVar2 = hVar2.b;
                                        if (gVar2 != null) {
                                            if (bArr2 != null) {
                                                z7 = true;
                                            } else {
                                                z7 = false;
                                            }
                                            if (z7) {
                                                String str9 = gVar2.f18530h;
                                                str9.getClass();
                                                bArrD2 = k.d(str9);
                                            } else {
                                                bArrD2 = null;
                                            }
                                            boolean z113 = z7;
                                            com.google.android.exoplayer2.upstream.m mVar8 = new com.google.android.exoplayer2.upstream.m(com.google.android.exoplayer2.util.b.p(str3, gVar2.f18524a), gVar2.f18531i, gVar2.f18532j);
                                            if (bArr2 != null) {
                                                bArrD2.getClass();
                                                aVar = new a(aVar, bArr2, bArrD2);
                                            }
                                            z4 = z113;
                                            jVar = aVar;
                                            mVar = mVar8;
                                        } else {
                                            mVar = null;
                                            jVar = null;
                                            z4 = false;
                                        }
                                        long j117 = j12 + j6;
                                        long j118 = j117 + hVar2.f18525c;
                                        i5 = jVarA.f18544j + hVar2.f18526d;
                                        if (kVar3 != null) {
                                            mVar2 = kVar3.q;
                                            if (mVar != mVar2) {
                                                z5 = true;
                                            } else {
                                                z5 = true;
                                            }
                                            if (uri.equals(kVar3.f18467m)) {
                                                z6 = false;
                                            } else {
                                                z6 = false;
                                            }
                                            bVar = kVar3.y;
                                            aVar3 = kVar3.z;
                                            if (z5) {
                                                bVar3 = null;
                                            } else {
                                                bVar3 = null;
                                            }
                                            bVar2 = bVar3;
                                        } else {
                                            bVar = new com.google.android.exoplayer2.metadata.id3.b(null);
                                            aVar3 = new com.bumptech.glide.util.a(10);
                                            bVar2 = null;
                                        }
                                        com.google.android.exoplayer2.metadata.id3.b bVar6 = bVar;
                                        com.bumptech.glide.util.a aVar6 = aVar3;
                                        long j119 = hVar.b;
                                        int i15 = hVar.f18450c;
                                        boolean z114 = !z;
                                        boolean z115 = hVar2.f18533k;
                                        sparseArray = (SparseArray) dVar5.f18442a;
                                        wVar = (com.google.android.exoplayer2.util.w) sparseArray.get(i5);
                                        if (wVar == null) {
                                            wVar = new com.google.android.exoplayer2.util.w(9223372036854775806L);
                                            sparseArray.put(i5, wVar);
                                        }
                                        u1Var2 = u1Var2;
                                        u1Var2.f1238c = new k(jVar4, aVar2, mVar7, o0Var3, z3, jVar, mVar, z4, uri, list5, iS3, objH3, j117, j118, j119, i15, z114, i5, z115, z112, wVar, hVar2.f18528f, bVar2, bVar6, aVar6, z2, xVar3);
                                    }
                                    j6 = j4;
                                    z2 = false;
                                    if (z2) {
                                    }
                                    j jVar5 = iVar.f18452a;
                                    aVar = iVar.b;
                                    o0 o0Var4 = iVar.f18456f[i3];
                                    List list6 = iVar.f18459i;
                                    int iS4 = iVar.q.s();
                                    Object objH4 = iVar.q.h();
                                    boolean z116 = iVar.f18462l;
                                    d dVar6 = iVar.f18454d;
                                    if (uriP2 == null) {
                                        dVar2.getClass();
                                        dVar = dVar2;
                                        bArr = null;
                                    } else {
                                        dVar = dVar2;
                                        bArr = (byte[]) ((LinkedHashMap) dVar.f18442a).get(uriP2);
                                    }
                                    if (uriP == null) {
                                        bArr2 = null;
                                    } else {
                                        bArr2 = (byte[]) ((LinkedHashMap) dVar.f18442a).get(uriP);
                                    }
                                    com.google.android.exoplayer2.analytics.x xVar4 = iVar.f18461k;
                                    AtomicInteger atomicInteger5 = k.L;
                                    Map map4 = Collections.EMPTY_MAP;
                                    Uri uriP6 = com.google.android.exoplayer2.util.b.p(str3, hVar2.f18524a);
                                    long j1110 = hVar2.f18531i;
                                    long j1111 = hVar2.f18532j;
                                    if (z) {
                                        i4 = 8;
                                    } else {
                                        i4 = 0;
                                    }
                                    com.google.android.exoplayer2.util.c.k(uriP6, "The uri must be set.");
                                    com.google.android.exoplayer2.upstream.m mVar9 = new com.google.android.exoplayer2.upstream.m(uriP6, 0L, 1, null, map4, j1110, j1111, null, i4);
                                    if (bArr != null) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (z3) {
                                        String str10 = hVar2.f18530h;
                                        str10.getClass();
                                        bArrD = k.d(str10);
                                    } else {
                                        bArrD = null;
                                    }
                                    if (bArr != null) {
                                        bArrD.getClass();
                                        aVar2 = new a(aVar, bArr, bArrD);
                                    } else {
                                        aVar2 = aVar;
                                    }
                                    gVar2 = hVar2.b;
                                    if (gVar2 != null) {
                                        if (bArr2 != null) {
                                            z7 = true;
                                        } else {
                                            z7 = false;
                                        }
                                        if (z7) {
                                            String str11 = gVar2.f18530h;
                                            str11.getClass();
                                            bArrD2 = k.d(str11);
                                        } else {
                                            bArrD2 = null;
                                        }
                                        boolean z117 = z7;
                                        com.google.android.exoplayer2.upstream.m mVar10 = new com.google.android.exoplayer2.upstream.m(com.google.android.exoplayer2.util.b.p(str3, gVar2.f18524a), gVar2.f18531i, gVar2.f18532j);
                                        if (bArr2 != null) {
                                            bArrD2.getClass();
                                            aVar = new a(aVar, bArr2, bArrD2);
                                        }
                                        z4 = z117;
                                        jVar = aVar;
                                        mVar = mVar10;
                                    } else {
                                        mVar = null;
                                        jVar = null;
                                        z4 = false;
                                    }
                                    long j1112 = j12 + j6;
                                    long j1113 = j1112 + hVar2.f18525c;
                                    i5 = jVarA.f18544j + hVar2.f18526d;
                                    if (kVar3 != null) {
                                        mVar2 = kVar3.q;
                                        if (mVar != mVar2) {
                                            z5 = true;
                                        } else {
                                            z5 = true;
                                        }
                                        if (uri.equals(kVar3.f18467m)) {
                                            z6 = false;
                                        } else {
                                            z6 = false;
                                        }
                                        bVar = kVar3.y;
                                        aVar3 = kVar3.z;
                                        if (z5) {
                                            bVar3 = null;
                                        } else {
                                            bVar3 = null;
                                        }
                                        bVar2 = bVar3;
                                    } else {
                                        bVar = new com.google.android.exoplayer2.metadata.id3.b(null);
                                        aVar3 = new com.bumptech.glide.util.a(10);
                                        bVar2 = null;
                                    }
                                    com.google.android.exoplayer2.metadata.id3.b bVar7 = bVar;
                                    com.bumptech.glide.util.a aVar7 = aVar3;
                                    long j1114 = hVar.b;
                                    int i16 = hVar.f18450c;
                                    boolean z118 = !z;
                                    boolean z119 = hVar2.f18533k;
                                    sparseArray = (SparseArray) dVar6.f18442a;
                                    wVar = (com.google.android.exoplayer2.util.w) sparseArray.get(i5);
                                    if (wVar == null) {
                                        wVar = new com.google.android.exoplayer2.util.w(9223372036854775806L);
                                        sparseArray.put(i5, wVar);
                                    }
                                    u1Var2 = u1Var2;
                                    u1Var2.f1238c = new k(jVar5, aVar2, mVar9, o0Var4, z3, jVar, mVar, z4, uri, list6, iS4, objH4, j1112, j1113, j1114, i16, z118, i5, z119, z116, wVar, hVar2.f18528f, bVar2, bVar7, aVar7, z2, xVar4);
                                }
                            }
                        } else if (!jVarA.o) {
                            u1Var2.f1239d = uri;
                            iVar.s &= uri.equals(iVar.o);
                            iVar.o = uri;
                        } else if (z9 || immutableList.isEmpty()) {
                            u1Var2.b = true;
                        } else {
                            hVar = new h((com.google.android.exoplayer2.source.hls.playlist.h) s1.d(immutableList), (j14 + ((long) immutableList.size())) - 1, -1);
                            z = hVar.f18451d;
                            hVar2 = hVar.f18449a;
                            iVar.s = false;
                            iVar.o = null;
                            gVar = hVar2.b;
                            j4 = hVar2.f18527e;
                            if (gVar != null) {
                                uriP = null;
                            } else {
                                uriP = null;
                            }
                            eVarD = iVar.d(uriP, i3);
                            u1Var2.f1238c = eVarD;
                            if (eVarD == null) {
                                str = hVar2.f18529g;
                                if (str == null) {
                                    uriP2 = null;
                                } else {
                                    uriP2 = com.google.android.exoplayer2.util.b.p(str3, str);
                                }
                                eVarD2 = iVar.d(uriP2, i3);
                                u1Var2.f1238c = eVarD2;
                                if (eVarD2 == null) {
                                    if (kVar3 == null) {
                                        AtomicInteger atomicInteger6 = k.L;
                                    } else {
                                        if (uri.equals(kVar3.f18467m)) {
                                        }
                                        j5 = j12 + j4;
                                        if (hVar2 instanceof com.google.android.exoplayer2.source.hls.playlist.e) {
                                            if (((com.google.android.exoplayer2.source.hls.playlist.e) hVar2).f18518l) {
                                                z13 = true;
                                            } else {
                                                z13 = true;
                                            }
                                        }
                                        if (z13) {
                                            j6 = j4;
                                            if (j5 >= kVar3.f18215h) {
                                                z2 = false;
                                            }
                                            if (z2) {
                                            }
                                            j jVar6 = iVar.f18452a;
                                            aVar = iVar.b;
                                            o0 o0Var5 = iVar.f18456f[i3];
                                            List list7 = iVar.f18459i;
                                            int iS5 = iVar.q.s();
                                            Object objH5 = iVar.q.h();
                                            boolean z1110 = iVar.f18462l;
                                            d dVar7 = iVar.f18454d;
                                            if (uriP2 == null) {
                                                dVar2.getClass();
                                                dVar = dVar2;
                                                bArr = null;
                                            } else {
                                                dVar = dVar2;
                                                bArr = (byte[]) ((LinkedHashMap) dVar.f18442a).get(uriP2);
                                            }
                                            if (uriP == null) {
                                                bArr2 = null;
                                            } else {
                                                bArr2 = (byte[]) ((LinkedHashMap) dVar.f18442a).get(uriP);
                                            }
                                            com.google.android.exoplayer2.analytics.x xVar5 = iVar.f18461k;
                                            AtomicInteger atomicInteger7 = k.L;
                                            Map map5 = Collections.EMPTY_MAP;
                                            Uri uriP7 = com.google.android.exoplayer2.util.b.p(str3, hVar2.f18524a);
                                            long j1115 = hVar2.f18531i;
                                            long j1116 = hVar2.f18532j;
                                            if (z) {
                                                i4 = 8;
                                            } else {
                                                i4 = 0;
                                            }
                                            com.google.android.exoplayer2.util.c.k(uriP7, "The uri must be set.");
                                            com.google.android.exoplayer2.upstream.m mVar11 = new com.google.android.exoplayer2.upstream.m(uriP7, 0L, 1, null, map5, j1115, j1116, null, i4);
                                            if (bArr != null) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            if (z3) {
                                                String str12 = hVar2.f18530h;
                                                str12.getClass();
                                                bArrD = k.d(str12);
                                            } else {
                                                bArrD = null;
                                            }
                                            if (bArr != null) {
                                                bArrD.getClass();
                                                aVar2 = new a(aVar, bArr, bArrD);
                                            } else {
                                                aVar2 = aVar;
                                            }
                                            gVar2 = hVar2.b;
                                            if (gVar2 != null) {
                                                if (bArr2 != null) {
                                                    z7 = true;
                                                } else {
                                                    z7 = false;
                                                }
                                                if (z7) {
                                                    String str13 = gVar2.f18530h;
                                                    str13.getClass();
                                                    bArrD2 = k.d(str13);
                                                } else {
                                                    bArrD2 = null;
                                                }
                                                boolean z1111 = z7;
                                                com.google.android.exoplayer2.upstream.m mVar12 = new com.google.android.exoplayer2.upstream.m(com.google.android.exoplayer2.util.b.p(str3, gVar2.f18524a), gVar2.f18531i, gVar2.f18532j);
                                                if (bArr2 != null) {
                                                    bArrD2.getClass();
                                                    aVar = new a(aVar, bArr2, bArrD2);
                                                }
                                                z4 = z1111;
                                                jVar = aVar;
                                                mVar = mVar12;
                                            } else {
                                                mVar = null;
                                                jVar = null;
                                                z4 = false;
                                            }
                                            long j1117 = j12 + j6;
                                            long j1118 = j1117 + hVar2.f18525c;
                                            i5 = jVarA.f18544j + hVar2.f18526d;
                                            if (kVar3 != null) {
                                                mVar2 = kVar3.q;
                                                if (mVar != mVar2) {
                                                    z5 = true;
                                                } else {
                                                    z5 = true;
                                                }
                                                if (uri.equals(kVar3.f18467m)) {
                                                    z6 = false;
                                                } else {
                                                    z6 = false;
                                                }
                                                bVar = kVar3.y;
                                                aVar3 = kVar3.z;
                                                if (z5) {
                                                    bVar3 = null;
                                                } else {
                                                    bVar3 = null;
                                                }
                                                bVar2 = bVar3;
                                            } else {
                                                bVar = new com.google.android.exoplayer2.metadata.id3.b(null);
                                                aVar3 = new com.bumptech.glide.util.a(10);
                                                bVar2 = null;
                                            }
                                            com.google.android.exoplayer2.metadata.id3.b bVar8 = bVar;
                                            com.bumptech.glide.util.a aVar8 = aVar3;
                                            long j1119 = hVar.b;
                                            int i17 = hVar.f18450c;
                                            boolean z1112 = !z;
                                            boolean z1113 = hVar2.f18533k;
                                            sparseArray = (SparseArray) dVar7.f18442a;
                                            wVar = (com.google.android.exoplayer2.util.w) sparseArray.get(i5);
                                            if (wVar == null) {
                                                wVar = new com.google.android.exoplayer2.util.w(9223372036854775806L);
                                                sparseArray.put(i5, wVar);
                                            }
                                            u1Var2 = u1Var2;
                                            u1Var2.f1238c = new k(jVar6, aVar2, mVar11, o0Var5, z3, jVar, mVar, z4, uri, list7, iS5, objH5, j1117, j1118, j1119, i17, z1112, i5, z1113, z1110, wVar, hVar2.f18528f, bVar2, bVar8, aVar8, z2, xVar5);
                                        } else {
                                            j6 = j4;
                                        }
                                        z2 = true;
                                        if (z2) {
                                        }
                                        j jVar7 = iVar.f18452a;
                                        aVar = iVar.b;
                                        o0 o0Var6 = iVar.f18456f[i3];
                                        List list8 = iVar.f18459i;
                                        int iS6 = iVar.q.s();
                                        Object objH6 = iVar.q.h();
                                        boolean z1114 = iVar.f18462l;
                                        d dVar8 = iVar.f18454d;
                                        if (uriP2 == null) {
                                            dVar2.getClass();
                                            dVar = dVar2;
                                            bArr = null;
                                        } else {
                                            dVar = dVar2;
                                            bArr = (byte[]) ((LinkedHashMap) dVar.f18442a).get(uriP2);
                                        }
                                        if (uriP == null) {
                                            bArr2 = null;
                                        } else {
                                            bArr2 = (byte[]) ((LinkedHashMap) dVar.f18442a).get(uriP);
                                        }
                                        com.google.android.exoplayer2.analytics.x xVar6 = iVar.f18461k;
                                        AtomicInteger atomicInteger8 = k.L;
                                        Map map6 = Collections.EMPTY_MAP;
                                        Uri uriP8 = com.google.android.exoplayer2.util.b.p(str3, hVar2.f18524a);
                                        long j11110 = hVar2.f18531i;
                                        long j11111 = hVar2.f18532j;
                                        if (z) {
                                            i4 = 8;
                                        } else {
                                            i4 = 0;
                                        }
                                        com.google.android.exoplayer2.util.c.k(uriP8, "The uri must be set.");
                                        com.google.android.exoplayer2.upstream.m mVar13 = new com.google.android.exoplayer2.upstream.m(uriP8, 0L, 1, null, map6, j11110, j11111, null, i4);
                                        if (bArr != null) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (z3) {
                                            String str14 = hVar2.f18530h;
                                            str14.getClass();
                                            bArrD = k.d(str14);
                                        } else {
                                            bArrD = null;
                                        }
                                        if (bArr != null) {
                                            bArrD.getClass();
                                            aVar2 = new a(aVar, bArr, bArrD);
                                        } else {
                                            aVar2 = aVar;
                                        }
                                        gVar2 = hVar2.b;
                                        if (gVar2 != null) {
                                            if (bArr2 != null) {
                                                z7 = true;
                                            } else {
                                                z7 = false;
                                            }
                                            if (z7) {
                                                String str15 = gVar2.f18530h;
                                                str15.getClass();
                                                bArrD2 = k.d(str15);
                                            } else {
                                                bArrD2 = null;
                                            }
                                            boolean z1115 = z7;
                                            com.google.android.exoplayer2.upstream.m mVar14 = new com.google.android.exoplayer2.upstream.m(com.google.android.exoplayer2.util.b.p(str3, gVar2.f18524a), gVar2.f18531i, gVar2.f18532j);
                                            if (bArr2 != null) {
                                                bArrD2.getClass();
                                                aVar = new a(aVar, bArr2, bArrD2);
                                            }
                                            z4 = z1115;
                                            jVar = aVar;
                                            mVar = mVar14;
                                        } else {
                                            mVar = null;
                                            jVar = null;
                                            z4 = false;
                                        }
                                        long j11112 = j12 + j6;
                                        long j11113 = j11112 + hVar2.f18525c;
                                        i5 = jVarA.f18544j + hVar2.f18526d;
                                        if (kVar3 != null) {
                                            mVar2 = kVar3.q;
                                            if (mVar != mVar2) {
                                                z5 = true;
                                            } else {
                                                z5 = true;
                                            }
                                            if (uri.equals(kVar3.f18467m)) {
                                                z6 = false;
                                            } else {
                                                z6 = false;
                                            }
                                            bVar = kVar3.y;
                                            aVar3 = kVar3.z;
                                            if (z5) {
                                                bVar3 = null;
                                            } else {
                                                bVar3 = null;
                                            }
                                            bVar2 = bVar3;
                                        } else {
                                            bVar = new com.google.android.exoplayer2.metadata.id3.b(null);
                                            aVar3 = new com.bumptech.glide.util.a(10);
                                            bVar2 = null;
                                        }
                                        com.google.android.exoplayer2.metadata.id3.b bVar9 = bVar;
                                        com.bumptech.glide.util.a aVar9 = aVar3;
                                        long j11114 = hVar.b;
                                        int i18 = hVar.f18450c;
                                        boolean z1116 = !z;
                                        boolean z1117 = hVar2.f18533k;
                                        sparseArray = (SparseArray) dVar8.f18442a;
                                        wVar = (com.google.android.exoplayer2.util.w) sparseArray.get(i5);
                                        if (wVar == null) {
                                            wVar = new com.google.android.exoplayer2.util.w(9223372036854775806L);
                                            sparseArray.put(i5, wVar);
                                        }
                                        u1Var2 = u1Var2;
                                        u1Var2.f1238c = new k(jVar7, aVar2, mVar13, o0Var6, z3, jVar, mVar, z4, uri, list8, iS6, objH6, j11112, j11113, j11114, i18, z1116, i5, z1117, z1114, wVar, hVar2.f18528f, bVar2, bVar9, aVar9, z2, xVar6);
                                    }
                                    j6 = j4;
                                    z2 = false;
                                    if (z2) {
                                    }
                                    j jVar8 = iVar.f18452a;
                                    aVar = iVar.b;
                                    o0 o0Var7 = iVar.f18456f[i3];
                                    List list9 = iVar.f18459i;
                                    int iS7 = iVar.q.s();
                                    Object objH7 = iVar.q.h();
                                    boolean z1118 = iVar.f18462l;
                                    d dVar9 = iVar.f18454d;
                                    if (uriP2 == null) {
                                        dVar2.getClass();
                                        dVar = dVar2;
                                        bArr = null;
                                    } else {
                                        dVar = dVar2;
                                        bArr = (byte[]) ((LinkedHashMap) dVar.f18442a).get(uriP2);
                                    }
                                    if (uriP == null) {
                                        bArr2 = null;
                                    } else {
                                        bArr2 = (byte[]) ((LinkedHashMap) dVar.f18442a).get(uriP);
                                    }
                                    com.google.android.exoplayer2.analytics.x xVar7 = iVar.f18461k;
                                    AtomicInteger atomicInteger9 = k.L;
                                    Map map7 = Collections.EMPTY_MAP;
                                    Uri uriP9 = com.google.android.exoplayer2.util.b.p(str3, hVar2.f18524a);
                                    long j11115 = hVar2.f18531i;
                                    long j11116 = hVar2.f18532j;
                                    if (z) {
                                        i4 = 8;
                                    } else {
                                        i4 = 0;
                                    }
                                    com.google.android.exoplayer2.util.c.k(uriP9, "The uri must be set.");
                                    com.google.android.exoplayer2.upstream.m mVar15 = new com.google.android.exoplayer2.upstream.m(uriP9, 0L, 1, null, map7, j11115, j11116, null, i4);
                                    if (bArr != null) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (z3) {
                                        String str16 = hVar2.f18530h;
                                        str16.getClass();
                                        bArrD = k.d(str16);
                                    } else {
                                        bArrD = null;
                                    }
                                    if (bArr != null) {
                                        bArrD.getClass();
                                        aVar2 = new a(aVar, bArr, bArrD);
                                    } else {
                                        aVar2 = aVar;
                                    }
                                    gVar2 = hVar2.b;
                                    if (gVar2 != null) {
                                        if (bArr2 != null) {
                                            z7 = true;
                                        } else {
                                            z7 = false;
                                        }
                                        if (z7) {
                                            String str17 = gVar2.f18530h;
                                            str17.getClass();
                                            bArrD2 = k.d(str17);
                                        } else {
                                            bArrD2 = null;
                                        }
                                        boolean z1119 = z7;
                                        com.google.android.exoplayer2.upstream.m mVar16 = new com.google.android.exoplayer2.upstream.m(com.google.android.exoplayer2.util.b.p(str3, gVar2.f18524a), gVar2.f18531i, gVar2.f18532j);
                                        if (bArr2 != null) {
                                            bArrD2.getClass();
                                            aVar = new a(aVar, bArr2, bArrD2);
                                        }
                                        z4 = z1119;
                                        jVar = aVar;
                                        mVar = mVar16;
                                    } else {
                                        mVar = null;
                                        jVar = null;
                                        z4 = false;
                                    }
                                    long j11117 = j12 + j6;
                                    long j11118 = j11117 + hVar2.f18525c;
                                    i5 = jVarA.f18544j + hVar2.f18526d;
                                    if (kVar3 != null) {
                                        mVar2 = kVar3.q;
                                        if (mVar != mVar2) {
                                            z5 = true;
                                        } else {
                                            z5 = true;
                                        }
                                        if (uri.equals(kVar3.f18467m)) {
                                            z6 = false;
                                        } else {
                                            z6 = false;
                                        }
                                        bVar = kVar3.y;
                                        aVar3 = kVar3.z;
                                        if (z5) {
                                            bVar3 = null;
                                        } else {
                                            bVar3 = null;
                                        }
                                        bVar2 = bVar3;
                                    } else {
                                        bVar = new com.google.android.exoplayer2.metadata.id3.b(null);
                                        aVar3 = new com.bumptech.glide.util.a(10);
                                        bVar2 = null;
                                    }
                                    com.google.android.exoplayer2.metadata.id3.b bVar10 = bVar;
                                    com.bumptech.glide.util.a aVar10 = aVar3;
                                    long j11119 = hVar.b;
                                    int i19 = hVar.f18450c;
                                    boolean z11110 = !z;
                                    boolean z11111 = hVar2.f18533k;
                                    sparseArray = (SparseArray) dVar9.f18442a;
                                    wVar = (com.google.android.exoplayer2.util.w) sparseArray.get(i5);
                                    if (wVar == null) {
                                        wVar = new com.google.android.exoplayer2.util.w(9223372036854775806L);
                                        sparseArray.put(i5, wVar);
                                    }
                                    u1Var2 = u1Var2;
                                    u1Var2.f1238c = new k(jVar8, aVar2, mVar15, o0Var7, z3, jVar, mVar, z4, uri, list9, iS7, objH7, j11117, j11118, j11119, i19, z11110, i5, z11111, z1118, wVar, hVar2.f18528f, bVar2, bVar10, aVar10, z2, xVar7);
                                }
                            }
                        }
                        z8 = u1Var2.b;
                        eVar = (com.google.android.exoplayer2.source.chunk.e) u1Var2.f1238c;
                        uri2 = (Uri) u1Var2.f1239d;
                        if (z8) {
                            this.Q = -9223372036854775807L;
                            this.T = true;
                            return true;
                        }
                        if (eVar == null) {
                            if (uri2 != null) {
                                return false;
                            }
                            com.google.android.exoplayer2.source.hls.playlist.b bVar11 = (com.google.android.exoplayer2.source.hls.playlist.b) this.f18580c.b.f18508d.get(uri2);
                            bVar11.c(bVar11.f18496a);
                            return false;
                        }
                        if (eVar instanceof k) {
                            kVar = (k) eVar;
                            this.X = kVar;
                            this.F = kVar.f18211d;
                            this.Q = -9223372036854775807L;
                            this.n.add(kVar);
                            int i20 = ImmutableList.b;
                            objArrCopyOf = new Object[4];
                            qVarArr = this.v;
                            length = qVarArr.length;
                            i6 = 0;
                            i7 = 0;
                            while (i7 < length) {
                                q qVar2 = qVarArr[i7];
                                Integer numValueOf = Integer.valueOf(qVar2.q + qVar2.p);
                                i9 = i6 + 1;
                                if (objArrCopyOf.length < i9) {
                                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, v.l(objArrCopyOf.length, i9));
                                }
                                objArrCopyOf[i6] = numValueOf;
                                i7++;
                                i6 = i9;
                            }
                            ImmutableList immutableListI = ImmutableList.i(i6, objArrCopyOf);
                            kVar.D = this;
                            kVar.I = immutableListI;
                            for (q qVar3 : this.v) {
                                qVar3.getClass();
                                qVar3.C = kVar.f18465k;
                                if (kVar.n) {
                                    qVar3.G = true;
                                }
                            }
                        }
                        this.u = eVar;
                        h0Var.f(eVar, this, this.f18586i.c(eVar.f18210c));
                        this.f18588k.p(new u(eVar.b), eVar.f18210c, this.b, eVar.f18211d, eVar.f18212e, eVar.f18213f, eVar.f18214g, eVar.f18215h);
                        return true;
                    }
                    iVar.n = new BehindLiveWindowException();
                } else {
                    u1Var2 = u1Var;
                    u1Var2.f1239d = uri3;
                    iVar2.s &= uri3.equals(iVar2.o);
                    iVar2.o = uri3;
                }
                z8 = u1Var2.b;
                eVar = (com.google.android.exoplayer2.source.chunk.e) u1Var2.f1238c;
                uri2 = (Uri) u1Var2.f1239d;
                if (z8) {
                    this.Q = -9223372036854775807L;
                    this.T = true;
                    return true;
                }
                if (eVar == null) {
                    if (uri2 != null) {
                        return false;
                    }
                    com.google.android.exoplayer2.source.hls.playlist.b bVar12 = (com.google.android.exoplayer2.source.hls.playlist.b) this.f18580c.b.f18508d.get(uri2);
                    bVar12.c(bVar12.f18496a);
                    return false;
                }
                if (eVar instanceof k) {
                    kVar = (k) eVar;
                    this.X = kVar;
                    this.F = kVar.f18211d;
                    this.Q = -9223372036854775807L;
                    this.n.add(kVar);
                    int i21 = ImmutableList.b;
                    objArrCopyOf = new Object[4];
                    qVarArr = this.v;
                    length = qVarArr.length;
                    i6 = 0;
                    i7 = 0;
                    while (i7 < length) {
                        q qVar4 = qVarArr[i7];
                        Integer numValueOf2 = Integer.valueOf(qVar4.q + qVar4.p);
                        i9 = i6 + 1;
                        if (objArrCopyOf.length < i9) {
                            objArrCopyOf = Arrays.copyOf(objArrCopyOf, v.l(objArrCopyOf.length, i9));
                        }
                        objArrCopyOf[i6] = numValueOf2;
                        i7++;
                        i6 = i9;
                    }
                    ImmutableList immutableListI2 = ImmutableList.i(i6, objArrCopyOf);
                    kVar.D = this;
                    kVar.I = immutableListI2;
                    while (i8 < r4) {
                        qVar3.getClass();
                        qVar3.C = kVar.f18465k;
                        if (kVar.n) {
                            qVar3.G = true;
                        }
                    }
                }
                this.u = eVar;
                h0Var.f(eVar, this, this.f18586i.c(eVar.f18210c));
                this.f18588k.p(new u(eVar.b), eVar.f18210c, this.b, eVar.f18211d, eVar.f18212e, eVar.f18213f, eVar.f18214g, eVar.f18215h);
                return true;
            }
        }
        return false;
    }

    public final m1 q(l1[] l1VarArr) {
        for (int i2 = 0; i2 < l1VarArr.length; i2++) {
            l1 l1Var = l1VarArr[i2];
            o0[] o0VarArr = new o0[l1Var.f18629a];
            for (int i3 = 0; i3 < l1Var.f18629a; i3++) {
                o0 o0Var = l1Var.f18630c[i3];
                int iA = this.f18584g.a(o0Var);
                n0 n0VarA = o0Var.a();
                n0VarA.D = iA;
                o0VarArr[i3] = new o0(n0VarA);
            }
            l1VarArr[i2] = new l1(l1Var.b, o0VarArr);
        }
        return new m1(l1VarArr);
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final long s() {
        if (this.T) {
            return Long.MIN_VALUE;
        }
        if (C()) {
            return this.Q;
        }
        long jMax = this.P;
        k kVarA = A();
        if (!kVarA.H) {
            ArrayList arrayList = this.n;
            kVarA = arrayList.size() > 1 ? (k) androidx.camera.camera2.internal.l.g(2, arrayList) : null;
        }
        if (kVarA != null) {
            jMax = Math.max(jMax, kVarA.f18215h);
        }
        if (this.C) {
            for (q qVar : this.v) {
                jMax = Math.max(jMax, qVar.m());
            }
        }
        return jMax;
    }

    @Override // com.google.android.exoplayer2.upstream.d0
    public final com.caverock.androidsvg.n t(f0 f0Var, long j2, long j3, IOException iOException, int i2) {
        boolean zB;
        com.caverock.androidsvg.n nVar;
        int i3;
        com.google.android.exoplayer2.source.chunk.e eVar = (com.google.android.exoplayer2.source.chunk.e) f0Var;
        boolean z = eVar instanceof k;
        if (z && !((k) eVar).K && (iOException instanceof HttpDataSource$InvalidResponseCodeException) && ((i3 = ((HttpDataSource$InvalidResponseCodeException) iOException).b) == 410 || i3 == 404)) {
            return h0.f19583d;
        }
        long j4 = eVar.f18216i.b;
        com.google.android.exoplayer2.upstream.o0 o0Var = eVar.f18216i;
        u uVar = new u(o0Var.f19637c, o0Var.f19638d, j3);
        x.O(eVar.f18214g);
        x.O(eVar.f18215h);
        k0 k0Var = new k0(iOException, i2, 7);
        i iVar = this.f18581d;
        c0 c0VarR = in.swiggy.android.nux.loginlimit.h.r(iVar.q);
        this.f18586i.getClass();
        com.caverock.androidsvg.n nVarB = w.b(c0VarR, k0Var);
        if (nVarB == null || nVarB.f15795a != 2) {
            zB = false;
        } else {
            long j5 = nVarB.b;
            com.google.android.exoplayer2.trackselection.p pVar = iVar.q;
            zB = pVar.b(pVar.j(iVar.f18458h.a(eVar.f18211d)), j5);
        }
        if (zB) {
            if (z && j4 == 0) {
                ArrayList arrayList = this.n;
                com.google.android.exoplayer2.util.c.i(((k) arrayList.remove(arrayList.size() - 1)) == eVar);
                if (arrayList.isEmpty()) {
                    this.Q = this.P;
                } else {
                    ((k) s1.d(arrayList)).J = true;
                }
            }
            nVar = h0.f19584e;
        } else {
            long jD = w.d(k0Var);
            nVar = jD != -9223372036854775807L ? new com.caverock.androidsvg.n(jD, 0, false) : h0.f19585f;
        }
        com.caverock.androidsvg.n nVar2 = nVar;
        boolean zA = nVar2.a();
        this.f18588k.m(uVar, eVar.f18210c, this.b, eVar.f18211d, eVar.f18212e, eVar.f18213f, eVar.f18214g, eVar.f18215h, iOException, !zA);
        if (!zA) {
            this.u = null;
        }
        if (zB) {
            if (!this.D) {
                p(this.P);
                return nVar2;
            }
            this.f18580c.j(this);
        }
        return nVar2;
    }

    @Override // com.google.android.exoplayer2.extractor.l
    public final void v(com.google.android.exoplayer2.extractor.s sVar) {
    }

    @Override // com.google.android.exoplayer2.source.g1
    public final void w(long j2) {
        h0 h0Var = this.f18587j;
        if (h0Var.c() || C()) {
            return;
        }
        boolean zD = h0Var.d();
        i iVar = this.f18581d;
        List list = this.o;
        if (zD) {
            this.u.getClass();
            if (iVar.n != null ? false : iVar.q.d(j2, this.u, list)) {
                h0Var.b();
                return;
            }
            return;
        }
        int size = list.size();
        while (size > 0 && iVar.b((k) list.get(size - 1)) == 2) {
            size--;
        }
        if (size < list.size()) {
            z(size);
        }
        int size2 = (iVar.n != null || iVar.q.length() < 2) ? list.size() : iVar.q.n(j2, list);
        if (size2 < this.n.size()) {
            z(size2);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.l
    public final void x() {
        this.U = true;
        this.r.post(this.q);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [com.google.android.exoplayer2.source.hls.q[]] */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.android.exoplayer2.source.hls.q[]] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [com.google.android.exoplayer2.extractor.v] */
    /* JADX WARN: Type inference failed for: r5v4, types: [com.google.android.exoplayer2.source.d1, com.google.android.exoplayer2.source.hls.q] */
    /* JADX WARN: Type inference failed for: r5v6, types: [com.google.android.exoplayer2.extractor.i] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // com.google.android.exoplayer2.extractor.l
    public final com.google.android.exoplayer2.extractor.v y(int i2, int i3) {
        Integer numValueOf = Integer.valueOf(i3);
        Set set = Y;
        boolean zContains = set.contains(numValueOf);
        HashSet hashSet = this.x;
        SparseIntArray sparseIntArray = this.y;
        ?? qVar = 0;
        qVar = 0;
        if (zContains) {
            com.google.android.exoplayer2.util.c.e(set.contains(Integer.valueOf(i3)));
            int i4 = sparseIntArray.get(i3, -1);
            if (i4 != -1) {
                if (hashSet.add(Integer.valueOf(i3))) {
                    this.w[i4] = i2;
                }
                qVar = this.w[i4] == i2 ? this.v[i4] : n(i2, i3);
            }
        } else {
            int i5 = 0;
            while (true) {
                ?? r1 = this.v;
                if (i5 >= r1.length) {
                    break;
                }
                if (this.w[i5] == i2) {
                    qVar = r1[i5];
                    break;
                }
                i5++;
            }
        }
        if (qVar == 0) {
            if (this.U) {
                return n(i2, i3);
            }
            int length = this.v.length;
            boolean z = i3 == 1 || i3 == 2;
            qVar = new q(this.f18582e, this.f18584g, this.f18585h, this.t);
            qVar.t = this.P;
            if (z) {
                qVar.I = this.W;
                qVar.z = true;
            }
            long j2 = this.V;
            if (qVar.F != j2) {
                qVar.F = j2;
                qVar.z = true;
            }
            k kVar = this.X;
            if (kVar != null) {
                qVar.C = kVar.f18465k;
            }
            qVar.f18246f = this;
            int i6 = length + 1;
            int[] iArrCopyOf = Arrays.copyOf(this.w, i6);
            this.w = iArrCopyOf;
            iArrCopyOf[length] = i2;
            q[] qVarArr = this.v;
            int i7 = x.f19759a;
            ?? CopyOf = Arrays.copyOf(qVarArr, qVarArr.length + 1);
            CopyOf[qVarArr.length] = qVar;
            this.v = (q[]) CopyOf;
            boolean[] zArrCopyOf = Arrays.copyOf(this.O, i6);
            this.O = zArrCopyOf;
            zArrCopyOf[length] = z;
            this.M |= z;
            hashSet.add(Integer.valueOf(i3));
            sparseIntArray.append(i3, length);
            if (B(i3) > B(this.A)) {
                this.B = length;
                this.A = i3;
            }
            this.N = Arrays.copyOf(this.N, i6);
        }
        if (i3 != 5) {
            return qVar;
        }
        if (this.z == null) {
            this.z = new p(qVar, this.f18589l);
        }
        return this.z;
    }

    public final void z(int i2) {
        ArrayList arrayList;
        com.google.android.exoplayer2.util.c.i(!this.f18587j.d());
        int i3 = i2;
        loop0: while (true) {
            arrayList = this.n;
            if (i3 >= arrayList.size()) {
                i3 = -1;
                break;
            }
            int i4 = i3;
            while (true) {
                if (i4 >= arrayList.size()) {
                    k kVar = (k) arrayList.get(i3);
                    int i5 = 0;
                    while (true) {
                        if (i5 >= this.v.length) {
                            break loop0;
                        }
                        if (this.v[i5].o() > kVar.e(i5)) {
                            break;
                        } else {
                            i5++;
                        }
                    }
                } else if (((k) arrayList.get(i4)).n) {
                    break;
                } else {
                    i4++;
                }
            }
            i3++;
        }
        if (i3 == -1) {
            return;
        }
        long j2 = A().f18215h;
        k kVar2 = (k) arrayList.get(i3);
        x.I(arrayList, i3, arrayList.size());
        for (int i6 = 0; i6 < this.v.length; i6++) {
            this.v[i6].j(kVar2.e(i6));
        }
        if (arrayList.isEmpty()) {
            this.Q = this.P;
        } else {
            ((k) s1.d(arrayList)).J = true;
        }
        this.T = false;
        int i7 = this.A;
        long j3 = kVar2.f18214g;
        com.android.volley.toolbox.d dVar = this.f18588k;
        dVar.z(new com.google.android.exoplayer2.source.c0(1, i7, null, 3, null, dVar.a(j3), dVar.a(j2)));
    }
}
