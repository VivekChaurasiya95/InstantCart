package com.google.android.exoplayer2.audio;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17025a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f17026c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f17027d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f17028e;

    public /* synthetic */ m(Object obj, String str, long j2, long j3, int i2) {
        this.f17025a = i2;
        this.f17028e = obj;
        this.b = str;
        this.f17026c = j2;
        this.f17027d = j3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f17025a;
        Object obj = this.f17028e;
        switch (i2) {
            case 0:
                com.google.android.exoplayer2.b0 b0Var = (com.google.android.exoplayer2.b0) ((in.swiggy.android.widget.compact.item.v2.compose.factory.j) obj).f69783c;
                int i3 = com.google.android.exoplayer2.util.x.f19759a;
                com.google.android.exoplayer2.analytics.v vVar = b0Var.f17084a.r;
                final com.google.android.exoplayer2.analytics.a aVarG = vVar.g();
                final int i4 = 0;
                final String str = this.b;
                final long j2 = this.f17027d;
                final long j3 = this.f17026c;
                vVar.i(aVarG, 1008, new com.google.android.exoplayer2.util.h() { // from class: com.google.android.exoplayer2.analytics.i
                    @Override // com.google.android.exoplayer2.util.h
                    public final void invoke(Object obj2) {
                        switch (i4) {
                            case 0:
                                c cVar = (c) obj2;
                                a aVar = aVarG;
                                String str2 = str;
                                long j4 = j2;
                                cVar.onAudioDecoderInitialized(aVar, str2, j4);
                                cVar.onAudioDecoderInitialized(aVar, str2, j3, j4);
                                cVar.onDecoderInitialized(aVar, 1, str2, j4);
                                break;
                            default:
                                c cVar2 = (c) obj2;
                                a aVar2 = aVarG;
                                String str3 = str;
                                long j5 = j2;
                                cVar2.onVideoDecoderInitialized(aVar2, str3, j5);
                                cVar2.onVideoDecoderInitialized(aVar2, str3, j3, j5);
                                cVar2.onDecoderInitialized(aVar2, 2, str3, j5);
                                break;
                        }
                    }
                });
                break;
            default:
                com.google.android.exoplayer2.b0 b0Var2 = (com.google.android.exoplayer2.b0) ((in.swiggy.android.widget.horizontal.menu.item.compose.factory.a) obj).f73123c;
                int i5 = com.google.android.exoplayer2.util.x.f19759a;
                com.google.android.exoplayer2.analytics.v vVar2 = b0Var2.f17084a.r;
                final com.google.android.exoplayer2.analytics.a aVarG2 = vVar2.g();
                final int i6 = 1;
                final String str2 = this.b;
                final long j4 = this.f17027d;
                final long j5 = this.f17026c;
                vVar2.i(aVarG2, 1016, new com.google.android.exoplayer2.util.h() { // from class: com.google.android.exoplayer2.analytics.i
                    @Override // com.google.android.exoplayer2.util.h
                    public final void invoke(Object obj2) {
                        switch (i6) {
                            case 0:
                                c cVar = (c) obj2;
                                a aVar = aVarG2;
                                String str3 = str2;
                                long j6 = j4;
                                cVar.onAudioDecoderInitialized(aVar, str3, j6);
                                cVar.onAudioDecoderInitialized(aVar, str3, j5, j6);
                                cVar.onDecoderInitialized(aVar, 1, str3, j6);
                                break;
                            default:
                                c cVar2 = (c) obj2;
                                a aVar2 = aVarG2;
                                String str4 = str2;
                                long j7 = j4;
                                cVar2.onVideoDecoderInitialized(aVar2, str4, j7);
                                cVar2.onVideoDecoderInitialized(aVar2, str4, j5, j7);
                                cVar2.onDecoderInitialized(aVar2, 2, str4, j7);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
