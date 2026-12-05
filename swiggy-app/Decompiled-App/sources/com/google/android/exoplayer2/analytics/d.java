package com.google.android.exoplayer2.analytics;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements com.google.android.exoplayer2.util.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16873a;
    public final /* synthetic */ a b;

    public /* synthetic */ d(a aVar, int i2) {
        this.f16873a = i2;
        this.b = aVar;
    }

    @Override // com.google.android.exoplayer2.util.h
    public final void invoke(Object obj) {
        int i2 = this.f16873a;
        a aVar = this.b;
        switch (i2) {
            case 0:
                ((c) obj).onAudioAttributesChanged(aVar, com.google.android.exoplayer2.audio.g.f16972g);
                break;
            case 1:
                ((c) obj).onSeekStarted(aVar);
                break;
            case 2:
                ((c) obj).onSeekProcessed(aVar);
                break;
            default:
                ((c) obj).onPlayerReleased(aVar);
                break;
        }
    }
}
