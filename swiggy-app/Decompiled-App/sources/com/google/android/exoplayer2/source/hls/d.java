package com.google.android.exoplayer2.source.hls;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f18442a;

    public d(int i2) {
        switch (i2) {
            case 2:
                this.f18442a = new SparseArray();
                break;
            default:
                this.f18442a = new FullSegmentEncryptionKeyCache$1(5, 1.0f, false);
                break;
        }
    }

    public d(com.google.android.exoplayer2.upstream.i iVar) {
        this.f18442a = iVar;
    }
}
