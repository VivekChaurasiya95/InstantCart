package com.google.android.exoplayer2.extractor;

/* JADX INFO: loaded from: classes3.dex */
public interface k extends com.google.android.exoplayer2.upstream.g {
    long getLength();

    long getPosition();

    boolean i(byte[] bArr, int i2, int i3, boolean z);

    void l();

    boolean m(byte[] bArr, int i2, int i3, boolean z);

    void n(int i2, byte[] bArr, int i3);

    long p();

    void r(int i2);

    void readFully(byte[] bArr, int i2, int i3);

    int s(int i2, byte[] bArr, int i3);

    int t(int i2);

    void w(int i2);
}
