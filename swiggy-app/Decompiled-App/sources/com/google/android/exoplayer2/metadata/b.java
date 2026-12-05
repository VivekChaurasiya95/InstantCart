package com.google.android.exoplayer2.metadata;

import com.google.android.exoplayer2.o0;
import com.google.android.play.core.splitinstall.l;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f17954a = new b();

    public final l a(o0 o0Var) {
        String str = o0Var.f18089l;
        if (str != null) {
            switch (str) {
                case "application/vnd.dvb.ait":
                    return new com.google.android.exoplayer2.metadata.dvbsi.a();
                case "application/x-icy":
                    return new com.google.android.exoplayer2.metadata.icy.a();
                case "application/id3":
                    return new com.google.android.exoplayer2.metadata.id3.b(null);
                case "application/x-emsg":
                    return new com.google.android.exoplayer2.metadata.emsg.a();
                case "application/x-scte35":
                    return new com.google.android.exoplayer2.metadata.scte35.a();
            }
        }
        String strValueOf = String.valueOf(str);
        throw new IllegalArgumentException(strValueOf.length() != 0 ? "Attempted to create decoder for unsupported MIME type: ".concat(strValueOf) : new String("Attempted to create decoder for unsupported MIME type: "));
    }

    public final boolean b(o0 o0Var) {
        String str = o0Var.f18089l;
        return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
    }
}
