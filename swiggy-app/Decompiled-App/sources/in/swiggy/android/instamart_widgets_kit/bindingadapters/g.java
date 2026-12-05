package in.swiggy.android.instamart_widgets_kit.bindingadapters;

import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.text.Editable;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f54989a;
    public final /* synthetic */ EditText b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f54990c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f54991d;

    public /* synthetic */ g(EditText editText, boolean z, int i2, int i3) {
        this.f54989a = i3;
        this.b = editText;
        this.f54990c = z;
        this.f54991d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f54989a;
        int i3 = this.f54991d;
        boolean z = this.f54990c;
        EditText editText = this.b;
        switch (i2) {
            case 0:
                Context context = editText.getContext();
                IBinder windowToken = editText.getWindowToken();
                if (z) {
                    new Handler(Looper.getMainLooper()).postDelayed(new in.swiggy.android.dochatbot.viewmodels.n(context, windowToken, editText, 1), i3);
                    Editable text = editText.getText();
                    editText.setSelection(text != null ? text.length() : 0);
                    break;
                } else if (context != null && windowToken != null) {
                    Object systemService = context.getSystemService("input_method");
                    systemService.getClass();
                    ((InputMethodManager) systemService).hideSoftInputFromWindow(windowToken, 0);
                    break;
                }
                break;
            default:
                View view = editText;
                while (view != null) {
                    if (view.getVisibility() != 8) {
                        Object parent = view.getParent();
                        view = parent instanceof View ? (View) parent : null;
                    }
                    break;
                }
                Context context2 = editText.getContext();
                IBinder windowToken2 = editText.getWindowToken();
                if (z) {
                    new Handler(Looper.getMainLooper()).postDelayed(new in.swiggy.android.dochatbot.viewmodels.n(context2, windowToken2, editText, 2), i3);
                    Editable text2 = editText.getText();
                    editText.setSelection(text2 != null ? text2.length() : 0);
                    break;
                } else if (context2 != null && windowToken2 != null) {
                    Object systemService2 = context2.getSystemService("input_method");
                    systemService2.getClass();
                    ((InputMethodManager) systemService2).hideSoftInputFromWindow(windowToken2, 0);
                    break;
                }
                break;
        }
    }
}
