package com.google.android.exoplayer2.analytics;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m implements com.google.android.exoplayer2.util.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16896a;
    public final /* synthetic */ a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.google.android.exoplayer2.decoder.d f16897c;

    public /* synthetic */ m(a aVar, int i2, com.google.android.exoplayer2.decoder.d dVar) {
        this.f16896a = i2;
        this.b = aVar;
        this.f16897c = dVar;
    }

    @Override // com.google.android.exoplayer2.util.h
    public final void invoke(Object obj) {
        int i2 = this.f16896a;
        com.google.android.exoplayer2.decoder.d dVar = this.f16897c;
        a aVar = this.b;
        c cVar = (c) obj;
        switch (i2) {
            case 0:
                cVar.onVideoEnabled(aVar, dVar);
                cVar.onDecoderEnabled(aVar, 2, dVar);
                break;
            case 1:
                cVar.onAudioDisabled(aVar, dVar);
                cVar.onDecoderDisabled(aVar, 1, dVar);
                break;
            case 2:
                cVar.onAudioEnabled(aVar, dVar);
                cVar.onDecoderEnabled(aVar, 1, dVar);
                break;
            default:
                cVar.onVideoDisabled(aVar, dVar);
                cVar.onDecoderDisabled(aVar, 2, dVar);
                break;
        }
    }
}
