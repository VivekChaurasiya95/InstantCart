package com.google.android.exoplayer2.audio;

import androidx.appcompat.widget.a1;
import com.google.android.exoplayer2.o0;

/* JADX INFO: loaded from: classes3.dex */
public final class AudioSink$WriteException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f16930a;
    public final o0 b;

    public AudioSink$WriteException(int i2, o0 o0Var, boolean z) {
        super(a1.i(36, i2, "AudioTrack write failed: "));
        this.f16930a = z;
        this.b = o0Var;
    }
}
