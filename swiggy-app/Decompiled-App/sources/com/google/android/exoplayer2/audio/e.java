package com.google.android.exoplayer2.audio;

import android.media.AudioAttributes;

/* JADX INFO: loaded from: classes3.dex */
public abstract class e {
    public static void a(AudioAttributes.Builder builder, int i2) {
        builder.setAllowedCapturePolicy(i2);
    }
}
