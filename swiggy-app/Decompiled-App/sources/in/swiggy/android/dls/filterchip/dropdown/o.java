package in.swiggy.android.dls.filterchip.dropdown;

import android.widget.PopupWindow;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class o implements PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45065a;
    public final /* synthetic */ Function0 b;

    public /* synthetic */ o(int i2, Function0 function0) {
        this.f45065a = i2;
        this.b = function0;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        int i2 = this.f45065a;
        Function0 function0 = this.b;
        switch (i2) {
            case 0:
                function0.invoke();
                break;
            default:
                if (function0 != null) {
                    function0.invoke();
                }
                break;
        }
    }
}
