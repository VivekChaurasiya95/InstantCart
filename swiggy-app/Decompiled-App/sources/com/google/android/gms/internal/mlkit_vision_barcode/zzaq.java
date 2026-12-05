package com.google.android.gms.internal.mlkit_vision_barcode;

import android.os.SystemClock;
import com.newrelic.agent.android.util.Constants;

/* JADX INFO: loaded from: classes4.dex */
final class zzaq extends zzbb {
    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzbb
    public final long zza() {
        return SystemClock.elapsedRealtime() * Constants.Network.MAX_PAYLOAD_SIZE;
    }
}
