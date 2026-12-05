package com.google.android.exoplayer2.extractor.jpeg;

import com.google.android.exoplayer2.text.f;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f17308a;
    public final ImmutableList b;

    public /* synthetic */ c(long j2, ImmutableList immutableList) {
        this.f17308a = j2;
        this.b = immutableList;
    }

    @Override // com.google.android.exoplayer2.text.f
    public int g(long j2) {
        return this.f17308a > j2 ? 0 : -1;
    }

    @Override // com.google.android.exoplayer2.text.f
    public List k(long j2) {
        return j2 >= this.f17308a ? this.b : ImmutableList.m();
    }

    @Override // com.google.android.exoplayer2.text.f
    public long o(int i2) {
        com.google.android.exoplayer2.util.c.e(i2 == 0);
        return this.f17308a;
    }

    @Override // com.google.android.exoplayer2.text.f
    public int w() {
        return 1;
    }
}
