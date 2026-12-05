package com.google.mlkit.common.sdkinternal.model;

import androidx.annotation.NonNull;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
public class URLWrapper {
    private final URL zza;

    public URLWrapper(@NonNull String str) throws MalformedURLException {
        this.zza = new URL(str);
    }

    @NonNull
    public URLConnection openConnection() throws IOException {
        return URLConnectionInstrumentation.openConnection(this.zza.openConnection());
    }
}
