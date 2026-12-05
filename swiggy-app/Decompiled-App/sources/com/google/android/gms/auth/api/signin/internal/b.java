package com.google.android.gms.auth.api.signin.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.v;
import com.google.android.gms.common.internal.c0;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import com.newrelic.agent.android.util.Constants;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes4.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final com.google.android.gms.common.logging.a f20507c = new com.google.android.gms.common.logging.a("RevokeAccessOperation", new String[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f20508a;
    public final v b;

    public b(String str) {
        c0.f(str);
        this.f20508a = str;
        this.b = new v(null);
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.gms.common.logging.a aVar = f20507c;
        Status status = Status.f20588g;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) URLConnectionInstrumentation.openConnection(new URL("https://accounts.google.com/o/oauth2/revoke?token=" + this.f20508a).openConnection());
            httpURLConnection.setRequestProperty(Constants.Network.CONTENT_TYPE_HEADER, "application/x-www-form-urlencoded");
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                status = Status.f20586e;
            } else {
                LogInstrumentation.e(aVar.f20823a, aVar.b("Unable to revoke access!", new Object[0]));
            }
            aVar.a("Response Code: " + responseCode, new Object[0]);
        } catch (IOException e2) {
            LogInstrumentation.e(aVar.f20823a, aVar.b("IOException when revoking access: ".concat(String.valueOf(e2.toString())), new Object[0]));
        } catch (Exception e3) {
            LogInstrumentation.e(aVar.f20823a, aVar.b("Exception when revoking access: ".concat(String.valueOf(e3.toString())), new Object[0]));
        }
        this.b.setResult(status);
    }
}
