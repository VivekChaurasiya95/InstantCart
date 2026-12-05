package in.swiggy.android.commons.utils;

import android.content.Context;
import android.os.IBinder;
import android.os.SystemClock;
import android.text.Editable;
import android.view.MotionEvent;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class u implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32024a;
    public final /* synthetic */ EditText b;

    public /* synthetic */ u(EditText editText, int i2) {
        this.f32024a = i2;
        this.b = editText;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f32024a;
        EditText editText = this.b;
        switch (i2) {
            case 0:
                editText.dispatchTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 0, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0));
                editText.dispatchTouchEvent(MotionEvent.obtain(SystemClock.uptimeMillis(), SystemClock.uptimeMillis(), 1, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, 0));
                break;
            default:
                Context context = editText.getContext();
                IBinder windowToken = editText.getWindowToken();
                Editable text = editText.getText();
                editText.setSelection(text != null ? text.length() : 0);
                if (context != null && windowToken != null) {
                    Object systemService = context.getSystemService("input_method");
                    systemService.getClass();
                    ((InputMethodManager) systemService).toggleSoftInput(2, 0);
                    break;
                }
                break;
        }
    }
}
