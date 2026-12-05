package com.amazon.identity.auth.device.endpoint;

import android.text.TextUtils;
import android.util.Pair;
import androidx.compose.foundation.lazy.staggeredgrid.j;
import androidx.compose.ui.unit.a;
import com.amazon.identity.auth.device.AuthError;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import defpackage.w;
import g.f;
import g.g;
import g.h;
import g.q;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes3.dex */
@Instrumented
public abstract class AbstractHTTPSRequest<T extends q> {
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f14819c = new ArrayList();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f14818a = new h();

    public abstract q a(j jVar);

    public abstract String b();

    public final HttpsURLConnection c(String str) throws f {
        g gVar;
        g gVar2;
        URL url = new URL(str);
        HashMap map = h.f27464f;
        synchronized (map) {
            gVar = (g) map.get(url.getHost() + url.getPath());
        }
        if (gVar != null) {
            long jCurrentTimeMillis = gVar.f27461c - System.currentTimeMillis();
            if (jCurrentTimeMillis > 78000) {
                h.b(gVar.f27460a);
                jCurrentTimeMillis = 78000;
            }
            if (jCurrentTimeMillis > 0) {
                synchronized (map) {
                    gVar2 = (g) map.get(url.getHost() + url.getPath());
                }
                url.getHost();
                url.getPath();
                Locale locale = Locale.ENGLISH;
                if (gVar2 == null) {
                    throw new f(w.D("Ran in to a rare race condition during backoff interval, this call is backed off but ", url.getHost(), " server is back to available after this point."));
                }
                StringBuilder sbO = a.o(gVar2.f27461c - System.currentTimeMillis(), "Service ", url.getHost(), " is unavailable and currently in backoff interval, please retry after ");
                sbO.append(" ms.");
                throw new f(sbO.toString());
            }
        }
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) URLConnectionInstrumentation.openConnection(url.openConnection());
        h(httpsURLConnection);
        httpsURLConnection.setConnectTimeout(30000);
        for (Pair pair : this.f14819c) {
            httpsURLConnection.setRequestProperty((String) pair.first, (String) pair.second);
        }
        return httpsURLConnection;
    }

    public final void d(HttpsURLConnection httpsURLConnection) {
        httpsURLConnection.getRequestMethod();
        Map<String, List<String>> requestProperties = httpsURLConnection.getRequestProperties();
        if (requestProperties != null) {
            requestProperties.size();
            for (Map.Entry<String, List<String>> entry : requestProperties.entrySet()) {
                entry.getKey();
                List<String> value = entry.getValue();
                if (value != null && value.size() > 0) {
                    TextUtils.join(", ", value);
                }
            }
        }
        i();
    }

    public final q e(HttpsURLConnection httpsURLConnection) throws f {
        j jVar = null;
        while (true) {
            h hVar = this.f14818a;
            if (hVar.f27467d >= 1) {
                break;
            }
            try {
                int iA = h.a(httpsURLConnection);
                jVar = new j(iA, j.a(httpsURLConnection), j.g(httpsURLConnection));
                httpsURLConnection.disconnect();
                if (this.b || (iA != 429 && (iA < 500 || iA > 599))) {
                    break;
                }
                String strB = b();
                hVar.f27467d++;
                int i2 = hVar.b;
                int i3 = hVar.f27468e;
                int i4 = i2 * i3;
                if (i4 * 2 <= hVar.f27466c) {
                    hVar.f27468e = i3 * 2;
                }
                long jNextInt = i4;
                SecureRandom secureRandom = hVar.f27465a;
                int iMin = (int) Math.min(2147483647L, (60 * jNextInt) / 100);
                if (iMin != 0) {
                    jNextInt = (jNextInt - ((long) (iMin / 2))) + ((long) secureRandom.nextInt(iMin));
                }
                try {
                    Thread.sleep((int) jNextInt);
                } catch (InterruptedException e2) {
                    e2.toString();
                }
                httpsURLConnection = c(strB);
                j(httpsURLConnection);
            } catch (Throwable th) {
                httpsURLConnection.disconnect();
                throw th;
            }
        }
        return a(jVar);
    }

    public abstract void f();

    public void g() {
    }

    public abstract void h(HttpsURLConnection httpsURLConnection);

    public abstract void i();

    public void j(HttpsURLConnection httpsURLConnection) {
    }

    public final q k() throws AuthError {
        g gVar;
        try {
            f();
            g();
            String strB = b();
            URL url = new URL(strB);
            HashMap map = h.f27464f;
            synchronized (map) {
                gVar = (g) map.get(url.getHost() + url.getPath());
            }
            this.b = gVar != null;
            HttpsURLConnection httpsURLConnectionC = c(strB);
            d(httpsURLConnectionC);
            j(httpsURLConnectionC);
            Objects.toString(httpsURLConnectionC.getURL());
            return e(httpsURLConnectionC);
        } catch (IOException e2) {
            e2.toString();
            throw new AuthError("Received communication error when executing token request", e2, AuthError.ERROR_TYPE.ERROR_IO);
        } catch (IllegalStateException e3) {
            e3.toString();
            throw new AuthError("Received communication error when executing token request", e3, AuthError.ERROR_TYPE.ERROR_COM);
        } catch (MalformedURLException e4) {
            throw new AuthError("MalformedURLException", e4, AuthError.ERROR_TYPE.ERROR_BAD_PARAM);
        }
    }
}
