package com.newrelic.agent.android.sessionReplay.capture;

import android.os.Handler;
import android.os.Looper;
import com.moengage.campaigns.core.internal.ulink.d;
import com.squareup.wire.internal.MathMethodsKt;

/* JADX INFO: loaded from: classes4.dex */
public class Debouncer {
    private static final long DEBOUNCE_TIME_IN_MS = 64;
    private static final long MAX_DELAY_THRESHOLD_NS = MathMethodsKt.NANOS_PER_SECOND;
    private long lastTimeRecordWasPerformed = 0;
    private boolean firstRequest = true;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final long maxRecordDelayInNs = MAX_DELAY_THRESHOLD_NS;

    public Debouncer(boolean z) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: executeRunnable, reason: merged with bridge method [inline-methods] */
    public void lambda$debounce$0(Runnable runnable) {
        runnable.run();
        this.lastTimeRecordWasPerformed = System.nanoTime();
    }

    public void cancel() {
        this.handler.removeCallbacksAndMessages(null);
    }

    public void debounce(Runnable runnable) {
        if (this.firstRequest) {
            this.lastTimeRecordWasPerformed = System.nanoTime();
            this.firstRequest = false;
        }
        this.handler.removeCallbacksAndMessages(null);
        if (System.nanoTime() - this.lastTimeRecordWasPerformed >= this.maxRecordDelayInNs) {
            lambda$debounce$0(runnable);
        } else {
            this.handler.postDelayed(new d(6, this, runnable), DEBOUNCE_TIME_IN_MS);
        }
    }
}
