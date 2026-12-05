package com.google.android.datatransport.cct.internal;

import android.util.JsonReader;
import android.util.JsonToken;
import java.io.BufferedReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f16703a;

    public w(long j2) {
        this.f16703a = j2;
    }

    public static w a(BufferedReader bufferedReader) throws IOException {
        JsonReader jsonReader = new JsonReader(bufferedReader);
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                if (jsonReader.nextName().equals("nextRequestWaitMillis")) {
                    if (jsonReader.peek() == JsonToken.STRING) {
                        w wVar = new w(Long.parseLong(jsonReader.nextString()));
                        jsonReader.close();
                        return wVar;
                    }
                    w wVar2 = new w(jsonReader.nextLong());
                    jsonReader.close();
                    return wVar2;
                }
                jsonReader.skipValue();
            }
            throw new IOException("Response is missing nextRequestWaitMillis field.");
        } catch (Throwable th) {
            jsonReader.close();
            throw th;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof w) && this.f16703a == ((w) obj).f16703a;
    }

    public final int hashCode() {
        long j2 = this.f16703a;
        return ((int) ((j2 >>> 32) ^ j2)) ^ 1000003;
    }

    public final String toString() {
        return defpackage.w.i(this.f16703a, "}", new StringBuilder("LogResponse{nextRequestWaitMillis="));
    }
}
