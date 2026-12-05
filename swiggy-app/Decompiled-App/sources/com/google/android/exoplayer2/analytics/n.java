package com.google.android.exoplayer2.analytics;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class n implements com.google.android.exoplayer2.util.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16898a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f16899c;

    public /* synthetic */ n(a aVar, int i2, int i3) {
        this.f16898a = i3;
        this.b = aVar;
        this.f16899c = i2;
    }

    @Override // com.google.android.exoplayer2.util.h
    public final void invoke(Object obj) {
        int i2 = this.f16898a;
        int i3 = this.f16899c;
        a aVar = this.b;
        c cVar = (c) obj;
        switch (i2) {
            case 0:
                cVar.onPlaybackStateChanged(aVar, i3);
                break;
            case 1:
                cVar.onRepeatModeChanged(aVar, i3);
                break;
            case 2:
                cVar.onPlaybackSuppressionReasonChanged(aVar, i3);
                break;
            default:
                cVar.onTimelineChanged(aVar, i3);
                break;
        }
    }
}
