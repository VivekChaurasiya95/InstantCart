package com.google.android.exoplayer2;

/* JADX INFO: loaded from: classes3.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.exoplayer2.upstream.n f17860a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f17861c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f17862d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f17863e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f17864f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f17865g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f17866h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f17867i;

    public j(com.google.android.exoplayer2.upstream.n nVar, int i2, int i3, int i4, int i5) {
        a(i4, 0, "bufferForPlaybackMs", "0");
        a(i5, 0, "bufferForPlaybackAfterRebufferMs", "0");
        a(i2, i4, "minBufferMs", "bufferForPlaybackMs");
        a(i2, i5, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        a(i3, i2, "maxBufferMs", "minBufferMs");
        a(0, 0, "backBufferDurationMs", "0");
        this.f17860a = nVar;
        this.b = com.google.android.exoplayer2.util.x.D(i2);
        this.f17861c = com.google.android.exoplayer2.util.x.D(i3);
        this.f17862d = com.google.android.exoplayer2.util.x.D(i4);
        this.f17863e = com.google.android.exoplayer2.util.x.D(i5);
        this.f17864f = -1;
        this.f17866h = 13107200;
        this.f17865g = com.google.android.exoplayer2.util.x.D(0L);
    }

    public static void a(int i2, int i3, String str, String str2) {
        boolean z = i2 >= i3;
        StringBuilder sb = new StringBuilder(str2.length() + str.length() + 21);
        sb.append(str);
        sb.append(" cannot be less than ");
        sb.append(str2);
        com.google.android.exoplayer2.util.c.f(z, sb.toString());
    }

    public final void b(boolean z) {
        int i2 = this.f17864f;
        if (i2 == -1) {
            i2 = 13107200;
        }
        this.f17866h = i2;
        this.f17867i = false;
        if (z) {
            com.google.android.exoplayer2.upstream.n nVar = this.f17860a;
            synchronized (nVar) {
                if (nVar.f19622a) {
                    nVar.a(0);
                }
            }
        }
    }
}
