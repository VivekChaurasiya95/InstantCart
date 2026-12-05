package com.google.android.exoplayer2.upstream;

import com.newrelic.agent.android.util.Streams;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19623c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f19624d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f19622a = true;
    public final int b = Streams.DEFAULT_BUFFER_SIZE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f19625e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a[] f19626f = new a[100];

    public final synchronized void a(int i2) {
        boolean z = i2 < this.f19623c;
        this.f19623c = i2;
        if (z) {
            b();
        }
    }

    public final synchronized void b() {
        int iMax = Math.max(0, com.google.android.exoplayer2.util.x.f(this.f19623c, this.b) - this.f19624d);
        int i2 = this.f19625e;
        if (iMax >= i2) {
            return;
        }
        Arrays.fill(this.f19626f, iMax, i2, (Object) null);
        this.f19625e = iMax;
    }
}
