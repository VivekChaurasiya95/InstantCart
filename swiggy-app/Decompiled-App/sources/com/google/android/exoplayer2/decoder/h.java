package com.google.android.exoplayer2.decoder;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17166a = 0;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(com.google.android.exoplayer2.text.e eVar) {
        super("ExoPlayer:SimpleDecoder");
        this.b = eVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        int i2 = this.f17166a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                do {
                    try {
                    } catch (InterruptedException e2) {
                        kotlinx.io.a.v(e2);
                        return;
                    }
                    break;
                } while (((com.google.android.exoplayer2.text.e) obj).g());
                break;
            default:
                new com.google.android.gms.ads.internal.util.client.g().a((String) obj);
                break;
        }
    }

    public h(String str) {
        this.b = str;
    }
}
