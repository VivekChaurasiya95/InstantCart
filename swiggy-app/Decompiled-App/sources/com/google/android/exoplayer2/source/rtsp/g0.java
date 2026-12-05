package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.UdpDataSource$UdpDataSourceException;
import com.google.android.exoplayer2.upstream.q0;
import java.net.DatagramSocket;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class g0 implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q0 f18737a = new q0(com.google.common.primitives.a.b(8000));
    public g0 b;

    @Override // com.google.android.exoplayer2.upstream.j
    public final void C(com.google.android.exoplayer2.upstream.q qVar) {
        this.f18737a.C(qVar);
    }

    @Override // com.google.android.exoplayer2.source.rtsp.e
    public final String a() {
        int iC = c();
        com.google.android.exoplayer2.util.c.i(iC != -1);
        int i2 = com.google.android.exoplayer2.util.x.f19759a;
        Locale locale = Locale.US;
        return defpackage.w.g(iC, iC + 1, "RTP/AVP;unicast;client_port=", "-");
    }

    @Override // com.google.android.exoplayer2.source.rtsp.e
    public final int c() {
        DatagramSocket datagramSocket = this.f18737a.f19662i;
        int localPort = datagramSocket == null ? -1 : datagramSocket.getLocalPort();
        if (localPort == -1) {
            return -1;
        }
        return localPort;
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final void close() {
        this.f18737a.close();
        g0 g0Var = this.b;
        if (g0Var != null) {
            g0Var.close();
        }
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final Uri getUri() {
        return this.f18737a.f19661h;
    }

    @Override // com.google.android.exoplayer2.source.rtsp.e
    public final e0 q() {
        return null;
    }

    @Override // com.google.android.exoplayer2.upstream.g
    public final int read(byte[] bArr, int i2, int i3) throws UdpDataSource$UdpDataSourceException {
        try {
            return this.f18737a.read(bArr, i2, i3);
        } catch (UdpDataSource$UdpDataSourceException e2) {
            if (e2.f19484a == 2002) {
                return -1;
            }
            throw e2;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.j
    public final long u(com.google.android.exoplayer2.upstream.m mVar) {
        this.f18737a.u(mVar);
        return -1L;
    }
}
