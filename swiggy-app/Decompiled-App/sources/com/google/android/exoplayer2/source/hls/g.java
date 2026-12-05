package com.google.android.exoplayer2.source.hls;

import android.os.SystemClock;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends com.google.android.exoplayer2.trackselection.c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f18448g;

    @Override // com.google.android.exoplayer2.trackselection.p
    public final int a() {
        return this.f18448g;
    }

    @Override // com.google.android.exoplayer2.trackselection.p
    public final Object h() {
        return null;
    }

    @Override // com.google.android.exoplayer2.trackselection.p
    public final void p(long j2, long j3, long j4, List list, com.google.android.exoplayer2.source.chunk.l[] lVarArr) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (c(this.f18448g, jElapsedRealtime)) {
            for (int i2 = this.b - 1; i2 >= 0; i2--) {
                if (!c(i2, jElapsedRealtime)) {
                    this.f18448g = i2;
                    return;
                }
            }
            kotlinx.io.a.z();
        }
    }

    @Override // com.google.android.exoplayer2.trackselection.p
    public final int s() {
        return 0;
    }
}
