package com.google.android.gms.ads.internal.util.client;

import com.google.android.gms.ads.internal.client.u;
import com.google.android.gms.ads.internal.client.v;
import com.google.android.gms.internal.ads.zzbcv;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class g {
    public final zzt a(String str) {
        zzt zztVar = zzt.PERMANENT_FAILURE;
        try {
            e.b("Pinging URL: " + str);
            HttpURLConnection httpURLConnection = (HttpURLConnection) URLConnectionInstrumentation.openConnection(new URI(str).toURL().openConnection());
            try {
                c cVar = u.f20132e.f20133a;
                httpURLConnection.setConnectTimeout(60000);
                httpURLConnection.setInstanceFollowRedirects(true);
                httpURLConnection.setReadTimeout(60000);
                httpURLConnection.setUseCaches(false);
                synchronized (d.f20224a) {
                }
                new ArrayList();
                Object obj = d.f20224a;
                synchronized (obj) {
                }
                int responseCode = httpURLConnection.getResponseCode();
                synchronized (obj) {
                }
                if (responseCode < 200 || responseCode >= 300) {
                    e.e("Received non-success response code " + responseCode + " from pinging URL: " + str);
                    if (responseCode == 502) {
                        zztVar = zzt.RETRIABLE_FAILURE;
                    }
                } else {
                    if (((Boolean) v.f20136d.f20138c.zzb(zzbcv.zzid)).booleanValue()) {
                        httpURLConnection.getHeaderField("X-Afma-Ad-Event-Value");
                    }
                    zztVar = zzt.SUCCESS;
                }
                httpURLConnection.disconnect();
                return zztVar;
            } catch (Throwable th) {
                httpURLConnection.disconnect();
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
            e.e("Error while pinging URL: " + str + ". " + e.getMessage());
            return zzt.RETRIABLE_FAILURE;
        } catch (IndexOutOfBoundsException e3) {
            e = e3;
            e.e("Error while parsing ping URL: " + str + ". " + e.getMessage());
            return zztVar;
        } catch (RuntimeException e4) {
            e = e4;
            e.e("Error while pinging URL: " + str + ". " + e.getMessage());
            return zzt.RETRIABLE_FAILURE;
        } catch (URISyntaxException e5) {
            e = e5;
            e.e("Error while parsing ping URL: " + str + ". " + e.getMessage());
            return zztVar;
        }
    }
}
