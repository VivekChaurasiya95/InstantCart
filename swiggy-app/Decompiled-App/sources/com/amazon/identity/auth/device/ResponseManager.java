package com.amazon.identity.auth.device;

import android.net.Uri;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class ResponseManager {
    public static ResponseManager b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f14705a = new LinkedHashMap();

    public static synchronized ResponseManager getInstance() {
        try {
            if (b == null) {
                b = new ResponseManager();
            }
        } catch (Throwable th) {
            throw th;
        }
        return b;
    }

    public synchronized boolean hasPendingResponseForRequest(String str) {
        return this.f14705a.containsKey(str);
    }

    public synchronized void putPendingResponse(String str, Uri uri) {
        try {
            if (str == null) {
                throw new IllegalArgumentException("requestId must be non-null");
            }
            if (uri == null) {
                throw new IllegalArgumentException("responseUri must be non-null");
            }
            while (true) {
                int size = this.f14705a.size();
                LinkedHashMap linkedHashMap = this.f14705a;
                if (size >= 10) {
                    this.f14705a.remove((String) linkedHashMap.keySet().iterator().next());
                } else {
                    linkedHashMap.put(str, uri);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized Uri removePendingResponse(String str) {
        return (Uri) this.f14705a.remove(str);
    }
}
