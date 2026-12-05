package com.facebook.appevents.ml;

import androidx.work.impl.model.p;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\u0007j\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"com/facebook/appevents/ml/ModelManager$Task", "", "Lcom/facebook/appevents/ml/ModelManager$Task;", "<init>", "(Ljava/lang/String;I)V", "", "toKey", "()Ljava/lang/String;", "toUseCase", "MTML_INTEGRITY_DETECT", "MTML_APP_EVENT_PREDICTION", "facebook-core_release"}, k = 1, mv = {1, 8, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public enum ModelManager$Task {
    MTML_INTEGRITY_DETECT,
    MTML_APP_EVENT_PREDICTION;

    @NotNull
    public final String toKey() {
        int i2 = c.f16189a[ordinal()];
        if (i2 == 1) {
            return "integrity_detect";
        }
        if (i2 == 2) {
            return "app_event_pred";
        }
        p.j();
        return null;
    }

    @NotNull
    public final String toUseCase() {
        int i2 = c.f16189a[ordinal()];
        if (i2 == 1) {
            return "MTML_INTEGRITY_DETECT";
        }
        if (i2 == 2) {
            return "MTML_APP_EVENT_PRED";
        }
        p.j();
        return null;
    }
}
