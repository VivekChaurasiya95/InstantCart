package com.google.android.gms.internal.measurement;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
final class zziu extends zzir<Boolean> {
    public zziu(zziz zzizVar, String str, Boolean bool, boolean z) {
        super(zzizVar, str, bool);
    }

    @Override // com.google.android.gms.internal.measurement.zzir
    public final /* synthetic */ Boolean zza(Object obj) {
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (zzhq.zzc.matcher(str).matches()) {
                return Boolean.TRUE;
            }
            if (zzhq.zzd.matcher(str).matches()) {
                return Boolean.FALSE;
            }
        }
        LogInstrumentation.e("PhenotypeFlag", "Invalid boolean value for " + zzb() + ComposeSessionReplayConstants.Formats.COLON_SPACE + String.valueOf(obj));
        return null;
    }
}
