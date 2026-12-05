package com.google.android.exoplayer2.analytics;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements com.google.android.exoplayer2.util.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16883a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f16884c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f16885d;

    public /* synthetic */ h(a aVar, int i2, boolean z) {
        this.f16883a = 2;
        this.b = aVar;
        this.f16885d = i2;
        this.f16884c = z;
    }

    @Override // com.google.android.exoplayer2.util.h
    public final void invoke(Object obj) {
        int i2 = this.f16883a;
        boolean z = this.f16884c;
        int i3 = this.f16885d;
        a aVar = this.b;
        c cVar = (c) obj;
        switch (i2) {
            case 0:
                cVar.onPlayerStateChanged(aVar, z, i3);
                break;
            case 1:
                cVar.onPlayWhenReadyChanged(aVar, z, i3);
                break;
            default:
                cVar.onDeviceVolumeChanged(aVar, i3, z);
                break;
        }
    }

    public /* synthetic */ h(a aVar, boolean z, int i2, int i3) {
        this.f16883a = i3;
        this.b = aVar;
        this.f16884c = z;
        this.f16885d = i2;
    }
}
