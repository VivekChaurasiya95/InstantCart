package com.google.android.exoplayer2.decoder;

import androidx.camera.camera2.internal.l;
import com.google.android.exoplayer2.util.x;
import defpackage.w;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f17144a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17145c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f17146d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17147e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17148f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f17149g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f17150h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f17151i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f17152j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f17153k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f17154l;

    public final String toString() {
        int i2 = this.f17144a;
        int i3 = this.b;
        int i4 = this.f17145c;
        int i5 = this.f17146d;
        int i6 = this.f17147e;
        int i7 = this.f17148f;
        int i8 = this.f17149g;
        int i9 = this.f17150h;
        int i10 = this.f17151i;
        int i11 = this.f17152j;
        long j2 = this.f17153k;
        int i12 = this.f17154l;
        int i13 = x.f19759a;
        Locale locale = Locale.US;
        StringBuilder sbU = w.u("DecoderCounters {\n decoderInits=", ",\n decoderReleases=", i2, i3, "\n queuedInputBuffers=");
        l.B(i4, i5, "\n skippedInputBuffers=", "\n renderedOutputBuffers=", sbU);
        l.B(i6, i7, "\n skippedOutputBuffers=", "\n droppedBuffers=", sbU);
        l.B(i8, i9, "\n droppedInputBuffers=", "\n maxConsecutiveDroppedBuffers=", sbU);
        l.B(i10, i11, "\n droppedToKeyframeEvents=", "\n totalVideoFrameProcessingOffsetUs=", sbU);
        sbU.append(j2);
        sbU.append("\n videoFrameProcessingOffsetCount=");
        sbU.append(i12);
        sbU.append("\n}");
        return sbU.toString();
    }
}
