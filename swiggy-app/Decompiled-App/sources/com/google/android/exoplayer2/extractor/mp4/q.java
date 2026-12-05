package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.extractor.u;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: classes3.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f17449a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u f17450c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f17451d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f17452e;

    public q(boolean z, String str, int i2, byte[] bArr, int i3, int i4, byte[] bArr2) {
        byte b = 0;
        int i5 = 1;
        com.google.android.exoplayer2.util.c.e((i2 == 0) ^ (bArr2 == null));
        this.f17449a = z;
        this.b = str;
        this.f17451d = i2;
        this.f17452e = bArr2;
        if (str != null) {
            switch (str.hashCode()) {
                case 3046605:
                    if (!str.equals("cbc1")) {
                        b = -1;
                    }
                    break;
                case 3046671:
                    b = !str.equals("cbcs") ? (byte) -1 : (byte) 1;
                    break;
                case 3049879:
                    b = !str.equals("cenc") ? (byte) -1 : (byte) 2;
                    break;
                case 3049895:
                    b = !str.equals("cens") ? (byte) -1 : (byte) 3;
                    break;
                default:
                    b = -1;
                    break;
            }
            switch (b) {
                case 0:
                case 1:
                    i5 = 2;
                    break;
                case 2:
                case 3:
                    break;
                default:
                    StringBuilder sb = new StringBuilder(str.length() + 68);
                    sb.append("Unsupported protection scheme type '");
                    sb.append(str);
                    sb.append("'. Assuming AES-CTR crypto mode.");
                    LogInstrumentation.w("TrackEncryptionBox", sb.toString());
                    break;
            }
        }
        this.f17450c = new u(i5, bArr, i3, i4);
    }
}
