package com.google.android.gms.internal.measurement;

import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;

/* JADX INFO: loaded from: classes4.dex */
@Instrumented
final class zzix extends zzir<Double> {
    public zzix(zziz zzizVar, String str, Double d2, boolean z) {
        super(zzizVar, str, d2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.measurement.zzir
    /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final Double zza(Object obj) {
        if (obj instanceof Double) {
            return (Double) obj;
        }
        if (obj instanceof Float) {
            return Double.valueOf(((Float) obj).doubleValue());
        }
        if (obj instanceof String) {
            try {
                return Double.valueOf(Double.parseDouble((String) obj));
            } catch (NumberFormatException unused) {
            }
        }
        LogInstrumentation.e("PhenotypeFlag", "Invalid double value for " + zzb() + ComposeSessionReplayConstants.Formats.COLON_SPACE + String.valueOf(obj));
        return null;
    }
}
