package in.swiggy.android.dodigitalmenu.bindings;

import android.view.View;
import android.widget.PopupWindow;
import in.swiggy.dls.do_component_kit.balanceSummaryWidget.ui.BalanceSummaryWidget;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45830a;
    public final /* synthetic */ PopupWindow b;

    public /* synthetic */ b(PopupWindow popupWindow, int i2) {
        this.f45830a = i2;
        this.b = popupWindow;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f45830a;
        PopupWindow popupWindow = this.b;
        switch (i2) {
            case 0:
                popupWindow.dismiss();
                break;
            default:
                int i3 = BalanceSummaryWidget.f82367f;
                popupWindow.dismiss();
                break;
        }
    }
}
