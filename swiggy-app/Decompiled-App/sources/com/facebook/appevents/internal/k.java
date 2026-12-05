package com.facebook.appevents.internal;

import android.os.AsyncTask;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.net.URL;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class k extends AsyncTask implements TraceFieldInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16164a;
    public final File b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f16165c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Trace f16166d;

    public k(String str, File file, j jVar) {
        str.getClass();
        this.f16164a = str;
        this.b = file;
        this.f16165c = jVar;
    }

    @Override // com.newrelic.agent.android.api.v2.TraceFieldInterface
    public final void _nr_setTrace(Trace trace) {
        try {
            this.f16166d = trace;
        } catch (Exception unused) {
        }
    }

    public final Boolean a(String... strArr) {
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            return null;
        }
        try {
            strArr.getClass();
            try {
                URL url = new URL(this.f16164a);
                int contentLength = URLConnectionInstrumentation.openConnection(url.openConnection()).getContentLength();
                DataInputStream dataInputStream = new DataInputStream(url.openStream());
                byte[] bArr = new byte[contentLength];
                dataInputStream.readFully(bArr);
                dataInputStream.close();
                DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(this.b));
                dataOutputStream.write(bArr);
                dataOutputStream.flush();
                dataOutputStream.close();
                return Boolean.TRUE;
            } catch (Exception unused) {
                return Boolean.FALSE;
            }
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        try {
            TraceMachine.enterMethod(this.f16166d, "FileDownloadTask#doInBackground", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "FileDownloadTask#doInBackground", null);
        }
        if (com.facebook.internal.instrument.crashshield.a.f16296a.contains(this)) {
            TraceMachine.exitMethod();
            return null;
        }
        try {
            Boolean boolA = a((String[]) objArr);
            TraceMachine.exitMethod();
            return boolA;
        } catch (Throwable th) {
            com.facebook.internal.instrument.crashshield.a.a(th, this);
            TraceMachine.exitMethod();
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        try {
            TraceMachine.enterMethod(this.f16166d, "FileDownloadTask#onPostExecute", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "FileDownloadTask#onPostExecute", null);
        }
        Set set = com.facebook.internal.instrument.crashshield.a.f16296a;
        if (set.contains(this)) {
            TraceMachine.exitMethod();
            return;
        }
        try {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            if (!set.contains(this) && zBooleanValue) {
                try {
                    this.f16165c.b(this.b);
                } catch (Throwable th) {
                    com.facebook.internal.instrument.crashshield.a.a(th, this);
                }
            }
            TraceMachine.exitMethod();
        } catch (Throwable th2) {
            com.facebook.internal.instrument.crashshield.a.a(th2, this);
            TraceMachine.exitMethod();
        }
    }
}
