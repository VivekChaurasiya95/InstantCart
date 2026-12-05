package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.o0;

/* JADX INFO: loaded from: classes3.dex */
public final class AudioSink$InitializationException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f16929a;
    public final o0 b;

    public AudioSink$InitializationException(int i2, int i3, int i4, int i5, o0 o0Var, boolean z, RuntimeException runtimeException) {
        String str = z ? " (recoverable)" : "";
        StringBuilder sb = new StringBuilder(str.length() + 80);
        sb.append("AudioTrack init failed ");
        sb.append(i2);
        sb.append(" Config(");
        sb.append(i3);
        androidx.compose.ui.unit.a.r(i4, i5, ", ", ", ", sb);
        super(androidx.camera.camera2.internal.l.v(sb, ")", str), runtimeException);
        this.f16929a = z;
        this.b = o0Var;
    }
}
