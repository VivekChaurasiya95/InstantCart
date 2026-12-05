package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public interface k {
    ByteBuffer C(int i2);

    MediaFormat a();

    void d(int i2);

    ByteBuffer f(int i2);

    void flush();

    void j(Surface surface);

    void l(com.google.android.exoplayer2.video.g gVar, Handler handler);

    void n(Bundle bundle);

    void r(int i2, long j2);

    void release();

    int s();

    int t(MediaCodec.BufferInfo bufferInfo);

    void u(int i2, int i3, int i4, long j2);

    void x(int i2, boolean z);

    void z(int i2, com.google.android.exoplayer2.decoder.b bVar, long j2);
}
