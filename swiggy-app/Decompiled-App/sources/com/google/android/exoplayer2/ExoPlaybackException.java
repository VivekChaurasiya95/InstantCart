package com.google.android.exoplayer2;

import android.os.SystemClock;
import android.text.TextUtils;
import com.newrelic.agent.android.Agent;

/* JADX INFO: loaded from: classes3.dex */
public final class ExoPlaybackException extends PlaybackException {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f16835c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f16836d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f16837e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final o0 f16838f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f16839g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.google.android.exoplayer2.source.f0 f16840h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f16841i;

    public ExoPlaybackException(int i2, Throwable th, int i3, String str, int i4, o0 o0Var, int i5, boolean z) {
        int i6;
        String string;
        String str2;
        if (i2 == 0) {
            i6 = i4;
            string = "Source error";
        } else if (i2 != 1) {
            string = i2 != 3 ? "Unexpected runtime error" : "Remote error";
            i6 = i4;
        } else {
            String strValueOf = String.valueOf(o0Var);
            int i7 = com.google.android.exoplayer2.util.x.f19759a;
            if (i5 == 0) {
                str2 = Agent.MONO_INSTRUMENTATION_FLAG;
            } else if (i5 == 1) {
                str2 = "NO_UNSUPPORTED_TYPE";
            } else if (i5 == 2) {
                str2 = "NO_UNSUPPORTED_DRM";
            } else if (i5 == 3) {
                str2 = "NO_EXCEEDS_CAPABILITIES";
            } else {
                if (i5 != 4) {
                    kotlinx.io.a.z();
                    throw null;
                }
                str2 = "YES";
            }
            StringBuilder sb = new StringBuilder(str2.length() + strValueOf.length() + com.appsflyer.internal.k.b(53, str));
            sb.append(str);
            sb.append(" error, index=");
            i6 = i4;
            sb.append(i6);
            sb.append(", format=");
            string = defpackage.w.p(sb, strValueOf, ", format_supported=", str2);
        }
        if (!TextUtils.isEmpty(null)) {
            StringBuilder sb2 = new StringBuilder("null".length() + string.length() + 2);
            sb2.append(string);
            sb2.append(": null");
            string = sb2.toString();
        }
        this(string, th, i3, i2, str, i6, o0Var, i5, null, SystemClock.elapsedRealtime(), z);
    }

    public final ExoPlaybackException b(com.google.android.exoplayer2.source.f0 f0Var) {
        String message = getMessage();
        int i2 = com.google.android.exoplayer2.util.x.f19759a;
        return new ExoPlaybackException(message, getCause(), this.f16843a, this.f16835c, this.f16836d, this.f16837e, this.f16838f, this.f16839g, f0Var, this.b, this.f16841i);
    }

    public ExoPlaybackException(String str, Throwable th, int i2, int i3, String str2, int i4, o0 o0Var, int i5, com.google.android.exoplayer2.source.f0 f0Var, long j2, boolean z) {
        super(str, th, i2, j2);
        com.google.android.exoplayer2.util.c.e(!z || i3 == 1);
        com.google.android.exoplayer2.util.c.e(th != null || i3 == 3);
        this.f16835c = i3;
        this.f16836d = str2;
        this.f16837e = i4;
        this.f16838f = o0Var;
        this.f16839g = i5;
        this.f16840h = f0Var;
        this.f16841i = z;
    }

    public ExoPlaybackException(int i2, Exception exc, int i3) {
        this(i2, exc, i3, null, -1, null, 4, false);
    }
}
