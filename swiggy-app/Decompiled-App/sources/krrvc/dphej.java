package krrvc;

import android.os.Handler;
import android.os.SystemClock;
import com.phonepe.intent.sdk.api.PhonePe;
import com.phonepe.intent.sdk.api.PhonePeInitException;

/* JADX INFO: loaded from: classes8.dex */
public final class dphej {
    public static final void irjuc() {
        boolean zIrjuc;
        try {
            rmqfk.npzhg npzhgVar = (rmqfk.npzhg) PhonePe.getObjectFactory().irjuc(rmqfk.npzhg.class);
            boolean z = npzhgVar.f90953irjuc.irjuc().getBoolean("event_batching_enabled", true);
            try {
                PhonePe.getObjectFactory().getClass();
                zIrjuc = oohtx.irjuc((Boolean) jmjou.jmjou.irjuc("SDK_INIT_SUCCESS"));
            } catch (PhonePeInitException e2) {
                rcibs.irjuc("Utils", e2.getMessage(), e2);
                zIrjuc = false;
            }
            if (zIrjuc || !z) {
                return;
            }
            rcibs.irjuc("events", "event ingestion init");
            Handler handler = new Handler();
            long j2 = npzhgVar.f90953irjuc.irjuc().getLong("event_batching_delay_ms", 60000L);
            Long lValueOf = Long.valueOf(j2);
            handler.postDelayed(new krrvc(SystemClock.elapsedRealtime() + j2, Long.valueOf(npzhgVar.f90953irjuc.irjuc().getLong("event_batching_timeout_ms", 480000L)), Long.valueOf(npzhgVar.f90953irjuc.irjuc().getLong("event_batching_batch_size", 6L)), handler, lValueOf), j2);
        } catch (Exception unused) {
        }
    }
}
