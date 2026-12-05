package com.google.android.exoplayer2.mediacodec;

import com.google.android.exoplayer2.util.x;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o implements r {
    public static final o b = new o(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17948a;

    public /* synthetic */ o(int i2) {
        this.f17948a = i2;
    }

    @Override // com.google.android.exoplayer2.mediacodec.r
    public int f(Object obj) {
        l lVar = (l) obj;
        switch (this.f17948a) {
            case 1:
                String str = lVar.f17940a;
                if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
                    return 1;
                }
                return (x.f19759a >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
            default:
                return lVar.f17940a.startsWith("OMX.google") ? 1 : 0;
        }
    }
}
