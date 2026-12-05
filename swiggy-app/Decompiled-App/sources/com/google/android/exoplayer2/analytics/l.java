package com.google.android.exoplayer2.analytics;

import com.google.android.exoplayer2.PlaybackException;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l implements com.google.android.exoplayer2.util.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16894a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ PlaybackException f16895c;

    public /* synthetic */ l(a aVar, PlaybackException playbackException, int i2) {
        this.f16894a = i2;
        this.b = aVar;
        this.f16895c = playbackException;
    }

    @Override // com.google.android.exoplayer2.util.h
    public final void invoke(Object obj) {
        int i2 = this.f16894a;
        PlaybackException playbackException = this.f16895c;
        a aVar = this.b;
        c cVar = (c) obj;
        switch (i2) {
            case 0:
                cVar.onPlayerError(aVar, playbackException);
                break;
            default:
                cVar.onPlayerErrorChanged(aVar, playbackException);
                break;
        }
    }
}
