package com.google.android.exoplayer2.audio;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import com.google.common.collect.ImmutableList;

/* JADX INFO: loaded from: classes3.dex */
public abstract class h {
    public static int[] a() {
        int i2 = ImmutableList.b;
        com.google.common.collect.l0 l0Var = new com.google.common.collect.l0();
        for (int i3 : i.f16986e) {
            if (AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setChannelMask(12).setEncoding(i3).setSampleRate(48000).build(), new AudioAttributes.Builder().setUsage(1).setContentType(3).setFlags(0).build())) {
                l0Var.I(Integer.valueOf(i3));
            }
        }
        l0Var.I(2);
        return com.google.common.primitives.a.e(l0Var.K());
    }
}
