package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.o0;

/* JADX INFO: loaded from: classes3.dex */
public final class AudioSink$ConfigurationException extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o0 f16928a;

    public AudioSink$ConfigurationException(AudioProcessor$UnhandledAudioFormatException audioProcessor$UnhandledAudioFormatException, o0 o0Var) {
        super(audioProcessor$UnhandledAudioFormatException);
        this.f16928a = o0Var;
    }

    public AudioSink$ConfigurationException(String str, o0 o0Var) {
        super(str);
        this.f16928a = o0Var;
    }
}
