package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import android.os.Handler;
import com.google.common.collect.ImmutableMap;
import java.io.Closeable;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements Runnable, Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f18753a = com.google.android.exoplayer2.util.x.l(null);
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m f18754c;

    public l(m mVar) {
        this.f18754c = mVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.b = false;
        this.f18753a.removeCallbacks(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        m mVar = this.f18754c;
        androidx.compose.foundation.lazy.staggeredgrid.j jVar = mVar.f18760g;
        Uri uri = mVar.f18761h;
        String str = mVar.f18764k;
        jVar.getClass();
        jVar.K(jVar.x(4, str, ImmutableMap.k(), uri));
        this.f18753a.postDelayed(this, 30000L);
    }
}
