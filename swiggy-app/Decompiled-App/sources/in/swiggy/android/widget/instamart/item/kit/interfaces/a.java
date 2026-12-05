package in.swiggy.android.widget.instamart.item.kit.interfaces;

import androidx.databinding.ObservableInt;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;

/* JADX INFO: loaded from: classes8.dex */
public interface a {
    default int R() {
        return -1;
    }

    IMProductWithAnalytics getEntity();

    String h();

    void q();

    ObservableInt s0();

    default c x0() {
        return null;
    }
}
