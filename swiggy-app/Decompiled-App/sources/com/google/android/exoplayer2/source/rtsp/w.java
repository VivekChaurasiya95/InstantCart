package com.google.android.exoplayer2.source.rtsp;

import com.google.android.exoplayer2.upstream.h0;
import com.google.common.collect.ImmutableList;
import java.io.Closeable;
import java.net.Socket;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class w implements Closeable {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Charset f18815g = com.google.common.base.i.f22913c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.mndutils.m f18816a;
    public final h0 b = new h0("ExoPlayer:RtspMessageChannel:ReceiverLoader");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f18817c = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public v f18818d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Socket f18819e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile boolean f18820f;

    public w(in.swiggy.android.mndutils.m mVar) {
        this.f18816a = mVar;
    }

    public final void a(Socket socket) {
        this.f18819e = socket;
        this.f18818d = new v(this, socket.getOutputStream());
        this.b.f(new u(this, socket.getInputStream()), new in.swiggy.android.discovery.sheets.a(this), 0);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f18820f) {
            return;
        }
        try {
            v vVar = this.f18818d;
            if (vVar != null) {
                vVar.close();
            }
            this.b.e(null);
            Socket socket = this.f18819e;
            if (socket != null) {
                socket.close();
            }
        } finally {
            this.f18820f = true;
        }
    }

    public final void d(ImmutableList immutableList) {
        com.google.android.exoplayer2.util.c.j(this.f18818d);
        v vVar = this.f18818d;
        vVar.getClass();
        vVar.f18814c.post(new androidx.camera.camera2.internal.compat.g(23, vVar, new com.google.common.base.k(x.f18827h, 0).e(immutableList).getBytes(f18815g), immutableList));
    }
}
