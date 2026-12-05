package in.swiggy.android.commonsui.ui.fragment;

import android.content.DialogInterface;
import android.view.KeyEvent;
import androidx.fragment.app.DialogFragment;
import in.swiggy.android.feature.vegmode.VegPopupSelectionFragment;
import in.swiggy.android.fragments.dynamicWidget.DynamicWidgetFragment;
import in.swiggy.android.fragments.p004dynamicwidget.DynamicWidgetDismissType;
import in.swiggy.android.mxn.feature.instamart.TooltipHighlightFragment;
import in.swiggy.android.swiggylynx.ui.fragment.LynxFragment;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements DialogInterface.OnKeyListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32439a;
    public final /* synthetic */ DialogFragment b;

    public /* synthetic */ d(DialogFragment dialogFragment, int i2) {
        this.f32439a = i2;
        this.b = dialogFragment;
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i2, KeyEvent keyEvent) {
        int i3 = this.f32439a;
        DialogFragment dialogFragment = this.b;
        switch (i3) {
            case 0:
                CustomDialogV4 customDialogV4 = (CustomDialogV4) dialogFragment;
                i iVar = customDialogV4.U;
                if (iVar == null) {
                    Intrinsics.l("customDialogViewModel");
                    throw null;
                }
                if (!iVar.f32452l && i2 == 4) {
                    customDialogV4.dismiss();
                    g gVar = customDialogV4.R;
                    if (gVar != null) {
                        gVar.l();
                    }
                }
                return false;
            case 1:
                VegPopupSelectionFragment vegPopupSelectionFragment = (VegPopupSelectionFragment) dialogFragment;
                if (keyEvent.getAction() == 0 && i2 == 4) {
                    if (vegPopupSelectionFragment.O) {
                        return true;
                    }
                    vegPopupSelectionFragment.dismissAllowingStateLoss();
                }
                return false;
            case 2:
                DynamicWidgetFragment dynamicWidgetFragment = (DynamicWidgetFragment) dialogFragment;
                in.swiggy.android.commonapp.navigator.d dVar = DynamicWidgetFragment.L2;
                if (i2 != 4) {
                    return false;
                }
                if (keyEvent.getAction() != 0) {
                    return true;
                }
                LynxFragment lynxFragment = dynamicWidgetFragment.C2;
                if ((lynxFragment != null && lynxFragment.J1()) || !dynamicWidgetFragment.P1()) {
                    return true;
                }
                DynamicWidgetDismissType dynamicWidgetDismissType = DynamicWidgetDismissType.BACK_PRESS;
                if (dynamicWidgetFragment.i2) {
                    return true;
                }
                dynamicWidgetFragment.S1(dynamicWidgetDismissType);
                dynamicWidgetFragment.i2 = true;
                dynamicWidgetFragment.dismissAllowingStateLoss();
                return true;
            default:
                TooltipHighlightFragment tooltipHighlightFragment = (TooltipHighlightFragment) dialogFragment;
                String str = TooltipHighlightFragment.C0;
                if (i2 != 4 || keyEvent.getAction() != 1) {
                    return false;
                }
                tooltipHighlightFragment.dismissAllowingStateLoss();
                return true;
        }
    }
}
