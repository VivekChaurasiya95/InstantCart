package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import android.util.SparseArray;
import com.google.common.collect.ImmutableBiMap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.io.Closeable;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Locale;
import javax.net.SocketFactory;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f.b f18755a;
    public final f.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f18756c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final SocketFactory f18757d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayDeque f18758e = new ArrayDeque();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SparseArray f18759f = new SparseArray();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.compose.foundation.lazy.staggeredgrid.j f18760g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Uri f18761h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public w f18762i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.mndutils.n f18763j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f18764k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public l f18765l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public com.google.android.exoplayer2.util.r f18766m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public long r;

    public m(f.b bVar, f.b bVar2, String str, Uri uri, SocketFactory socketFactory) {
        this.f18755a = bVar;
        this.b = bVar2;
        this.f18756c = str;
        this.f18757d = socketFactory;
        androidx.compose.foundation.lazy.staggeredgrid.j jVar = new androidx.compose.foundation.lazy.staggeredgrid.j();
        jVar.f4174c = this;
        this.f18760g = jVar;
        this.f18761h = x.e(uri);
        this.f18762i = new w(new in.swiggy.android.mndutils.m(this));
        this.f18763j = x.c(uri);
        this.r = -9223372036854775807L;
        this.n = -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ImmutableList a(c0 c0Var, Uri uri) {
        ImmutableList immutableList = c0Var.b;
        Object[] objArrCopyOf = new Object[4];
        int i2 = 0;
        for (int i3 = 0; i3 < immutableList.size(); i3++) {
            c cVar = (c) immutableList.get(i3);
            String strG = com.google.common.base.n.g(cVar.f18698j.b);
            strG.getClass();
            switch (strG) {
                case "MPEG4-GENERIC":
                case "AC3":
                case "H264":
                    t tVar = new t(cVar, uri);
                    int i4 = i2 + 1;
                    if (objArrCopyOf.length < i4) {
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, in.swiggy.android.network.interceptors.v.l(objArrCopyOf.length, i4));
                    }
                    objArrCopyOf[i2] = tVar;
                    i2 = i4;
                    break;
            }
        }
        return ImmutableList.i(i2, objArrCopyOf);
    }

    public static void d(m mVar, RtspMediaSource$RtspPlaybackException rtspMediaSource$RtspPlaybackException) {
        if (mVar.o) {
            ((r) mVar.b.f27420a).f18787l = rtspMediaSource$RtspPlaybackException;
            return;
        }
        f.b bVar = mVar.f18755a;
        String message = rtspMediaSource$RtspPlaybackException.getMessage();
        int i2 = com.google.common.base.l.f22916a;
        if (message == null) {
            message = "";
        }
        bVar.E(message, rtspMediaSource$RtspPlaybackException);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        l lVar = this.f18765l;
        if (lVar != null) {
            lVar.close();
            this.f18765l = null;
            Uri uri = this.f18761h;
            String str = this.f18764k;
            str.getClass();
            androidx.compose.foundation.lazy.staggeredgrid.j jVar = this.f18760g;
            m mVar = (m) jVar.f4174c;
            int i2 = mVar.n;
            if (i2 != -1 && i2 != 0) {
                mVar.n = 0;
                jVar.K(jVar.x(12, str, ImmutableMap.k(), uri));
            }
        }
        this.f18762i.close();
    }

    public final void e() {
        p pVar = (p) this.f18758e.pollFirst();
        if (pVar == null) {
            ((r) this.b.f27420a).f18779d.r(0L);
            return;
        }
        Uri uri = pVar.b.b.b;
        com.google.android.exoplayer2.util.c.j(pVar.f18770c);
        String str = pVar.f18770c;
        String str2 = this.f18764k;
        androidx.compose.foundation.lazy.staggeredgrid.j jVar = this.f18760g;
        ((m) jVar.f4174c).n = 0;
        jVar.K(jVar.x(10, str2, ImmutableBiMap.o("Transport", str), uri));
    }

    public final Socket k(Uri uri) {
        com.google.android.exoplayer2.util.c.e(uri.getHost() != null);
        int port = uri.getPort() > 0 ? uri.getPort() : 554;
        String host = uri.getHost();
        host.getClass();
        return this.f18757d.createSocket(host, port);
    }

    public final void q(long j2) {
        if (this.n == 2 && !this.q) {
            Uri uri = this.f18761h;
            String str = this.f18764k;
            str.getClass();
            androidx.compose.foundation.lazy.staggeredgrid.j jVar = this.f18760g;
            m mVar = (m) jVar.f4174c;
            com.google.android.exoplayer2.util.c.i(mVar.n == 2);
            jVar.K(jVar.x(5, str, ImmutableMap.k(), uri));
            mVar.q = true;
        }
        this.r = j2;
    }

    public final void r(long j2) {
        Uri uri = this.f18761h;
        String str = this.f18764k;
        str.getClass();
        androidx.compose.foundation.lazy.staggeredgrid.j jVar = this.f18760g;
        int i2 = ((m) jVar.f4174c).n;
        boolean z = true;
        if (i2 != 1 && i2 != 2) {
            z = false;
        }
        com.google.android.exoplayer2.util.c.i(z);
        z zVar = z.f18831c;
        Object[] objArr = {Double.valueOf(j2 / 1000.0d)};
        int i3 = com.google.android.exoplayer2.util.x.f19759a;
        jVar.K(jVar.x(6, str, ImmutableBiMap.o("Range", String.format(Locale.US, "npt=%.3f-", objArr)), uri));
    }
}
