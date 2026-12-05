package in.swiggy.android.compose.screen.host;

import android.graphics.Rect;
import android.os.Build;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ic {
    public static boolean a(ComposeHostActivity composeHostActivity) {
        float fMin;
        if (Build.VERSION.SDK_INT >= 30) {
            Rect bounds = composeHostActivity.getWindowManager().getCurrentWindowMetrics().getBounds();
            bounds.getClass();
            fMin = Math.min(bounds.width(), bounds.height()) / composeHostActivity.getResources().getDisplayMetrics().density;
        } else {
            fMin = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        return fMin >= 600.0f;
    }
}
