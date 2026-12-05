package com.google.android.gms.internal.measurement;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import java.io.IOException;
import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
final class zzcy extends zzcv {
    @Override // com.google.android.gms.internal.measurement.zzcv
    public final URLConnection zza(URL url, String str) throws IOException {
        return URLConnectionInstrumentation.openConnection(url.openConnection());
    }

    private zzcy() {
    }
}
