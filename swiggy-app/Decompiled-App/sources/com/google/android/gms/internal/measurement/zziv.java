package com.google.android.gms.internal.measurement;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
final class zziv extends zzir<Long> {
    public zziv(zziz zzizVar, String str, Long l2, boolean z) {
        super(zzizVar, str, l2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.measurement.zzir
    /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final Long zza(Object obj) {
        if (obj instanceof Long) {
            return (Long) obj;
        }
        if (obj instanceof String) {
            try {
                return Long.valueOf(Long.parseLong((String) obj));
            } catch (NumberFormatException unused) {
            }
        }
        LogInstrumentation.e("PhenotypeFlag", "Invalid long value for " + zzb() + ComposeSessionReplayConstants.Formats.COLON_SPACE + String.valueOf(obj));
        return null;
    }
}
