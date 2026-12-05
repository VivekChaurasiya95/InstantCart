package com.google.android.exoplayer2.source.rtsp;

import com.google.android.exoplayer2.source.j0;
import com.google.android.exoplayer2.x0;
import javax.net.SocketFactory;

/* JADX INFO: loaded from: classes3.dex */
public final class RtspMediaSource$Factory implements com.google.android.exoplayer2.source.g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SocketFactory f18665a = SocketFactory.getDefault();

    @Override // com.google.android.exoplayer2.source.g0
    public final j0 a(x0 x0Var) {
        x0Var.b.getClass();
        return new s(x0Var, new com.moengage.core.internal.utils.a(28), this.f18665a);
    }
}
