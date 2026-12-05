package com.google.android.exoplayer2.audio;

import android.media.AudioTimestamp;
import android.media.AudioTrack;
import java.nio.ByteBuffer;
import java.security.SecureRandom;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f17040a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f17041c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f17042d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f17043e;

    public /* synthetic */ q(ByteBuffer byteBuffer, long j2, long j3, long j4, ByteBuffer byteBuffer2) {
        this.f17042d = byteBuffer;
        this.f17040a = j2;
        this.b = j3;
        this.f17041c = j4;
        this.f17043e = byteBuffer2;
    }

    public JSONObject a(boolean z) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("$mp_event_id", Long.toHexString(((SecureRandom) this.f17043e).nextLong()));
            jSONObject.put("$mp_session_id", (String) this.f17042d);
            jSONObject.put("$mp_session_seq_id", z ? this.f17040a : this.b);
            jSONObject.put("$mp_session_start_sec", this.f17041c);
            if (z) {
                this.f17040a++;
                return jSONObject;
            }
            this.b++;
            return jSONObject;
        } catch (JSONException e2) {
            coil3.svg.internal.a.x("MixpanelAPI.ConfigurationChecker", "Cannot create session metadata JSON object", e2);
            return jSONObject;
        }
    }

    public void b() {
        this.f17040a = 0L;
        this.b = 0L;
        this.f17042d = Long.toHexString(new SecureRandom().nextLong());
        this.f17041c = System.currentTimeMillis() / 1000;
    }

    public q() {
        b();
        this.f17043e = new SecureRandom();
    }

    public q(AudioTrack audioTrack) {
        this.f17042d = audioTrack;
        this.f17043e = new AudioTimestamp();
    }
}
