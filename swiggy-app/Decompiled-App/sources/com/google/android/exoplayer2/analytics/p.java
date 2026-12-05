package com.google.android.exoplayer2.analytics;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class p implements com.google.android.exoplayer2.util.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16902a = 0;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f16903c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f16904d;

    public /* synthetic */ p(a aVar, int i2, long j2) {
        this.b = aVar;
        this.f16904d = i2;
        this.f16903c = j2;
    }

    @Override // com.google.android.exoplayer2.util.h
    public final void invoke(Object obj) {
        int i2 = this.f16902a;
        int i3 = this.f16904d;
        long j2 = this.f16903c;
        a aVar = this.b;
        c cVar = (c) obj;
        switch (i2) {
            case 0:
                cVar.onDroppedVideoFrames(aVar, i3, j2);
                break;
            default:
                cVar.onVideoFrameProcessingOffset(aVar, j2, i3);
                break;
        }
    }

    public /* synthetic */ p(a aVar, long j2, int i2) {
        this.b = aVar;
        this.f16903c = j2;
        this.f16904d = i2;
    }
}
