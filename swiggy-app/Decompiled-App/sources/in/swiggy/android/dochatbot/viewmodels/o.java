package in.swiggy.android.dochatbot.viewmodels;

import android.view.KeyEvent;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class o implements TextView.OnEditorActionListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45671a;
    public final /* synthetic */ Function0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f45672c;

    public /* synthetic */ o(Function0 function0, Function0 function1, int i2) {
        this.f45671a = i2;
        this.b = function0;
        this.f45672c = function1;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
        int i3 = this.f45671a;
        Function0 function0 = this.f45672c;
        Function0 function1 = this.b;
        switch (i3) {
            case 0:
                if (i2 != 3 && i2 != 6) {
                    return false;
                }
                Object systemService = textView.getContext().getSystemService("input_method");
                systemService.getClass();
                ((InputMethodManager) systemService).hideSoftInputFromWindow(textView.getWindowToken(), 0);
                try {
                    if (i2 == 3) {
                        function1.invoke();
                    } else {
                        function0.invoke();
                    }
                    return true;
                } catch (Exception e2) {
                    in.swiggy.android.commons.utils.w.h("ChatBotScreenBindingAdapter", e2.getMessage());
                    return true;
                }
            case 1:
                if (i2 != 3 && i2 != 6) {
                    return false;
                }
                Object systemService2 = textView.getContext().getSystemService("input_method");
                systemService2.getClass();
                ((InputMethodManager) systemService2).hideSoftInputFromWindow(textView.getWindowToken(), 0);
                try {
                    if (i2 == 3) {
                        if (function1 == null) {
                            return true;
                        }
                        function1.invoke();
                    } else {
                        if (function0 == null) {
                            return true;
                        }
                        function0.invoke();
                    }
                    return true;
                } catch (Exception e3) {
                    in.swiggy.android.commons.utils.w.h("TransitioningSearchBar", e3.getMessage());
                    return true;
                }
            default:
                if (i2 != 3 && i2 != 6) {
                    return false;
                }
                Object systemService3 = textView.getContext().getSystemService("input_method");
                systemService3.getClass();
                ((InputMethodManager) systemService3).hideSoftInputFromWindow(textView.getWindowToken(), 0);
                try {
                    if (i2 == 3) {
                        if (function1 == null) {
                            return true;
                        }
                        function1.invoke();
                    } else {
                        if (function0 == null) {
                            return true;
                        }
                        function0.invoke();
                    }
                    return true;
                } catch (Exception e4) {
                    in.swiggy.android.commons.utils.w.h("CommonSearchBindingAdapter", e4.getMessage());
                    return true;
                }
        }
    }
}
