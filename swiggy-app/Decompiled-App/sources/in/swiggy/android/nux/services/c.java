package in.swiggy.android.nux.services;

import android.view.inputmethod.InputMethodManager;
import com.bumptech.glide.f;
import in.swiggy.android.nux.databinding.n;
import in.swiggy.android.view.SwiggyEditText;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f61004a;
    public final /* synthetic */ LoginSignupServices b;

    public /* synthetic */ c(LoginSignupServices loginSignupServices, int i2) {
        this.f61004a = i2;
        this.b = loginSignupServices;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SwiggyEditText swiggyEditText;
        int i2 = this.f61004a;
        LoginSignupServices loginSignupServices = this.b;
        switch (i2) {
            case 0:
                n nVar = loginSignupServices.t;
                if (nVar != null && (swiggyEditText = nVar.J) != null) {
                    swiggyEditText.requestFocus();
                    Object systemService = loginSignupServices.p.getSystemService("input_method");
                    InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
                    if (inputMethodManager != null) {
                        inputMethodManager.showSoftInput(swiggyEditText, 1);
                    }
                    break;
                }
                break;
            default:
                d dVar = loginSignupServices.w;
                if (dVar == null) {
                    loginSignupServices.P();
                } else {
                    f.g(dVar);
                }
                break;
        }
    }
}
