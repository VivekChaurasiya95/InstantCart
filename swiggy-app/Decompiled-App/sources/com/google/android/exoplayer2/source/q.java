package com.google.android.exoplayer2.source;

import android.content.Context;
import android.net.Uri;
import androidx.compose.foundation.lazy.layout.p1;
import com.google.android.exoplayer2.source.dash.DashMediaSource$Factory;
import com.google.android.exoplayer2.source.hls.HlsMediaSource$Factory;
import com.google.android.exoplayer2.source.rtsp.RtspMediaSource$Factory;
import com.google.android.exoplayer2.source.smoothstreaming.SsMediaSource$Factory;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class q implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.exoplayer2.upstream.r f18650a;
    public final androidx.camera.core.imagecapture.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f18651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f18652d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f18653e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f18654f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f18655g;

    public q(Context context, com.google.android.exoplayer2.extractor.h hVar) {
        com.google.android.exoplayer2.upstream.r rVar = new com.google.android.exoplayer2.upstream.r(context, new p1());
        this.f18650a = rVar;
        this.b = new androidx.camera.core.imagecapture.k(rVar, hVar);
        this.f18651c = -9223372036854775807L;
        this.f18652d = -9223372036854775807L;
        this.f18653e = -9223372036854775807L;
        this.f18654f = -3.4028235E38f;
        this.f18655g = -3.4028235E38f;
    }

    public static g0 b(Class cls, com.google.android.exoplayer2.upstream.r rVar) {
        try {
            return (g0) cls.getConstructor(com.google.android.exoplayer2.upstream.i.class).newInstance(rVar);
        } catch (Exception e2) {
            kotlinx.io.a.v(e2);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003b  */
    /* JADX WARN: Code duplicated, block: B:17:0x0043  */
    /* JADX WARN: Code duplicated, block: B:67:0x0108  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.exoplayer2.source.g0
    public final j0 a(com.google.android.exoplayer2.x0 x0Var) {
        int iZ;
        com.google.common.base.q mVar;
        com.google.common.base.q qVar;
        com.google.common.base.q mVar2;
        g0 g0Var;
        g0 g0Var2;
        com.google.android.exoplayer2.v0 v0Var;
        com.google.android.exoplayer2.x0 x0Var2 = x0Var;
        com.google.android.exoplayer2.v0 v0Var2 = x0Var2.b;
        com.google.android.exoplayer2.u0 u0Var = x0Var2.f19914c;
        v0Var2.getClass();
        com.google.android.exoplayer2.v0 v0Var3 = x0Var2.b;
        Uri uri = v0Var3.f19772a;
        Uri uri2 = v0Var3.f19772a;
        String scheme = uri.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        String str = v0Var3.b;
        int i2 = com.google.android.exoplayer2.util.x.f19759a;
        final int i3 = 2;
        int i4 = 4;
        final int i5 = 0;
        final int i6 = 1;
        if (str != null) {
            switch (str) {
                case "application/x-mpegURL":
                    iZ = 2;
                    break;
                case "application/vnd.ms-sstr+xml":
                    iZ = 1;
                    break;
                case "application/dash+xml":
                    iZ = 0;
                    break;
                case "application/x-rtsp":
                    iZ = 3;
                    break;
                default:
                    iZ = 4;
                    break;
            }
        } else {
            String scheme2 = uri2.getScheme();
            if (scheme2 == null || !com.google.common.base.n.c("rtsp", scheme2)) {
                String path = uri2.getPath();
                if (path == null) {
                    iZ = 4;
                } else {
                    iZ = com.google.android.exoplayer2.util.x.z(path);
                }
            } else {
                iZ = 3;
            }
        }
        final androidx.camera.core.imagecapture.k kVar = this.b;
        HashMap map = (HashMap) kVar.f1368f;
        g0 g0Var3 = (g0) map.get(Integer.valueOf(iZ));
        if (g0Var3 != null) {
            g0Var = g0Var3;
        } else {
            HashMap map2 = (HashMap) kVar.f1367e;
            if (map2.containsKey(Integer.valueOf(iZ))) {
                mVar = (com.google.common.base.q) map2.get(Integer.valueOf(iZ));
            } else {
                try {
                    if (iZ != 0) {
                        if (iZ != 1) {
                            if (iZ == 2) {
                                final Class clsAsSubclass = HlsMediaSource$Factory.class.asSubclass(g0.class);
                                mVar2 = new com.google.common.base.q() { // from class: com.google.android.exoplayer2.source.p
                                    @Override // java.util.function.Supplier
                                    public final Object get() {
                                        int i7 = i3;
                                        Class cls = clsAsSubclass;
                                        androidx.camera.core.imagecapture.k kVar2 = kVar;
                                        switch (i7) {
                                            case 0:
                                                break;
                                            case 1:
                                                break;
                                        }
                                        return q.b(cls, (com.google.android.exoplayer2.upstream.r) kVar2.f1365c);
                                    }
                                };
                            } else if (iZ != 3) {
                                mVar = iZ != 4 ? null : new com.google.android.exoplayer2.m(kVar, 5);
                            } else {
                                mVar2 = new com.google.android.exoplayer2.m(RtspMediaSource$Factory.class.asSubclass(g0.class), i4);
                            }
                            mVar = mVar2;
                        } else {
                            final Class clsAsSubclass2 = SsMediaSource$Factory.class.asSubclass(g0.class);
                            qVar = new com.google.common.base.q() { // from class: com.google.android.exoplayer2.source.p
                                @Override // java.util.function.Supplier
                                public final Object get() {
                                    int i7 = i6;
                                    Class cls = clsAsSubclass2;
                                    androidx.camera.core.imagecapture.k kVar2 = kVar;
                                    switch (i7) {
                                        case 0:
                                            break;
                                        case 1:
                                            break;
                                    }
                                    return q.b(cls, (com.google.android.exoplayer2.upstream.r) kVar2.f1365c);
                                }
                            };
                        }
                        map2.put(Integer.valueOf(iZ), mVar);
                        if (mVar != null) {
                            ((HashSet) kVar.b).add(Integer.valueOf(iZ));
                        }
                    } else {
                        final Class clsAsSubclass3 = DashMediaSource$Factory.class.asSubclass(g0.class);
                        qVar = new com.google.common.base.q() { // from class: com.google.android.exoplayer2.source.p
                            @Override // java.util.function.Supplier
                            public final Object get() {
                                int i7 = i5;
                                Class cls = clsAsSubclass3;
                                androidx.camera.core.imagecapture.k kVar2 = kVar;
                                switch (i7) {
                                    case 0:
                                        break;
                                    case 1:
                                        break;
                                }
                                return q.b(cls, (com.google.android.exoplayer2.upstream.r) kVar2.f1365c);
                            }
                        };
                    }
                    mVar = qVar;
                } catch (ClassNotFoundException unused) {
                }
                map2.put(Integer.valueOf(iZ), mVar);
                if (mVar != null) {
                    ((HashSet) kVar.b).add(Integer.valueOf(iZ));
                }
            }
            if (mVar == null) {
                g0Var = null;
            } else {
                g0Var3 = (g0) mVar.get();
                map.put(Integer.valueOf(iZ), g0Var3);
                g0Var = g0Var3;
            }
        }
        StringBuilder sb = new StringBuilder(68);
        sb.append("No suitable media source factory found for content type: ");
        sb.append(iZ);
        com.google.android.exoplayer2.util.c.k(g0Var, sb.toString());
        com.google.android.exoplayer2.t0 t0VarA = u0Var.a();
        if (u0Var.f19320a == -9223372036854775807L) {
            t0VarA.f18975a = this.f18651c;
        }
        if (u0Var.f19322d == -3.4028235E38f) {
            t0VarA.f18977d = this.f18654f;
        }
        if (u0Var.f19323e == -3.4028235E38f) {
            t0VarA.f18978e = this.f18655g;
        }
        if (u0Var.b == -9223372036854775807L) {
            t0VarA.b = this.f18652d;
        }
        if (u0Var.f19321c == -9223372036854775807L) {
            t0VarA.f18976c = this.f18653e;
        }
        com.google.android.exoplayer2.u0 u0VarA = t0VarA.a();
        if (u0VarA.equals(u0Var)) {
            g0Var2 = g0Var;
        } else {
            ImmutableMap.k();
            ImmutableList.m();
            List list = Collections.EMPTY_LIST;
            ImmutableList.m();
            com.google.android.exoplayer2.s0 s0Var = x0Var2.f19916e;
            com.google.android.exoplayer2.q0 q0Var = new com.google.android.exoplayer2.q0();
            q0Var.f18114a = s0Var.f18119a;
            q0Var.b = s0Var.b;
            q0Var.f18115c = s0Var.f18120c;
            q0Var.f18116d = s0Var.f18121d;
            q0Var.f18117e = s0Var.f18122e;
            String str2 = x0Var2.f19913a;
            com.google.android.exoplayer2.z0 z0Var = x0Var2.f19915d;
            u0Var.a();
            String str3 = v0Var3.f19774d;
            String str4 = v0Var3.b;
            List list2 = v0Var3.f19773c;
            ImmutableList immutableList = v0Var3.f19775e;
            Object obj = v0Var3.f19776f;
            ImmutableMap.k();
            ImmutableList.m();
            com.google.android.exoplayer2.t0 t0VarA2 = u0VarA.a();
            if (uri2 != null) {
                g0Var2 = g0Var;
                v0Var = new com.google.android.exoplayer2.v0(uri2, str4, null, list2, str3, immutableList, obj);
            } else {
                g0Var2 = g0Var;
                v0Var = null;
            }
            String str5 = str2 != null ? str2 : "";
            com.google.android.exoplayer2.s0 s0Var2 = new com.google.android.exoplayer2.s0(q0Var);
            com.google.android.exoplayer2.u0 u0VarA2 = t0VarA2.a();
            if (z0Var == null) {
                z0Var = com.google.android.exoplayer2.z0.H;
            }
            x0Var2 = new com.google.android.exoplayer2.x0(str5, s0Var2, v0Var, u0VarA2, z0Var);
        }
        com.google.android.exoplayer2.v0 v0Var4 = x0Var2.b;
        j0 j0VarA = g0Var2.a(x0Var2);
        ImmutableList immutableList2 = v0Var4.f19775e;
        if (!immutableList2.isEmpty()) {
            j0[] j0VarArr = new j0[immutableList2.size() + 1];
            j0VarArr[0] = j0VarA;
            if (immutableList2.size() > 0) {
                this.f18650a.getClass();
                com.google.android.exoplayer2.w0 w0Var = (com.google.android.exoplayer2.w0) immutableList2.get(0);
                new ArrayList(1);
                new HashSet(1);
                new com.android.volley.toolbox.d();
                new androidx.compose.foundation.lazy.staggeredgrid.j(3);
                ImmutableMap.k();
                ImmutableList.m();
                List list3 = Collections.EMPTY_LIST;
                ImmutableList.m();
                Uri uri3 = Uri.EMPTY;
                w0Var.getClass();
                throw null;
            }
            j0VarA = new s0(j0VarArr);
        }
        j0 j0Var = j0VarA;
        com.google.android.exoplayer2.s0 s0Var3 = x0Var2.f19916e;
        long j2 = s0Var3.f18119a;
        long j3 = s0Var3.b;
        return (j2 == 0 && j3 == Long.MIN_VALUE && !s0Var3.f18121d) ? j0Var : new e(j0Var, com.google.android.exoplayer2.util.x.D(j2), com.google.android.exoplayer2.util.x.D(j3), !s0Var3.f18122e, s0Var3.f18120c, s0Var3.f18121d);
    }
}
