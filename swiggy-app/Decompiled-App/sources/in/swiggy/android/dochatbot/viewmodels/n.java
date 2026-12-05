package in.swiggy.android.dochatbot.viewmodels;

import android.content.Context;
import android.os.IBinder;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45668a;
    public final /* synthetic */ Context b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ IBinder f45669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditText f45670d;

    public /* synthetic */ n(Context context, IBinder iBinder, EditText editText, int i2) {
        this.f45668a = i2;
        this.b = context;
        this.f45669c = iBinder;
        this.f45670d = editText;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f45668a;
        EditText editText = this.f45670d;
        IBinder iBinder = this.f45669c;
        Context context = this.b;
        switch (i2) {
            case 0:
                if (context != null && iBinder != null) {
                    Object systemService = context.getSystemService("input_method");
                    systemService.getClass();
                    ((InputMethodManager) systemService).showSoftInput(editText, 2);
                    break;
                }
                break;
            case 1:
                if (context != null && iBinder != null) {
                    Object systemService2 = context.getSystemService("input_method");
                    systemService2.getClass();
                    ((InputMethodManager) systemService2).showSoftInput(editText, 2);
                    break;
                }
                break;
            default:
                if (context != null && iBinder != null) {
                    Object systemService3 = context.getSystemService("input_method");
                    systemService3.getClass();
                    ((InputMethodManager) systemService3).showSoftInput(editText, 2);
                    break;
                }
                break;
        }
    }
}
