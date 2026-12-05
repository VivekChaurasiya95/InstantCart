package com.google.android.exoplayer2.analytics;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e implements com.google.android.exoplayer2.util.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16874a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f16875c;

    public /* synthetic */ e(a aVar, int i2, boolean z) {
        this.f16874a = i2;
        this.b = aVar;
        this.f16875c = z;
    }

    @Override // com.google.android.exoplayer2.util.h
    public final void invoke(Object obj) {
        int i2 = this.f16874a;
        boolean z = this.f16875c;
        a aVar = this.b;
        c cVar = (c) obj;
        switch (i2) {
            case 0:
                cVar.onShuffleModeChanged(aVar, z);
                break;
            case 1:
                cVar.onSkipSilenceEnabledChanged(aVar, z);
                break;
            case 2:
                cVar.onLoadingChanged(aVar, z);
                cVar.onIsLoadingChanged(aVar, z);
                break;
            default:
                cVar.onIsPlayingChanged(aVar, z);
                break;
        }
    }
}
