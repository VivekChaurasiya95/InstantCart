package com.google.android.exoplayer2;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AudioManager f17122a;
    public final c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b0 f17123c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.exoplayer2.audio.g f17124d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17125e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f17126f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f17127g = 1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AudioFocusRequest f17128h;

    public d(Context context, Handler handler, b0 b0Var) {
        AudioManager audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
        audioManager.getClass();
        this.f17122a = audioManager;
        this.f17123c = b0Var;
        this.b = new c(this, handler);
        this.f17125e = 0;
    }

    public final void a() {
        if (this.f17125e == 0) {
            return;
        }
        int i2 = com.google.android.exoplayer2.util.x.f19759a;
        AudioManager audioManager = this.f17122a;
        if (i2 >= 26) {
            AudioFocusRequest audioFocusRequest = this.f17128h;
            if (audioFocusRequest != null) {
                audioManager.abandonAudioFocusRequest(audioFocusRequest);
            }
        } else {
            audioManager.abandonAudioFocus(this.b);
        }
        c(0);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:6:0x000e  */
    public final void b(com.google.android.exoplayer2.audio.g gVar) {
        int i2;
        if (com.google.android.exoplayer2.util.x.a(this.f17124d, gVar)) {
            return;
        }
        this.f17124d = gVar;
        if (gVar != null) {
            int i3 = gVar.f16974c;
            i2 = 3;
            switch (i3) {
                case 0:
                    LogInstrumentation.w("AudioFocusManager", "Specify a proper usage in the audio attributes for audio focus handling. Using AUDIOFOCUS_GAIN by default.");
                    i2 = 1;
                    break;
                case 1:
                case 14:
                    i2 = 1;
                    break;
                case 2:
                case 4:
                    i2 = 2;
                    break;
                case 3:
                    i2 = 0;
                    break;
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 12:
                case 13:
                    break;
                case 11:
                    if (gVar.f16973a == 1) {
                        i2 = 2;
                    }
                    break;
                case 15:
                default:
                    androidx.appcompat.widget.a1.s(37, i3, "Unidentified audio usage: ", "AudioFocusManager");
                    i2 = 0;
                    break;
                case 16:
                    i2 = com.google.android.exoplayer2.util.x.f19759a < 19 ? 2 : 4;
                    break;
            }
        } else {
            i2 = 0;
        }
        this.f17126f = i2;
        com.google.android.exoplayer2.util.c.f(i2 == 1 || i2 == 0, "Automatic handling of audio focus is only available for USAGE_MEDIA and USAGE_GAME.");
    }

    public final void c(int i2) {
        if (this.f17125e == i2) {
            return;
        }
        this.f17125e = i2;
        float f2 = i2 == 3 ? 0.2f : 1.0f;
        if (this.f17127g == f2) {
            return;
        }
        this.f17127g = f2;
        b0 b0Var = this.f17123c;
        if (b0Var != null) {
            e0 e0Var = b0Var.f17084a;
            e0Var.O0(1, 2, Float.valueOf(e0Var.c0 * e0Var.A.f17127g));
        }
    }

    public final int d(int i2, boolean z) {
        int iRequestAudioFocus;
        if (i2 == 1 || this.f17126f != 1) {
            a();
            return z ? 1 : -1;
        }
        if (z) {
            if (this.f17125e != 1) {
                int i3 = com.google.android.exoplayer2.util.x.f19759a;
                AudioManager audioManager = this.f17122a;
                c cVar = this.b;
                if (i3 >= 26) {
                    AudioFocusRequest audioFocusRequest = this.f17128h;
                    if (audioFocusRequest == null) {
                        AudioFocusRequest.Builder builder = audioFocusRequest == null ? new AudioFocusRequest.Builder(this.f17126f) : new AudioFocusRequest.Builder(this.f17128h);
                        com.google.android.exoplayer2.audio.g gVar = this.f17124d;
                        boolean z2 = gVar != null && gVar.f16973a == 1;
                        gVar.getClass();
                        this.f17128h = builder.setAudioAttributes(gVar.a()).setWillPauseWhenDucked(z2).setOnAudioFocusChangeListener(cVar).build();
                    }
                    iRequestAudioFocus = audioManager.requestAudioFocus(this.f17128h);
                } else {
                    com.google.android.exoplayer2.audio.g gVar2 = this.f17124d;
                    gVar2.getClass();
                    iRequestAudioFocus = audioManager.requestAudioFocus(cVar, com.google.android.exoplayer2.util.x.w(gVar2.f16974c), this.f17126f);
                }
                if (iRequestAudioFocus == 1) {
                    c(1);
                    return 1;
                }
                c(0);
                return -1;
            }
        }
    }
}
