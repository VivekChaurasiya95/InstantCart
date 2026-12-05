package androidx.core.view;

import android.app.Activity;
import android.content.Context;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowMetrics;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopupPosition;

/* JADX INFO: loaded from: classes3.dex */
public abstract class i1 {
    public static void a(PopupPosition popupPosition, View view, View view2, float f2) {
        Activity activity;
        int iHeight;
        int iWidth;
        int i2 = in.swiggy.android.feature.homevideopopup.ui.l.f49179a[popupPosition.ordinal()];
        if (i2 == 1) {
            view.setX(in.swiggy.android.utils.k.f(0));
            view.setY(((view2.getBottom() - view.getHeight()) - in.swiggy.android.utils.k.f(60)) - f2);
            return;
        }
        if (i2 == 2) {
            view.setX(in.swiggy.android.utils.k.f(0));
            view.setY(in.swiggy.android.utils.k.f(0));
            return;
        }
        if (i2 == 3) {
            view.setY(in.swiggy.android.utils.k.f(0));
            view.setX(view2.getWidth() - view.getWidth());
            return;
        }
        if (i2 == 4) {
            view.setX(view2.getWidth() - view.getWidth());
            view.setY(((view2.getBottom() - view.getHeight()) - in.swiggy.android.utils.k.f(60)) - f2);
            return;
        }
        if (i2 != 5) {
            androidx.work.impl.model.p.j();
            return;
        }
        view.getClass();
        if (view.getContext() instanceof Activity) {
            Context context = view.getContext();
            context.getClass();
            activity = (Activity) context;
        } else {
            Context context2 = view.getContext();
            context2.getClass();
            Context baseContext = ((ContextThemeWrapper) context2).getBaseContext();
            baseContext.getClass();
            activity = (Activity) baseContext;
        }
        activity.getWindow().addFlags(512);
        activity.getWindow().setStatusBarColor(0);
        if (Build.VERSION.SDK_INT >= 30) {
            WindowMetrics currentWindowMetrics = activity.getWindowManager().getCurrentWindowMetrics();
            currentWindowMetrics.getClass();
            WindowInsets windowInsets = currentWindowMetrics.getWindowInsets();
            windowInsets.getClass();
            Insets insetsIgnoringVisibility = windowInsets.getInsetsIgnoringVisibility(WindowInsets.Type.navigationBars() | WindowInsets.Type.displayCutout());
            insetsIgnoringVisibility.getClass();
            int i3 = insetsIgnoringVisibility.right + insetsIgnoringVisibility.left;
            Rect bounds = currentWindowMetrics.getBounds();
            bounds.getClass();
            iWidth = bounds.width() - i3;
            iHeight = bounds.height();
        } else {
            activity.getWindow().getDecorView().setSystemUiVisibility(4);
            activity.getWindowManager().getDefaultDisplay().getMetrics(new DisplayMetrics());
            Point point = new Point();
            activity.getWindowManager().getDefaultDisplay().getRealSize(point);
            iHeight = point.y;
            iWidth = point.x;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = iWidth;
        layoutParams.height = iHeight;
        view.setLayoutParams(layoutParams);
    }

    public static void b(Window window, boolean z) {
        View decorView = window.getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility(z ? systemUiVisibility & (-257) : systemUiVisibility | 256);
        window.setDecorFitsSystemWindows(z);
    }
}
