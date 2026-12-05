package com.google.android.exoplayer2.analytics;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class q implements com.google.android.exoplayer2.util.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16905a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Exception f16906c;

    public /* synthetic */ q(a aVar, Exception exc, int i2) {
        this.f16905a = i2;
        this.b = aVar;
        this.f16906c = exc;
    }

    @Override // com.google.android.exoplayer2.util.h
    public final void invoke(Object obj) {
        int i2 = this.f16905a;
        Exception exc = this.f16906c;
        a aVar = this.b;
        c cVar = (c) obj;
        switch (i2) {
            case 0:
                cVar.onAudioSinkError(aVar, exc);
                break;
            case 1:
                cVar.onVideoCodecError(aVar, exc);
                break;
            default:
                cVar.onAudioCodecError(aVar, exc);
                break;
        }
    }
}
