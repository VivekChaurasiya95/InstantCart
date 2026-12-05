package in.swiggy.android.feature.landing.service;

import android.widget.PopupWindow;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f implements PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49309a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ f(int i2, Function1 function1) {
        this.f49309a = i2;
        this.b = function1;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        int i2 = this.f49309a;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                function1.invoke(Boolean.FALSE);
                break;
            default:
                function1.invoke(Boolean.FALSE);
                break;
        }
    }
}
