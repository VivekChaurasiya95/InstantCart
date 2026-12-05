package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.n0;
import com.google.android.exoplayer2.source.u;
import com.google.android.exoplayer2.upstream.DataSourceException;
import com.google.android.exoplayer2.upstream.HttpDataSource$CleartextNotPermittedException;
import com.google.android.exoplayer2.upstream.Loader$UnexpectedLoaderException;
import com.google.android.exoplayer2.upstream.d0;
import com.google.android.exoplayer2.upstream.f0;
import com.google.android.exoplayer2.upstream.h0;
import com.google.android.exoplayer2.upstream.k0;
import com.google.android.exoplayer2.upstream.o0;
import com.google.android.exoplayer2.upstream.w;
import com.google.android.exoplayer2.util.x;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements d0 {
    public static final com.google.android.exoplayer2.extractor.mp3.d o = new com.google.android.exoplayer2.extractor.mp3.d(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.exoplayer2.source.hls.d f18506a;
    public final p b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w f18507c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.android.volley.toolbox.d f18510f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public h0 f18511g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Handler f18512h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.google.android.exoplayer2.source.hls.m f18513i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public m f18514j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Uri f18515k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public j f18516l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f18517m;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CopyOnWriteArrayList f18509e = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f18508d = new HashMap();
    public long n = -9223372036854775807L;

    public c(com.google.android.exoplayer2.source.hls.d dVar, w wVar, p pVar) {
        this.f18506a = dVar;
        this.b = pVar;
        this.f18507c = wVar;
    }

    public final j a(boolean z, Uri uri) {
        HashMap map = this.f18508d;
        j jVar = ((b) map.get(uri)).f18498d;
        if (jVar != null && z && !uri.equals(this.f18515k)) {
            List list = this.f18514j.f18556e;
            for (int i2 = 0; i2 < list.size(); i2++) {
                if (uri.equals(((l) list.get(i2)).f18550a)) {
                    j jVar2 = this.f18516l;
                    if (jVar2 != null && jVar2.o) {
                        break;
                    }
                    this.f18515k = uri;
                    b bVar = (b) map.get(uri);
                    j jVar3 = bVar.f18498d;
                    if (jVar3 == null || !jVar3.o) {
                        bVar.c(b(uri));
                        return jVar;
                    }
                    this.f18516l = jVar3;
                    this.f18513i.w(jVar3);
                    return jVar;
                }
            }
        }
        return jVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Uri b(Uri uri) {
        f fVar;
        j jVar = this.f18516l;
        if (jVar == null || !jVar.v.f18537e || (fVar = (f) jVar.t.get(uri)) == null) {
            return uri;
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(fVar.b));
        int i2 = fVar.f18521c;
        if (i2 != -1) {
            builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(i2));
        }
        return builderBuildUpon.build();
    }

    public final boolean c(Uri uri) {
        int i2;
        b bVar = (b) this.f18508d.get(uri);
        if (bVar.f18498d == null) {
            return false;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jMax = Math.max(30000L, x.O(bVar.f18498d.u));
        j jVar = bVar.f18498d;
        return jVar.o || (i2 = jVar.f18538d) == 2 || i2 == 1 || bVar.f18499e + jMax > jElapsedRealtime;
    }

    @Override // com.google.android.exoplayer2.upstream.d0
    public final void j(f0 f0Var, long j2, long j3, boolean z) {
        k0 k0Var = (k0) f0Var;
        long j4 = k0Var.f19592a;
        o0 o0Var = k0Var.f19594d;
        u uVar = new u(o0Var.f19637c, o0Var.f19638d, j3);
        this.f18507c.getClass();
        this.f18510f.h(uVar, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override // com.google.android.exoplayer2.upstream.d0
    public final void m(f0 f0Var, long j2, long j3) {
        m mVar;
        k0 k0Var = (k0) f0Var;
        n nVar = (n) k0Var.f19596f;
        boolean z = nVar instanceof j;
        if (z) {
            String str = nVar.f18565a;
            m mVar2 = m.n;
            Uri uri = Uri.parse(str);
            n0 n0Var = new n0();
            n0Var.f18058a = "0";
            n0Var.f18066j = "application/x-mpegURL";
            List listSingletonList = Collections.singletonList(new l(uri, new com.google.android.exoplayer2.o0(n0Var), null, null, null, null));
            List list = Collections.EMPTY_LIST;
            mVar = new m("", list, listSingletonList, list, list, list, list, null, null, false, Collections.EMPTY_MAP, list);
        } else {
            mVar = (m) nVar;
        }
        this.f18514j = mVar;
        this.f18515k = ((l) mVar.f18556e.get(0)).f18550a;
        this.f18509e.add(new a(this));
        List list2 = mVar.f18555d;
        int size = list2.size();
        for (int i2 = 0; i2 < size; i2++) {
            Uri uri2 = (Uri) list2.get(i2);
            this.f18508d.put(uri2, new b(this, uri2));
        }
        o0 o0Var = k0Var.f19594d;
        u uVar = new u(o0Var.f19637c, o0Var.f19638d, j3);
        b bVar = (b) this.f18508d.get(this.f18515k);
        if (z) {
            bVar.d((j) nVar);
        } else {
            bVar.c(bVar.f18496a);
        }
        this.f18507c.getClass();
        this.f18510f.j(uVar, 4);
    }

    @Override // com.google.android.exoplayer2.upstream.d0
    public final com.caverock.androidsvg.n t(f0 f0Var, long j2, long j3, IOException iOException, int i2) {
        long jMin;
        k0 k0Var = (k0) f0Var;
        long j4 = k0Var.f19592a;
        o0 o0Var = k0Var.f19594d;
        u uVar = new u(o0Var.f19637c, o0Var.f19638d, j3);
        int i3 = k0Var.f19593c;
        this.f18507c.getClass();
        if (!(iOException instanceof ParserException) && !(iOException instanceof FileNotFoundException) && !(iOException instanceof HttpDataSource$CleartextNotPermittedException) && !(iOException instanceof Loader$UnexpectedLoaderException)) {
            Throwable cause = iOException;
            while (true) {
                if (cause == null) {
                    jMin = Math.min((i2 - 1) * 1000, 5000);
                    break;
                }
                if ((cause instanceof DataSourceException) && ((DataSourceException) cause).f19484a == 2008) {
                    jMin = -9223372036854775807L;
                    break;
                }
                cause = cause.getCause();
            }
        } else {
            jMin = -9223372036854775807L;
            break;
        }
        boolean z = jMin == -9223372036854775807L;
        this.f18510f.n(uVar, i3, iOException, z);
        return z ? h0.f19585f : new com.caverock.androidsvg.n(jMin, 0, false);
    }
}
