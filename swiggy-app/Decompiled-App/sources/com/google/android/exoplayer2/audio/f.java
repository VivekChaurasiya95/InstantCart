package com.google.android.exoplayer2.audio;

import android.media.AudioAttributes;

/* JADX INFO: loaded from: classes3.dex */
public abstract class f {
    public static void a(AudioAttributes.Builder builder, int i2) {
        try {
            builder.getClass().getMethod("setSpatializationBehavior", Integer.TYPE).invoke(builder, Integer.valueOf(i2));
        } catch (Exception unused) {
        }
    }
}
