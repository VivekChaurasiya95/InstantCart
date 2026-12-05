package com.google.android.exoplayer2.mediacodec;

import com.google.android.exoplayer2.o0;

/* JADX INFO: loaded from: classes3.dex */
public class MediaCodecRenderer$DecoderInitializationException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f17898a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f17899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f17900d;

    public MediaCodecRenderer$DecoderInitializationException(o0 o0Var, MediaCodecUtil$DecoderQueryException mediaCodecUtil$DecoderQueryException, boolean z, int i2) {
        String strValueOf = String.valueOf(o0Var);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 36);
        sb.append("Decoder init failed: [");
        sb.append(i2);
        sb.append("], ");
        sb.append(strValueOf);
        String string = sb.toString();
        String str = o0Var.f18089l;
        String str2 = i2 < 0 ? "neg_" : "";
        int iAbs = Math.abs(i2);
        StringBuilder sb2 = new StringBuilder(str2.length() + 71);
        sb2.append("com.google.android.exoplayer2.mediacodec.MediaCodecRenderer_");
        sb2.append(str2);
        sb2.append(iAbs);
        this(string, mediaCodecUtil$DecoderQueryException, str, z, null, sb2.toString());
    }

    public MediaCodecRenderer$DecoderInitializationException(String str, Throwable th, String str2, boolean z, l lVar, String str3) {
        super(str, th);
        this.f17898a = str2;
        this.b = z;
        this.f17899c = lVar;
        this.f17900d = str3;
    }
}
