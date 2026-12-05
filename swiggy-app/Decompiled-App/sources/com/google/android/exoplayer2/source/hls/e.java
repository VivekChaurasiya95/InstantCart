package com.google.android.exoplayer2.source.hls;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class e extends com.google.android.exoplayer2.source.chunk.e {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public byte[] f18443j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile boolean f18444k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public byte[] f18445l;

    @Override // com.google.android.exoplayer2.upstream.f0
    public final void A() {
        this.f18444k = true;
    }

    @Override // com.google.android.exoplayer2.upstream.f0
    public final void m() {
        try {
            this.f18216i.u(this.b);
            int i2 = 0;
            int i3 = 0;
            while (i2 != -1 && !this.f18444k) {
                byte[] bArr = this.f18443j;
                if (bArr.length < i3 + 16384) {
                    this.f18443j = Arrays.copyOf(bArr, bArr.length + 16384);
                }
                i2 = this.f18216i.read(this.f18443j, i3, 16384);
                if (i2 != -1) {
                    i3 += i2;
                }
            }
            if (!this.f18444k) {
                this.f18445l = Arrays.copyOf(this.f18443j, i3);
            }
        } finally {
            in.swiggy.android.dovoucher.di.a.g(this.f18216i);
        }
    }
}
