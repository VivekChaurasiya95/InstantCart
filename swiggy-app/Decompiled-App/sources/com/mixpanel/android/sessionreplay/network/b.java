package com.mixpanel.android.sessionreplay.network;

import android.util.Base64;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.mixpanel.android.sessionreplay.logging.LogLevel;
import com.newrelic.agent.android.util.Constants;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Random;
import java.util.zip.GZIPOutputStream;
import kotlin.Pair;
import kotlin.collections.a0;
import kotlin.text.Charsets;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile String f23720a;
    public final c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public double f23721c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f23722d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f23723e;

    public b(String str) {
        c cVar = new c();
        this.f23720a = str;
        this.b = cVar;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f23723e = linkedHashMap;
        byte[] bytes = "2f9f8a1bdce68a32ac1c1aeb5944a78b".concat(":").getBytes(Charsets.UTF_8);
        bytes.getClass();
        linkedHashMap.put("Authorization", "Basic " + Base64.encodeToString(bytes, 2));
        linkedHashMap.put(Constants.Network.CONTENT_TYPE_HEADER, Constants.Network.ContentType.OCTET_STREAM);
    }

    public static final List a(b bVar, com.mixpanel.android.sessionreplay.utils.e eVar) {
        return a0.j(new Pair("format", "gzip"), new Pair("distinct_id", bVar.f23720a), new Pair("seq", String.valueOf(eVar.f23829c)), new Pair("batch_start_time", String.valueOf(eVar.b)), new Pair("replay_id", eVar.f23830d), new Pair("replay_length_ms", String.valueOf(eVar.f23831e)), new Pair("replay_start_time", String.valueOf(eVar.f23832f)), new Pair("$lib_version", "1.0.5"), new Pair("mp_lib", "android-sr"));
    }

    public static final byte[] b(b bVar, byte[] bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        Charset charset = Charsets.UTF_8;
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream, charset), 8192);
        try {
            bufferedWriter.write(new String(bArr, charset));
            bufferedWriter.close();
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArray.getClass();
            return byteArray;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                com.facebook.appevents.c.j(bufferedWriter, th);
                throw th2;
            }
        }
    }

    public static final void c(b bVar) {
        int i2 = bVar.f23722d;
        double dMax = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        if (i2 >= 2) {
            dMax = Math.max(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, Math.min(Math.max(60.0d, (Math.pow(2.0d, i2 - 1) * 60.0d) + ((double) new Random().nextInt(30))), 600.0d));
        }
        bVar.f23721c = new Date(new Date().getTime() + ((long) (dMax * 1000.0d))).getTime() / 1000.0d;
    }

    public final boolean d() {
        double time = this.f23721c - (new Date().getTime() / 1000.0d);
        if (time <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            return false;
        }
        ArrayList arrayList = com.mixpanel.android.sessionreplay.logging.a.f23646a;
        com.mixpanel.android.sessionreplay.logging.a.a(LogLevel.WARNING, "Request not allowed. Time remaining: " + time + " seconds.");
        return true;
    }

    public final Object e(com.mixpanel.android.sessionreplay.utils.e eVar, kotlin.coroutines.d dVar) {
        kotlinx.coroutines.scheduling.e eVar2 = o0.f88175a;
        return n.D(kotlinx.coroutines.scheduling.d.f88225a, new FlushRequest$sendRequest$2(this, eVar, null), dVar);
    }
}
