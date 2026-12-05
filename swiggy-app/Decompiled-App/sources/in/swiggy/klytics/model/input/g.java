package in.swiggy.klytics.model.input;

import androidx.camera.camera2.internal.l;

/* JADX INFO: loaded from: classes8.dex */
public final class g {
    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof g);
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + l.b(0, l.b(0, Boolean.hashCode(false) * 31, 31), 31);
    }

    public final String toString() {
        return "SwiggylyticsConfig(enableAttributionJunkEventFix=false, menuSourceAttributionStepsCount=0, cartSourceAttributionStepsCount=0, canSendAttributionEventToSwiggylytics=false)";
    }
}
