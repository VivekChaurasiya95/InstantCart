package com.google.android.gms.internal.auth;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
final class zzcv extends zzdc {
    public zzcv(zzcz zzczVar, String str, Long l2, boolean z) {
        super(zzczVar, str, l2, true, null);
    }

    @Override // com.google.android.gms.internal.auth.zzdc
    public final /* synthetic */ Object zza(Object obj) {
        try {
            return Long.valueOf(Long.parseLong((String) obj));
        } catch (NumberFormatException unused) {
            StringBuilder sbV = w.v("Invalid long value for ", this.zzc, ComposeSessionReplayConstants.Formats.COLON_SPACE);
            sbV.append((String) obj);
            LogInstrumentation.e("PhenotypeFlag", sbV.toString());
            return null;
        }
    }
}
