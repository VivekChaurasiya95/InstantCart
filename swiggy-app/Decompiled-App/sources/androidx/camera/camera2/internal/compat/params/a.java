package androidx.camera.camera2.internal.compat.params;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.RectF;
import android.hardware.camera2.CaptureRequest;
import android.os.Build;
import android.text.GraphemeClusterSegmentFinder;
import android.text.Layout;
import android.text.SegmentFinder;
import android.util.Log;
import android.view.accessibility.AccessibilityEvent;
import androidx.camera.core.impl.Config$OptionPriority;
import androidx.compose.animation.core.g0;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public static int a(Context context) {
        return context.getDeviceId();
    }

    public static int[] b(androidx.compose.ui.text.android.n nVar, RectF rectF, int i2, final g0 g0Var) {
        SegmentFinder graphemeClusterSegmentFinder;
        if (i2 == 1) {
            graphemeClusterSegmentFinder = new androidx.compose.ui.text.android.selection.a(new in.swiggy.android.widget.compact.item.v2.compose.factory.j(3, nVar.f8332f.getText(), nVar.j()));
        } else {
            graphemeClusterSegmentFinder = new GraphemeClusterSegmentFinder(nVar.f8332f.getText(), nVar.f8328a);
        }
        return nVar.f8332f.getRangeForRect(rectF, graphemeClusterSegmentFinder, new Layout.TextInclusionStrategy() { // from class: androidx.compose.ui.text.android.a
            @Override // android.text.Layout.TextInclusionStrategy
            public final boolean isSegmentInside(RectF rectF2, RectF rectF3) {
                return ((Boolean) g0Var.invoke(rectF2, rectF3)).booleanValue();
            }
        });
    }

    public static void c(PendingIntent pendingIntent) {
        try {
            pendingIntent.send(ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle());
        } catch (PendingIntent.CanceledException e2) {
            Log.e("TextClassification", "error sending pendingIntent: " + pendingIntent + " error: " + e2);
        }
    }

    public static void d(AccessibilityEvent accessibilityEvent, boolean z) {
        accessibilityEvent.setAccessibilityDataSensitive(z);
    }

    public static final void e(androidx.camera.camera2.impl.a aVar, Config$OptionPriority config$OptionPriority) {
        config$OptionPriority.getClass();
        if (Build.VERSION.SDK_INT >= 34) {
            aVar.e(CaptureRequest.CONTROL_SETTINGS_OVERRIDE, 1, config$OptionPriority);
        }
    }
}
