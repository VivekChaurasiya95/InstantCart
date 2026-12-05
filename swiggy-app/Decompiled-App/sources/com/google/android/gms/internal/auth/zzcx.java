package com.google.android.gms.internal.auth;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
final class zzcx extends zzdc {
    public zzcx(zzcz zzczVar, String str, Double d2, boolean z) {
        super(zzczVar, str, d2, true, null);
    }

    @Override // com.google.android.gms.internal.auth.zzdc
    public final /* synthetic */ Object zza(Object obj) {
        try {
            return Double.valueOf(Double.parseDouble((String) obj));
        } catch (NumberFormatException unused) {
            StringBuilder sbV = w.v("Invalid double value for ", this.zzc, ComposeSessionReplayConstants.Formats.COLON_SPACE);
            sbV.append((String) obj);
            LogInstrumentation.e("PhenotypeFlag", sbV.toString());
            return null;
        }
    }
}
