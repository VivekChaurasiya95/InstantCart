package com.newrelic.agent.android.sessionReplay;

import android.content.res.Resources;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import curtains.internal.h;

/* JADX INFO: loaded from: classes4.dex */
public class Windows {

    public enum WindowType {
        PHONE_WINDOW,
        POPUP_WINDOW,
        TOOLTIP,
        TOAST,
        UNKNOWN
    }

    public static Window getPhoneWindowForView(View view) {
        return h.a(view);
    }

    private static String getTooltipString() {
        try {
            return Resources.getSystem().getString(Resources.getSystem().getIdentifier("tooltip_popup_title", "string", "android"));
        } catch (Exception unused) {
            return "Tooltip";
        }
    }

    public static WindowType getWindowType(View view) {
        View rootView = view.getRootView();
        if (rootView.getClass().getName().equals("androidx.compose.ui.window.q")) {
            return WindowType.POPUP_WINDOW;
        }
        Class cls = (Class) h.f27344a.getF87262a();
        if (cls != null ? cls.isInstance(rootView) : false) {
            return WindowType.PHONE_WINDOW;
        }
        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) rootView.getLayoutParams();
        if (layoutParams == null) {
            return WindowType.UNKNOWN;
        }
        CharSequence title = layoutParams.getTitle();
        if (title.equals("Toast")) {
            return WindowType.TOAST;
        }
        if (title.equals(getTooltipString())) {
            return WindowType.TOOLTIP;
        }
        if (title.equals("TooltipPopup")) {
            return WindowType.TOOLTIP;
        }
        return title.toString().startsWith("PopupWindow") ? WindowType.POPUP_WINDOW : WindowType.UNKNOWN;
    }
}
