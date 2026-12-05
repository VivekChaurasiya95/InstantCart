package androidx.appcompat.widget;

import android.view.View;
import android.widget.PopupWindow;

/* JADX INFO: loaded from: classes3.dex */
public abstract class x1 {
    public static int a(PopupWindow popupWindow, View view, int i2, boolean z) {
        return popupWindow.getMaxAvailableHeight(view, i2, z);
    }
}
